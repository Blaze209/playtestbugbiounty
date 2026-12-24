package com.bugsnag.android.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import app.notifee.core.event.BlockStateEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.k;
import p262qc.E;

/* JADX INFO: compiled from: ForegroundDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001ZB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0012\u001a\u00020\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u0010H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b$\u0010\u001bJ\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010'\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b'\u0010\u0019R\u001a\u0010)\u001a\u00020(8\u0000X\u0081T¢\u0006\f\n\u0004\b)\u0010*\u0012\u0004\b+\u0010\u0004R\u001a\u0010-\u001a\u00020,8\u0000X\u0081T¢\u0006\f\n\u0004\b-\u0010.\u0012\u0004\b/\u0010\u0004R\u0014\u00100\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010*R0\u00104\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0201j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n02`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010.R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u0010AR(\u0010B\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bB\u0010>\u0012\u0004\bG\u0010\u0004\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR0\u0010I\u001a\u00020\f2\u0006\u0010H\u001a\u00020\f8\u0006@AX\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010>\u0012\u0004\bK\u0010\u0004\u001a\u0004\bI\u0010D\"\u0004\bJ\u0010FR(\u0010L\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bL\u0010*\u0012\u0004\bP\u0010\u0004\u001a\u0004\bM\u0010A\"\u0004\bN\u0010OR(\u0010Q\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u0010*\u0012\u0004\bT\u0010\u0004\u001a\u0004\bR\u0010A\"\u0004\bS\u0010OR(\u0010U\u001a\u00020(*\u00020 2\u0006\u0010U\u001a\u00020(8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/bugsnag/android/internal/ForegroundDetector;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/os/Handler$Callback;", "<init>", "()V", "Landroid/app/Application;", "application", "Lqc/E;", "registerOn", "(Landroid/app/Application;)V", "Lcom/bugsnag/android/internal/ForegroundDetector$OnActivityCallback;", "callbacks", "", "notifyCurrentState", "registerActivityCallbacks", "(Lcom/bugsnag/android/internal/ForegroundDetector$OnActivityCallback;Z)V", "Lkotlin/Function1;", "sendCallback", "notifyListeners", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityStopped", "onActivityPostStarted", "onActivityPostStopped", "onActivityDestroyed", "Landroid/os/Message;", "msg", "handleMessage", "(Landroid/os/Message;)Z", "onActivityResumed", "onActivityPaused", "outState", "onActivitySaveInstanceState", "", "BACKGROUND_TIMEOUT_MS", "J", "getBACKGROUND_TIMEOUT_MS$bugsnag_android_core_release$annotations", "", "MSG_SEND_BACKGROUND", "I", "getMSG_SEND_BACKGROUND$bugsnag_android_core_release$annotations", "INT_MASK", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "listeners", "Ljava/util/ArrayList;", "Landroid/os/Handler;", "mainThreadHandler", "Landroid/os/Handler;", "observedApplication", "Landroid/app/Application;", "activityInstanceCount", "startedActivityCount", "waitingForActivityRestart", "Z", "startupTime", "getStartupTime$bugsnag_android_core_release", "()J", "backgroundSent", "getBackgroundSent$bugsnag_android_core_release", "()Z", "setBackgroundSent$bugsnag_android_core_release", "(Z)V", "getBackgroundSent$bugsnag_android_core_release$annotations", "<set-?>", "isInForeground", "setInForeground$bugsnag_android_core_release", "isInForeground$annotations", "lastExitedForegroundMs", "getLastExitedForegroundMs", "setLastExitedForegroundMs", "(J)V", "getLastExitedForegroundMs$annotations", "lastEnteredForegroundMs", "getLastEnteredForegroundMs", "setLastEnteredForegroundMs", "getLastEnteredForegroundMs$annotations", "timestamp", "getTimestamp", "(Landroid/os/Message;)J", "setTimestamp", "(Landroid/os/Message;J)V", "OnActivityCallback", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ForegroundDetector implements Application.ActivityLifecycleCallbacks, Handler.Callback {
    public static final long BACKGROUND_TIMEOUT_MS = 700;
    public static final ForegroundDetector INSTANCE;
    private static final long INT_MASK = 4294967295L;
    public static final int MSG_SEND_BACKGROUND = 1;
    private static int activityInstanceCount;
    private static boolean backgroundSent;
    private static boolean isInForeground;
    private static volatile long lastEnteredForegroundMs;
    private static volatile long lastExitedForegroundMs;
    private static final ArrayList<WeakReference<OnActivityCallback>> listeners;
    private static final Handler mainThreadHandler;
    private static Application observedApplication;
    private static int startedActivityCount;
    private static final long startupTime;
    private static boolean waitingForActivityRestart;

    /* JADX INFO: compiled from: ForegroundDetector.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/bugsnag/android/internal/ForegroundDetector$OnActivityCallback;", "", "", "foreground", "", "timestamp", "Lqc/E;", "onForegroundStatus", "(ZJ)V", "Landroid/app/Activity;", "activity", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityStopped", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public interface OnActivityCallback {
        void onActivityStarted(Activity activity);

        void onActivityStopped(Activity activity);

        void onForegroundStatus(boolean foreground, long timestamp);
    }

    static {
        ForegroundDetector foregroundDetector = new ForegroundDetector();
        INSTANCE = foregroundDetector;
        listeners = new ArrayList<>();
        mainThreadHandler = new Handler(Looper.getMainLooper(), foregroundDetector);
        startupTime = SystemClock.elapsedRealtime();
        backgroundSent = true;
    }

    private ForegroundDetector() {
    }

    public static final long getLastEnteredForegroundMs() {
        return lastEnteredForegroundMs;
    }

    public static final long getLastExitedForegroundMs() {
        return lastExitedForegroundMs;
    }

    private final long getTimestamp(Message message) {
        return (((long) message.arg1) << 32) | ((long) message.arg2);
    }

    public static final boolean isInForeground() {
        return isInForeground;
    }

    private final void notifyListeners(Function1<? super OnActivityCallback, E> sendCallback) {
        synchronized (listeners) {
            int i10 = 1;
            try {
                if (listeners.isEmpty()) {
                    k.b(2);
                    return;
                }
                try {
                    Iterator it = listeners.iterator();
                    while (it.hasNext()) {
                        OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                        if (onActivityCallback == null) {
                            it.remove();
                        } else {
                            sendCallback.invoke(onActivityCallback);
                        }
                    }
                } catch (Exception unused) {
                }
                E e10 = E.f45250a;
                k.b(i10);
            } finally {
                k.b(i10);
                k.a(i10);
            }
        }
    }

    public static final void registerActivityCallbacks(OnActivityCallback onActivityCallback) {
        registerActivityCallbacks$default(onActivityCallback, false, 2, null);
    }

    public static /* synthetic */ void registerActivityCallbacks$default(OnActivityCallback onActivityCallback, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        registerActivityCallbacks(onActivityCallback, z10);
    }

    public static final void registerOn(Application application) {
        Application application2 = observedApplication;
        if (application == application2) {
            return;
        }
        if (application2 != null) {
            application2.unregisterActivityLifecycleCallbacks(INSTANCE);
        }
        observedApplication = application;
        application.registerActivityLifecycleCallbacks(INSTANCE);
    }

    public static final void setLastEnteredForegroundMs(long j10) {
        lastEnteredForegroundMs = j10;
    }

    public static final void setLastExitedForegroundMs(long j10) {
        lastExitedForegroundMs = j10;
    }

    private final void setTimestamp(Message message, long j10) {
        message.arg1 = (int) ((j10 >>> 32) & INT_MASK);
        message.arg2 = (int) (j10 & INT_MASK);
    }

    public final boolean getBackgroundSent$bugsnag_android_core_release() {
        return backgroundSent;
    }

    public final long getStartupTime$bugsnag_android_core_release() {
        return startupTime;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 1) {
            return false;
        }
        waitingForActivityRestart = false;
        if (!backgroundSent) {
            isInForeground = false;
            backgroundSent = true;
            long timestamp = getTimestamp(msg);
            synchronized (listeners) {
                try {
                    if (!listeners.isEmpty()) {
                        try {
                            Iterator it = listeners.iterator();
                            while (it.hasNext()) {
                                OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                                if (onActivityCallback == null) {
                                    it.remove();
                                } else {
                                    onActivityCallback.onForegroundStatus(false, timestamp);
                                }
                            }
                        } catch (Exception unused) {
                        }
                        E e10 = E.f45250a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            lastExitedForegroundMs = timestamp;
        }
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        activityInstanceCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activityInstanceCount = Math.max(0, activityInstanceCount - 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        synchronized (listeners) {
            try {
                if (listeners.isEmpty()) {
                    return;
                }
                try {
                    Iterator it = listeners.iterator();
                    while (it.hasNext()) {
                        OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                        if (onActivityCallback == null) {
                            it.remove();
                        } else {
                            onActivityCallback.onActivityStarted(activity);
                        }
                    }
                } catch (Exception unused) {
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
        synchronized (listeners) {
            try {
                if (listeners.isEmpty()) {
                    return;
                }
                try {
                    Iterator it = listeners.iterator();
                    while (it.hasNext()) {
                        OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                        if (onActivityCallback == null) {
                            it.remove();
                        } else {
                            onActivityCallback.onActivityStopped(activity);
                        }
                    }
                } catch (Exception unused) {
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (startedActivityCount == 0 && !waitingForActivityRestart) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (listeners) {
                try {
                    if (!listeners.isEmpty()) {
                        try {
                            Iterator it = listeners.iterator();
                            while (it.hasNext()) {
                                OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                                if (onActivityCallback == null) {
                                    it.remove();
                                } else {
                                    onActivityCallback.onForegroundStatus(true, jElapsedRealtime);
                                }
                            }
                        } catch (Exception unused) {
                        }
                        E e10 = E.f45250a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            lastEnteredForegroundMs = jElapsedRealtime;
        }
        startedActivityCount++;
        mainThreadHandler.removeMessages(1);
        isInForeground = true;
        waitingForActivityRestart = false;
        if (Build.VERSION.SDK_INT < 29) {
            synchronized (listeners) {
                try {
                    if (listeners.isEmpty()) {
                        return;
                    }
                    try {
                        Iterator it2 = listeners.iterator();
                        while (it2.hasNext()) {
                            OnActivityCallback onActivityCallback2 = (OnActivityCallback) ((WeakReference) it2.next()).get();
                            if (onActivityCallback2 == null) {
                                it2.remove();
                            } else {
                                onActivityCallback2.onActivityStarted(activity);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    E e11 = E.f45250a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int iMax = Math.max(0, startedActivityCount - 1);
        startedActivityCount = iMax;
        if (iMax == 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (activity.isChangingConfigurations()) {
                waitingForActivityRestart = true;
                Handler handler = mainThreadHandler;
                Message messageObtainMessage = handler.obtainMessage(1);
                setTimestamp(messageObtainMessage, jElapsedRealtime);
                handler.sendMessageDelayed(messageObtainMessage, 700L);
            } else {
                synchronized (listeners) {
                    try {
                        if (!listeners.isEmpty()) {
                            try {
                                Iterator it = listeners.iterator();
                                while (it.hasNext()) {
                                    OnActivityCallback onActivityCallback = (OnActivityCallback) ((WeakReference) it.next()).get();
                                    if (onActivityCallback == null) {
                                        it.remove();
                                    } else {
                                        onActivityCallback.onForegroundStatus(false, jElapsedRealtime);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            E e10 = E.f45250a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                isInForeground = false;
                lastExitedForegroundMs = jElapsedRealtime;
            }
        }
        if (Build.VERSION.SDK_INT < 29) {
            synchronized (listeners) {
                try {
                    if (listeners.isEmpty()) {
                        return;
                    }
                    try {
                        Iterator it2 = listeners.iterator();
                        while (it2.hasNext()) {
                            OnActivityCallback onActivityCallback2 = (OnActivityCallback) ((WeakReference) it2.next()).get();
                            if (onActivityCallback2 == null) {
                                it2.remove();
                            } else {
                                onActivityCallback2.onActivityStopped(activity);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    E e11 = E.f45250a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void setBackgroundSent$bugsnag_android_core_release(boolean z10) {
        backgroundSent = z10;
    }

    public static final void registerActivityCallbacks(OnActivityCallback callbacks, boolean notifyCurrentState) {
        ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
        synchronized (arrayList) {
            arrayList.add(new WeakReference<>(callbacks));
        }
        if (notifyCurrentState) {
            boolean z10 = isInForeground;
            callbacks.onForegroundStatus(z10, z10 ? lastEnteredForegroundMs : lastExitedForegroundMs);
        }
    }

    public static /* synthetic */ void getBACKGROUND_TIMEOUT_MS$bugsnag_android_core_release$annotations() {
    }

    public static /* synthetic */ void getBackgroundSent$bugsnag_android_core_release$annotations() {
    }

    public static /* synthetic */ void getLastEnteredForegroundMs$annotations() {
    }

    public static /* synthetic */ void getLastExitedForegroundMs$annotations() {
    }

    public static /* synthetic */ void getMSG_SEND_BACKGROUND$bugsnag_android_core_release$annotations() {
    }

    public static /* synthetic */ void isInForeground$annotations() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }
}
