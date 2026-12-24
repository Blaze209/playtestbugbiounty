package com.bugsnag.android;

import android.os.SystemClock;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.ForegroundDetector;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.TaskType;
import java.io.File;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: EventStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001HB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ!\u0010\"\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u00102\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0010¢\u0006\u0004\b1\u0010\u0012J\u001d\u00103\u001a\u0004\u0018\u00010\u00142\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\n\u0012\u0004\u0012\u00020 \u0018\u0001072\u0006\u00106\u001a\u000205¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0012J\u0019\u0010=\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0005\u0010E\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/bugsnag/android/EventStore;", "Lcom/bugsnag/android/FileStore;", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/Notifier;", "notifier", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "bgTaskService", "Lcom/bugsnag/android/FileStore$Delegate;", "delegate", "Lcom/bugsnag/android/CallbackState;", "callbackState", "<init>", "(Lcom/bugsnag/android/internal/ImmutableConfig;Lcom/bugsnag/android/Logger;Lcom/bugsnag/android/Notifier;Lcom/bugsnag/android/internal/BackgroundTaskService;Lcom/bugsnag/android/FileStore$Delegate;Lcom/bugsnag/android/CallbackState;)V", "Lqc/E;", "flushLaunchCrashReport", "()V", "", "Ljava/io/File;", "storedReports", "flushReports", "(Ljava/util/Collection;)V", "eventFile", "flushEventFile", "(Ljava/io/File;)V", "Lcom/bugsnag/android/EventPayload;", "payload", "deliverEventPayload", "(Ljava/io/File;Lcom/bugsnag/android/EventPayload;)V", "undeliveredEventPayload", "", "apiKey", "createEventPayload", "(Ljava/io/File;Ljava/lang/String;)Lcom/bugsnag/android/EventPayload;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exc", "handleEventFlushFailure", "(Ljava/lang/Exception;Ljava/io/File;)V", "file", "", "isTooBig", "(Ljava/io/File;)Z", "isTooOld", "Ljava/util/Date;", "getCreationDate", "(Ljava/io/File;)Ljava/util/Date;", "flushOnLaunch", "storedFiles", "findLaunchCrashReport", "(Ljava/util/Collection;)Ljava/io/File;", "Lcom/bugsnag/android/JsonStream$Streamable;", "streamable", "Ljava/util/concurrent/Future;", "writeAndDeliver", "(Lcom/bugsnag/android/JsonStream$Streamable;)Ljava/util/concurrent/Future;", "flushAsync", "", "obj", "getFilename", "(Ljava/lang/Object;)Ljava/lang/String;", "getNdkFilename", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "Lcom/bugsnag/android/internal/ImmutableConfig;", "Lcom/bugsnag/android/Notifier;", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "Lcom/bugsnag/android/CallbackState;", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class EventStore extends FileStore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Comparator<? super File> EVENT_COMPARATOR = new Comparator() { // from class: com.bugsnag.android.n
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return EventStore.m18EVENT_COMPARATOR$lambda6((File) obj, (File) obj2);
        }
    };
    private static final long LAUNCH_CRASH_TIMEOUT_MS = 2000;
    private static final long oneMegabyte = 1048576;
    private final BackgroundTaskService bgTaskService;
    private final CallbackState callbackState;
    private final ImmutableConfig config;
    private final Logger logger;
    private final Notifier notifier;

    /* JADX INFO: compiled from: EventStore.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R)\u0010\u0003\u001a\u001a\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u00050\u0004j\f\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/EventStore$Companion;", "", "()V", "EVENT_COMPARATOR", "Ljava/util/Comparator;", "Ljava/io/File;", "Lkotlin/Comparator;", "getEVENT_COMPARATOR", "()Ljava/util/Comparator;", "LAUNCH_CRASH_TIMEOUT_MS", "", "oneMegabyte", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Comparator<? super File> getEVENT_COMPARATOR() {
            return EventStore.EVENT_COMPARATOR;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EventStore.kt */
    @kotlin.Metadata(k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeliveryStatus.valuesCustom().length];
            iArr[DeliveryStatus.DELIVERED.ordinal()] = 1;
            iArr[DeliveryStatus.UNDELIVERED.ordinal()] = 2;
            iArr[DeliveryStatus.FAILURE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.bugsnag.android.EventStore$findLaunchCrashReport$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventStore.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.n implements Function1<File, Boolean> {
        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(File file) {
            return Boolean.valueOf(invoke2(file));
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(File file) {
            return EventFilenameInfo.INSTANCE.fromFile(file, EventStore.this.config).isLaunchCrashReport();
        }
    }

    public EventStore(ImmutableConfig immutableConfig, Logger logger, Notifier notifier, BackgroundTaskService backgroundTaskService, FileStore.Delegate delegate, CallbackState callbackState) {
        super(new File(immutableConfig.getPersistenceDirectory().getValue(), "bugsnag/errors"), immutableConfig.getMaxPersistedEvents(), logger, delegate);
        this.config = immutableConfig;
        this.logger = logger;
        this.notifier = notifier;
        this.bgTaskService = backgroundTaskService;
        this.callbackState = callbackState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: EVENT_COMPARATOR$lambda-6, reason: not valid java name */
    public static final int m18EVENT_COMPARATOR$lambda6(File file, File file2) {
        if (file == null && file2 == null) {
            return 0;
        }
        if (file == null) {
            return 1;
        }
        if (file2 == null) {
            return -1;
        }
        return file.compareTo(file2);
    }

    private final EventPayload createEventPayload(File eventFile, String apiKey) {
        kotlin.jvm.internal.l.d(apiKey);
        MarshalledEventSource marshalledEventSource = new MarshalledEventSource(eventFile, apiKey, getLogger());
        try {
            if (!this.callbackState.runOnSendTasks(marshalledEventSource, getLogger())) {
                return null;
            }
        } catch (Exception e10) {
            getLogger().w("could not parse event payload", e10);
            marshalledEventSource.clear();
        }
        Event event = marshalledEventSource.getEvent();
        return event != null ? new EventPayload(event.getApiKey(), event, null, this.notifier, this.config) : new EventPayload(apiKey, null, eventFile, this.notifier, this.config);
    }

    private final void deliverEventPayload(File eventFile, EventPayload payload) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.config.getDelivery().deliver(payload, this.config.getErrorApiDeliveryParams(payload)).ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                undeliveredEventPayload(eventFile);
                return;
            } else {
                if (i10 != 3) {
                    return;
                }
                handleEventFlushFailure(new RuntimeException("Failed to deliver event payload"), eventFile);
                return;
            }
        }
        deleteStoredFiles(Q.c(eventFile));
        getLogger().i("Deleting sent error file " + eventFile + ".name");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: flushAsync$lambda-3, reason: not valid java name */
    public static final void m19flushAsync$lambda3(EventStore eventStore) {
        List<File> listFindStoredFiles = eventStore.findStoredFiles();
        if (listFindStoredFiles.isEmpty()) {
            eventStore.getLogger().d("No regular events to flush to Bugsnag.");
        }
        eventStore.flushReports(listFindStoredFiles);
    }

    private final void flushEventFile(File eventFile) {
        try {
            EventPayload eventPayloadCreateEventPayload = createEventPayload(eventFile, EventFilenameInfo.INSTANCE.fromFile(eventFile, this.config).getApiKey());
            if (eventPayloadCreateEventPayload == null) {
                deleteStoredFiles(Q.c(eventFile));
            } else {
                deliverEventPayload(eventFile, eventPayloadCreateEventPayload);
            }
        } catch (Exception e10) {
            handleEventFlushFailure(e10, eventFile);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushLaunchCrashReport() {
        List<File> listFindStoredFiles = findStoredFiles();
        File fileFindLaunchCrashReport = findLaunchCrashReport(listFindStoredFiles);
        if (fileFindLaunchCrashReport != null) {
            listFindStoredFiles.remove(fileFindLaunchCrashReport);
        }
        cancelQueuedFiles(listFindStoredFiles);
        if (fileFindLaunchCrashReport == null) {
            getLogger().d("No startupcrash events to flush to Bugsnag.");
            return;
        }
        getLogger().i("Attempting to send the most recent launch crash report");
        flushReports(C3181o.e(fileFindLaunchCrashReport));
        getLogger().i("Continuing with Bugsnag initialisation");
    }

    private final void flushReports(Collection<? extends File> storedReports) {
        if (storedReports.isEmpty()) {
            return;
        }
        int size = storedReports.size();
        getLogger().i("Sending " + size + " saved error(s) to Bugsnag");
        Iterator<? extends File> it = storedReports.iterator();
        while (it.hasNext()) {
            flushEventFile(it.next());
        }
    }

    private final Date getCreationDate(File file) {
        return new Date(EventFilenameInfo.INSTANCE.findTimestampInFilename(file));
    }

    private final void handleEventFlushFailure(Exception exc, File eventFile) {
        Logger logger = getLogger();
        String message = exc.getMessage();
        if (message == null) {
            message = "Failed to send event";
        }
        logger.e(message, exc);
        deleteStoredFiles(Q.c(eventFile));
    }

    private final boolean isTooBig(File file) {
        return file.length() > oneMegabyte;
    }

    private final boolean isTooOld(File file) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -60);
        return EventFilenameInfo.INSTANCE.findTimestampInFilename(file) < calendar.getTimeInMillis();
    }

    private final void undeliveredEventPayload(File eventFile) {
        if (isTooBig(eventFile)) {
            getLogger().w("Discarding over-sized event (" + eventFile.length() + ") after failed delivery");
            deleteStoredFiles(Q.c(eventFile));
            return;
        }
        if (!isTooOld(eventFile)) {
            cancelQueuedFiles(Q.c(eventFile));
            getLogger().w("Could not send previously saved error(s) to Bugsnag, will try again later");
            return;
        }
        getLogger().w("Discarding historical event (from " + getCreationDate(eventFile) + ") after failed delivery");
        deleteStoredFiles(Q.c(eventFile));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: writeAndDeliver$lambda-2, reason: not valid java name */
    public static final String m21writeAndDeliver$lambda2(EventStore eventStore, String str) {
        eventStore.flushEventFile(new File(str));
        return str;
    }

    public final File findLaunchCrashReport(Collection<? extends File> storedFiles) {
        return (File) Yd.l.C(Yd.l.q(C3181o.W(storedFiles), new AnonymousClass1()), EVENT_COMPARATOR);
    }

    public final void flushAsync() {
        try {
            this.bgTaskService.submitTask(TaskType.ERROR_REQUEST, new Runnable() { // from class: com.bugsnag.android.q
                @Override // java.lang.Runnable
                public final void run() {
                    EventStore.m19flushAsync$lambda3(this.f23236q);
                }
            });
        } catch (RejectedExecutionException unused) {
            getLogger().w("Failed to flush all on-disk errors, retaining unsent errors for later.");
        }
    }

    public final void flushOnLaunch() {
        if (this.config.getSendLaunchCrashesSynchronously()) {
            try {
                Future<?> futureSubmitTask = this.bgTaskService.submitTask(TaskType.ERROR_REQUEST, new Runnable() { // from class: com.bugsnag.android.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23233q.flushLaunchCrashReport();
                    }
                });
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - ForegroundDetector.INSTANCE.getStartupTime$bugsnag_android_core_release();
                    long j10 = LAUNCH_CRASH_TIMEOUT_MS;
                    long j11 = LAUNCH_CRASH_TIMEOUT_MS - jElapsedRealtime;
                    if (j11 > 0) {
                        j10 = j11;
                    }
                    futureSubmitTask.get(j10, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e10) {
                    getLogger().d("Failed to send launch crash reports within timeout, continuing.", e10);
                } catch (ExecutionException e11) {
                    getLogger().d("Failed to send launch crash reports within timeout, continuing.", e11);
                } catch (TimeoutException e12) {
                    getLogger().d("Failed to send launch crash reports within timeout, continuing.", e12);
                }
            } catch (RejectedExecutionException e13) {
                getLogger().d("Failed to flush launch crash reports, continuing.", e13);
            }
        }
    }

    @Override // com.bugsnag.android.FileStore
    public String getFilename(Object obj) {
        String strEncode;
        EventFilenameInfo eventFilenameInfoFromEvent$default = obj == null ? null : EventFilenameInfo.Companion.fromEvent$default(EventFilenameInfo.INSTANCE, obj, null, null, 0L, this.config, null, 42, null);
        return (eventFilenameInfoFromEvent$default == null || (strEncode = eventFilenameInfoFromEvent$default.encode()) == null) ? "" : strEncode;
    }

    @Override // com.bugsnag.android.FileStore
    protected Logger getLogger() {
        return this.logger;
    }

    public final String getNdkFilename(Object obj, String apiKey) {
        String strEncode;
        EventFilenameInfo eventFilenameInfoFromEvent$default = obj == null ? null : EventFilenameInfo.Companion.fromEvent$default(EventFilenameInfo.INSTANCE, obj, null, apiKey, 0L, this.config, null, 42, null);
        return (eventFilenameInfoFromEvent$default == null || (strEncode = eventFilenameInfoFromEvent$default.encode()) == null) ? "" : strEncode;
    }

    public final Future<String> writeAndDeliver(JsonStream.Streamable streamable) throws Throwable {
        final String strWrite = write(streamable);
        if (strWrite == null) {
            return null;
        }
        try {
            return this.bgTaskService.submitTask(TaskType.ERROR_REQUEST, new Callable() { // from class: com.bugsnag.android.p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return EventStore.m21writeAndDeliver$lambda2(this.f23234a, strWrite);
                }
            });
        } catch (RejectedExecutionException unused) {
            getLogger().w("Failed to flush all on-disk errors, retaining unsent errors for later.");
            return null;
        }
    }
}
