package com.bugsnag.android;

import android.os.SystemClock;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ThreadState.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0015\u0010\u0016B#\b\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0015\u0010\u0019Jc\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/bugsnag/android/ThreadState;", "Lcom/bugsnag/android/JsonStream$Streamable;", "", "exc", "", "isUnhandled", "", "maxThreads", "", "threadCollectionTimeLimitMillis", "Lcom/bugsnag/android/ThreadSendPolicy;", "sendThreads", "", "", "projectPackages", "Lcom/bugsnag/android/Logger;", "logger", "Ljava/lang/Thread;", "currentThread", "", "allThreads", "<init>", "(Ljava/lang/Throwable;ZIJLcom/bugsnag/android/ThreadSendPolicy;Ljava/util/Collection;Lcom/bugsnag/android/Logger;Ljava/lang/Thread;Ljava/util/List;)V", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "(Ljava/lang/Throwable;ZLcom/bugsnag/android/internal/ImmutableConfig;)V", "maxThreadCount", "", "Lcom/bugsnag/android/Thread;", "captureThreadTrace", "(Ljava/util/List;Ljava/lang/Thread;Ljava/lang/Throwable;ZIJLjava/util/Collection;Lcom/bugsnag/android/Logger;)Ljava/util/List;", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "threads", "Ljava/util/List;", "getThreads", "()Ljava/util/List;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ThreadState implements JsonStream.Streamable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Thread> threads;

    /* JADX INFO: compiled from: ThreadState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, d2 = {"Lcom/bugsnag/android/ThreadState$Companion;", "", "()V", "allThreads", "", "Ljava/lang/Thread;", "allThreads$bugsnag_android_core_release", "rootThreadGroup", "Ljava/lang/ThreadGroup;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ThreadGroup rootThreadGroup() {
            ThreadGroup threadGroup = java.lang.Thread.currentThread().getThreadGroup();
            kotlin.jvm.internal.l.d(threadGroup);
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            return threadGroup;
        }

        public final List<java.lang.Thread> allThreads$bugsnag_android_core_release() {
            ThreadGroup threadGroupRootThreadGroup = rootThreadGroup();
            java.lang.Thread[] threadArr = new java.lang.Thread[threadGroupRootThreadGroup.activeCount()];
            threadGroupRootThreadGroup.enumerate(threadArr);
            return C3175i.B(threadArr);
        }

        private Companion() {
        }
    }

    public ThreadState(Throwable th, boolean z10, int i10, long j10, ThreadSendPolicy threadSendPolicy, Collection<String> collection, Logger logger, java.lang.Thread thread, List<? extends java.lang.Thread> list) {
        this.threads = (threadSendPolicy == ThreadSendPolicy.ALWAYS || (threadSendPolicy == ThreadSendPolicy.UNHANDLED_ONLY && z10)) ? captureThreadTrace(list, thread, th, z10, i10, j10, collection, logger) : new ArrayList<>();
    }

    private final List<Thread> captureThreadTrace(List<? extends java.lang.Thread> allThreads, java.lang.Thread currentThread, Throwable exc, boolean isUnhandled, int maxThreadCount, long threadCollectionTimeLimitMillis, Collection<String> projectPackages, Logger logger) {
        List listJ0 = C3181o.J0(allThreads, new Comparator<T>() { // from class: com.bugsnag.android.ThreadState$captureThreadTrace$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return p322uc.a.d(Long.valueOf(((java.lang.Thread) t10).getId()), Long.valueOf(((java.lang.Thread) t11).getId()));
            }
        });
        int i10 = C3181o.i(listJ0, 0, Math.min(maxThreadCount, listJ0.size()), new ThreadState$captureThreadTrace$currentThreadIndex$1(currentThread));
        List<java.lang.Thread> listK0 = C3181o.K0(listJ0, i10 >= 0 ? maxThreadCount : Math.max(maxThreadCount - 1, 0));
        ArrayList arrayList = new ArrayList(maxThreadCount);
        long jElapsedRealtime = SystemClock.elapsedRealtime() + threadCollectionTimeLimitMillis;
        for (java.lang.Thread thread : listK0) {
            if (SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                break;
            }
            arrayList.add(captureThreadTrace$toBugsnagThread(currentThread, exc, isUnhandled, projectPackages, logger, thread));
        }
        if (i10 < 0) {
            int i11 = (-i10) - 1;
            if (i11 >= arrayList.size()) {
                arrayList.add(captureThreadTrace$toBugsnagThread(currentThread, exc, isUnhandled, projectPackages, logger, currentThread));
            } else {
                arrayList.add(i11, captureThreadTrace$toBugsnagThread(currentThread, exc, isUnhandled, projectPackages, logger, currentThread));
            }
        } else if (i10 >= arrayList.size()) {
            arrayList.add(captureThreadTrace$toBugsnagThread(currentThread, exc, isUnhandled, projectPackages, logger, currentThread));
        }
        if (allThreads.size() > maxThreadCount) {
            arrayList.add(new Thread("", '[' + (allThreads.size() - maxThreadCount) + " threads omitted as the maxReportedThreads limit (" + maxThreadCount + ") was exceeded]", ErrorType.UNKNOWN, false, Thread.State.UNKNOWN, new Stacktrace(new StackTraceElement[]{new StackTraceElement("", "", "-", 0)}, projectPackages, logger), logger));
        }
        return arrayList;
    }

    private static final Thread captureThreadTrace$toBugsnagThread(java.lang.Thread thread, Throwable th, boolean z10, Collection<String> collection, Logger logger, java.lang.Thread thread2) {
        StackTraceElement[] stackTrace;
        boolean z11 = thread2.getId() == thread.getId();
        if (z11) {
            stackTrace = (th == null || !z10) ? thread.getStackTrace() : th.getStackTrace();
        } else {
            stackTrace = thread2.getStackTrace();
        }
        return new Thread(String.valueOf(thread2.getId()), thread2.getName(), ErrorType.ANDROID, z11, Thread.State.forThread(thread2), new Stacktrace(stackTrace, collection, logger), logger);
    }

    public final List<Thread> getThreads() {
        return this.threads;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream writer) throws Throwable {
        writer.beginArray();
        Iterator<Thread> it = this.threads.iterator();
        while (it.hasNext()) {
            writer.value(it.next());
        }
        writer.endArray();
    }

    public /* synthetic */ ThreadState(Throwable th, boolean z10, int i10, long j10, ThreadSendPolicy threadSendPolicy, Collection collection, Logger logger, java.lang.Thread thread, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, z10, i10, j10, threadSendPolicy, collection, logger, (i11 & 128) != 0 ? java.lang.Thread.currentThread() : thread, (i11 & 256) != 0 ? INSTANCE.allThreads$bugsnag_android_core_release() : list);
    }

    public ThreadState(Throwable th, boolean z10, ImmutableConfig immutableConfig) {
        this(th, z10, immutableConfig.getMaxReportedThreads(), immutableConfig.getThreadCollectionTimeLimitMillis(), immutableConfig.getSendThreads(), immutableConfig.getProjectPackages(), immutableConfig.getLogger(), null, null, 384, null);
    }
}
