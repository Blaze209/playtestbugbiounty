package A;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface B extends U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z.a<r1> f2a = Z.a.a("camerax.core.camera.useCaseConfigFactory", r1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z.a<AbstractC0636q0> f3b = Z.a.a("camerax.core.camera.compatibilityId", AbstractC0636q0.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z.a<Integer> f4c = Z.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z.a<b1> f5d = Z.a.a("camerax.core.camera.SessionProcessor", b1.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z.a<Boolean> f6e = Z.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Z.a<Boolean> f7f = Z.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z.a<Boolean> f8g = Z.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    default int E() {
        return ((Integer) h(f4c, 0)).intValue();
    }

    AbstractC0636q0 Q();

    default boolean R() {
        return ((Boolean) h(f8g, Boolean.FALSE)).booleanValue();
    }

    default b1 T(b1 b1Var) {
        return (b1) h(f5d, b1Var);
    }

    default r1 j() {
        return (r1) h(f2a, r1.f333a);
    }

    default boolean y() {
        return ((Boolean) h(f7f, Boolean.FALSE)).booleanValue();
    }
}
