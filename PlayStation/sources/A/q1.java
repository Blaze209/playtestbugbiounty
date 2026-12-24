package A;

import android.util.Range;
import java.util.Objects;
import p354x.K0;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface q1<T extends p354x.K0> extends G.m<T>, InterfaceC0641t0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Z.a<Boolean> f310A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Z.a<Boolean> f311B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Z.a<r1.b> f312C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Z.a<Integer> f313D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Z.a<Integer> f314E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Z.a<z.b0.b> f315F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Z.a<Z0> f316u = Z.a.a("camerax.core.useCase.defaultSessionConfig", Z0.class);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Z.a<X> f317v = Z.a.a("camerax.core.useCase.defaultCaptureConfig", X.class);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Z.a<Z0.e> f318w = Z.a.a("camerax.core.useCase.sessionConfigUnpacker", Z0.e.class);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Z.a<X.b> f319x = Z.a.a("camerax.core.useCase.captureConfigUnpacker", X.b.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Z.a<Integer> f320y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Z.a<Range<Integer>> f321z;

    /* JADX INFO: compiled from: UseCaseConfig.java */
    class a implements z.b0.b {
        a() {
        }

        @Override // z.b0.b
        public p384z.b0 a(p384z.C c10) {
            return new p384z.f0(c10);
        }
    }

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface b<T extends p354x.K0, C extends q1<T>, B> extends p354x.E<T> {
        C c();
    }

    static {
        Class cls = Integer.TYPE;
        f320y = Z.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f321z = Z.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        f310A = Z.a.a("camerax.core.useCase.zslDisabled", cls2);
        f311B = Z.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        f312C = Z.a.a("camerax.core.useCase.captureType", r1.b.class);
        f313D = Z.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        f314E = Z.a.a("camerax.core.useCase.videoStabilizationMode", cls);
        f315F = Z.a.a("camerax.core.useCase.takePictureManagerProvider", z.b0.b.class);
    }

    default r1.b F() {
        return (r1.b) f(f312C);
    }

    default int G() {
        return ((Integer) h(f314E, 0)).intValue();
    }

    default Range<Integer> I(Range<Integer> range) {
        return (Range) h(f321z, range);
    }

    default int L(int i10) {
        return ((Integer) h(f320y, Integer.valueOf(i10))).intValue();
    }

    default X.b N(X.b bVar) {
        return (X.b) h(f319x, bVar);
    }

    default int P() {
        return ((Integer) h(f313D, 0)).intValue();
    }

    default boolean U(boolean z10) {
        return ((Boolean) h(f311B, Boolean.valueOf(z10))).booleanValue();
    }

    default Z0.e V(Z0.e eVar) {
        return (Z0.e) h(f318w, eVar);
    }

    default X q(X x10) {
        return (X) h(f317v, x10);
    }

    default z.b0.b t() {
        z.b0.b bVar = (z.b0.b) h(f315F, new a());
        Objects.requireNonNull(bVar);
        return bVar;
    }

    default Z0 w() {
        return (Z0) f(f316u);
    }

    default boolean x(boolean z10) {
        return ((Boolean) h(f310A, Boolean.valueOf(z10))).booleanValue();
    }

    default Z0 z(Z0 z10) {
        return (Z0) h(f316u, z10);
    }
}
