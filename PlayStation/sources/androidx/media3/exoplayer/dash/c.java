package androidx.media3.exoplayer.dash;

import B1.z;
import C1.k;
import C1.m;
import T8.AbstractC1093y;
import T8.G;
import T8.I;
import Z0.C1276u;
import Z0.a0;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.exoplayer.X;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.S;
import p085f1.H;
import p146j1.w;
import p161k1.B1;
import p206n1.g;
import p206n1.j;
import p221o1.t;
import p221o1.u;
import p356x1.C;
import p356x1.C3278s;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.b0;
import p356x1.c0;
import p356x1.m0;
import p386z1.h;

/* JADX INFO: compiled from: DashMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements C, c0.a<h<androidx.media3.exoplayer.dash.a>>, h.b<androidx.media3.exoplayer.dash.a> {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Pattern f17666S = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final Pattern f17667T = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final long f17668A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final m f17669B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C1.b f17670C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final m0 f17671D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final a[] f17672E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final InterfaceC3270j f17673F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final f f17674G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final K.a f17676I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final t.a f17677J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final B1 f17678K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private C.a f17679L;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private c0 f17682O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p206n1.c f17683P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f17684Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private List<p206n1.f> f17685R;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f17686q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0232a f17687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final H f17688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C1.e f17689w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final u f17690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final k f17691y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p191m1.b f17692z;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private h<androidx.media3.exoplayer.dash.a>[] f17680M = I(0);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private e[] f17681N = new e[0];

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final IdentityHashMap<h<androidx.media3.exoplayer.dash.a>, f.c> f17675H = new IdentityHashMap<>();

    /* JADX INFO: compiled from: DashMediaPeriod.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f17693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f17697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f17698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f17699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AbstractC1093y<C1276u> f17700h;

        private a(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, AbstractC1093y<C1276u> abstractC1093y) {
            this.f17694b = i10;
            this.f17693a = iArr;
            this.f17695c = i11;
            this.f17697e = i12;
            this.f17698f = i13;
            this.f17699g = i14;
            this.f17696d = i15;
            this.f17700h = abstractC1093y;
        }

        public static a a(int[] iArr, int i10, AbstractC1093y<C1276u> abstractC1093y) {
            return new a(3, 1, iArr, i10, -1, -1, -1, abstractC1093y);
        }

        public static a b(int[] iArr, int i10) {
            return new a(5, 1, iArr, i10, -1, -1, -1, AbstractC1093y.z());
        }

        public static a c(int i10) {
            return new a(5, 2, new int[0], -1, -1, -1, i10, AbstractC1093y.z());
        }

        public static a d(int i10, int[] iArr, int i11, int i12, int i13) {
            return new a(i10, 0, iArr, i11, i12, i13, -1, AbstractC1093y.z());
        }
    }

    public c(int i10, p206n1.c cVar, p191m1.b bVar, int i11, androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, H h10, C1.e eVar, u uVar, t.a aVar, k kVar, K.a aVar2, long j10, m mVar, C1.b bVar2, InterfaceC3270j interfaceC3270j, f.b bVar3, B1 b10) {
        this.f17686q = i10;
        this.f17683P = cVar;
        this.f17692z = bVar;
        this.f17684Q = i11;
        this.f17687u = interfaceC0232a;
        this.f17688v = h10;
        this.f17689w = eVar;
        this.f17690x = uVar;
        this.f17677J = aVar;
        this.f17691y = kVar;
        this.f17676I = aVar2;
        this.f17668A = j10;
        this.f17669B = mVar;
        this.f17670C = bVar2;
        this.f17673F = interfaceC3270j;
        this.f17678K = b10;
        this.f17674G = new f(cVar, bVar3, bVar2);
        this.f17682O = interfaceC3270j.b();
        g gVarD = cVar.d(i11);
        List<p206n1.f> list = gVarD.f40552d;
        this.f17685R = list;
        Pair<m0, a[]> pairW = w(uVar, interfaceC0232a, gVarD.f40551c, list);
        this.f17671D = (m0) pairW.first;
        this.f17672E = (a[]) pairW.second;
    }

    private static C1276u[] A(List<p206n1.a> list, int[] iArr) {
        for (int i10 : iArr) {
            p206n1.a aVar = list.get(i10);
            List<p206n1.e> list2 = list.get(i10).f40507d;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                p206n1.e eVar = list2.get(i11);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f40541a)) {
                    return K(eVar, f17666S, new C1276u.b().o0("application/cea-608").a0(aVar.f40504a + ":cea608").K());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f40541a)) {
                    return K(eVar, f17667T, new C1276u.b().o0("application/cea-708").a0(aVar.f40504a + ":cea708").K());
                }
            }
        }
        return new C1276u[0];
    }

    private static int[][] B(List<p206n1.a> list) {
        p206n1.e eVarX;
        Integer num;
        int size = list.size();
        HashMap mapF = I.f(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            mapF.put(Long.valueOf(list.get(i10).f40504a), Integer.valueOf(i10));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i10));
            arrayList.add(arrayList2);
            sparseArray.put(i10, arrayList2);
        }
        for (int i11 = 0; i11 < size; i11++) {
            p206n1.a aVar = list.get(i11);
            p206n1.e eVarZ = z(aVar.f40508e);
            if (eVarZ == null) {
                eVarZ = z(aVar.f40509f);
            }
            int iIntValue = (eVarZ == null || (num = (Integer) mapF.get(Long.valueOf(Long.parseLong(eVarZ.f40542b)))) == null) ? i11 : num.intValue();
            if (iIntValue == i11 && (eVarX = x(aVar.f40509f)) != null) {
                for (String str : S.C1(eVarX.f40542b, ",")) {
                    Integer num2 = (Integer) mapF.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i11) {
                List list2 = (List) sparseArray.get(i11);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i11, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrM = W8.f.m((Collection) arrayList.get(i12));
            iArr[i12] = iArrM;
            Arrays.sort(iArrM);
        }
        return iArr;
    }

    private int C(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        int i12 = this.f17672E[i11].f17697e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && this.f17672E[i14].f17695c == 0) {
                return i13;
            }
        }
        return -1;
    }

    private int[] D(z[] zVarArr) {
        int[] iArr = new int[zVarArr.length];
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            z zVar = zVarArr[i10];
            if (zVar != null) {
                iArr[i10] = this.f17671D.d(zVar.e());
            } else {
                iArr[i10] = -1;
            }
        }
        return iArr;
    }

    private static boolean E(List<p206n1.a> list, int[] iArr) {
        for (int i10 : iArr) {
            List<j> list2 = list.get(i10).f40506c;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (!list2.get(i11).f40567e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int F(int i10, List<p206n1.a> list, int[][] iArr, boolean[] zArr, C1276u[][] c1276uArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (E(list, iArr[i12])) {
                zArr[i12] = true;
                i11++;
            }
            C1276u[] c1276uArrA = A(list, iArr[i12]);
            c1276uArr[i12] = c1276uArrA;
            if (c1276uArrA.length != 0) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List G(h hVar) {
        return AbstractC1093y.A(Integer.valueOf(hVar.f50431q));
    }

    private static void H(androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, C1276u[] c1276uArr) {
        for (int i10 = 0; i10 < c1276uArr.length; i10++) {
            c1276uArr[i10] = interfaceC0232a.c(c1276uArr[i10]);
        }
    }

    private static h<androidx.media3.exoplayer.dash.a>[] I(int i10) {
        return new h[i10];
    }

    private static C1276u[] K(p206n1.e eVar, Pattern pattern, C1276u c1276u) {
        String str = eVar.f40542b;
        if (str == null) {
            return new C1276u[]{c1276u};
        }
        String[] strArrC1 = S.C1(str, ";");
        C1276u[] c1276uArr = new C1276u[strArrC1.length];
        for (int i10 = 0; i10 < strArrC1.length; i10++) {
            Matcher matcher = pattern.matcher(strArrC1[i10]);
            if (!matcher.matches()) {
                return new C1276u[]{c1276u};
            }
            int i11 = Integer.parseInt(matcher.group(1));
            c1276uArr[i10] = c1276u.a().a0(c1276u.f12324a + ":" + i11).L(i11).e0(matcher.group(2)).K();
        }
        return c1276uArr;
    }

    private void M(z[] zVarArr, boolean[] zArr, b0[] b0VarArr) {
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            if (zVarArr[i10] == null || !zArr[i10]) {
                b0 b0Var = b0VarArr[i10];
                if (b0Var instanceof h) {
                    ((h) b0Var).Q(this);
                } else if (b0Var instanceof h.a) {
                    ((h.a) b0Var).c();
                }
                b0VarArr[i10] = null;
            }
        }
    }

    private void N(z[] zVarArr, b0[] b0VarArr, int[] iArr) {
        boolean z10;
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if ((b0Var instanceof C3278s) || (b0Var instanceof h.a)) {
                int iC = C(i10, iArr);
                if (iC == -1) {
                    z10 = b0VarArr[i10] instanceof C3278s;
                } else {
                    b0 b0Var2 = b0VarArr[i10];
                    z10 = (b0Var2 instanceof h.a) && ((h.a) b0Var2).f50438q == b0VarArr[iC];
                }
                if (!z10) {
                    b0 b0Var3 = b0VarArr[i10];
                    if (b0Var3 instanceof h.a) {
                        ((h.a) b0Var3).c();
                    }
                    b0VarArr[i10] = null;
                }
            }
        }
    }

    private void O(z[] zVarArr, b0[] b0VarArr, boolean[] zArr, long j10, int[] iArr) {
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            z zVar = zVarArr[i10];
            if (zVar != null) {
                b0 b0Var = b0VarArr[i10];
                if (b0Var == null) {
                    zArr[i10] = true;
                    a aVar = this.f17672E[iArr[i10]];
                    int i11 = aVar.f17695c;
                    if (i11 == 0) {
                        b0VarArr[i10] = v(aVar, zVar, j10);
                    } else if (i11 == 2) {
                        b0VarArr[i10] = new e(this.f17685R.get(aVar.f17696d), zVar.e().c(0), this.f17683P.f40517d);
                    }
                } else if (b0Var instanceof h) {
                    ((androidx.media3.exoplayer.dash.a) ((h) b0Var).E()).c(zVar);
                }
            }
        }
        for (int i12 = 0; i12 < zVarArr.length; i12++) {
            if (b0VarArr[i12] == null && zVarArr[i12] != null) {
                a aVar2 = this.f17672E[iArr[i12]];
                if (aVar2.f17695c == 1) {
                    int iC = C(i12, iArr);
                    if (iC == -1) {
                        b0VarArr[i12] = new C3278s();
                    } else {
                        b0VarArr[i12] = ((h) b0VarArr[iC]).T(j10, aVar2.f17694b);
                    }
                }
            }
        }
    }

    private static void p(List<p206n1.f> list, a0[] a0VarArr, a[] aVarArr, int i10) {
        int i11 = 0;
        while (i11 < list.size()) {
            p206n1.f fVar = list.get(i11);
            a0VarArr[i10] = new a0(fVar.a() + ":" + i11, new C1276u.b().a0(fVar.a()).o0("application/x-emsg").K());
            aVarArr[i10] = a.c(i11);
            i11++;
            i10++;
        }
    }

    private static int q(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, List<p206n1.a> list, int[][] iArr, int i10, boolean[] zArr, C1276u[][] c1276uArr, a0[] a0VarArr, a[] aVarArr) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr2 = iArr[i13];
            ArrayList arrayList = new ArrayList();
            for (int i15 : iArr2) {
                arrayList.addAll(list.get(i15).f40506c);
            }
            int size = arrayList.size();
            C1276u[] c1276uArr2 = new C1276u[size];
            for (int i16 = 0; i16 < size; i16++) {
                C1276u c1276u = ((j) arrayList.get(i16)).f40564b;
                c1276uArr2[i16] = c1276u.a().R(uVar.d(c1276u)).K();
            }
            p206n1.a aVar = list.get(iArr2[0]);
            long j10 = aVar.f40504a;
            String string = j10 != -1 ? Long.toString(j10) : "unset:" + i13;
            int i17 = i14 + 1;
            if (zArr[i13]) {
                i11 = i14 + 2;
            } else {
                i11 = i17;
                i17 = -1;
            }
            if (c1276uArr[i13].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            H(interfaceC0232a, c1276uArr2);
            a0VarArr[i14] = new a0(string, c1276uArr2);
            aVarArr[i14] = a.d(aVar.f40505b, iArr2, i14, i17, i11);
            if (i17 != -1) {
                String str = string + ":emsg";
                a0VarArr[i17] = new a0(str, new C1276u.b().a0(str).o0("application/x-emsg").K());
                aVarArr[i17] = a.b(iArr2, i14);
            }
            if (i11 != -1) {
                aVarArr[i11] = a.a(iArr2, i14, AbstractC1093y.w(c1276uArr[i13]));
                H(interfaceC0232a, c1276uArr[i13]);
                a0VarArr[i11] = new a0(string + ":cc", c1276uArr[i13]);
            }
            i13++;
            i14 = i12;
        }
        return i14;
    }

    private h<androidx.media3.exoplayer.dash.a> v(a aVar, z zVar, long j10) {
        int i10;
        a0 a0VarB;
        int i11;
        int i12 = aVar.f17698f;
        boolean z10 = i12 != -1;
        f.c cVarK = null;
        if (z10) {
            a0VarB = this.f17671D.b(i12);
            i10 = 1;
        } else {
            i10 = 0;
            a0VarB = null;
        }
        int i13 = aVar.f17699g;
        AbstractC1093y<C1276u> abstractC1093yZ = i13 != -1 ? this.f17672E[i13].f17700h : AbstractC1093y.z();
        int size = i10 + abstractC1093yZ.size();
        C1276u[] c1276uArr = new C1276u[size];
        int[] iArr = new int[size];
        if (z10) {
            c1276uArr[0] = a0VarB.c(0);
            iArr[0] = 5;
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < abstractC1093yZ.size(); i14++) {
            C1276u c1276u = abstractC1093yZ.get(i14);
            c1276uArr[i11] = c1276u;
            iArr[i11] = 3;
            arrayList.add(c1276u);
            i11++;
        }
        if (this.f17683P.f40517d && z10) {
            cVarK = this.f17674G.k();
        }
        f.c cVar = cVarK;
        h<androidx.media3.exoplayer.dash.a> hVar = new h<>(aVar.f17694b, iArr, c1276uArr, this.f17687u.d(this.f17669B, this.f17683P, this.f17692z, this.f17684Q, aVar.f17693a, zVar, aVar.f17694b, this.f17668A, z10, arrayList, cVar, this.f17688v, this.f17678K, this.f17689w), this, this.f17670C, j10, this.f17690x, this.f17677J, this.f17691y, this.f17676I);
        synchronized (this) {
            this.f17675H.put(hVar, cVar);
        }
        return hVar;
    }

    private static Pair<m0, a[]> w(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, List<p206n1.a> list, List<p206n1.f> list2) {
        int[][] iArrB = B(list);
        int length = iArrB.length;
        boolean[] zArr = new boolean[length];
        C1276u[][] c1276uArr = new C1276u[length][];
        int iF = F(length, list, iArrB, zArr, c1276uArr) + length + list2.size();
        a0[] a0VarArr = new a0[iF];
        a[] aVarArr = new a[iF];
        p(list2, a0VarArr, aVarArr, q(uVar, interfaceC0232a, list, iArrB, length, zArr, c1276uArr, a0VarArr, aVarArr));
        return Pair.create(new m0(a0VarArr), aVarArr);
    }

    private static p206n1.e x(List<p206n1.e> list) {
        return y(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static p206n1.e y(List<p206n1.e> list, String str) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            p206n1.e eVar = list.get(i10);
            if (str.equals(eVar.f40541a)) {
                return eVar;
            }
        }
        return null;
    }

    private static p206n1.e z(List<p206n1.e> list) {
        return y(list, "http://dashif.org/guidelines/trickmode");
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void g(h<androidx.media3.exoplayer.dash.a> hVar) {
        this.f17679L.g(this);
    }

    public void L() {
        this.f17674G.o();
        for (h<androidx.media3.exoplayer.dash.a> hVar : this.f17680M) {
            hVar.Q(this);
        }
        this.f17679L = null;
    }

    public void P(p206n1.c cVar, int i10) {
        this.f17683P = cVar;
        this.f17684Q = i10;
        this.f17674G.q(cVar);
        h<androidx.media3.exoplayer.dash.a>[] hVarArr = this.f17680M;
        if (hVarArr != null) {
            for (h<androidx.media3.exoplayer.dash.a> hVar : hVarArr) {
                ((androidx.media3.exoplayer.dash.a) hVar.E()).e(cVar, i10);
            }
            this.f17679L.g(this);
        }
        this.f17685R = cVar.d(i10).f40552d;
        for (e eVar : this.f17681N) {
            for (p206n1.f fVar : this.f17685R) {
                if (fVar.a().equals(eVar.b())) {
                    eVar.d(fVar, cVar.f40517d && i10 == cVar.e() - 1);
                    break;
                }
            }
        }
    }

    @Override // z1.h.b
    public synchronized void a(h<androidx.media3.exoplayer.dash.a> hVar) {
        f.c cVarRemove = this.f17675H.remove(hVar);
        if (cVarRemove != null) {
            cVarRemove.n();
        }
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        for (h<androidx.media3.exoplayer.dash.a> hVar : this.f17680M) {
            if (hVar.f50431q == 2) {
                return hVar.b(j10, wVar);
            }
        }
        return j10;
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        return this.f17682O.c(x10);
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return this.f17682O.d();
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f17682O.f();
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f17682O.h(j10);
    }

    @Override // p356x1.C
    public void k() {
        this.f17669B.a();
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f17682O.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f17679L = aVar;
        aVar.i(this);
    }

    @Override // p356x1.C
    public long n(long j10) {
        for (h<androidx.media3.exoplayer.dash.a> hVar : this.f17680M) {
            hVar.S(j10);
        }
        for (e eVar : this.f17681N) {
            eVar.c(j10);
        }
        return j10;
    }

    @Override // p356x1.C
    public long r() {
        return -9223372036854775807L;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        int[] iArrD = D(zVarArr);
        M(zVarArr, zArr, b0VarArr);
        N(zVarArr, b0VarArr, iArrD);
        O(zVarArr, b0VarArr, zArr2, j10, iArrD);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (b0 b0Var : b0VarArr) {
            if (b0Var instanceof h) {
                arrayList.add((h) b0Var);
            } else if (b0Var instanceof e) {
                arrayList2.add((e) b0Var);
            }
        }
        h<androidx.media3.exoplayer.dash.a>[] hVarArrI = I(arrayList.size());
        this.f17680M = hVarArrI;
        arrayList.toArray(hVarArrI);
        e[] eVarArr = new e[arrayList2.size()];
        this.f17681N = eVarArr;
        arrayList2.toArray(eVarArr);
        this.f17682O = this.f17673F.a(arrayList, G.k(arrayList, new S8.f() { // from class: androidx.media3.exoplayer.dash.b
            @Override // S8.f
            public final Object apply(Object obj) {
                return c.G((h) obj);
            }
        }));
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f17671D;
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        for (h<androidx.media3.exoplayer.dash.a> hVar : this.f17680M) {
            hVar.u(j10, z10);
        }
    }
}
