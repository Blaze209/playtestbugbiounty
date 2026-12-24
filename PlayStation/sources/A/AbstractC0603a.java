package A;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: A.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0603a {
    AbstractC0603a() {
    }

    public static AbstractC0603a a(g1 g1Var, int i10, Size size, p354x.C c10, List<r1.b> list, Z z10, Range<Integer> range) {
        return new C0605b(g1Var, i10, size, c10, list, z10, range);
    }

    public abstract List<r1.b> b();

    public abstract p354x.C c();

    public abstract int d();

    public abstract Z e();

    public abstract Size f();

    public abstract g1 g();

    public abstract Range<Integer> h();

    public e1 i(Z z10) {
        e1.a aVarD = e1.a(f()).b(c()).d(z10);
        if (h() != null) {
            aVarD.c(h());
        }
        return aVarD.a();
    }
}
