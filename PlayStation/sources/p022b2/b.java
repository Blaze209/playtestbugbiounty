package p022b2;

import G1.InterfaceC0716q;
import G1.J;
import G1.v;
import G1.w;
import G1.x;
import G1.y;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f21813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f21814o;

    /* JADX INFO: compiled from: FlacReader.java */
    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f21815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.a f21816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21817c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f21818d = -1;

        public a(y yVar, y.a aVar) {
            this.f21815a = yVar;
            this.f21816b = aVar;
        }

        @Override // p022b2.g
        public long a(InterfaceC0716q interfaceC0716q) {
            long j10 = this.f21818d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f21818d = -1L;
            return j11;
        }

        @Override // p022b2.g
        public J b() {
            C1774a.h(this.f21817c != -1);
            return new x(this.f21815a, this.f21817c);
        }

        @Override // p022b2.g
        public void c(long j10) {
            long[] jArr = this.f21816b.f2909a;
            this.f21818d = jArr[S.k(jArr, j10, true, true)];
        }

        public void d(long j10) {
            this.f21817c = j10;
        }
    }

    b() {
    }

    private int n(C c10) {
        int i10 = (c10.e()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            c10.V(4);
            c10.O();
        }
        int iJ = v.j(c10, i10);
        c10.U(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(C c10) {
        return c10.a() >= 5 && c10.H() == 127 && c10.J() == 1179402563;
    }

    @Override // p022b2.i
    protected long f(C c10) {
        if (o(c10.e())) {
            return n(c10);
        }
        return -1L;
    }

    @Override // p022b2.i
    protected boolean i(C c10, long j10, i.b bVar) {
        byte[] bArrE = c10.e();
        y yVar = this.f21813n;
        if (yVar == null) {
            y yVar2 = new y(bArrE, 17);
            this.f21813n = yVar2;
            bVar.f21855a = yVar2.g(Arrays.copyOfRange(bArrE, 9, c10.g()), null);
            return true;
        }
        if ((bArrE[0] & 127) == 3) {
            y.a aVarG = w.g(c10);
            y yVarB = yVar.b(aVarG);
            this.f21813n = yVarB;
            this.f21814o = new a(yVarB, aVarG);
            return true;
        }
        if (!o(bArrE)) {
            return true;
        }
        a aVar = this.f21814o;
        if (aVar != null) {
            aVar.d(j10);
            bVar.f21856b = this.f21814o;
        }
        C1774a.f(bVar.f21855a);
        return false;
    }

    @Override // p022b2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f21813n = null;
            this.f21814o = null;
        }
    }
}
