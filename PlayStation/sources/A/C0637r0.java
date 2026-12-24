package A;

import p354x.InterfaceC3230d0;

/* JADX INFO: renamed from: A.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0637r0 implements q1<androidx.camera.core.f>, InterfaceC0643u0, G.n {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Z.a<Integer> f326L = Z.a.a("camerax.core.imageAnalysis.backpressureStrategy", androidx.camera.core.f.b.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Z.a<Integer> f327M = Z.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Z.a<InterfaceC3230d0> f328N = Z.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", InterfaceC3230d0.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Z.a<Integer> f329O = Z.a.a("camerax.core.imageAnalysis.outputImageFormat", androidx.camera.core.f.e.class);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Z.a<Boolean> f330P = Z.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Z.a<Boolean> f331Q = Z.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L0 f332K;

    public C0637r0(L0 l10) {
        this.f332K = l10;
    }

    public int b0(int i10) {
        return ((Integer) h(f326L, Integer.valueOf(i10))).intValue();
    }

    public int c0(int i10) {
        return ((Integer) h(f327M, Integer.valueOf(i10))).intValue();
    }

    public InterfaceC3230d0 d0() {
        return (InterfaceC3230d0) h(f328N, null);
    }

    public Boolean e0(Boolean bool) {
        return (Boolean) h(f330P, bool);
    }

    public int f0(int i10) {
        return ((Integer) h(f329O, Integer.valueOf(i10))).intValue();
    }

    public Boolean g0(Boolean bool) {
        return (Boolean) h(f331Q, bool);
    }

    @Override // A.U0
    public Z p() {
        return this.f332K;
    }

    @Override // A.InterfaceC0641t0
    public int s() {
        return 35;
    }
}
