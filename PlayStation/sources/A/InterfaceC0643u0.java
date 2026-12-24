package A;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p354x.C3223a;

/* JADX INFO: renamed from: A.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0643u0 extends U0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Z.a<Integer> f378k = Z.a.a("camerax.core.imageOutput.targetAspectRatio", C3223a.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Z.a<Integer> f379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Z.a<Integer> f380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Z.a<Integer> f381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Z.a<Size> f382o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Z.a<Size> f383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Z.a<Size> f384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Z.a<List<Pair<Integer, Size[]>>> f385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Z.a<O.c> f386s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Z.a<List<Size>> f387t;

    /* JADX INFO: renamed from: A.u0$a */
    /* JADX INFO: compiled from: ImageOutputConfig.java */
    public interface a<B> {
        B a(Size size);

        B d(int i10);
    }

    static {
        Class cls = Integer.TYPE;
        f379l = Z.a.a("camerax.core.imageOutput.targetRotation", cls);
        f380m = Z.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f381n = Z.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f382o = Z.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f383p = Z.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f384q = Z.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f385r = Z.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f386s = Z.a.a("camerax.core.imageOutput.resolutionSelector", O.c.class);
        f387t = Z.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void m(InterfaceC0643u0 interfaceC0643u0) {
        boolean zK = interfaceC0643u0.K();
        boolean z10 = interfaceC0643u0.A(null) != null;
        if (zK && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (interfaceC0643u0.S(null) != null) {
            if (zK || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default Size A(Size size) {
        return (Size) h(f382o, size);
    }

    default int B(int i10) {
        return ((Integer) h(f380m, Integer.valueOf(i10))).intValue();
    }

    default boolean K() {
        return b(f378k);
    }

    default int M() {
        return ((Integer) f(f378k)).intValue();
    }

    default O.c S(O.c cVar) {
        return (O.c) h(f386s, cVar);
    }

    default int Y(int i10) {
        return ((Integer) h(f379l, Integer.valueOf(i10))).intValue();
    }

    default int Z(int i10) {
        return ((Integer) h(f381n, Integer.valueOf(i10))).intValue();
    }

    default Size i(Size size) {
        return (Size) h(f384q, size);
    }

    default List<Pair<Integer, Size[]>> n(List<Pair<Integer, Size[]>> list) {
        return (List) h(f385r, list);
    }

    default O.c o() {
        return (O.c) f(f386s);
    }

    default List<Size> r(List<Size> list) {
        List list2 = (List) h(f387t, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size v(Size size) {
        return (Size) h(f383p, size);
    }
}
