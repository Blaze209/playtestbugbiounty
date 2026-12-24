package com.bugsnag.android.internal.dag;

import Fc.a;
import android.os.Looper;
import app.notifee.core.event.BlockStateEvent;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: Provider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u001b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/bugsnag/android/internal/dag/RunnableProvider;", "E", "Lcom/bugsnag/android/internal/dag/Provider;", "Ljava/lang/Runnable;", "<init>", "()V", "Lkotlin/Function0;", "failureHandler", "getOr", "(LFc/a;)Ljava/lang/Object;", "", "isMainThread", "()Z", "Lqc/E;", "awaitResult", "isComplete", "invoke", "()Ljava/lang/Object;", "getOrNull", "get", "run", "Ljava/util/concurrent/atomic/AtomicInteger;", "state", "Ljava/util/concurrent/atomic/AtomicInteger;", "", "value", "Ljava/lang/Object;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public abstract class RunnableProvider<E> implements Provider<E>, Runnable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int TASK_STATE_COMPLETE = 2;
    private static final int TASK_STATE_FAILED = 999;
    private static final int TASK_STATE_PENDING = 0;
    private static final int TASK_STATE_RUNNING = 1;
    private static Thread _mainThread;
    private final AtomicInteger state = new AtomicInteger(0);
    private volatile Object value;

    /* JADX INFO: compiled from: Provider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0081\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u0004\u0018\u00010\t8@@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/bugsnag/android/internal/dag/RunnableProvider$Companion;", "", "()V", "TASK_STATE_COMPLETE", "", "TASK_STATE_FAILED", "TASK_STATE_PENDING", "TASK_STATE_RUNNING", "_mainThread", "Ljava/lang/Thread;", "get_mainThread$bugsnag_android_core_release$annotations", "get_mainThread$bugsnag_android_core_release", "()Ljava/lang/Thread;", "set_mainThread$bugsnag_android_core_release", "(Ljava/lang/Thread;)V", "mainThread", "getMainThread$bugsnag_android_core_release", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Thread getMainThread$bugsnag_android_core_release() {
            Thread thread = get_mainThread$bugsnag_android_core_release();
            l.d(thread);
            return thread;
        }

        public final Thread get_mainThread$bugsnag_android_core_release() {
            if (RunnableProvider._mainThread == null) {
                RunnableProvider._mainThread = Looper.getMainLooper().getThread();
            }
            return RunnableProvider._mainThread;
        }

        public final void set_mainThread$bugsnag_android_core_release(Thread thread) {
            RunnableProvider._mainThread = thread;
        }

        private Companion() {
        }

        public static /* synthetic */ void get_mainThread$bugsnag_android_core_release$annotations() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void awaitResult() {
        synchronized (this) {
            while (!isComplete()) {
                try {
                    wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            E e10 = E.f45250a;
        }
    }

    private final E getOr(a<? extends E> failureHandler) {
        while (true) {
            int i10 = this.state.get();
            if (i10 != 0) {
                if (i10 == 1) {
                    awaitResult();
                } else {
                    if (i10 == 2) {
                        return (E) this.value;
                    }
                    if (i10 == TASK_STATE_FAILED) {
                        failureHandler.invoke();
                    }
                }
            } else if (isMainThread()) {
                awaitResult();
            } else {
                run();
            }
        }
    }

    private final boolean isComplete() {
        int i10 = this.state.get();
        return (i10 == 0 || i10 == 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMainThread() {
        return Thread.currentThread() == INSTANCE.getMainThread$bugsnag_android_core_release();
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public E get() {
        while (true) {
            int i10 = this.state.get();
            if (i10 != 0) {
                if (i10 == 1) {
                    awaitResult();
                } else {
                    if (i10 == 2) {
                        return (E) this.value;
                    }
                    if (i10 == TASK_STATE_FAILED) {
                        Object obj = this.value;
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                        }
                        throw ((Throwable) obj);
                    }
                }
            } else if (isMainThread()) {
                awaitResult();
            } else {
                run();
            }
        }
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public E getOrNull() {
        while (true) {
            int i10 = this.state.get();
            if (i10 != 0) {
                if (i10 == 1) {
                    awaitResult();
                } else {
                    if (i10 == 2) {
                        return (E) this.value;
                    }
                    if (i10 == TASK_STATE_FAILED) {
                        return null;
                    }
                }
            } else if (isMainThread()) {
                awaitResult();
            } else {
                run();
            }
        }
    }

    public abstract E invoke();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.state.compareAndSet(0, 1)) {
            try {
                this.value = invoke();
                this.state.set(2);
                synchronized (this) {
                    notifyAll();
                    E e10 = E.f45250a;
                }
            } catch (Throwable th) {
                try {
                    this.value = th;
                    this.state.set(TASK_STATE_FAILED);
                    synchronized (this) {
                        notifyAll();
                        E e11 = E.f45250a;
                    }
                } catch (Throwable th2) {
                    synchronized (this) {
                        notifyAll();
                        E e12 = E.f45250a;
                        throw th2;
                    }
                }
            }
        }
    }
}
