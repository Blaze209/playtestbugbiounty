package p022b2;

import G1.S;
import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.J;
import java.util.ArrayList;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f21857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private S.c f21860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private S.a f21861r;

    /* JADX INFO: compiled from: VorbisReader.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.c f21862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S.a f21863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f21864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S.b[] f21865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21866e;

        public a(S.c cVar, S.a aVar, byte[] bArr, S.b[] bVarArr, int i10) {
            this.f21862a = cVar;
            this.f21863b = aVar;
            this.f21864c = bArr;
            this.f21865d = bVarArr;
            this.f21866e = i10;
        }
    }

    j() {
    }

    static void n(C c10, long j10) {
        if (c10.b() < c10.g() + 4) {
            c10.R(Arrays.copyOf(c10.e(), c10.g() + 4));
        } else {
            c10.T(c10.g() + 4);
        }
        byte[] bArrE = c10.e();
        bArrE[c10.g() - 4] = (byte) (j10 & 255);
        bArrE[c10.g() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrE[c10.g() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrE[c10.g() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f21865d[p(b10, aVar.f21866e, 1)].f2757a ? aVar.f21862a.f2767g : aVar.f21862a.f2768h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean r(C c10) {
        try {
            return S.o(1, c10, true);
        } catch (J unused) {
            return false;
        }
    }

    @Override // p022b2.i
    protected void e(long j10) {
        super.e(j10);
        this.f21859p = j10 != 0;
        S.c cVar = this.f21860q;
        this.f21858o = cVar != null ? cVar.f2767g : 0;
    }

    @Override // p022b2.i
    protected long f(C c10) {
        if ((c10.e()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(c10.e()[0], (a) C1774a.j(this.f21857n));
        long j10 = this.f21859p ? (this.f21858o + iO) / 4 : 0;
        n(c10, j10);
        this.f21859p = true;
        this.f21858o = iO;
        return j10;
    }

    @Override // p022b2.i
    protected boolean i(C c10, long j10, i.b bVar) throws J {
        if (this.f21857n != null) {
            C1774a.f(bVar.f21855a);
            return false;
        }
        a aVarQ = q(c10);
        this.f21857n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        S.c cVar = aVarQ.f21862a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f2770j);
        arrayList.add(aVarQ.f21864c);
        bVar.f21855a = new C1276u.b().o0("audio/vorbis").M(cVar.f2765e).j0(cVar.f2764d).N(cVar.f2762b).p0(cVar.f2763c).b0(arrayList).h0(S.d(AbstractC1093y.w(aVarQ.f21863b.f2755b))).K();
        return true;
    }

    @Override // p022b2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f21857n = null;
            this.f21860q = null;
            this.f21861r = null;
        }
        this.f21858o = 0;
        this.f21859p = false;
    }

    a q(C c10) throws J {
        S.c cVar = this.f21860q;
        if (cVar == null) {
            this.f21860q = S.l(c10);
            return null;
        }
        S.a aVar = this.f21861r;
        if (aVar == null) {
            this.f21861r = S.j(c10);
            return null;
        }
        byte[] bArr = new byte[c10.g()];
        System.arraycopy(c10.e(), 0, bArr, 0, c10.g());
        S.b[] bVarArrM = S.m(c10, cVar.f2762b);
        return new a(cVar, aVar, bArr, bVarArrM, S.b(bVarArrM.length - 1));
    }
}
