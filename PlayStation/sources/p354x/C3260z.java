package p354x;

import A.F0;
import A.G;
import A.G0;
import A.H;
import A.L0;
import A.Q0;
import A.Z;
import A.r1;
import G.m;
import android.os.Handler;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: x.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3260z implements m<C3259y> {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final Z.a<H.a> f48703L = Z.a.a("camerax.core.appConfig.cameraFactoryProvider", H.a.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    static final Z.a<G.a> f48704M = Z.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", G.a.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    static final Z.a<r1.c> f48705N = Z.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", r1.c.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    static final Z.a<Executor> f48706O = Z.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final Z.a<Handler> f48707P = Z.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    static final Z.a<Integer> f48708Q = Z.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    static final Z.a<C3252q> f48709R = Z.a.a("camerax.core.appConfig.availableCamerasLimiter", C3252q.class);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    static final Z.a<Long> f48710S = Z.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    static final Z.a<u0> f48711T = Z.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", u0.class);

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    static final Z.a<Q0> f48712U = Z.a.a("camerax.core.appConfig.quirksSettings", Q0.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L0 f48713K;

    /* JADX INFO: renamed from: x.z$a */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f48714a;

        public a() {
            this(G0.f0());
        }

        private F0 b() {
            return this.f48714a;
        }

        public C3260z a() {
            return new C3260z(L0.d0(this.f48714a));
        }

        public a c(H.a aVar) {
            b().W(C3260z.f48703L, aVar);
            return this;
        }

        public a d(G.a aVar) {
            b().W(C3260z.f48704M, aVar);
            return this;
        }

        public a e(Class<C3259y> cls) {
            b().W(m.f2671I, cls);
            if (b().h(m.f2670H, null) == null) {
                f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a f(String str) {
            b().W(m.f2670H, str);
            return this;
        }

        public a g(r1.c cVar) {
            b().W(C3260z.f48705N, cVar);
            return this;
        }

        private a(G0 g10) {
            this.f48714a = g10;
            Class cls = (Class) g10.h(m.f2671I, null);
            if (cls == null || cls.equals(C3259y.class)) {
                e(C3259y.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: x.z$b */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        C3260z getCameraXConfig();
    }

    C3260z(L0 l10) {
        this.f48713K = l10;
    }

    public C3252q b0(C3252q c3252q) {
        return (C3252q) this.f48713K.h(f48709R, c3252q);
    }

    public Executor c0(Executor executor) {
        return (Executor) this.f48713K.h(f48706O, executor);
    }

    public H.a d0(H.a aVar) {
        return (H.a) this.f48713K.h(f48703L, aVar);
    }

    public long e0() {
        return ((Long) this.f48713K.h(f48710S, -1L)).longValue();
    }

    public u0 f0() {
        u0 u0Var = (u0) this.f48713K.h(f48711T, u0.f48656b);
        Objects.requireNonNull(u0Var);
        return u0Var;
    }

    public G.a g0(G.a aVar) {
        return (G.a) this.f48713K.h(f48704M, aVar);
    }

    public Q0 h0() {
        return (Q0) this.f48713K.h(f48712U, null);
    }

    public Handler i0(Handler handler) {
        return (Handler) this.f48713K.h(f48707P, handler);
    }

    public r1.c j0(r1.c cVar) {
        return (r1.c) this.f48713K.h(f48705N, cVar);
    }

    @Override // A.U0
    public Z p() {
        return this.f48713K;
    }
}
