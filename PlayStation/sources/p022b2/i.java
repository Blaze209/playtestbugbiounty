package p022b2;

import G1.I;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import G1.r;
import Z0.C1276u;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f21843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f21844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f21845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f21847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21850i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f21852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21854m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f21842a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f21851j = new b();

    /* JADX INFO: compiled from: StreamReader.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C1276u f21855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f21856b;

        b() {
        }
    }

    private void a() {
        C1774a.j(this.f21843b);
        S.l(this.f21844c);
    }

    private boolean h(InterfaceC0716q interfaceC0716q) {
        while (this.f21842a.d(interfaceC0716q)) {
            this.f21852k = interfaceC0716q.getPosition() - this.f21847f;
            if (!i(this.f21842a.c(), this.f21847f, this.f21851j)) {
                return true;
            }
            this.f21847f = interfaceC0716q.getPosition();
        }
        this.f21849h = 3;
        return false;
    }

    private int j(InterfaceC0716q interfaceC0716q) {
        if (!h(interfaceC0716q)) {
            return -1;
        }
        C1276u c1276u = this.f21851j.f21855a;
        this.f21850i = c1276u.f12314C;
        if (!this.f21854m) {
            this.f21843b.f(c1276u);
            this.f21854m = true;
        }
        g gVar = this.f21851j.f21856b;
        if (gVar != null) {
            this.f21845d = gVar;
        } else if (interfaceC0716q.getLength() == -1) {
            this.f21845d = new c();
        } else {
            f fVarB = this.f21842a.b();
            this.f21845d = new p022b2.a(this, this.f21847f, interfaceC0716q.getLength(), fVarB.f21835h + fVarB.f21836i, fVarB.f21830c, (fVarB.f21829b & 4) != 0);
        }
        this.f21849h = 2;
        this.f21842a.f();
        return 0;
    }

    private int k(InterfaceC0716q interfaceC0716q, I i10) {
        long jA = this.f21845d.a(interfaceC0716q);
        if (jA >= 0) {
            i10.f2722a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f21853l) {
            this.f21844c.o((J) C1774a.j(this.f21845d.b()));
            this.f21853l = true;
        }
        if (this.f21852k <= 0 && !this.f21842a.d(interfaceC0716q)) {
            this.f21849h = 3;
            return -1;
        }
        this.f21852k = 0L;
        C c10 = this.f21842a.c();
        long jF = f(c10);
        if (jF >= 0) {
            long j10 = this.f21848g;
            if (j10 + jF >= this.f21846e) {
                long jB = b(j10);
                this.f21843b.b(c10, c10.g());
                this.f21843b.a(jB, 1, c10.g(), 0, null);
                this.f21846e = -1L;
            }
        }
        this.f21848g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f21850i);
    }

    protected long c(long j10) {
        return (((long) this.f21850i) * j10) / 1000000;
    }

    void d(r rVar, O o10) {
        this.f21844c = rVar;
        this.f21843b = o10;
        l(true);
    }

    protected void e(long j10) {
        this.f21848g = j10;
    }

    protected abstract long f(C c10);

    final int g(InterfaceC0716q interfaceC0716q, I i10) {
        a();
        int i11 = this.f21849h;
        if (i11 == 0) {
            return j(interfaceC0716q);
        }
        if (i11 == 1) {
            interfaceC0716q.j((int) this.f21847f);
            this.f21849h = 2;
            return 0;
        }
        if (i11 == 2) {
            S.l(this.f21845d);
            return k(interfaceC0716q, i10);
        }
        if (i11 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean i(C c10, long j10, b bVar);

    protected void l(boolean z10) {
        if (z10) {
            this.f21851j = new b();
            this.f21847f = 0L;
            this.f21849h = 0;
        } else {
            this.f21849h = 1;
        }
        this.f21846e = -1L;
        this.f21848g = 0L;
    }

    final void m(long j10, long j11) {
        this.f21842a.e();
        if (j10 == 0) {
            l(!this.f21853l);
        } else if (this.f21849h != 0) {
            this.f21846e = c(j11);
            ((g) S.l(this.f21845d)).c(this.f21846e);
            this.f21849h = 2;
        }
    }

    /* JADX INFO: compiled from: StreamReader.java */
    private static final class c implements g {
        private c() {
        }

        @Override // p022b2.g
        public long a(InterfaceC0716q interfaceC0716q) {
            return -1L;
        }

        @Override // p022b2.g
        public J b() {
            return new J.b(-9223372036854775807L);
        }

        @Override // p022b2.g
        public void c(long j10) {
        }
    }
}
