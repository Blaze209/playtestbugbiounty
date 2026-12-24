package androidx.media3.exoplayer.hls;

import B1.E;
import B1.z;
import G1.C0712m;
import G1.O;
import G1.r;
import T8.AbstractC1093y;
import T8.D;
import U1.m;
import Z0.C1271o;
import Z0.C1276u;
import Z0.H;
import Z0.I;
import Z0.InterfaceC1267k;
import Z0.J;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.X;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p085f1.y;
import p146j1.w;
import p221o1.t;
import p221o1.u;
import p356x1.B;
import p356x1.C3284y;
import p356x1.K;
import p356x1.a0;
import p356x1.b0;
import p356x1.c0;
import p356x1.m0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements C1.l.b<p386z1.e>, C1.l.f, c0, r, a0.d {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Set<Integer> f17959r0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final t.a f17960A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1.k f17961B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final K.a f17963D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f17964E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ArrayList<e> f17966G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final List<e> f17967H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Runnable f17968I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Runnable f17969J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Handler f17970K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final ArrayList<h> f17971L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Map<String, C1271o> f17972M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p386z1.e f17973N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private d[] f17974O;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Set<Integer> f17976Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private SparseIntArray f17977R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private O f17978S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f17979T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f17980U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f17981V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f17982W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f17983X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private C1276u f17984Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private C1276u f17985Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f17986a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private m0 f17987b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Set<Z0.a0> f17988c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int[] f17989d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f17990e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f17991f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean[] f17992g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean[] f17993h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f17994i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long f17995j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f17996k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f17997l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f17998m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f17999n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private long f18000o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private C1271o f18001p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f18002q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private e f18003q0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f18004u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f18005v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c f18006w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1.b f18007x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C1276u f18008y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final u f18009z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C1.l f17962C = new C1.l("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c.b f17965F = new androidx.media3.exoplayer.hls.c.b();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int[] f17975P = new int[0];

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    public interface b extends c0.a<l> {
        void e();

        void j(Uri uri);
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    private static class c implements O {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final C1276u f18010g = new C1276u.b().o0("application/id3").K();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final C1276u f18011h = new C1276u.b().o0("application/x-emsg").K();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final R1.b f18012a = new R1.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f18013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1276u f18014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C1276u f18015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f18016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f18017f;

        public c(O o10, int i10) {
            this.f18013b = o10;
            if (i10 == 1) {
                this.f18014c = f18010g;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i10);
                }
                this.f18014c = f18011h;
            }
            this.f18016e = new byte[0];
            this.f18017f = 0;
        }

        private boolean g(R1.a aVar) {
            C1276u c1276uH = aVar.h();
            return c1276uH != null && S.f(this.f18014c.f12337n, c1276uH.f12337n);
        }

        private void h(int i10) {
            byte[] bArr = this.f18016e;
            if (bArr.length < i10) {
                this.f18016e = Arrays.copyOf(bArr, i10 + (i10 / 2));
            }
        }

        private C i(int i10, int i11) {
            int i12 = this.f18017f - i11;
            C c10 = new C(Arrays.copyOfRange(this.f18016e, i12 - i10, i12));
            byte[] bArr = this.f18016e;
            System.arraycopy(bArr, i12, bArr, 0, i11);
            this.f18017f = i11;
            return c10;
        }

        @Override // G1.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            C1774a.f(this.f18015d);
            C cI = i(i11, i12);
            if (!S.f(this.f18015d.f12337n, this.f18014c.f12337n)) {
                if (!"application/x-emsg".equals(this.f18015d.f12337n)) {
                    p037c1.r.i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f18015d.f12337n);
                    return;
                }
                R1.a aVarC = this.f18012a.c(cI);
                if (!g(aVarC)) {
                    p037c1.r.i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f18014c.f12337n, aVarC.h()));
                    return;
                }
                cI = new C((byte[]) C1774a.f(aVarC.u()));
            }
            int iA = cI.a();
            this.f18013b.b(cI, iA);
            this.f18013b.a(j10, i10, iA, 0, aVar);
        }

        @Override // G1.O
        public void c(C c10, int i10, int i11) {
            h(this.f18017f + i10);
            c10.l(this.f18016e, this.f18017f, i10);
            this.f18017f += i10;
        }

        @Override // G1.O
        public int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) throws EOFException {
            h(this.f18017f + i10);
            int i12 = interfaceC1267k.read(this.f18016e, this.f18017f, i10);
            if (i12 != -1) {
                this.f18017f += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // G1.O
        public void f(C1276u c1276u) {
            this.f18015d = c1276u;
            this.f18013b.f(this.f18014c);
        }
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    private static final class d extends a0 {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final Map<String, C1271o> f18018H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private C1271o f18019I;

        private H i0(H h10) {
            if (h10 == null) {
                return null;
            }
            int i10 = h10.i();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= i10) {
                    i12 = -1;
                    break;
                }
                H.b bVarG = h10.g(i12);
                if ((bVarG instanceof m) && "com.apple.streaming.transportStreamTimestamp".equals(((m) bVarG).f9396u)) {
                    break;
                }
                i12++;
            }
            if (i12 == -1) {
                return h10;
            }
            if (i10 == 1) {
                return null;
            }
            H.b[] bVarArr = new H.b[i10 - 1];
            while (i11 < i10) {
                if (i11 != i12) {
                    bVarArr[i11 < i12 ? i11 : i11 - 1] = h10.g(i11);
                }
                i11++;
            }
            return new H(bVarArr);
        }

        @Override // p356x1.a0, G1.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            super.a(j10, i10, i11, i12, aVar);
        }

        public void j0(C1271o c1271o) {
            this.f18019I = c1271o;
            J();
        }

        public void k0(e eVar) {
            g0(eVar.f17908k);
        }

        @Override // p356x1.a0
        public C1276u x(C1276u c1276u) {
            C1271o c1271o;
            C1271o c1271o2 = this.f18019I;
            if (c1271o2 == null) {
                c1271o2 = c1276u.f12341r;
            }
            if (c1271o2 != null && (c1271o = this.f18018H.get(c1271o2.f12268v)) != null) {
                c1271o2 = c1271o;
            }
            H hI0 = i0(c1276u.f12334k);
            if (c1271o2 != c1276u.f12341r || hI0 != c1276u.f12334k) {
                c1276u = c1276u.a().U(c1271o2).h0(hI0).K();
            }
            return super.x(c1276u);
        }

        private d(C1.b bVar, u uVar, t.a aVar, Map<String, C1271o> map) {
            super(bVar, uVar, aVar);
            this.f18018H = map;
        }
    }

    public l(String str, int i10, b bVar, androidx.media3.exoplayer.hls.c cVar, Map<String, C1271o> map, C1.b bVar2, long j10, C1276u c1276u, u uVar, t.a aVar, C1.k kVar, K.a aVar2, int i11) {
        this.f18002q = str;
        this.f18004u = i10;
        this.f18005v = bVar;
        this.f18006w = cVar;
        this.f17972M = map;
        this.f18007x = bVar2;
        this.f18008y = c1276u;
        this.f18009z = uVar;
        this.f17960A = aVar;
        this.f17961B = kVar;
        this.f17963D = aVar2;
        this.f17964E = i11;
        Set<Integer> set = f17959r0;
        this.f17976Q = new HashSet(set.size());
        this.f17977R = new SparseIntArray(set.size());
        this.f17974O = new d[0];
        this.f17993h0 = new boolean[0];
        this.f17992g0 = new boolean[0];
        ArrayList<e> arrayList = new ArrayList<>();
        this.f17966G = arrayList;
        this.f17967H = Collections.unmodifiableList(arrayList);
        this.f17971L = new ArrayList<>();
        this.f17968I = new Runnable() { // from class: androidx.media3.exoplayer.hls.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f17957q.V();
            }
        };
        this.f17969J = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f17958q.e0();
            }
        };
        this.f17970K = S.D();
        this.f17994i0 = j10;
        this.f17995j0 = j10;
    }

    private void A() {
        C1276u c1276u;
        int length = this.f17974O.length;
        int i10 = -2;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int i13 = 2;
            if (i12 >= length) {
                break;
            }
            String str = ((C1276u) C1774a.j(this.f17974O[i12].G())).f12337n;
            if (!I.s(str)) {
                i13 = I.o(str) ? 1 : I.r(str) ? 3 : -2;
            }
            if (N(i13) > N(i10)) {
                i11 = i12;
                i10 = i13;
            } else if (i13 == i10 && i11 != -1) {
                i11 = -1;
            }
            i12++;
        }
        Z0.a0 a0VarL = this.f18006w.l();
        int i14 = a0VarL.f12075a;
        this.f17990e0 = -1;
        this.f17989d0 = new int[length];
        for (int i15 = 0; i15 < length; i15++) {
            this.f17989d0[i15] = i15;
        }
        Z0.a0[] a0VarArr = new Z0.a0[length];
        int i16 = 0;
        while (i16 < length) {
            C1276u c1276u2 = (C1276u) C1774a.j(this.f17974O[i16].G());
            if (i16 == i11) {
                C1276u[] c1276uArr = new C1276u[i14];
                for (int i17 = 0; i17 < i14; i17++) {
                    C1276u c1276uC = a0VarL.c(i17);
                    if (i10 == 1 && (c1276u = this.f18008y) != null) {
                        c1276uC = c1276uC.l(c1276u);
                    }
                    c1276uArr[i17] = i14 == 1 ? c1276u2.l(c1276uC) : G(c1276uC, c1276u2, true);
                }
                a0VarArr[i16] = new Z0.a0(this.f18002q, c1276uArr);
                this.f17990e0 = i16;
            } else {
                C1276u c1276u3 = (i10 == 2 && I.o(c1276u2.f12337n)) ? this.f18008y : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f18002q);
                sb2.append(":muxed:");
                sb2.append(i16 < i11 ? i16 : i16 - 1);
                a0VarArr[i16] = new Z0.a0(sb2.toString(), G(c1276u3, c1276u2, false));
            }
            i16++;
        }
        this.f17987b0 = F(a0VarArr);
        C1774a.h(this.f17988c0 == null);
        this.f17988c0 = Collections.emptySet();
    }

    private boolean B(int i10) {
        for (int i11 = i10; i11 < this.f17966G.size(); i11++) {
            if (this.f17966G.get(i11).f17911n) {
                return false;
            }
        }
        e eVar = this.f17966G.get(i10);
        for (int i12 = 0; i12 < this.f17974O.length; i12++) {
            if (this.f17974O[i12].D() > eVar.m(i12)) {
                return false;
            }
        }
        return true;
    }

    private static C0712m D(int i10, int i11) {
        p037c1.r.i("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new C0712m();
    }

    private a0 E(int i10, int i11) {
        int length = this.f17974O.length;
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        d dVar = new d(this.f18007x, this.f18009z, this.f17960A, this.f17972M);
        dVar.c0(this.f17994i0);
        if (z10) {
            dVar.j0(this.f18001p0);
        }
        dVar.b0(this.f18000o0);
        e eVar = this.f18003q0;
        if (eVar != null) {
            dVar.k0(eVar);
        }
        dVar.e0(this);
        int i12 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f17975P, i12);
        this.f17975P = iArrCopyOf;
        iArrCopyOf[length] = i10;
        this.f17974O = (d[]) S.f1(this.f17974O, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f17993h0, i12);
        this.f17993h0 = zArrCopyOf;
        zArrCopyOf[length] = z10;
        this.f17991f0 |= z10;
        this.f17976Q.add(Integer.valueOf(i11));
        this.f17977R.append(i11, length);
        if (N(i11) > N(this.f17979T)) {
            this.f17980U = length;
            this.f17979T = i11;
        }
        this.f17992g0 = Arrays.copyOf(this.f17992g0, i12);
        return dVar;
    }

    private m0 F(Z0.a0[] a0VarArr) {
        for (int i10 = 0; i10 < a0VarArr.length; i10++) {
            Z0.a0 a0Var = a0VarArr[i10];
            C1276u[] c1276uArr = new C1276u[a0Var.f12075a];
            for (int i11 = 0; i11 < a0Var.f12075a; i11++) {
                C1276u c1276uC = a0Var.c(i11);
                c1276uArr[i11] = c1276uC.b(this.f18009z.d(c1276uC));
            }
            a0VarArr[i10] = new Z0.a0(a0Var.f12076b, c1276uArr);
        }
        return new m0(a0VarArr);
    }

    private static C1276u G(C1276u c1276u, C1276u c1276u2, boolean z10) {
        String strD;
        String strG;
        if (c1276u == null) {
            return c1276u2;
        }
        int iK = I.k(c1276u2.f12337n);
        if (S.W(c1276u.f12333j, iK) == 1) {
            strD = S.X(c1276u.f12333j, iK);
            strG = I.g(strD);
        } else {
            strD = I.d(c1276u.f12333j, c1276u2.f12337n);
            strG = c1276u2.f12337n;
        }
        C1276u.b bVarO = c1276u2.a().a0(c1276u.f12324a).c0(c1276u.f12325b).d0(c1276u.f12326c).e0(c1276u.f12327d).q0(c1276u.f12328e).m0(c1276u.f12329f).M(z10 ? c1276u.f12330g : -1).j0(z10 ? c1276u.f12331h : -1).O(strD);
        if (iK == 2) {
            bVarO.v0(c1276u.f12343t).Y(c1276u.f12344u).X(c1276u.f12345v);
        }
        if (strG != null) {
            bVarO.o0(strG);
        }
        int i10 = c1276u.f12313B;
        if (i10 != -1 && iK == 1) {
            bVarO.N(i10);
        }
        H hB = c1276u.f12334k;
        if (hB != null) {
            H h10 = c1276u2.f12334k;
            if (h10 != null) {
                hB = h10.b(hB);
            }
            bVarO.h0(hB);
        }
        return bVarO.K();
    }

    private void H(int i10) {
        C1774a.h(!this.f17962C.j());
        while (true) {
            if (i10 >= this.f17966G.size()) {
                i10 = -1;
                break;
            } else if (B(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = L().f50411h;
        e eVarI = I(i10);
        if (this.f17966G.isEmpty()) {
            this.f17995j0 = this.f17994i0;
        } else {
            ((e) D.d(this.f17966G)).o();
        }
        this.f17998m0 = false;
        this.f17963D.C(this.f17979T, eVarI.f50410g, j10);
    }

    private e I(int i10) {
        e eVar = this.f17966G.get(i10);
        ArrayList<e> arrayList = this.f17966G;
        S.p1(arrayList, i10, arrayList.size());
        for (int i11 = 0; i11 < this.f17974O.length; i11++) {
            this.f17974O[i11].u(eVar.m(i11));
        }
        return eVar;
    }

    private boolean J(e eVar) {
        int i10 = eVar.f17908k;
        int length = this.f17974O.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f17992g0[i11] && this.f17974O[i11].R() == i10) {
                return false;
            }
        }
        return true;
    }

    private static boolean K(C1276u c1276u, C1276u c1276u2) {
        String str = c1276u.f12337n;
        String str2 = c1276u2.f12337n;
        int iK = I.k(str);
        if (iK != 3) {
            return iK == I.k(str2);
        }
        if (S.f(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c1276u.f12318G == c1276u2.f12318G;
        }
        return false;
    }

    private e L() {
        ArrayList<e> arrayList = this.f17966G;
        return arrayList.get(arrayList.size() - 1);
    }

    private O M(int i10, int i11) {
        C1774a.a(f17959r0.contains(Integer.valueOf(i11)));
        int i12 = this.f17977R.get(i11, -1);
        if (i12 == -1) {
            return null;
        }
        if (this.f17976Q.add(Integer.valueOf(i11))) {
            this.f17975P[i12] = i10;
        }
        return this.f17975P[i12] == i10 ? this.f17974O[i12] : D(i10, i11);
    }

    private static int N(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void O(e eVar) {
        this.f18003q0 = eVar;
        this.f17984Y = eVar.f50407d;
        this.f17995j0 = -9223372036854775807L;
        this.f17966G.add(eVar);
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (d dVar : this.f17974O) {
            aVarS.a(Integer.valueOf(dVar.H()));
        }
        eVar.n(this, aVarS.k());
        for (d dVar2 : this.f17974O) {
            dVar2.k0(eVar);
            if (eVar.f17911n) {
                dVar2.h0();
            }
        }
    }

    private static boolean P(p386z1.e eVar) {
        return eVar instanceof e;
    }

    private boolean Q() {
        return this.f17995j0 != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(e eVar) {
        this.f18005v.j(eVar.f17910m);
    }

    private void U() {
        int i10 = this.f17987b0.f49115a;
        int[] iArr = new int[i10];
        this.f17989d0 = iArr;
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            while (true) {
                d[] dVarArr = this.f17974O;
                if (i12 >= dVarArr.length) {
                    break;
                }
                if (K((C1276u) C1774a.j(dVarArr[i12].G()), this.f17987b0.b(i11).c(0))) {
                    this.f17989d0[i11] = i12;
                    break;
                }
                i12++;
            }
        }
        Iterator<h> it = this.f17971L.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        if (!this.f17986a0 && this.f17989d0 == null && this.f17981V) {
            for (d dVar : this.f17974O) {
                if (dVar.G() == null) {
                    return;
                }
            }
            if (this.f17987b0 != null) {
                U();
                return;
            }
            A();
            n0();
            this.f18005v.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        this.f17981V = true;
        V();
    }

    private void i0() {
        for (d dVar : this.f17974O) {
            dVar.X(this.f17996k0);
        }
        this.f17996k0 = false;
    }

    private boolean j0(long j10, e eVar) {
        int length = this.f17974O.length;
        for (int i10 = 0; i10 < length; i10++) {
            d dVar = this.f17974O[i10];
            if (!(eVar != null ? dVar.Z(eVar.m(i10)) : dVar.a0(j10, false)) && (this.f17993h0[i10] || !this.f17991f0)) {
                return false;
            }
        }
        return true;
    }

    private void n0() {
        this.f17982W = true;
    }

    private void s0(b0[] b0VarArr) {
        this.f17971L.clear();
        for (b0 b0Var : b0VarArr) {
            if (b0Var != null) {
                this.f17971L.add((h) b0Var);
            }
        }
    }

    private void y() {
        C1774a.h(this.f17982W);
        C1774a.f(this.f17987b0);
        C1774a.f(this.f17988c0);
    }

    public void C() {
        if (this.f17982W) {
            return;
        }
        c(new X.b().f(this.f17994i0).d());
    }

    public boolean R(int i10) {
        return !Q() && this.f17974O[i10].L(this.f17998m0);
    }

    public boolean S() {
        return this.f17979T == 2;
    }

    public void W() {
        this.f17962C.a();
        this.f18006w.q();
    }

    public void X(int i10) {
        W();
        this.f17974O[i10].O();
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void j(p386z1.e eVar, long j10, long j11, boolean z10) {
        this.f17973N = null;
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f17961B.c(eVar.f50404a);
        this.f17963D.q(c3284y, eVar.f50406c, this.f18004u, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        if (z10) {
            return;
        }
        if (Q() || this.f17983X == 0) {
            i0();
        }
        if (this.f17983X > 0) {
            this.f18005v.g(this);
        }
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void q(p386z1.e eVar, long j10, long j11) {
        this.f17973N = null;
        this.f18006w.s(eVar);
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f17961B.c(eVar.f50404a);
        this.f17963D.t(c3284y, eVar.f50406c, this.f18004u, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        if (this.f17982W) {
            this.f18005v.g(this);
        } else {
            c(new X.b().f(this.f17994i0).d());
        }
    }

    @Override // x1.a0.d
    public void a(C1276u c1276u) {
        this.f17970K.post(this.f17968I);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public C1.l.c p(p386z1.e eVar, long j10, long j11, IOException iOException, int i10) {
        C1.l.c cVarH;
        int i11;
        boolean zP = P(eVar);
        if (zP && !((e) eVar).q() && (iOException instanceof y) && ((i11 = ((y) iOException).f32477w) == 410 || i11 == 404)) {
            return C1.l.f1224d;
        }
        long jA = eVar.a();
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, jA);
        C1.k.c cVar = new C1.k.c(c3284y, new B(eVar.f50406c, this.f18004u, eVar.f50407d, eVar.f50408e, eVar.f50409f, S.M1(eVar.f50410g), S.M1(eVar.f50411h)), iOException, i10);
        C1.k.b bVarB = this.f17961B.b(E.c(this.f18006w.m()), cVar);
        boolean zP2 = (bVarB == null || bVarB.f1218a != 2) ? false : this.f18006w.p(eVar, bVarB.f1219b);
        if (zP2) {
            if (zP && jA == 0) {
                ArrayList<e> arrayList = this.f17966G;
                C1774a.h(arrayList.remove(arrayList.size() - 1) == eVar);
                if (this.f17966G.isEmpty()) {
                    this.f17995j0 = this.f17994i0;
                } else {
                    ((e) D.d(this.f17966G)).o();
                }
            }
            cVarH = C1.l.f1226f;
        } else {
            long jA2 = this.f17961B.a(cVar);
            cVarH = jA2 != -9223372036854775807L ? C1.l.h(false, jA2) : C1.l.f1227g;
        }
        C1.l.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f17963D.v(c3284y, eVar.f50406c, this.f18004u, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h, iOException, !zC);
        if (!zC) {
            this.f17973N = null;
            this.f17961B.c(eVar.f50404a);
        }
        if (zP2) {
            if (this.f17982W) {
                this.f18005v.g(this);
            } else {
                c(new X.b().f(this.f17994i0).d());
            }
        }
        return cVar2;
    }

    public long b(long j10, w wVar) {
        return this.f18006w.c(j10, wVar);
    }

    public void b0() {
        this.f17976Q.clear();
    }

    @Override // p356x1.c0
    public boolean c(X x10) {
        List<e> listEmptyList;
        long jMax;
        if (this.f17998m0 || this.f17962C.j() || this.f17962C.i()) {
            return false;
        }
        if (Q()) {
            listEmptyList = Collections.emptyList();
            jMax = this.f17995j0;
            for (d dVar : this.f17974O) {
                dVar.c0(this.f17995j0);
            }
        } else {
            listEmptyList = this.f17967H;
            e eVarL = L();
            jMax = eVarL.h() ? eVarL.f50411h : Math.max(this.f17994i0, eVarL.f50410g);
        }
        List<e> list = listEmptyList;
        long j10 = jMax;
        this.f17965F.a();
        this.f18006w.g(x10, j10, list, this.f17982W || !list.isEmpty(), this.f17965F);
        androidx.media3.exoplayer.hls.c.b bVar = this.f17965F;
        boolean z10 = bVar.f17882b;
        p386z1.e eVar = bVar.f17881a;
        Uri uri = bVar.f17883c;
        if (z10) {
            this.f17995j0 = -9223372036854775807L;
            this.f17998m0 = true;
            return true;
        }
        if (eVar == null) {
            if (uri != null) {
                this.f18005v.j(uri);
            }
            return false;
        }
        if (P(eVar)) {
            O((e) eVar);
        }
        this.f17973N = eVar;
        this.f17963D.z(new C3284y(eVar.f50404a, eVar.f50405b, this.f17962C.n(eVar, this, this.f17961B.d(eVar.f50406c))), eVar.f50406c, this.f18004u, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        return true;
    }

    public boolean c0(Uri uri, C1.k.c cVar, boolean z10) {
        C1.k.b bVarB;
        if (!this.f18006w.r(uri)) {
            return true;
        }
        long j10 = (z10 || (bVarB = this.f17961B.b(E.c(this.f18006w.m()), cVar)) == null || bVarB.f1218a != 2) ? -9223372036854775807L : bVarB.f1219b;
        return this.f18006w.t(uri, j10) && j10 != -9223372036854775807L;
    }

    @Override // p356x1.c0
    public long d() {
        if (Q()) {
            return this.f17995j0;
        }
        if (this.f17998m0) {
            return Long.MIN_VALUE;
        }
        return L().f50411h;
    }

    public void d0() {
        if (this.f17966G.isEmpty()) {
            return;
        }
        final e eVar = (e) D.d(this.f17966G);
        int iD = this.f18006w.d(eVar);
        if (iD == 1) {
            eVar.v();
            return;
        }
        if (iD == 0) {
            this.f17970K.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17955q.T(eVar);
                }
            });
        } else if (iD == 2 && !this.f17998m0 && this.f17962C.j()) {
            this.f17962C.f();
        }
    }

    @Override // G1.r
    public O e(int i10, int i11) {
        O oE;
        if (!f17959r0.contains(Integer.valueOf(i11))) {
            int i12 = 0;
            while (true) {
                O[] oArr = this.f17974O;
                if (i12 >= oArr.length) {
                    oE = null;
                    break;
                }
                if (this.f17975P[i12] == i10) {
                    oE = oArr[i12];
                    break;
                }
                i12++;
            }
        } else {
            oE = M(i10, i11);
        }
        if (oE == null) {
            if (this.f17999n0) {
                return D(i10, i11);
            }
            oE = E(i10, i11);
        }
        if (i11 != 5) {
            return oE;
        }
        if (this.f17978S == null) {
            this.f17978S = new c(oE, this.f17964E);
        }
        return this.f17978S;
    }

    @Override // p356x1.c0
    public long f() {
        if (this.f17998m0) {
            return Long.MIN_VALUE;
        }
        if (Q()) {
            return this.f17995j0;
        }
        long jMax = this.f17994i0;
        e eVarL = L();
        if (!eVarL.h()) {
            if (this.f17966G.size() > 1) {
                ArrayList<e> arrayList = this.f17966G;
                eVarL = arrayList.get(arrayList.size() - 2);
            } else {
                eVarL = null;
            }
        }
        if (eVarL != null) {
            jMax = Math.max(jMax, eVarL.f50411h);
        }
        if (this.f17981V) {
            for (d dVar : this.f17974O) {
                jMax = Math.max(jMax, dVar.A());
            }
        }
        return jMax;
    }

    public void f0(Z0.a0[] a0VarArr, int i10, int... iArr) {
        this.f17987b0 = F(a0VarArr);
        this.f17988c0 = new HashSet();
        for (int i11 : iArr) {
            this.f17988c0.add(this.f17987b0.b(i11));
        }
        this.f17990e0 = i10;
        Handler handler = this.f17970K;
        final b bVar = this.f18005v;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: p1.g
            @Override // java.lang.Runnable
            public final void run() {
                bVar.e();
            }
        });
        n0();
    }

    @Override // G1.r
    public void g() {
        this.f17999n0 = true;
        this.f17970K.post(this.f17969J);
    }

    public int g0(int i10, p146j1.r rVar, p131i1.f fVar, int i11) {
        if (Q()) {
            return -3;
        }
        int i12 = 0;
        if (!this.f17966G.isEmpty()) {
            int i13 = 0;
            while (i13 < this.f17966G.size() - 1 && J(this.f17966G.get(i13))) {
                i13++;
            }
            S.p1(this.f17966G, 0, i13);
            e eVar = this.f17966G.get(0);
            C1276u c1276u = eVar.f50407d;
            if (!c1276u.equals(this.f17985Z)) {
                this.f17963D.h(this.f18004u, c1276u, eVar.f50408e, eVar.f50409f, eVar.f50410g);
            }
            this.f17985Z = c1276u;
        }
        if (!this.f17966G.isEmpty() && !this.f17966G.get(0).q()) {
            return -3;
        }
        int iT = this.f17974O[i10].T(rVar, fVar, i11, this.f17998m0);
        if (iT == -5) {
            C1276u c1276uL = (C1276u) C1774a.f(rVar.f37512b);
            if (i10 == this.f17980U) {
                int iD = W8.f.d(this.f17974O[i10].R());
                while (i12 < this.f17966G.size() && this.f17966G.get(i12).f17908k != iD) {
                    i12++;
                }
                c1276uL = c1276uL.l(i12 < this.f17966G.size() ? this.f17966G.get(i12).f50407d : (C1276u) C1774a.f(this.f17984Y));
            }
            rVar.f37512b = c1276uL;
        }
        return iT;
    }

    @Override // p356x1.c0
    public void h(long j10) {
        if (this.f17962C.i() || Q()) {
            return;
        }
        if (this.f17962C.j()) {
            C1774a.f(this.f17973N);
            if (this.f18006w.y(j10, this.f17973N, this.f17967H)) {
                this.f17962C.f();
                return;
            }
            return;
        }
        int size = this.f17967H.size();
        while (size > 0 && this.f18006w.d(this.f17967H.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f17967H.size()) {
            H(size);
        }
        int iJ = this.f18006w.j(j10, this.f17967H);
        if (iJ < this.f17966G.size()) {
            H(iJ);
        }
    }

    public void h0() {
        if (this.f17982W) {
            for (d dVar : this.f17974O) {
                dVar.S();
            }
        }
        this.f18006w.u();
        this.f17962C.m(this);
        this.f17970K.removeCallbacksAndMessages(null);
        this.f17986a0 = true;
        this.f17971L.clear();
    }

    @Override // C1.l.f
    public void i() {
        for (d dVar : this.f17974O) {
            dVar.U();
        }
    }

    public void k() throws J {
        W();
        if (this.f17998m0 && !this.f17982W) {
            throw J.a("Loading finished before preparation is complete.", null);
        }
    }

    public boolean k0(long j10, boolean z10) {
        e eVar;
        this.f17994i0 = j10;
        if (Q()) {
            this.f17995j0 = j10;
            return true;
        }
        if (!this.f18006w.n()) {
            eVar = null;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f17966G.size()) {
                eVar = null;
                break;
            }
            eVar = this.f17966G.get(i10);
            if (eVar.f50410g == j10) {
                break;
            }
            i10++;
        }
        if (this.f17981V && !z10 && j0(j10, eVar)) {
            return false;
        }
        this.f17995j0 = j10;
        this.f17998m0 = false;
        this.f17966G.clear();
        if (this.f17962C.j()) {
            if (this.f17981V) {
                for (d dVar : this.f17974O) {
                    dVar.r();
                }
            }
            this.f17962C.f();
        } else {
            this.f17962C.g();
            i0();
        }
        return true;
    }

    @Override // p356x1.c0
    public boolean l() {
        return this.f17962C.j();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    public boolean l0(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10, boolean z10) {
        boolean z11;
        y();
        int i10 = this.f17983X;
        int i11 = 0;
        for (int i12 = 0; i12 < zVarArr.length; i12++) {
            h hVar = (h) b0VarArr[i12];
            if (hVar != null && (zVarArr[i12] == null || !zArr[i12])) {
                this.f17983X--;
                hVar.d();
                b0VarArr[i12] = null;
            }
        }
        boolean z12 = z10 || (!this.f17997l0 ? j10 == this.f17994i0 : i10 != 0);
        z zVarM = this.f18006w.m();
        boolean z13 = z12;
        z zVar = zVarM;
        for (int i13 = 0; i13 < zVarArr.length; i13++) {
            z zVar2 = zVarArr[i13];
            if (zVar2 != null) {
                int iD = this.f17987b0.d(zVar2.e());
                if (iD == this.f17990e0) {
                    this.f18006w.x(zVar2);
                    zVar = zVar2;
                }
                if (b0VarArr[i13] == null) {
                    this.f17983X++;
                    h hVar2 = new h(this, iD);
                    b0VarArr[i13] = hVar2;
                    zArr2[i13] = true;
                    if (this.f17989d0 != null) {
                        hVar2.b();
                        if (!z13) {
                            d dVar = this.f17974O[this.f17989d0[iD]];
                            z13 = (dVar.D() == 0 || dVar.a0(j10, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f17983X == 0) {
            this.f18006w.u();
            this.f17985Z = null;
            this.f17996k0 = true;
            this.f17966G.clear();
            if (this.f17962C.j()) {
                if (this.f17981V) {
                    d[] dVarArr = this.f17974O;
                    int length = dVarArr.length;
                    while (i11 < length) {
                        dVarArr[i11].r();
                        i11++;
                    }
                }
                this.f17962C.f();
            } else {
                i0();
            }
        } else {
            if (this.f17966G.isEmpty() || S.f(zVar, zVarM)) {
                z11 = z10;
            } else {
                if (!this.f17997l0) {
                    long j11 = j10 < 0 ? -j10 : 0L;
                    e eVarL = L();
                    zVar.c(j10, j11, -9223372036854775807L, this.f17967H, this.f18006w.a(eVarL, j10));
                    if (zVar.l() == this.f18006w.l().d(eVarL.f50407d)) {
                        z11 = z10;
                    }
                }
                this.f17996k0 = true;
                z11 = true;
                z13 = true;
            }
            if (z13) {
                k0(j10, z11);
                while (i11 < b0VarArr.length) {
                    if (b0VarArr[i11] != null) {
                        zArr2[i11] = true;
                    }
                    i11++;
                }
            }
        }
        s0(b0VarArr);
        this.f17997l0 = true;
        return z13;
    }

    public void m0(C1271o c1271o) {
        if (S.f(this.f18001p0, c1271o)) {
            return;
        }
        this.f18001p0 = c1271o;
        int i10 = 0;
        while (true) {
            d[] dVarArr = this.f17974O;
            if (i10 >= dVarArr.length) {
                return;
            }
            if (this.f17993h0[i10]) {
                dVarArr[i10].j0(c1271o);
            }
            i10++;
        }
    }

    public void o0(boolean z10) {
        this.f18006w.w(z10);
    }

    public void p0(long j10) {
        if (this.f18000o0 != j10) {
            this.f18000o0 = j10;
            for (d dVar : this.f17974O) {
                dVar.b0(j10);
            }
        }
    }

    public int q0(int i10, long j10) {
        if (Q()) {
            return 0;
        }
        d dVar = this.f17974O[i10];
        int iF = dVar.F(j10, this.f17998m0);
        e eVar = (e) D.e(this.f17966G, null);
        if (eVar != null && !eVar.q()) {
            iF = Math.min(iF, eVar.m(i10) - dVar.D());
        }
        dVar.f0(iF);
        return iF;
    }

    public void r0(int i10) {
        y();
        C1774a.f(this.f17989d0);
        int i11 = this.f17989d0[i10];
        C1774a.h(this.f17992g0[i11]);
        this.f17992g0[i11] = false;
    }

    public m0 t() {
        y();
        return this.f17987b0;
    }

    public void u(long j10, boolean z10) {
        if (!this.f17981V || Q()) {
            return;
        }
        int length = this.f17974O.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f17974O[i10].q(j10, z10, this.f17992g0[i10]);
        }
    }

    public int z(int i10) {
        y();
        C1774a.f(this.f17989d0);
        int i11 = this.f17989d0[i10];
        if (i11 == -1) {
            return this.f17988c0.contains(this.f17987b0.b(i10)) ? -3 : -2;
        }
        boolean[] zArr = this.f17992g0;
        if (zArr[i11]) {
            return -2;
        }
        zArr[i11] = true;
        return i11;
    }

    @Override // G1.r
    public void o(G1.J j10) {
    }
}
