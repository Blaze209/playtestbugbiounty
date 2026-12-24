package V9;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p017ae.C1326p0;

/* JADX INFO: renamed from: V9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraQueues.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"LV9/i;", "", "a", "b", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1145i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f9933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ExecutorService f9934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f9935d;

    /* JADX INFO: renamed from: V9.i$a */
    /* JADX INFO: compiled from: CameraQueues.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"LV9/i$a;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "Lqc/E;", "finalize", "()V", "Landroid/os/HandlerThread;", "a", "Landroid/os/HandlerThread;", "thread", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "()Landroid/os/Handler;", "handler", "Lae/J;", "c", "Lae/J;", "coroutineDispatcher", "Ljava/util/concurrent/Executor;", "d", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "executor", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HandlerThread thread;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Handler handler;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final p017ae.J coroutineDispatcher;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Executor executor;

        public a(String name) {
            kotlin.jvm.internal.l.g(name, "name");
            HandlerThread handlerThread = new HandlerThread(name);
            this.thread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.handler = handler;
            p034be.e eVarB = p034be.f.b(handler, name);
            this.coroutineDispatcher = eVarB;
            this.executor = C1326p0.a(eVarB);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Handler getHandler() {
            return this.handler;
        }

        protected final void finalize() {
            this.thread.quitSafely();
        }
    }

    /* JADX INFO: renamed from: V9.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraQueues.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LV9/i$b;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "analyzerExecutor", "Ljava/util/concurrent/ExecutorService;", "a", "()Ljava/util/concurrent/ExecutorService;", "cameraExecutor", "b", "LV9/i$a;", "videoQueue", "LV9/i$a;", "c", "()LV9/i$a;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExecutorService a() {
            return C1145i.f9933b;
        }

        public final ExecutorService b() {
            return C1145i.f9934c;
        }

        public final a c() {
            return C1145i.f9935d;
        }

        private Companion() {
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        kotlin.jvm.internal.l.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        f9933b = executorServiceNewCachedThreadPool;
        ExecutorService executorServiceNewCachedThreadPool2 = Executors.newCachedThreadPool();
        kotlin.jvm.internal.l.f(executorServiceNewCachedThreadPool2, "newCachedThreadPool(...)");
        f9934c = executorServiceNewCachedThreadPool2;
        f9935d = new a("mrousavy/VisionCamera.video");
    }
}
