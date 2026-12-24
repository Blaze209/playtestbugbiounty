package androidx.media3.exoplayer.hls;

import B1.z;
import T8.AbstractC1093y;
import T8.G;
import Z0.C1271o;
import Z0.C1276u;
import Z0.C1281z;
import Z0.I;
import Z0.J;
import Z0.a0;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.X;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p085f1.H;
import p146j1.w;
import p161k1.B1;
import p221o1.t;
import p221o1.u;
import p356x1.C;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.b0;
import p356x1.c0;
import p356x1.m0;

/* JADX INFO: compiled from: HlsMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements C, q1.k.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C1.k f17924A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final K.a f17925B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C1.b f17926C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final InterfaceC3270j f17929F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f17930G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final int f17931H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f17932I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final B1 f17933J;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final long f17935L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private C.a f17936M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f17937N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private m0 f17938O;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f17942S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private c0 f17943T;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p236p1.e f17944q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p251q1.k f17945u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p236p1.d f17946v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final H f17947w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1.e f17948x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final u f17949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final t.a f17950z;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final l.b f17934K = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final IdentityHashMap<b0, Integer> f17927D = new IdentityHashMap<>();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p236p1.j f17928E = new p236p1.j();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private l[] f17939P = new l[0];

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private l[] f17940Q = new l[0];

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int[][] f17941R = new int[0][];

    /* JADX INFO: compiled from: HlsMediaPeriod.java */
    private class b implements l.b {
        private b() {
        }

        @Override // x1.c0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void g(l lVar) {
            g.this.f17936M.g(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void e() {
            if (g.i(g.this) > 0) {
                return;
            }
            int i10 = 0;
            for (l lVar : g.this.f17939P) {
                i10 += lVar.t().f49115a;
            }
            a0[] a0VarArr = new a0[i10];
            int i11 = 0;
            for (l lVar2 : g.this.f17939P) {
                int i12 = lVar2.t().f49115a;
                int i13 = 0;
                while (i13 < i12) {
                    a0VarArr[i11] = lVar2.t().b(i13);
                    i13++;
                    i11++;
                }
            }
            g.this.f17938O = new m0(a0VarArr);
            g.this.f17936M.i(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void j(Uri uri) {
            g.this.f17945u.k(uri);
        }
    }

    public g(p236p1.e eVar, p251q1.k kVar, p236p1.d dVar, H h10, C1.e eVar2, u uVar, t.a aVar, C1.k kVar2, K.a aVar2, C1.b bVar, InterfaceC3270j interfaceC3270j, boolean z10, int i10, boolean z11, B1 b10, long j10) {
        this.f17944q = eVar;
        this.f17945u = kVar;
        this.f17946v = dVar;
        this.f17947w = h10;
        this.f17948x = eVar2;
        this.f17949y = uVar;
        this.f17950z = aVar;
        this.f17924A = kVar2;
        this.f17925B = aVar2;
        this.f17926C = bVar;
        this.f17929F = interfaceC3270j;
        this.f17930G = z10;
        this.f17931H = i10;
        this.f17932I = z11;
        this.f17933J = b10;
        this.f17935L = j10;
        this.f17943T = interfaceC3270j.b();
    }

    private static Map<String, C1271o> A(List<C1271o> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C1271o c1271oP = list.get(i10);
            String str = c1271oP.f12268v;
            i10++;
            int i11 = i10;
            while (i11 < arrayList.size()) {
                C1271o c1271o = (C1271o) arrayList.get(i11);
                if (TextUtils.equals(c1271o.f12268v, str)) {
                    c1271oP = c1271oP.p(c1271o);
                    arrayList.remove(i11);
                } else {
                    i11++;
                }
            }
            map.put(str, c1271oP);
        }
        return map;
    }

    private static C1276u B(C1276u c1276u) {
        String strX = S.X(c1276u.f12333j, 2);
        return new C1276u.b().a0(c1276u.f12324a).c0(c1276u.f12325b).d0(c1276u.f12326c).Q(c1276u.f12336m).o0(I.g(strX)).O(strX).h0(c1276u.f12334k).M(c1276u.f12330g).j0(c1276u.f12331h).v0(c1276u.f12343t).Y(c1276u.f12344u).X(c1276u.f12345v).q0(c1276u.f12328e).m0(c1276u.f12329f).K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List C(l lVar) {
        return lVar.t().c();
    }

    static /* synthetic */ int i(g gVar) {
        int i10 = gVar.f17937N - 1;
        gVar.f17937N = i10;
        return i10;
    }

    private void v(long j10, List<q1.g.a> list, List<l> list2, List<int[]> list3, Map<String, C1271o> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10).f44695d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z10 = true;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (S.f(str, list.get(i11).f44695d)) {
                        q1.g.a aVar = list.get(i11);
                        arrayList3.add(Integer.valueOf(i11));
                        arrayList.add(aVar.f44692a);
                        arrayList2.add(aVar.f44693b);
                        z10 &= S.W(aVar.f44693b.f12333j, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                l lVarY = y(str2, 1, (Uri[]) arrayList.toArray((Uri[]) S.m(new Uri[0])), (C1276u[]) arrayList2.toArray(new C1276u[0]), null, Collections.emptyList(), map, j10);
                list3.add(W8.f.m(arrayList3));
                list2.add(lVarY);
                if (this.f17930G && z10) {
                    lVarY.f0(new a0[]{new a0(str2, (C1276u[]) arrayList2.toArray(new C1276u[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void w(p251q1.g gVar, long j10, List<l> list, List<int[]> list2, Map<String, C1271o> map) {
        int i10;
        boolean z10;
        boolean z11;
        int size = gVar.f44683e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < gVar.f44683e.size(); i13++) {
            C1276u c1276u = gVar.f44683e.get(i13).f44697b;
            if (c1276u.f12344u > 0 || S.X(c1276u.f12333j, 2) != null) {
                iArr[i13] = 2;
                i11++;
            } else if (S.X(c1276u.f12333j, 1) != null) {
                iArr[i13] = 1;
                i12++;
            } else {
                iArr[i13] = -1;
            }
        }
        if (i11 > 0) {
            i10 = i11;
            z11 = false;
            z10 = true;
        } else if (i12 < size) {
            i10 = size - i12;
            z10 = false;
            z11 = true;
        } else {
            i10 = size;
            z10 = false;
            z11 = false;
        }
        Uri[] uriArr = new Uri[i10];
        C1276u[] c1276uArr = new C1276u[i10];
        int[] iArr2 = new int[i10];
        int i14 = 0;
        for (int i15 = 0; i15 < gVar.f44683e.size(); i15++) {
            if ((!z10 || iArr[i15] == 2) && (!z11 || iArr[i15] != 1)) {
                q1.g.b bVar = gVar.f44683e.get(i15);
                uriArr[i14] = bVar.f44696a;
                c1276uArr[i14] = bVar.f44697b;
                iArr2[i14] = i15;
                i14++;
            }
        }
        String str = c1276uArr[0].f12333j;
        int iW = S.W(str, 2);
        int iW2 = S.W(str, 1);
        boolean z12 = (iW2 == 1 || (iW2 == 0 && gVar.f44685g.isEmpty())) && iW <= 1 && iW2 + iW > 0;
        l lVarY = y("main", (z10 || iW2 <= 0) ? 0 : 1, uriArr, c1276uArr, gVar.f44688j, gVar.f44689k, map, j10);
        list.add(lVarY);
        list2.add(iArr2);
        if (this.f17930G && z12) {
            ArrayList arrayList = new ArrayList();
            if (iW > 0) {
                C1276u[] c1276uArr2 = new C1276u[i10];
                for (int i16 = 0; i16 < i10; i16++) {
                    c1276uArr2[i16] = B(c1276uArr[i16]);
                }
                arrayList.add(new a0("main", c1276uArr2));
                if (iW2 > 0 && (gVar.f44688j != null || gVar.f44685g.isEmpty())) {
                    arrayList.add(new a0("main:audio", z(c1276uArr[0], gVar.f44688j, false)));
                }
                List<C1276u> list3 = gVar.f44689k;
                if (list3 != null) {
                    for (int i17 = 0; i17 < list3.size(); i17++) {
                        arrayList.add(new a0("main:cc:" + i17, this.f17944q.c(list3.get(i17))));
                    }
                }
            } else {
                C1276u[] c1276uArr3 = new C1276u[i10];
                for (int i18 = 0; i18 < i10; i18++) {
                    c1276uArr3[i18] = z(c1276uArr[i18], gVar.f44688j, true);
                }
                arrayList.add(new a0("main", c1276uArr3));
            }
            a0 a0Var = new a0("main:id3", new C1276u.b().a0("ID3").o0("application/id3").K());
            arrayList.add(a0Var);
            lVarY.f0((a0[]) arrayList.toArray(new a0[0]), 0, arrayList.indexOf(a0Var));
        }
    }

    private void x(long j10) {
        p251q1.g gVar = (p251q1.g) C1774a.f(this.f17945u.f());
        Map<String, C1271o> mapA = this.f17932I ? A(gVar.f44691m) : Collections.emptyMap();
        boolean zIsEmpty = gVar.f44683e.isEmpty();
        List<q1.g.a> list = gVar.f44685g;
        List<q1.g.a> list2 = gVar.f44686h;
        int i10 = 0;
        this.f17937N = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            w(gVar, j10, arrayList, arrayList2, mapA);
        }
        v(j10, list, arrayList, arrayList2, mapA);
        this.f17942S = arrayList.size();
        int i11 = 0;
        while (i11 < list2.size()) {
            q1.g.a aVar = list2.get(i11);
            String str = "subtitle:" + i11 + ":" + aVar.f44695d;
            C1276u c1276u = aVar.f44693b;
            int i12 = i11;
            l lVarY = y(str, 3, new Uri[]{aVar.f44692a}, new C1276u[]{c1276u}, null, Collections.emptyList(), mapA, j10);
            arrayList2.add(new int[]{i12});
            arrayList.add(lVarY);
            lVarY.f0(new a0[]{new a0(str, this.f17944q.c(c1276u))}, 0, new int[0]);
            i11 = i12 + 1;
            i10 = 0;
            mapA = mapA;
        }
        int i13 = i10;
        this.f17939P = (l[]) arrayList.toArray(new l[i13]);
        this.f17941R = (int[][]) arrayList2.toArray(new int[i13][]);
        this.f17937N = this.f17939P.length;
        for (int i14 = i13; i14 < this.f17942S; i14++) {
            this.f17939P[i14].o0(true);
        }
        l[] lVarArr = this.f17939P;
        int length = lVarArr.length;
        for (int i15 = i13; i15 < length; i15++) {
            lVarArr[i15].C();
        }
        this.f17940Q = this.f17939P;
    }

    private l y(String str, int i10, Uri[] uriArr, C1276u[] c1276uArr, C1276u c1276u, List<C1276u> list, Map<String, C1271o> map, long j10) {
        return new l(str, i10, this.f17934K, new c(this.f17944q, this.f17945u, uriArr, c1276uArr, this.f17946v, this.f17947w, this.f17928E, this.f17935L, list, this.f17933J, this.f17948x), map, this.f17926C, j10, c1276u, this.f17949y, this.f17950z, this.f17924A, this.f17925B, this.f17931H);
    }

    private static C1276u z(C1276u c1276u, C1276u c1276u2, boolean z10) {
        Z0.H h10;
        int i10;
        String str;
        int i11;
        int i12;
        String str2;
        String str3;
        List<C1281z> list;
        List<C1281z> listZ = AbstractC1093y.z();
        if (c1276u2 != null) {
            str3 = c1276u2.f12333j;
            h10 = c1276u2.f12334k;
            i11 = c1276u2.f12313B;
            i10 = c1276u2.f12328e;
            i12 = c1276u2.f12329f;
            str = c1276u2.f12327d;
            str2 = c1276u2.f12325b;
            list = c1276u2.f12326c;
        } else {
            String strX = S.X(c1276u.f12333j, 1);
            h10 = c1276u.f12334k;
            if (z10) {
                i11 = c1276u.f12313B;
                i10 = c1276u.f12328e;
                i12 = c1276u.f12329f;
                str = c1276u.f12327d;
                str2 = c1276u.f12325b;
                listZ = c1276u.f12326c;
            } else {
                i10 = 0;
                str = null;
                i11 = -1;
                i12 = 0;
                str2 = null;
            }
            List<C1281z> list2 = listZ;
            str3 = strX;
            list = list2;
        }
        return new C1276u.b().a0(c1276u.f12324a).c0(str2).d0(list).Q(c1276u.f12336m).o0(I.g(str3)).O(str3).h0(h10).M(z10 ? c1276u.f12330g : -1).j0(z10 ? c1276u.f12331h : -1).N(i11).q0(i10).m0(i12).e0(str).K();
    }

    public void D() {
        this.f17945u.g(this);
        for (l lVar : this.f17939P) {
            lVar.h0();
        }
        this.f17936M = null;
    }

    @Override // q1.k.b
    public void a() {
        for (l lVar : this.f17939P) {
            lVar.d0();
        }
        this.f17936M.g(this);
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        for (l lVar : this.f17940Q) {
            if (lVar.S()) {
                return lVar.b(j10, wVar);
            }
        }
        return j10;
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        if (this.f17938O != null) {
            return this.f17943T.c(x10);
        }
        for (l lVar : this.f17939P) {
            lVar.C();
        }
        return false;
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return this.f17943T.d();
    }

    @Override // q1.k.b
    public boolean e(Uri uri, C1.k.c cVar, boolean z10) {
        boolean zC0 = true;
        for (l lVar : this.f17939P) {
            zC0 &= lVar.c0(uri, cVar, z10);
        }
        this.f17936M.g(this);
        return zC0;
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f17943T.f();
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f17943T.h(j10);
    }

    @Override // p356x1.C
    public void k() throws J {
        for (l lVar : this.f17939P) {
            lVar.k();
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f17943T.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f17936M = aVar;
        this.f17945u.l(this);
        x(j10);
    }

    @Override // p356x1.C
    public long n(long j10) {
        l[] lVarArr = this.f17940Q;
        if (lVarArr.length > 0) {
            boolean zK0 = lVarArr[0].k0(j10, false);
            int i10 = 1;
            while (true) {
                l[] lVarArr2 = this.f17940Q;
                if (i10 >= lVarArr2.length) {
                    break;
                }
                lVarArr2[i10].k0(j10, zK0);
                i10++;
            }
            if (zK0) {
                this.f17928E.b();
            }
        }
        return j10;
    }

    @Override // p356x1.C
    public long r() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        b0[] b0VarArr2 = b0VarArr;
        int[] iArr = new int[zVarArr.length];
        int[] iArr2 = new int[zVarArr.length];
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            b0 b0Var = b0VarArr2[i10];
            iArr[i10] = b0Var == null ? -1 : this.f17927D.get(b0Var).intValue();
            iArr2[i10] = -1;
            z zVar = zVarArr[i10];
            if (zVar != null) {
                a0 a0VarE = zVar.e();
                int i11 = 0;
                while (true) {
                    l[] lVarArr = this.f17939P;
                    if (i11 >= lVarArr.length) {
                        break;
                    }
                    if (lVarArr[i11].t().d(a0VarE) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
        }
        this.f17927D.clear();
        int length = zVarArr.length;
        b0[] b0VarArr3 = new b0[length];
        b0[] b0VarArr4 = new b0[zVarArr.length];
        z[] zVarArr2 = new z[zVarArr.length];
        l[] lVarArr2 = new l[this.f17939P.length];
        int i12 = 0;
        int i13 = 0;
        boolean z10 = false;
        while (i13 < this.f17939P.length) {
            for (int i14 = 0; i14 < zVarArr.length; i14++) {
                z zVar2 = null;
                b0VarArr4[i14] = iArr[i14] == i13 ? b0VarArr2[i14] : null;
                if (iArr2[i14] == i13) {
                    zVar2 = zVarArr[i14];
                }
                zVarArr2[i14] = zVar2;
            }
            l lVar = this.f17939P[i13];
            int i15 = i12;
            int i16 = length;
            int i17 = i13;
            z[] zVarArr3 = zVarArr2;
            l[] lVarArr3 = lVarArr2;
            boolean zL0 = lVar.l0(zVarArr2, zArr, b0VarArr4, zArr2, j10, z10);
            int i18 = 0;
            boolean z11 = false;
            while (true) {
                if (i18 >= zVarArr.length) {
                    break;
                }
                b0 b0Var2 = b0VarArr4[i18];
                if (iArr2[i18] == i17) {
                    C1774a.f(b0Var2);
                    b0VarArr3[i18] = b0Var2;
                    this.f17927D.put(b0Var2, Integer.valueOf(i17));
                    z11 = true;
                } else if (iArr[i18] == i17) {
                    C1774a.h(b0Var2 == null);
                }
                i18++;
            }
            if (z11) {
                lVarArr3[i15] = lVar;
                i12 = i15 + 1;
                if (i15 == 0) {
                    lVar.o0(true);
                    if (zL0) {
                        this.f17928E.b();
                        z10 = true;
                    } else {
                        l[] lVarArr4 = this.f17940Q;
                        if (lVarArr4.length == 0 || lVar != lVarArr4[0]) {
                            this.f17928E.b();
                            z10 = true;
                        }
                    }
                } else {
                    lVar.o0(i17 < this.f17942S);
                }
            } else {
                i12 = i15;
            }
            i13 = i17 + 1;
            b0VarArr2 = b0VarArr;
            lVarArr2 = lVarArr3;
            length = i16;
            zVarArr2 = zVarArr3;
        }
        System.arraycopy(b0VarArr3, 0, b0VarArr2, 0, length);
        l[] lVarArr5 = (l[]) S.h1(lVarArr2, i12);
        this.f17940Q = lVarArr5;
        AbstractC1093y abstractC1093yW = AbstractC1093y.w(lVarArr5);
        this.f17943T = this.f17929F.a(abstractC1093yW, G.k(abstractC1093yW, new S8.f() { // from class: androidx.media3.exoplayer.hls.f
            @Override // S8.f
            public final Object apply(Object obj) {
                return g.C((l) obj);
            }
        }));
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        return (m0) C1774a.f(this.f17938O);
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        for (l lVar : this.f17940Q) {
            lVar.u(j10, z10);
        }
    }
}
