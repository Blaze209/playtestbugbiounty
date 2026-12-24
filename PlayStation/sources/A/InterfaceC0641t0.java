package A;

/* JADX INFO: renamed from: A.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0641t0 extends U0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z.a<Integer> f370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Z.a<Integer> f371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Z.a<p354x.C> f372j;

    static {
        Class cls = Integer.TYPE;
        f370h = Z.a.a("camerax.core.imageInput.inputFormat", cls);
        f371i = Z.a.a("camerax.core.imageInput.secondaryInputFormat", cls);
        f372j = Z.a.a("camerax.core.imageInput.inputDynamicRange", p354x.C.class);
    }

    default int H() {
        return ((Integer) h(f371i, 0)).intValue();
    }

    default p354x.C k() {
        return (p354x.C) p340w0.f.g((p354x.C) h(f372j, p354x.C.f48429c));
    }

    default int s() {
        return ((Integer) f(f370h)).intValue();
    }

    default boolean u() {
        return b(f372j);
    }
}
