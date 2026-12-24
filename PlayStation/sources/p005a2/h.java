package p005a2;

import G1.B;
import G1.C0702c;
import G1.C0705f;
import G1.C0706g;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.N;
import G1.O;
import G1.r;
import G1.u;
import R1.c;
import S8.f;
import T8.AbstractC1093y;
import Z0.C1271o;
import Z0.C1276u;
import Z0.J;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p037c1.S;
import p053d1.d;
import p054d2.t;

/* JADX INFO: compiled from: FragmentedMp4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements InterfaceC0715p {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    @Deprecated
    public static final u f13111K = new u() { // from class: a2.f
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return h.p();
        }
    };

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final byte[] f13112L = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final C1276u f13113M = new C1276u.b().o0("application/x-emsg").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f13114A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f13115B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f13116C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f13117D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f13118E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f13119F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private r f13120G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private O[] f13121H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private O[] f13122I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f13123J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2.r.a f13124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f13126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<C1276u> f13127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<b> f13128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C f13129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C f13130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f13131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f13132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C f13133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final I f13134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f13135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C f13136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque<p005a2.a.C0180a> f13137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque<a> f13138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final O f13139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AbstractC1093y<N> f13140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f13143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f13144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C f13145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f13146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f13147x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f13148y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f13149z;

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13152c;

        public a(long j10, boolean z10, int i10) {
            this.f13150a = j10;
            this.f13151b = z10;
            this.f13152c = i10;
        }
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O f13153a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public v f13156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f13157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13160h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13161i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f13164l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f13154b = new u();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C f13155c = new C();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final C f13162j = new C(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final C f13163k = new C();

        public b(O o10, v vVar, d dVar) {
            this.f13153a = o10;
            this.f13156d = vVar;
            this.f13157e = dVar;
            j(vVar, dVar);
        }

        public int c() {
            int i10;
            if (this.f13164l) {
                i10 = this.f13154b.f13241k[this.f13158f] ? 1 : 0;
            } else {
                i10 = this.f13156d.f13255g[this.f13158f];
            }
            return g() != null ? i10 | 1073741824 : i10;
        }

        public long d() {
            return !this.f13164l ? this.f13156d.f13251c[this.f13158f] : this.f13154b.f13237g[this.f13160h];
        }

        public long e() {
            return !this.f13164l ? this.f13156d.f13254f[this.f13158f] : this.f13154b.c(this.f13158f);
        }

        public int f() {
            return !this.f13164l ? this.f13156d.f13252d[this.f13158f] : this.f13154b.f13239i[this.f13158f];
        }

        public t g() {
            if (!this.f13164l) {
                return null;
            }
            int i10 = ((d) S.l(this.f13154b.f13231a)).f13100a;
            t tVarA = this.f13154b.f13244n;
            if (tVarA == null) {
                tVarA = this.f13156d.f13249a.a(i10);
            }
            if (tVarA == null || !tVarA.f13226a) {
                return null;
            }
            return tVarA;
        }

        public boolean h() {
            this.f13158f++;
            if (!this.f13164l) {
                return false;
            }
            int i10 = this.f13159g + 1;
            this.f13159g = i10;
            int[] iArr = this.f13154b.f13238h;
            int i11 = this.f13160h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f13160h = i11 + 1;
            this.f13159g = 0;
            return false;
        }

        public int i(int i10, int i11) {
            C c10;
            t tVarG = g();
            if (tVarG == null) {
                return 0;
            }
            int length = tVarG.f13229d;
            if (length != 0) {
                c10 = this.f13154b.f13245o;
            } else {
                byte[] bArr = (byte[]) S.l(tVarG.f13230e);
                this.f13163k.S(bArr, bArr.length);
                C c11 = this.f13163k;
                length = bArr.length;
                c10 = c11;
            }
            boolean zG = this.f13154b.g(this.f13158f);
            boolean z10 = zG || i11 != 0;
            this.f13162j.e()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f13162j.U(0);
            this.f13153a.c(this.f13162j, 1, 1);
            this.f13153a.c(c10, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zG) {
                this.f13155c.Q(8);
                byte[] bArrE = this.f13155c.e();
                bArrE[0] = 0;
                bArrE[1] = 1;
                bArrE[2] = (byte) ((i11 >> 8) & 255);
                bArrE[3] = (byte) (i11 & 255);
                bArrE[4] = (byte) ((i10 >> 24) & 255);
                bArrE[5] = (byte) ((i10 >> 16) & 255);
                bArrE[6] = (byte) ((i10 >> 8) & 255);
                bArrE[7] = (byte) (i10 & 255);
                this.f13153a.c(this.f13155c, 8, 1);
                return length + 9;
            }
            C c12 = this.f13154b.f13245o;
            int iN = c12.N();
            c12.V(-2);
            int i12 = (iN * 6) + 2;
            if (i11 != 0) {
                this.f13155c.Q(i12);
                byte[] bArrE2 = this.f13155c.e();
                c12.l(bArrE2, 0, i12);
                int i13 = (((bArrE2[2] & 255) << 8) | (bArrE2[3] & 255)) + i11;
                bArrE2[2] = (byte) ((i13 >> 8) & 255);
                bArrE2[3] = (byte) (i13 & 255);
                c12 = this.f13155c;
            }
            this.f13153a.c(c12, i12, 1);
            return length + 1 + i12;
        }

        public void j(v vVar, d dVar) {
            this.f13156d = vVar;
            this.f13157e = dVar;
            this.f13153a.f(vVar.f13249a.f13220f);
            k();
        }

        public void k() {
            this.f13154b.f();
            this.f13158f = 0;
            this.f13160h = 0;
            this.f13159g = 0;
            this.f13161i = 0;
            this.f13164l = false;
        }

        public void l(long j10) {
            int i10 = this.f13158f;
            while (true) {
                u uVar = this.f13154b;
                if (i10 >= uVar.f13236f || uVar.c(i10) > j10) {
                    return;
                }
                if (this.f13154b.f13241k[i10]) {
                    this.f13161i = i10;
                }
                i10++;
            }
        }

        public void m() {
            t tVarG = g();
            if (tVarG == null) {
                return;
            }
            C c10 = this.f13154b.f13245o;
            int i10 = tVarG.f13229d;
            if (i10 != 0) {
                c10.V(i10);
            }
            if (this.f13154b.g(this.f13158f)) {
                c10.V(c10.N() * 6);
            }
        }

        public void n(C1271o c1271o) {
            t tVarA = this.f13156d.f13249a.a(((d) S.l(this.f13154b.f13231a)).f13100a);
            this.f13153a.f(this.f13156d.f13249a.f13220f.a().U(c1271o.c(tVarA != null ? tVarA.f13227b : null)).K());
        }
    }

    public h(d2.r.a aVar, int i10) {
        this(aVar, i10, null, null, AbstractC1093y.z(), null);
    }

    private static void A(t tVar, C c10, u uVar) throws J {
        int i10;
        int i11 = tVar.f13229d;
        c10.U(8);
        if ((p005a2.a.b(c10.q()) & 1) == 1) {
            c10.V(8);
        }
        int iH = c10.H();
        int iL = c10.L();
        if (iL > uVar.f13236f) {
            throw J.a("Saiz sample count " + iL + " is greater than fragment sample count" + uVar.f13236f, null);
        }
        if (iH == 0) {
            boolean[] zArr = uVar.f13243m;
            i10 = 0;
            for (int i12 = 0; i12 < iL; i12++) {
                int iH2 = c10.H();
                i10 += iH2;
                zArr[i12] = iH2 > i11;
            }
        } else {
            i10 = iH * iL;
            Arrays.fill(uVar.f13243m, 0, iL, iH > i11);
        }
        Arrays.fill(uVar.f13243m, iL, uVar.f13236f, false);
        if (i10 > 0) {
            uVar.d(i10);
        }
    }

    private static void B(p005a2.a.C0180a c0180a, String str, u uVar) throws J {
        byte[] bArr = null;
        C c10 = null;
        C c11 = null;
        for (int i10 = 0; i10 < c0180a.f13065c.size(); i10++) {
            a2.a.b bVar = c0180a.f13065c.get(i10);
            C c12 = bVar.f13067b;
            int i11 = bVar.f13063a;
            if (i11 == 1935828848) {
                c12.U(12);
                if (c12.q() == 1936025959) {
                    c10 = c12;
                }
            } else if (i11 == 1936158820) {
                c12.U(12);
                if (c12.q() == 1936025959) {
                    c11 = c12;
                }
            }
        }
        if (c10 == null || c11 == null) {
            return;
        }
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        c10.V(4);
        if (iC == 1) {
            c10.V(4);
        }
        if (c10.q() != 1) {
            throw J.d("Entry count in sbgp != 1 (unsupported).");
        }
        c11.U(8);
        int iC2 = p005a2.a.c(c11.q());
        c11.V(4);
        if (iC2 == 1) {
            if (c11.J() == 0) {
                throw J.d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            c11.V(4);
        }
        if (c11.J() != 1) {
            throw J.d("Entry count in sgpd != 1 (unsupported).");
        }
        c11.V(1);
        int iH = c11.H();
        int i12 = (iH & 240) >> 4;
        int i13 = iH & 15;
        boolean z10 = c11.H() == 1;
        if (z10) {
            int iH2 = c11.H();
            byte[] bArr2 = new byte[16];
            c11.l(bArr2, 0, 16);
            if (iH2 == 0) {
                int iH3 = c11.H();
                bArr = new byte[iH3];
                c11.l(bArr, 0, iH3);
            }
            uVar.f13242l = true;
            uVar.f13244n = new t(z10, str, iH2, bArr2, i12, i13, bArr);
        }
    }

    private static void C(C c10, int i10, u uVar) throws J {
        c10.U(i10 + 8);
        int iB = p005a2.a.b(c10.q());
        if ((iB & 1) != 0) {
            throw J.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iB & 2) != 0;
        int iL = c10.L();
        if (iL == 0) {
            Arrays.fill(uVar.f13243m, 0, uVar.f13236f, false);
            return;
        }
        if (iL == uVar.f13236f) {
            Arrays.fill(uVar.f13243m, 0, iL, z10);
            uVar.d(c10.a());
            uVar.b(c10);
        } else {
            throw J.a("Senc sample count " + iL + " is different from fragment sample count" + uVar.f13236f, null);
        }
    }

    private static void D(C c10, u uVar) throws J {
        C(c10, 0, uVar);
    }

    private static Pair<Long, C0706g> E(C c10, long j10) throws J {
        long jM;
        long jM2;
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        c10.V(4);
        long J10 = c10.J();
        if (iC == 0) {
            jM = c10.J();
            jM2 = c10.J();
        } else {
            jM = c10.M();
            jM2 = c10.M();
        }
        long j11 = jM;
        long j12 = j10 + jM2;
        long jR1 = S.r1(j11, 1000000L, J10);
        c10.V(2);
        int iN = c10.N();
        int[] iArr = new int[iN];
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        long[] jArr3 = new long[iN];
        long j13 = jR1;
        int i10 = 0;
        long j14 = j11;
        while (i10 < iN) {
            int iQ = c10.q();
            if ((iQ & Integer.MIN_VALUE) != 0) {
                throw J.a("Unhandled indirect reference", null);
            }
            long J11 = c10.J();
            iArr[i10] = iQ & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = j13;
            long j15 = j14 + J11;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i11 = iN;
            int[] iArr2 = iArr;
            long jR2 = S.r1(j15, 1000000L, J10);
            jArr4[i10] = jR2 - jArr5[i10];
            c10.V(4);
            j12 += (long) iArr2[i10];
            i10++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iN = i11;
            j14 = j15;
            j13 = jR2;
        }
        return Pair.create(Long.valueOf(jR1), new C0706g(iArr, jArr, jArr2, jArr3));
    }

    private static long F(C c10) {
        c10.U(8);
        return p005a2.a.c(c10.q()) == 1 ? c10.M() : c10.J();
    }

    private static b G(C c10, SparseArray<b> sparseArray, boolean z10) {
        c10.U(8);
        int iB = p005a2.a.b(c10.q());
        b bVarValueAt = z10 ? sparseArray.valueAt(0) : sparseArray.get(c10.q());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jM = c10.M();
            u uVar = bVarValueAt.f13154b;
            uVar.f13233c = jM;
            uVar.f13234d = jM;
        }
        d dVar = bVarValueAt.f13157e;
        bVarValueAt.f13154b.f13231a = new d((iB & 2) != 0 ? c10.q() - 1 : dVar.f13100a, (iB & 8) != 0 ? c10.q() : dVar.f13101b, (iB & 16) != 0 ? c10.q() : dVar.f13102c, (iB & 32) != 0 ? c10.q() : dVar.f13103d);
        return bVarValueAt;
    }

    private static void H(p005a2.a.C0180a c0180a, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws J {
        b bVarG = G(((a2.a.b) C1774a.f(c0180a.g(1952868452))).f13067b, sparseArray, z10);
        if (bVarG == null) {
            return;
        }
        u uVar = bVarG.f13154b;
        long j10 = uVar.f13247q;
        boolean z11 = uVar.f13248r;
        bVarG.k();
        bVarG.f13164l = true;
        a2.a.b bVarG2 = c0180a.g(1952867444);
        if (bVarG2 == null || (i10 & 2) != 0) {
            uVar.f13247q = j10;
            uVar.f13248r = z11;
        } else {
            uVar.f13247q = F(bVarG2.f13067b);
            uVar.f13248r = true;
        }
        K(c0180a, bVarG, i10);
        t tVarA = bVarG.f13156d.f13249a.a(((d) C1774a.f(uVar.f13231a)).f13100a);
        a2.a.b bVarG3 = c0180a.g(1935763834);
        if (bVarG3 != null) {
            A((t) C1774a.f(tVarA), bVarG3.f13067b, uVar);
        }
        a2.a.b bVarG4 = c0180a.g(1935763823);
        if (bVarG4 != null) {
            z(bVarG4.f13067b, uVar);
        }
        a2.a.b bVarG5 = c0180a.g(1936027235);
        if (bVarG5 != null) {
            D(bVarG5.f13067b, uVar);
        }
        B(c0180a, tVarA != null ? tVarA.f13227b : null, uVar);
        int size = c0180a.f13065c.size();
        for (int i11 = 0; i11 < size; i11++) {
            a2.a.b bVar = c0180a.f13065c.get(i11);
            if (bVar.f13063a == 1970628964) {
                L(bVar.f13067b, uVar, bArr);
            }
        }
    }

    private static Pair<Integer, d> I(C c10) {
        c10.U(12);
        return Pair.create(Integer.valueOf(c10.q()), new d(c10.q() - 1, c10.q(), c10.q(), c10.q()));
    }

    private static int J(b bVar, int i10, int i11, C c10, int i12) throws J {
        int iQ;
        b bVar2 = bVar;
        c10.U(8);
        int iB = p005a2.a.b(c10.q());
        s sVar = bVar2.f13156d.f13249a;
        u uVar = bVar2.f13154b;
        d dVar = (d) S.l(uVar.f13231a);
        uVar.f13238h[i10] = c10.L();
        long[] jArr = uVar.f13237g;
        long j10 = uVar.f13233c;
        jArr[i10] = j10;
        if ((iB & 1) != 0) {
            jArr[i10] = j10 + ((long) c10.q());
        }
        boolean z10 = (iB & 4) != 0;
        int iQ2 = dVar.f13103d;
        if (z10) {
            iQ2 = c10.q();
        }
        boolean z11 = (iB & 256) != 0;
        boolean z12 = (iB & 512) != 0;
        boolean z13 = (iB & 1024) != 0;
        boolean z14 = (iB & 2048) != 0;
        long j11 = o(sVar) ? ((long[]) S.l(sVar.f13223i))[0] : 0L;
        int[] iArr = uVar.f13239i;
        long[] jArr2 = uVar.f13240j;
        boolean[] zArr = uVar.f13241k;
        int i13 = iQ2;
        boolean z15 = sVar.f13216b == 2 && (i11 & 1) != 0;
        int i14 = i12 + uVar.f13238h[i10];
        boolean z16 = z15;
        long j12 = sVar.f13217c;
        long j13 = uVar.f13247q;
        int i15 = i12;
        while (i15 < i14) {
            int iE = e(z11 ? c10.q() : dVar.f13101b);
            int iE2 = e(z12 ? c10.q() : dVar.f13102c);
            if (z13) {
                iQ = c10.q();
            } else {
                iQ = (i15 == 0 && z10) ? i13 : dVar.f13103d;
            }
            long jR1 = S.r1((((long) (z14 ? c10.q() : 0)) + j13) - j11, 1000000L, j12);
            jArr2[i15] = jR1;
            if (!uVar.f13248r) {
                jArr2[i15] = jR1 + bVar2.f13156d.f13256h;
            }
            iArr[i15] = iE2;
            zArr[i15] = ((iQ >> 16) & 1) == 0 && (!z16 || i15 == 0);
            j13 += (long) iE;
            i15++;
            bVar2 = bVar;
            z11 = z11;
            z10 = z10;
            z14 = z14;
            z12 = z12;
            z13 = z13;
        }
        uVar.f13247q = j13;
        return i14;
    }

    private static void K(p005a2.a.C0180a c0180a, b bVar, int i10) throws J {
        List<a2.a.b> list = c0180a.f13065c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            a2.a.b bVar2 = list.get(i13);
            if (bVar2.f13063a == 1953658222) {
                C c10 = bVar2.f13067b;
                c10.U(12);
                int iL = c10.L();
                if (iL > 0) {
                    i12 += iL;
                    i11++;
                }
            }
        }
        bVar.f13160h = 0;
        bVar.f13159g = 0;
        bVar.f13158f = 0;
        bVar.f13154b.e(i11, i12);
        int i14 = 0;
        int iJ = 0;
        for (int i15 = 0; i15 < size; i15++) {
            a2.a.b bVar3 = list.get(i15);
            if (bVar3.f13063a == 1953658222) {
                iJ = J(bVar, i14, i10, bVar3.f13067b, iJ);
                i14++;
            }
        }
    }

    private static void L(C c10, u uVar, byte[] bArr) throws J {
        c10.U(8);
        c10.l(bArr, 0, 16);
        if (Arrays.equals(bArr, f13112L)) {
            C(c10, 16, uVar);
        }
    }

    private void M(long j10) throws J {
        while (!this.f13137n.isEmpty() && this.f13137n.peek().f13064b == j10) {
            r(this.f13137n.pop());
        }
        f();
    }

    private boolean N(InterfaceC0716q interfaceC0716q) throws J {
        if (this.f13144u == 0) {
            if (!interfaceC0716q.c(this.f13136m.e(), 0, 8, true)) {
                return false;
            }
            this.f13144u = 8;
            this.f13136m.U(0);
            this.f13143t = this.f13136m.J();
            this.f13142s = this.f13136m.q();
        }
        long j10 = this.f13143t;
        if (j10 == 1) {
            interfaceC0716q.readFully(this.f13136m.e(), 8, 8);
            this.f13144u += 8;
            this.f13143t = this.f13136m.M();
        } else if (j10 == 0) {
            long length = interfaceC0716q.getLength();
            if (length == -1 && !this.f13137n.isEmpty()) {
                length = this.f13137n.peek().f13064b;
            }
            if (length != -1) {
                this.f13143t = (length - interfaceC0716q.getPosition()) + ((long) this.f13144u);
            }
        }
        if (this.f13143t < this.f13144u) {
            throw J.d("Atom size less than header length (unsupported).");
        }
        long position = interfaceC0716q.getPosition() - ((long) this.f13144u);
        int i10 = this.f13142s;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.f13123J) {
            this.f13120G.o(new G1.J.b(this.f13149z, position));
            this.f13123J = true;
        }
        if (this.f13142s == 1836019558) {
            int size = this.f13128e.size();
            for (int i11 = 0; i11 < size; i11++) {
                u uVar = this.f13128e.valueAt(i11).f13154b;
                uVar.f13232b = position;
                uVar.f13234d = position;
                uVar.f13233c = position;
            }
        }
        int i12 = this.f13142s;
        if (i12 == 1835295092) {
            this.f13115B = null;
            this.f13146w = position + this.f13143t;
            this.f13141r = 2;
            return true;
        }
        if (R(i12)) {
            long position2 = (interfaceC0716q.getPosition() + this.f13143t) - 8;
            this.f13137n.push(new p005a2.a.C0180a(this.f13142s, position2));
            if (this.f13143t == this.f13144u) {
                M(position2);
            } else {
                f();
            }
        } else if (S(this.f13142s)) {
            if (this.f13144u != 8) {
                throw J.d("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f13143t > 2147483647L) {
                throw J.d("Leaf atom with length > 2147483647 (unsupported).");
            }
            C c10 = new C((int) this.f13143t);
            System.arraycopy(this.f13136m.e(), 0, c10.e(), 0, 8);
            this.f13145v = c10;
            this.f13141r = 1;
        } else {
            if (this.f13143t > 2147483647L) {
                throw J.d("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f13145v = null;
            this.f13141r = 1;
        }
        return true;
    }

    private void O(InterfaceC0716q interfaceC0716q) throws J {
        int i10 = ((int) this.f13143t) - this.f13144u;
        C c10 = this.f13145v;
        if (c10 != null) {
            interfaceC0716q.readFully(c10.e(), 8, i10);
            t(new a2.a.b(this.f13142s, c10), interfaceC0716q.getPosition());
        } else {
            interfaceC0716q.j(i10);
        }
        M(interfaceC0716q.getPosition());
    }

    private void P(InterfaceC0716q interfaceC0716q) throws J {
        int size = this.f13128e.size();
        long j10 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i10 = 0; i10 < size; i10++) {
            u uVar = this.f13128e.valueAt(i10).f13154b;
            if (uVar.f13246p) {
                long j11 = uVar.f13234d;
                if (j11 < j10) {
                    bVarValueAt = this.f13128e.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f13141r = 3;
            return;
        }
        int position = (int) (j10 - interfaceC0716q.getPosition());
        if (position < 0) {
            throw J.a("Offset to encryption data was negative.", null);
        }
        interfaceC0716q.j(position);
        bVarValueAt.f13154b.a(interfaceC0716q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean Q(InterfaceC0716q interfaceC0716q) throws J {
        int iD;
        b bVarL = this.f13115B;
        Throwable th = null;
        if (bVarL == null) {
            bVarL = l(this.f13128e);
            if (bVarL == null) {
                int position = (int) (this.f13146w - interfaceC0716q.getPosition());
                if (position < 0) {
                    throw J.a("Offset to end of mdat was negative.", null);
                }
                interfaceC0716q.j(position);
                f();
                return false;
            }
            int iD2 = (int) (bVarL.d() - interfaceC0716q.getPosition());
            if (iD2 < 0) {
                p037c1.r.i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD2 = 0;
            }
            interfaceC0716q.j(iD2);
            this.f13115B = bVarL;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.f13141r == 3) {
            int iF = bVarL.f();
            this.f13116C = iF;
            if (bVarL.f13158f < bVarL.f13161i) {
                interfaceC0716q.j(iF);
                bVarL.m();
                if (!bVarL.h()) {
                    this.f13115B = null;
                }
                this.f13141r = 3;
                return true;
            }
            if (bVarL.f13156d.f13249a.f13221g == 1) {
                this.f13116C = iF - 8;
                interfaceC0716q.j(8);
            }
            if ("audio/ac4".equals(bVarL.f13156d.f13249a.f13220f.f12337n)) {
                this.f13117D = bVarL.i(this.f13116C, 7);
                C0702c.a(this.f13116C, this.f13133j);
                bVarL.f13153a.b(this.f13133j, 7);
                this.f13117D += 7;
            } else {
                this.f13117D = bVarL.i(this.f13116C, 0);
            }
            this.f13116C += this.f13117D;
            this.f13141r = 4;
            this.f13118E = 0;
        }
        s sVar = bVarL.f13156d.f13249a;
        O o10 = bVarL.f13153a;
        long jE = bVarL.e();
        I i12 = this.f13134k;
        if (i12 != null) {
            jE = i12.a(jE);
        }
        long j10 = jE;
        if (sVar.f13224j == 0) {
            while (true) {
                int i13 = this.f13117D;
                int i14 = this.f13116C;
                if (i13 >= i14) {
                    break;
                }
                this.f13117D += o10.d(interfaceC0716q, i14 - i13, false);
            }
        } else {
            byte[] bArrE = this.f13130g.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i15 = sVar.f13224j;
            int i16 = i15 + 1;
            int i17 = 4 - i15;
            while (this.f13117D < this.f13116C) {
                int i18 = this.f13118E;
                if (i18 == 0) {
                    interfaceC0716q.readFully(bArrE, i17, i16);
                    this.f13130g.U(0);
                    int iQ = this.f13130g.q();
                    if (iQ < i11) {
                        throw J.a("Invalid NAL length", th);
                    }
                    this.f13118E = iQ - 1;
                    this.f13129f.U(0);
                    o10.b(this.f13129f, i10);
                    o10.b(this.f13130g, i11);
                    this.f13119F = (this.f13122I.length <= 0 || !d.g(sVar.f13220f.f12337n, bArrE[i10])) ? 0 : i11;
                    this.f13117D += 5;
                    this.f13116C += i17;
                } else {
                    if (this.f13119F) {
                        this.f13131h.Q(i18);
                        interfaceC0716q.readFully(this.f13131h.e(), 0, this.f13118E);
                        o10.b(this.f13131h, this.f13118E);
                        iD = this.f13118E;
                        int iR = d.r(this.f13131h.e(), this.f13131h.g());
                        this.f13131h.U("video/hevc".equals(sVar.f13220f.f12337n) ? 1 : 0);
                        this.f13131h.T(iR);
                        C0705f.a(j10, this.f13131h, this.f13122I);
                    } else {
                        iD = o10.d(interfaceC0716q, i18, false);
                    }
                    this.f13117D += iD;
                    this.f13118E -= iD;
                    th = null;
                    i10 = 4;
                    i11 = 1;
                }
            }
        }
        int iC = bVarL.c();
        t tVarG = bVarL.g();
        o10.a(j10, iC, this.f13116C, 0, tVarG != null ? tVarG.f13228c : null);
        w(j10);
        if (!bVarL.h()) {
            this.f13115B = null;
        }
        this.f13141r = 3;
        return true;
    }

    private static boolean R(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    private static boolean S(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    private static int e(int i10) throws J {
        if (i10 >= 0) {
            return i10;
        }
        throw J.a("Unexpected negative value: " + i10, null);
    }

    private void f() {
        this.f13141r = 0;
        this.f13144u = 0;
    }

    private d j(SparseArray<d> sparseArray, int i10) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (d) C1774a.f(sparseArray.get(i10));
    }

    private static C1271o k(List<a2.a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            a2.a.b bVar = list.get(i10);
            if (bVar.f13063a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrE = bVar.f13067b.e();
                UUID uuidF = o.f(bArrE);
                if (uuidF == null) {
                    p037c1.r.i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C1271o.b(uuidF, "video/mp4", bArrE));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C1271o(arrayList);
    }

    private static b l(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVarValueAt = sparseArray.valueAt(i10);
            if ((bVarValueAt.f13164l || bVarValueAt.f13158f != bVarValueAt.f13156d.f13250b) && (!bVarValueAt.f13164l || bVarValueAt.f13160h != bVarValueAt.f13154b.f13235e)) {
                long jD = bVarValueAt.d();
                if (jD < j10) {
                    bVar = bVarValueAt;
                    j10 = jD;
                }
            }
        }
        return bVar;
    }

    private void n() {
        int i10;
        O[] oArr = new O[2];
        this.f13121H = oArr;
        O o10 = this.f13139p;
        int i11 = 0;
        if (o10 != null) {
            oArr[0] = o10;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f13125b & 4) != 0) {
            oArr[i10] = this.f13120G.e(100, 5);
            i12 = 101;
            i10++;
        }
        O[] oArr2 = (O[]) S.h1(this.f13121H, i10);
        this.f13121H = oArr2;
        for (O o11 : oArr2) {
            o11.f(f13113M);
        }
        this.f13122I = new O[this.f13127d.size()];
        while (i11 < this.f13122I.length) {
            O oE = this.f13120G.e(i12, 3);
            oE.f(this.f13127d.get(i11));
            this.f13122I[i11] = oE;
            i11++;
            i12++;
        }
    }

    private static boolean o(s sVar) {
        long[] jArr;
        long[] jArr2 = sVar.f13222h;
        if (jArr2 == null || jArr2.length != 1 || (jArr = sVar.f13223i) == null) {
            return false;
        }
        long j10 = jArr2[0];
        return j10 == 0 || S.r1(j10 + jArr[0], 1000000L, sVar.f13218d) >= sVar.f13219e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] p() {
        return new InterfaceC0715p[]{new h(d2.r.a.f30803a, 32)};
    }

    private void r(p005a2.a.C0180a c0180a) throws J {
        int i10 = c0180a.f13063a;
        if (i10 == 1836019574) {
            v(c0180a);
        } else if (i10 == 1836019558) {
            u(c0180a);
        } else {
            if (this.f13137n.isEmpty()) {
                return;
            }
            this.f13137n.peek().d(c0180a);
        }
    }

    private void s(C c10) {
        long jR1;
        String str;
        long jR2;
        String str2;
        long J10;
        long jA;
        if (this.f13121H.length == 0) {
            return;
        }
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        if (iC == 0) {
            String str3 = (String) C1774a.f(c10.B());
            String str4 = (String) C1774a.f(c10.B());
            long J11 = c10.J();
            jR1 = S.r1(c10.J(), 1000000L, J11);
            long j10 = this.f13114A;
            long j11 = j10 != -9223372036854775807L ? j10 + jR1 : -9223372036854775807L;
            str = str3;
            jR2 = S.r1(c10.J(), 1000L, J11);
            str2 = str4;
            J10 = c10.J();
            jA = j11;
        } else {
            if (iC != 1) {
                p037c1.r.i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long J12 = c10.J();
            jA = S.r1(c10.M(), 1000000L, J12);
            long jR3 = S.r1(c10.J(), 1000L, J12);
            long J13 = c10.J();
            str = (String) C1774a.f(c10.B());
            jR2 = jR3;
            J10 = J13;
            str2 = (String) C1774a.f(c10.B());
            jR1 = -9223372036854775807L;
        }
        byte[] bArr = new byte[c10.a()];
        c10.l(bArr, 0, c10.a());
        C c11 = new C(this.f13135l.a(new R1.a(str, str2, jR2, J10, bArr)));
        int iA = c11.a();
        for (O o10 : this.f13121H) {
            c11.U(0);
            o10.b(c11, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f13138o.addLast(new a(jR1, true, iA));
            this.f13147x += iA;
            return;
        }
        if (!this.f13138o.isEmpty()) {
            this.f13138o.addLast(new a(jA, false, iA));
            this.f13147x += iA;
            return;
        }
        I i10 = this.f13134k;
        if (i10 != null && !i10.g()) {
            this.f13138o.addLast(new a(jA, false, iA));
            this.f13147x += iA;
            return;
        }
        I i11 = this.f13134k;
        if (i11 != null) {
            jA = i11.a(jA);
        }
        for (O o11 : this.f13121H) {
            o11.a(jA, 1, iA, 0, null);
        }
    }

    private void t(a2.a.b bVar, long j10) throws J {
        if (!this.f13137n.isEmpty()) {
            this.f13137n.peek().e(bVar);
            return;
        }
        int i10 = bVar.f13063a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                s(bVar.f13067b);
            }
        } else {
            Pair<Long, C0706g> pairE = E(bVar.f13067b, j10);
            this.f13114A = ((Long) pairE.first).longValue();
            this.f13120G.o((G1.J) pairE.second);
            this.f13123J = true;
        }
    }

    private void u(p005a2.a.C0180a c0180a) throws J {
        y(c0180a, this.f13128e, this.f13126c != null, this.f13125b, this.f13132i);
        C1271o c1271oK = k(c0180a.f13065c);
        if (c1271oK != null) {
            int size = this.f13128e.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f13128e.valueAt(i10).n(c1271oK);
            }
        }
        if (this.f13148y != -9223372036854775807L) {
            int size2 = this.f13128e.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f13128e.valueAt(i11).l(this.f13148y);
            }
            this.f13148y = -9223372036854775807L;
        }
    }

    private void v(p005a2.a.C0180a c0180a) {
        int i10 = 0;
        C1774a.i(this.f13126c == null, "Unexpected moov box.");
        C1271o c1271oK = k(c0180a.f13065c);
        p005a2.a.C0180a c0180a2 = (p005a2.a.C0180a) C1774a.f(c0180a.f(1836475768));
        SparseArray<d> sparseArray = new SparseArray<>();
        int size = c0180a2.f13065c.size();
        long jX = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            a2.a.b bVar = c0180a2.f13065c.get(i11);
            int i12 = bVar.f13063a;
            if (i12 == 1953654136) {
                Pair<Integer, d> pairI = I(bVar.f13067b);
                sparseArray.put(((Integer) pairI.first).intValue(), (d) pairI.second);
            } else if (i12 == 1835362404) {
                jX = x(bVar.f13067b);
            }
        }
        List<v> listB = p005a2.b.B(c0180a, new B(), jX, c1271oK, (this.f13125b & 16) != 0, false, new f() { // from class: a2.g
            @Override // S8.f
            public final Object apply(Object obj) {
                return this.f13110q.q((s) obj);
            }
        });
        int size2 = listB.size();
        if (this.f13128e.size() != 0) {
            C1774a.h(this.f13128e.size() == size2);
            while (i10 < size2) {
                v vVar = listB.get(i10);
                s sVar = vVar.f13249a;
                this.f13128e.get(sVar.f13215a).j(vVar, j(sparseArray, sVar.f13215a));
                i10++;
            }
            return;
        }
        while (i10 < size2) {
            v vVar2 = listB.get(i10);
            s sVar2 = vVar2.f13249a;
            this.f13128e.put(sVar2.f13215a, new b(this.f13120G.e(i10, sVar2.f13216b), vVar2, j(sparseArray, sVar2.f13215a)));
            this.f13149z = Math.max(this.f13149z, sVar2.f13219e);
            i10++;
        }
        this.f13120G.g();
    }

    private void w(long j10) {
        while (!this.f13138o.isEmpty()) {
            a aVarRemoveFirst = this.f13138o.removeFirst();
            this.f13147x -= aVarRemoveFirst.f13152c;
            long jA = aVarRemoveFirst.f13150a;
            if (aVarRemoveFirst.f13151b) {
                jA += j10;
            }
            I i10 = this.f13134k;
            if (i10 != null) {
                jA = i10.a(jA);
            }
            for (O o10 : this.f13121H) {
                o10.a(jA, 1, aVarRemoveFirst.f13152c, this.f13147x, null);
            }
        }
    }

    private static long x(C c10) {
        c10.U(8);
        return p005a2.a.c(c10.q()) == 0 ? c10.J() : c10.M();
    }

    private static void y(p005a2.a.C0180a c0180a, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws J {
        int size = c0180a.f13066d.size();
        for (int i11 = 0; i11 < size; i11++) {
            p005a2.a.C0180a c0180a2 = c0180a.f13066d.get(i11);
            if (c0180a2.f13063a == 1953653094) {
                H(c0180a2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void z(C c10, u uVar) throws J {
        c10.U(8);
        int iQ = c10.q();
        if ((p005a2.a.b(iQ) & 1) == 1) {
            c10.V(8);
        }
        int iL = c10.L();
        if (iL == 1) {
            uVar.f13234d += p005a2.a.c(iQ) == 0 ? c10.J() : c10.M();
        } else {
            throw J.a("Unexpected saio entry count: " + iL, null);
        }
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f13120G = (this.f13125b & 32) == 0 ? new t(rVar, this.f13124a) : rVar;
        f();
        n();
        s sVar = this.f13126c;
        if (sVar != null) {
            this.f13128e.put(0, new b(rVar.e(0, sVar.f13216b), new v(this.f13126c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new d(0, 0, 0, 0)));
            this.f13120G.g();
        }
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        int size = this.f13128e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13128e.valueAt(i10).k();
        }
        this.f13138o.clear();
        this.f13147x = 0;
        this.f13148y = j11;
        this.f13137n.clear();
        f();
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) throws J {
        while (true) {
            int i11 = this.f13141r;
            if (i11 != 0) {
                if (i11 == 1) {
                    O(interfaceC0716q);
                } else if (i11 == 2) {
                    P(interfaceC0716q);
                } else if (Q(interfaceC0716q)) {
                    return 0;
                }
            } else if (!N(interfaceC0716q)) {
                return -1;
            }
        }
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        N nB = r.b(interfaceC0716q);
        this.f13140q = nB != null ? AbstractC1093y.A(nB) : AbstractC1093y.z();
        return nB == null;
    }

    @Override // G1.InterfaceC0715p
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC1093y<N> i() {
        return this.f13140q;
    }

    public h(d2.r.a aVar, int i10, I i11, s sVar, List<C1276u> list, O o10) {
        this.f13124a = aVar;
        this.f13125b = i10;
        this.f13134k = i11;
        this.f13126c = sVar;
        this.f13127d = Collections.unmodifiableList(list);
        this.f13139p = o10;
        this.f13135l = new c();
        this.f13136m = new C(16);
        this.f13129f = new C(d.f30728a);
        this.f13130g = new C(5);
        this.f13131h = new C();
        byte[] bArr = new byte[16];
        this.f13132i = bArr;
        this.f13133j = new C(bArr);
        this.f13137n = new ArrayDeque<>();
        this.f13138o = new ArrayDeque<>();
        this.f13128e = new SparseArray<>();
        this.f13140q = AbstractC1093y.z();
        this.f13149z = -9223372036854775807L;
        this.f13148y = -9223372036854775807L;
        this.f13114A = -9223372036854775807L;
        this.f13120G = r.f2891a;
        this.f13121H = new O[0];
        this.f13122I = new O[0];
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }

    protected s q(s sVar) {
        return sVar;
    }
}
