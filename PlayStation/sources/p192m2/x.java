package p192m2;

import G1.O;
import G1.r;
import Z0.C1276u;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: PassthroughSectionPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1276u f40175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private I f40176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f40177c;

    public x(String str) {
        this.f40175a = new C1276u.b().o0(str).K();
    }

    private void c() {
        C1774a.j(this.f40176b);
        S.l(this.f40177c);
    }

    @Override // p192m2.D
    public void a(I i10, r rVar, K.d dVar) {
        this.f40176b = i10;
        dVar.a();
        O oE = rVar.e(dVar.c(), 5);
        this.f40177c = oE;
        oE.f(this.f40175a);
    }

    @Override // p192m2.D
    public void b(C c10) {
        c();
        long jE = this.f40176b.e();
        long jF = this.f40176b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        C1276u c1276u = this.f40175a;
        if (jF != c1276u.f12342s) {
            C1276u c1276uK = c1276u.a().s0(jF).K();
            this.f40175a = c1276uK;
            this.f40177c.f(c1276uK);
        }
        int iA = c10.a();
        this.f40177c.b(c10, iA);
        this.f40177c.a(jE, 1, iA, 0, null);
    }
}
