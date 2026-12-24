package com.bugsnag.android;

import android.app.Activity;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.DateUtils;
import com.bugsnag.android.internal.ForegroundDetector;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.TaskType;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
class SessionTracker extends BaseObservable implements ForegroundDetector.OnActivityCallback {
    private static final int DEFAULT_TIMEOUT_MS = 30000;
    final BackgroundTaskService backgroundTaskService;
    private final CallbackState callbackState;
    private final Client client;
    private final ImmutableConfig configuration;
    private volatile Session currentSession;
    private final Deque<String> foregroundActivities;
    final Logger logger;
    final SessionStore sessionStore;
    private boolean shouldSuppressFirstAutoSession;
    private final long timeoutMs;

    /* JADX INFO: renamed from: com.bugsnag.android.SessionTracker$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$bugsnag$android$DeliveryStatus;

        static {
            int[] iArr = new int[DeliveryStatus.valuesCustom().length];
            $SwitchMap$com$bugsnag$android$DeliveryStatus = iArr;
            try {
                iArr[DeliveryStatus.DELIVERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bugsnag$android$DeliveryStatus[DeliveryStatus.UNDELIVERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bugsnag$android$DeliveryStatus[DeliveryStatus.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    SessionTracker(ImmutableConfig immutableConfig, CallbackState callbackState, Client client, SessionStore sessionStore, Logger logger, BackgroundTaskService backgroundTaskService) {
        this(immutableConfig, callbackState, client, 30000L, sessionStore, logger, backgroundTaskService);
    }

    private void flushInMemorySession(final Session session) throws Throwable {
        try {
            this.backgroundTaskService.submitTask(TaskType.SESSION_REQUEST, new Runnable() { // from class: com.bugsnag.android.SessionTracker.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    SessionTracker.this.deliverInMemorySession(session);
                }
            });
        } catch (RejectedExecutionException unused) {
            this.sessionStore.write(session);
        }
    }

    private void notifySessionStartObserver(Session session) {
        updateState(new StateEvent.StartSession(session.getId(), DateUtils.toIso8601(session.getStartedAt()), session.getHandledCount(), session.getUnhandledCount()));
    }

    private boolean shouldDiscardSession(boolean z10) {
        if (this.client.getConfig().shouldDiscardSession(z10)) {
            return true;
        }
        Session session = this.currentSession;
        if (z10 && session != null && !session.isAutoCaptured() && this.shouldSuppressFirstAutoSession) {
            this.shouldSuppressFirstAutoSession = false;
            return true;
        }
        if (z10) {
            this.shouldSuppressFirstAutoSession = false;
        }
        return false;
    }

    private boolean trackSessionIfNeeded(Session session) throws Throwable {
        this.logger.d("SessionTracker#trackSessionIfNeeded() - session captured by Client");
        session.setApp(this.client.getAppDataCollector().generateApp());
        session.setDevice(this.client.getDeviceDataCollector().generateDevice());
        if (!this.callbackState.runOnSessionTasks(session, this.logger) || !session.markTracked()) {
            return false;
        }
        this.currentSession = session;
        notifySessionStartObserver(session);
        flushInMemorySession(session);
        flushAsync();
        return true;
    }

    void deliverInMemorySession(Session session) throws Throwable {
        try {
            this.logger.d("SessionTracker#trackSessionIfNeeded() - attempting initial delivery");
            int i10 = AnonymousClass3.$SwitchMap$com$bugsnag$android$DeliveryStatus[deliverSessionPayload(session).ordinal()];
            if (i10 == 1) {
                this.logger.d("Sent 1 new session to Bugsnag");
            } else if (i10 == 2) {
                this.logger.w("Storing session payload for future delivery");
                this.sessionStore.write(session);
            } else if (i10 == 3) {
                this.logger.w("Dropping invalid session tracking payload");
            }
        } catch (Exception e10) {
            this.logger.w("Session tracking payload failed", e10);
        }
    }

    DeliveryStatus deliverSessionPayload(Session session) {
        return this.configuration.getDelivery().deliver(session, this.configuration.getSessionApiDeliveryParams(session));
    }

    void flushAsync() {
        try {
            this.backgroundTaskService.submitTask(TaskType.SESSION_REQUEST, new Runnable() { // from class: com.bugsnag.android.SessionTracker.1
                @Override // java.lang.Runnable
                public void run() {
                    SessionTracker.this.flushStoredSessions();
                }
            });
        } catch (RejectedExecutionException e10) {
            this.logger.w("Failed to flush session reports", e10);
        }
    }

    void flushStoredSession(File file) {
        this.logger.d("SessionTracker#flushStoredSession() - attempting delivery");
        Session session = new Session(file, this.client.getNotifier(), this.logger, this.configuration.getApiKey());
        if (session.isLegacyPayload()) {
            session.setApp(this.client.getAppDataCollector().generateApp());
            session.setDevice(this.client.getDeviceDataCollector().generateDevice());
        }
        int i10 = AnonymousClass3.$SwitchMap$com$bugsnag$android$DeliveryStatus[deliverSessionPayload(session).ordinal()];
        if (i10 == 1) {
            this.sessionStore.deleteStoredFiles(Collections.singletonList(file));
            this.logger.d("Sent 1 new session to Bugsnag");
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            this.logger.w("Deleting invalid session tracking payload");
            this.sessionStore.deleteStoredFiles(Collections.singletonList(file));
            return;
        }
        if (!this.sessionStore.isTooOld(file)) {
            this.sessionStore.cancelQueuedFiles(Collections.singletonList(file));
            this.logger.w("Leaving session payload for future delivery");
            return;
        }
        this.logger.w("Discarding historical session (from {" + this.sessionStore.getCreationDate(file) + "}) after failed delivery");
        this.sessionStore.deleteStoredFiles(Collections.singletonList(file));
    }

    void flushStoredSessions() {
        Iterator<File> it = this.sessionStore.findStoredFiles().iterator();
        while (it.hasNext()) {
            flushStoredSession(it.next());
        }
    }

    String getContextActivity() {
        String strPeekLast;
        synchronized (this.foregroundActivities) {
            strPeekLast = this.foregroundActivities.peekLast();
        }
        return strPeekLast;
    }

    Session getCurrentSession() {
        Session session = this.currentSession;
        if (session == null || session.isPaused()) {
            return null;
        }
        return session;
    }

    long getLastEnteredForegroundMs() {
        return ForegroundDetector.getLastEnteredForegroundMs();
    }

    Session incrementHandledAndCopy() {
        Session currentSession = getCurrentSession();
        if (currentSession != null) {
            return currentSession.incrementHandledAndCopy();
        }
        return null;
    }

    Session incrementUnhandledAndCopy() {
        Session currentSession = getCurrentSession();
        if (currentSession != null) {
            return currentSession.incrementUnhandledAndCopy();
        }
        return null;
    }

    boolean isInForeground() {
        return ForegroundDetector.isInForeground();
    }

    @Override // com.bugsnag.android.internal.ForegroundDetector.OnActivityCallback
    public void onActivityStarted(Activity activity) {
        updateContext(activity.getClass().getSimpleName(), true);
    }

    @Override // com.bugsnag.android.internal.ForegroundDetector.OnActivityCallback
    public void onActivityStopped(Activity activity) {
        updateContext(activity.getClass().getSimpleName(), false);
    }

    @Override // com.bugsnag.android.internal.ForegroundDetector.OnActivityCallback
    public void onForegroundStatus(boolean z10, long j10) {
        if (z10 && j10 - ForegroundDetector.getLastExitedForegroundMs() >= this.timeoutMs && this.configuration.getAutoTrackSessions()) {
            startNewSession(new Date(), this.client.getUserImpl(), true);
        }
        updateState(new StateEvent.UpdateInForeground(z10, getContextActivity()));
    }

    void pauseSession() {
        Session session = this.currentSession;
        if (session != null) {
            session.markPaused();
            updateState(StateEvent.PauseSession.INSTANCE);
        }
    }

    Session registerExistingSession(Date date, String str, User user, int i10, int i11) {
        Session session = null;
        if (this.client.getConfig().shouldDiscardSession(false)) {
            return null;
        }
        if (date == null || str == null) {
            updateState(StateEvent.PauseSession.INSTANCE);
        } else {
            session = new Session(str, date, user, i10, i11, this.client.getNotifier(), this.logger, this.configuration.getApiKey());
            notifySessionStartObserver(session);
        }
        this.currentSession = session;
        return session;
    }

    boolean resumeSession() {
        boolean zMarkResumed;
        Session sessionStartSession = this.currentSession;
        if (sessionStartSession == null) {
            zMarkResumed = false;
            sessionStartSession = startSession(false);
        } else {
            zMarkResumed = sessionStartSession.markResumed();
        }
        if (sessionStartSession != null) {
            notifySessionStartObserver(sessionStartSession);
        }
        return zMarkResumed;
    }

    Session startNewSession(Date date, User user, boolean z10) {
        if (shouldDiscardSession(z10)) {
            return null;
        }
        Session session = new Session(UUID.randomUUID().toString(), date, user, z10, this.client.getNotifier(), this.logger, this.configuration.getApiKey());
        if (trackSessionIfNeeded(session)) {
            return session;
        }
        return null;
    }

    Session startSession(boolean z10) {
        if (shouldDiscardSession(z10)) {
            return null;
        }
        return startNewSession(new Date(), this.client.getUserImpl(), z10);
    }

    void updateContext(String str, boolean z10) {
        if (z10) {
            synchronized (this.foregroundActivities) {
                this.foregroundActivities.add(str);
            }
        } else {
            synchronized (this.foregroundActivities) {
                this.foregroundActivities.removeLastOccurrence(str);
            }
        }
        this.client.getContextState().setAutomaticContext(getContextActivity());
    }

    SessionTracker(ImmutableConfig immutableConfig, CallbackState callbackState, Client client, long j10, SessionStore sessionStore, Logger logger, BackgroundTaskService backgroundTaskService) {
        this.foregroundActivities = new ArrayDeque();
        this.currentSession = null;
        this.shouldSuppressFirstAutoSession = true;
        this.configuration = immutableConfig;
        this.callbackState = callbackState;
        this.client = client;
        this.timeoutMs = j10;
        this.sessionStore = sessionStore;
        this.backgroundTaskService = backgroundTaskService;
        this.logger = logger;
    }
}
