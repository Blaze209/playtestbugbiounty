package p192m2;

import G1.C0705f;
import G1.O;
import G1.r;
import Z0.C1276u;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C1276u> f39822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f39823b;

    public F(List<C1276u> list) {
        this.f39822a = list;
        this.f39823b = new O[list.size()];
    }

    public void a(long j10, C c10) {
        C0705f.a(j10, c10, this.f39823b);
    }

    public void b(r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f39823b.length; i10++) {
            dVar.a();
            O oE = rVar.e(dVar.c(), 3);
            C1276u c1276u = this.f39822a.get(i10);
            String str = c1276u.f12337n;
            C1774a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strB = c1276u.f12324a;
            if (strB == null) {
                strB = dVar.b();
            }
            oE.f(new C1276u.b().a0(strB).o0(str).q0(c1276u.f12328e).e0(c1276u.f12327d).L(c1276u.f12318G).b0(c1276u.f12340q).K());
            this.f39823b[i10] = oE;
        }
    }
}
