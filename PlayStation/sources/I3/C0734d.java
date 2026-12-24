package I3;

import java.util.List;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0734d {
    private static <T> List<L3.a<T>> a(J3.c cVar, float f10, C3296k c3296k, N<T> n10) {
        return u.a(cVar, c3296k, f10, n10, false);
    }

    private static <T> List<L3.a<T>> b(J3.c cVar, C3296k c3296k, N<T> n10) {
        return u.a(cVar, c3296k, 1.0f, n10, false);
    }

    static E3.a c(J3.c cVar, C3296k c3296k) {
        return new E3.a(b(cVar, c3296k, C0737g.f3661a));
    }

    static E3.j d(J3.c cVar, C3296k c3296k) {
        return new E3.j(a(cVar, K3.j.e(), c3296k, C0739i.f3663a));
    }

    public static E3.b e(J3.c cVar, C3296k c3296k) {
        return f(cVar, c3296k, true);
    }

    public static E3.b f(J3.c cVar, C3296k c3296k, boolean z10) {
        return new E3.b(a(cVar, z10 ? K3.j.e() : 1.0f, c3296k, C0742l.f3677a));
    }

    static E3.c g(J3.c cVar, C3296k c3296k, int i10) {
        return new E3.c(b(cVar, c3296k, new o(i10)));
    }

    static E3.d h(J3.c cVar, C3296k c3296k) {
        return new E3.d(b(cVar, c3296k, r.f3687a));
    }

    static E3.f i(J3.c cVar, C3296k c3296k) {
        return new E3.f(u.a(cVar, c3296k, K3.j.e(), B.f3638a, true));
    }

    static E3.g j(J3.c cVar, C3296k c3296k) {
        return new E3.g(b(cVar, c3296k, G.f3643a));
    }

    static E3.h k(J3.c cVar, C3296k c3296k) {
        return new E3.h(a(cVar, K3.j.e(), c3296k, H.f3644a));
    }
}
