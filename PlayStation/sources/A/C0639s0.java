package A;

import java.util.concurrent.Executor;
import p354x.InterfaceC3230d0;

/* JADX INFO: renamed from: A.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0639s0 implements q1<p354x.X>, InterfaceC0643u0, G.h {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Z.a<Integer> f349L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Z.a<Integer> f350M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Z.a<W> f351N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Z.a<Integer> f352O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Z.a<Integer> f353P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Z.a<Integer> f354Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Z.a<InterfaceC3230d0> f355R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final Z.a<Boolean> f356S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Z.a<Integer> f357T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final Z.a<Integer> f358U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Z.a<x.X.i> f359V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final Z.a<O.c> f360W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final Z.a<Boolean> f361X;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L0 f362K;

    static {
        Class cls = Integer.TYPE;
        f349L = Z.a.a("camerax.core.imageCapture.captureMode", cls);
        f350M = Z.a.a("camerax.core.imageCapture.flashMode", cls);
        f351N = Z.a.a("camerax.core.imageCapture.captureBundle", W.class);
        f352O = Z.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f353P = Z.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        f354Q = Z.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f355R = Z.a.a("camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC3230d0.class);
        f356S = Z.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f357T = Z.a.a("camerax.core.imageCapture.flashType", cls);
        f358U = Z.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f359V = Z.a.a("camerax.core.imageCapture.screenFlash", x.X.i.class);
        f360W = Z.a.a("camerax.core.useCase.postviewResolutionSelector", O.c.class);
        f361X = Z.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public C0639s0(L0 l10) {
        this.f362K = l10;
    }

    public W b0(W w10) {
        return (W) h(f351N, w10);
    }

    public int c0() {
        return ((Integer) f(f349L)).intValue();
    }

    public int d0(int i10) {
        return ((Integer) h(f350M, Integer.valueOf(i10))).intValue();
    }

    public int e0(int i10) {
        return ((Integer) h(f357T, Integer.valueOf(i10))).intValue();
    }

    public InterfaceC3230d0 f0() {
        return (InterfaceC3230d0) h(f355R, null);
    }

    public Executor g0(Executor executor) {
        return (Executor) h(G.h.f2654G, executor);
    }

    public int h0() {
        return ((Integer) f(f358U)).intValue();
    }

    public x.X.i i0() {
        return (x.X.i) h(f359V, null);
    }

    public boolean j0() {
        return b(f349L);
    }

    @Override // A.U0
    public Z p() {
        return this.f362K;
    }

    @Override // A.InterfaceC0641t0
    public int s() {
        return ((Integer) f(InterfaceC0641t0.f370h)).intValue();
    }
}
