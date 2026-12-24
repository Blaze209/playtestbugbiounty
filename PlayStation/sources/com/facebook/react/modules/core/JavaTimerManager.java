package com.facebook.react.modules.core;

import Fc.o;
import android.util.SparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p058d6.i;
import p262qc.E;

/* JADX INFO: compiled from: JavaTimerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0005\\]^_`B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ'\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0018H\u0017¢\u0006\u0004\b*\u0010\u001bJ\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020!H\u0017¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020!2\u0006\u0010.\u001a\u00020\u001fH\u0000¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00102R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00104R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0014\u00109\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u0018\u0010H\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u00060IR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010P\u001a\b\u0018\u00010MR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010RR\u0016\u0010+\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010RR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020;0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006a"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lq6/d;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "Lv6/c;", "javaScriptTimerExecutor", "Lcom/facebook/react/modules/core/b;", "reactChoreographer", "Lj6/d;", "devSupportManager", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lv6/c;Lcom/facebook/react/modules/core/b;Lj6/d;)V", "Lqc/E;", "u", "()V", "t", "w", "q", "x", "p", "onHostPause", "onHostDestroy", "onHostResume", "", "taskId", "onHeadlessJsTaskStart", "(I)V", "onHeadlessJsTaskFinish", "v", "timerId", "", "delay", "", "repeat", "createTimer", "(IJZ)V", "duration", "", "jsSchedulingTime", "r", "(IIDZ)V", "deleteTimer", "sendIdleEvents", "setSendIdleEvents", "(Z)V", "rangeMs", "s", "(J)Z", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Lv6/c;", "Lcom/facebook/react/modules/core/b;", "Lj6/d;", "", "Ljava/lang/Object;", "timerGuard", "y", "idleCallbackGuard", "Landroid/util/SparseArray;", "Lcom/facebook/react/modules/core/JavaTimerManager$d;", "z", "Landroid/util/SparseArray;", "timerIdsToTimers", "Ljava/util/concurrent/atomic/AtomicBoolean;", "A", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPaused", "B", "isRunningTasks", "Lcom/facebook/react/modules/core/JavaTimerManager$e;", "C", "Lcom/facebook/react/modules/core/JavaTimerManager$e;", "timerFrameCallback", "Lcom/facebook/react/modules/core/JavaTimerManager$c;", "D", "Lcom/facebook/react/modules/core/JavaTimerManager$c;", "idleFrameCallback", "Lcom/facebook/react/modules/core/JavaTimerManager$b;", "E", "Lcom/facebook/react/modules/core/JavaTimerManager$b;", "currentIdleCallbackRunnable", "F", "Z", "frameCallbackPosted", "G", "frameIdleCallbackPosted", "H", "Ljava/util/PriorityQueue;", "I", "Ljava/util/PriorityQueue;", "timers", "J", "d", "e", "c", "b", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class JavaTimerManager implements LifecycleEventListener, p256q6.d {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final a f24780J = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean isPaused;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean isRunningTasks;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final e timerFrameCallback;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final c idleFrameCallback;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private b currentIdleCallbackRunnable;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean frameCallbackPosted;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean frameIdleCallbackPosted;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean sendIdleEvents;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final PriorityQueue<d> timers;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ReactApplicationContext reactApplicationContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final p331v6.c javaScriptTimerExecutor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final com.facebook.react.modules.core.b reactChoreographer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final p151j6.d devSupportManager;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Object timerGuard;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Object idleCallbackGuard;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<d> timerIdsToTimers;

    /* JADX INFO: compiled from: JavaTimerManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager$a;", "", "<init>", "()V", "Lcom/facebook/react/modules/core/JavaTimerManager$d;", "timer", "", "rangeMs", "", "b", "(Lcom/facebook/react/modules/core/JavaTimerManager$d;J)Z", "", "IDLE_CALLBACK_FRAME_DEADLINE_MS", "F", "FRAME_DURATION_MS", "", "TIMER_QUEUE_CAPACITY", "I", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(d timer, long rangeMs) {
            return !timer.getRepeat() && ((long) timer.getInterval()) < rangeMs;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager$b;", "Ljava/lang/Runnable;", "", "frameStartTime", "<init>", "(Lcom/facebook/react/modules/core/JavaTimerManager;J)V", "Lqc/E;", "run", "()V", "a", "q", "J", "", "u", "Z", "isCancelled", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final long frameStartTime;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private volatile boolean isCancelled;

        public b(long j10) {
            this.frameStartTime = j10;
        }

        public final void a() {
            this.isCancelled = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            if (this.isCancelled) {
                return;
            }
            long jC = i.c() - (this.frameStartTime / ((long) 1000000));
            long jA = i.a() - jC;
            if (16.666666f - jC < 1.0f) {
                return;
            }
            Object obj = JavaTimerManager.this.idleCallbackGuard;
            JavaTimerManager javaTimerManager = JavaTimerManager.this;
            synchronized (obj) {
                z10 = javaTimerManager.sendIdleEvents;
                E e10 = E.f45250a;
            }
            if (z10) {
                JavaTimerManager.this.javaScriptTimerExecutor.callIdleCallbacks(jA);
            }
            JavaTimerManager.this.currentIdleCallbackRunnable = null;
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager$c;", "Landroid/view/Choreographer$FrameCallback;", "<init>", "(Lcom/facebook/react/modules/core/JavaTimerManager;)V", "", "frameTimeNanos", "Lqc/E;", "doFrame", "(J)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class c implements Choreographer.FrameCallback {
        public c() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            if (!JavaTimerManager.this.isPaused.get() || JavaTimerManager.this.isRunningTasks.get()) {
                b bVar = JavaTimerManager.this.currentIdleCallbackRunnable;
                if (bVar != null) {
                    bVar.a();
                }
                JavaTimerManager javaTimerManager = JavaTimerManager.this;
                javaTimerManager.currentIdleCallbackRunnable = javaTimerManager.new b(frameTimeNanos);
                JavaTimerManager.this.reactApplicationContext.runOnJSQueueThread(JavaTimerManager.this.currentIdleCallbackRunnable);
                JavaTimerManager.this.reactChoreographer.k(com.facebook.react.modules.core.b.a.IDLE_EVENT, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JavaTimerManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager$d;", "", "", "timerId", "", "targetTime", "interval", "", "repeat", "<init>", "(IJIZ)V", "a", "I", "d", "()I", "b", "J", "c", "()J", "e", "(J)V", "Z", "()Z", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int timerId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long targetTime;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int interval;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean repeat;

        public d(int i10, long j10, int i11, boolean z10) {
            this.timerId = i10;
            this.targetTime = j10;
            this.interval = i11;
            this.repeat = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRepeat() {
            return this.repeat;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getTargetTime() {
            return this.targetTime;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTimerId() {
            return this.timerId;
        }

        public final void e(long j10) {
            this.targetTime = j10;
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/react/modules/core/JavaTimerManager$e;", "Landroid/view/Choreographer$FrameCallback;", "<init>", "(Lcom/facebook/react/modules/core/JavaTimerManager;)V", "", "frameTimeNanos", "Lqc/E;", "doFrame", "(J)V", "Lcom/facebook/react/bridge/WritableArray;", "q", "Lcom/facebook/react/bridge/WritableArray;", "timersToCall", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class e implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private WritableArray timersToCall;

        public e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            d dVar;
            if (!JavaTimerManager.this.isPaused.get() || JavaTimerManager.this.isRunningTasks.get()) {
                long j10 = frameTimeNanos / ((long) 1000000);
                Object obj = JavaTimerManager.this.timerGuard;
                JavaTimerManager javaTimerManager = JavaTimerManager.this;
                synchronized (obj) {
                    while (!javaTimerManager.timers.isEmpty()) {
                        try {
                            Object objPeek = javaTimerManager.timers.peek();
                            l.d(objPeek);
                            if (((d) objPeek).getTargetTime() >= j10 || (dVar = (d) javaTimerManager.timers.poll()) == null) {
                                break;
                                break;
                            }
                            if (this.timersToCall == null) {
                                this.timersToCall = Arguments.createArray();
                            }
                            WritableArray writableArray = this.timersToCall;
                            if (writableArray != null) {
                                writableArray.pushInt(dVar.getTimerId());
                            }
                            if (dVar.getRepeat()) {
                                dVar.e(((long) dVar.getInterval()) + j10);
                                javaTimerManager.timers.add(dVar);
                            } else {
                                javaTimerManager.timerIdsToTimers.remove(dVar.getTimerId());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    E e10 = E.f45250a;
                }
                WritableArray writableArray2 = this.timersToCall;
                if (writableArray2 != null) {
                    JavaTimerManager.this.javaScriptTimerExecutor.callTimers(writableArray2);
                    this.timersToCall = null;
                }
                JavaTimerManager.this.reactChoreographer.k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this);
            }
        }
    }

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, p331v6.c javaScriptTimerExecutor, com.facebook.react.modules.core.b reactChoreographer, p151j6.d devSupportManager) {
        l.g(reactApplicationContext, "reactApplicationContext");
        l.g(javaScriptTimerExecutor, "javaScriptTimerExecutor");
        l.g(reactChoreographer, "reactChoreographer");
        l.g(devSupportManager, "devSupportManager");
        this.reactApplicationContext = reactApplicationContext;
        this.javaScriptTimerExecutor = javaScriptTimerExecutor;
        this.reactChoreographer = reactChoreographer;
        this.devSupportManager = devSupportManager;
        this.timerGuard = new Object();
        this.idleCallbackGuard = new Object();
        this.timerIdsToTimers = new SparseArray<>();
        this.isPaused = new AtomicBoolean(true);
        this.isRunningTasks = new AtomicBoolean(false);
        this.timerFrameCallback = new e();
        this.idleFrameCallback = new c();
        final o oVar = new o() { // from class: com.facebook.react.modules.core.a
            @Override // Fc.o
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(JavaTimerManager.z((JavaTimerManager.d) obj, (JavaTimerManager.d) obj2));
            }
        };
        this.timers = new PriorityQueue<>(11, new Comparator() { // from class: v6.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return JavaTimerManager.A(oVar, obj, obj2);
            }
        });
        reactApplicationContext.addLifecycleEventListener(this);
        p256q6.c.f(reactApplicationContext).d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(o oVar, Object obj, Object obj2) {
        return ((Number) oVar.invoke(obj, obj2)).intValue();
    }

    private final void p() {
        if (this.frameIdleCallbackPosted) {
            this.reactChoreographer.n(com.facebook.react.modules.core.b.a.IDLE_EVENT, this.idleFrameCallback);
            this.frameIdleCallbackPosted = false;
        }
    }

    private final void q() {
        p256q6.c cVarF = p256q6.c.f(this.reactApplicationContext);
        if (this.frameCallbackPosted && this.isPaused.get() && !cVarF.g()) {
            this.reactChoreographer.n(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this.timerFrameCallback);
            this.frameCallbackPosted = false;
        }
    }

    private final void t() {
        if (!this.isPaused.get() || this.isRunningTasks.get()) {
            return;
        }
        q();
    }

    private final void u() {
        synchronized (this.idleCallbackGuard) {
            try {
                if (this.sendIdleEvents) {
                    x();
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void w() {
        if (this.frameCallbackPosted) {
            return;
        }
        this.reactChoreographer.k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this.timerFrameCallback);
        this.frameCallbackPosted = true;
    }

    private final void x() {
        if (this.frameIdleCallbackPosted) {
            return;
        }
        this.reactChoreographer.k(com.facebook.react.modules.core.b.a.IDLE_EVENT, this.idleFrameCallback);
        this.frameIdleCallbackPosted = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(JavaTimerManager javaTimerManager, boolean z10) {
        synchronized (javaTimerManager.idleCallbackGuard) {
            try {
                if (z10) {
                    javaTimerManager.x();
                } else {
                    javaTimerManager.p();
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int z(d dVar, d dVar2) {
        return Hc.a.a(dVar.getTargetTime() - dVar2.getTargetTime());
    }

    @p042c6.a
    public void createTimer(int timerId, long delay, boolean repeat) {
        d dVar = new d(timerId, (i.b() / ((long) 1000000)) + delay, (int) delay, repeat);
        synchronized (this.timerGuard) {
            this.timers.add(dVar);
            this.timerIdsToTimers.put(timerId, dVar);
            E e10 = E.f45250a;
        }
    }

    @p042c6.a
    public void deleteTimer(int timerId) {
        synchronized (this.timerGuard) {
            d dVar = this.timerIdsToTimers.get(timerId);
            if (dVar == null) {
                return;
            }
            this.timerIdsToTimers.remove(timerId);
            this.timers.remove(dVar);
        }
    }

    @Override // p256q6.d
    public void onHeadlessJsTaskFinish(int taskId) {
        if (p256q6.c.f(this.reactApplicationContext).g()) {
            return;
        }
        this.isRunningTasks.set(false);
        q();
        t();
    }

    @Override // p256q6.d
    public void onHeadlessJsTaskStart(int taskId) {
        if (this.isRunningTasks.getAndSet(true)) {
            return;
        }
        w();
        u();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        q();
        t();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.isPaused.set(true);
        q();
        t();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.isPaused.set(false);
        w();
        u();
    }

    public void r(int timerId, int duration, double jsSchedulingTime, boolean repeat) {
        long jA = i.a();
        long j10 = (long) jsSchedulingTime;
        if (this.devSupportManager.o() && Math.abs(j10 - jA) > 60000) {
            this.javaScriptTimerExecutor.emitTimeDriftWarning("Debugger and device times have drifted by more than 60s. Please correct this by running adb shell \"date `date +%m%d%H%M%Y.%S`\" on your debugger machine.");
        }
        long jMax = Math.max(0L, (j10 - jA) + ((long) duration));
        if (duration != 0 || repeat) {
            createTimer(timerId, jMax, repeat);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushInt(timerId);
        p331v6.c cVar = this.javaScriptTimerExecutor;
        l.d(writableArrayCreateArray);
        cVar.callTimers(writableArrayCreateArray);
    }

    public final boolean s(long rangeMs) {
        synchronized (this.timerGuard) {
            d dVarPeek = this.timers.peek();
            if (dVarPeek == null) {
                return false;
            }
            if (f24780J.b(dVarPeek, rangeMs)) {
                return true;
            }
            Iterator<d> it = this.timers.iterator();
            l.f(it, "iterator(...)");
            while (it.hasNext()) {
                d next = it.next();
                a aVar = f24780J;
                l.d(next);
                if (aVar.b(next, rangeMs)) {
                    return true;
                }
            }
            E e10 = E.f45250a;
            return false;
        }
    }

    @p042c6.a
    public void setSendIdleEvents(final boolean sendIdleEvents) {
        synchronized (this.idleCallbackGuard) {
            this.sendIdleEvents = sendIdleEvents;
            E e10 = E.f45250a;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: v6.e
            @Override // java.lang.Runnable
            public final void run() {
                JavaTimerManager.y(this.f47810q, sendIdleEvents);
            }
        });
    }

    public void v() {
        p256q6.c.f(this.reactApplicationContext).j(this);
        this.reactApplicationContext.removeLifecycleEventListener(this);
        q();
        p();
    }
}
