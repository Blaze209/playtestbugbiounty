package p192m2;

import G1.C0705f;
import G1.O;
import G1.r;
import Z0.C1276u;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: classes.dex */
final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C1276u> f39879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f39880b;

    public M(List<C1276u> list) {
        this.f39879a = list;
        this.f39880b = new O[list.size()];
    }

    public void a(long j10, C c10) {
        if (c10.a() < 9) {
            return;
        }
        int iQ = c10.q();
        int iQ2 = c10.q();
        int iH = c10.H();
        if (iQ == 434 && iQ2 == 1195456820 && iH == 3) {
            C0705f.b(j10, c10, this.f39880b);
        }
    }

    public void b(r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f39880b.length; i10++) {
            dVar.a();
            O oE = rVar.e(dVar.c(), 3);
            C1276u c1276u = this.f39879a.get(i10);
            String str = c1276u.f12337n;
            C1774a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            oE.f(new C1276u.b().a0(dVar.b()).o0(str).q0(c1276u.f12328e).e0(c1276u.f12327d).L(c1276u.f12318G).b0(c1276u.f12340q).K());
            this.f39880b[i10] = oE;
        }
    }
}
