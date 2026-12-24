package p356x1;

import B1.z;
import S8.f;
import T8.G;
import Z0.C1276u;
import Z0.a0;
import androidx.media3.exoplayer.X;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import p037c1.C1774a;
import p146j1.w;
import p386z1.e;
import p386z1.m;
import p386z1.n;

/* JADX INFO: compiled from: MergingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class N implements C, C.a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private c0 f48833B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C[] f48834q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC3270j f48836v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C.a f48839y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private m0 f48840z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ArrayList<C> f48837w = new ArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HashMap<a0, a0> f48838x = new HashMap<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final IdentityHashMap<b0, Integer> f48835u = new IdentityHashMap<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C[] f48832A = new C[0];

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f48841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f48842b;

        public a(z zVar, a0 a0Var) {
            this.f48841a = zVar;
            this.f48842b = a0Var;
        }

        @Override // B1.z
        public long a() {
            return this.f48841a.a();
        }

        @Override // B1.z
        public boolean b(int i10, long j10) {
            return this.f48841a.b(i10, j10);
        }

        @Override // B1.z
        public void c(long j10, long j11, long j12, List<? extends m> list, n[] nVarArr) {
            this.f48841a.c(j10, j11, j12, list, nVarArr);
        }

        @Override // B1.C
        public int d(C1276u c1276u) {
            return this.f48841a.t(this.f48842b.d(c1276u));
        }

        @Override // B1.z
        public void disable() {
            this.f48841a.disable();
        }

        @Override // B1.C
        public a0 e() {
            return this.f48842b;
        }

        @Override // B1.z
        public void enable() {
            this.f48841a.enable();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f48841a.equals(aVar.f48841a) && this.f48842b.equals(aVar.f48842b);
        }

        @Override // B1.z
        public int f() {
            return this.f48841a.f();
        }

        @Override // B1.z
        public void g(boolean z10) {
            this.f48841a.g(z10);
        }

        @Override // B1.C
        public C1276u h(int i10) {
            return this.f48842b.c(this.f48841a.i(i10));
        }

        public int hashCode() {
            return ((527 + this.f48842b.hashCode()) * 31) + this.f48841a.hashCode();
        }

        @Override // B1.C
        public int i(int i10) {
            return this.f48841a.i(i10);
        }

        @Override // B1.z
        public int j(long j10, List<? extends m> list) {
            return this.f48841a.j(j10, list);
        }

        @Override // B1.z
        public boolean k(long j10, e eVar, List<? extends m> list) {
            return this.f48841a.k(j10, eVar, list);
        }

        @Override // B1.z
        public int l() {
            return this.f48841a.l();
        }

        @Override // B1.C
        public int length() {
            return this.f48841a.length();
        }

        @Override // B1.z
        public C1276u m() {
            return this.f48842b.c(this.f48841a.l());
        }

        @Override // B1.z
        public int n() {
            return this.f48841a.n();
        }

        @Override // B1.z
        public boolean o(int i10, long j10) {
            return this.f48841a.o(i10, j10);
        }

        @Override // B1.z
        public void p(float f10) {
            this.f48841a.p(f10);
        }

        @Override // B1.z
        public Object q() {
            return this.f48841a.q();
        }

        @Override // B1.z
        public void r() {
            this.f48841a.r();
        }

        @Override // B1.z
        public void s() {
            this.f48841a.s();
        }

        @Override // B1.C
        public int t(int i10) {
            return this.f48841a.t(i10);
        }
    }

    public N(InterfaceC3270j interfaceC3270j, long[] jArr, C... cArr) {
        this.f48836v = interfaceC3270j;
        this.f48834q = cArr;
        this.f48833B = interfaceC3270j.b();
        for (int i10 = 0; i10 < cArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f48834q[i10] = new i0(cArr[i10], j10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List p(C c10) {
        return c10.t().c();
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        C[] cArr = this.f48832A;
        return (cArr.length > 0 ? cArr[0] : this.f48834q[0]).b(j10, wVar);
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        if (this.f48837w.isEmpty()) {
            return this.f48833B.c(x10);
        }
        int size = this.f48837w.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f48837w.get(i10).c(x10);
        }
        return false;
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return this.f48833B.d();
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f48833B.f();
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f48833B.h(j10);
    }

    @Override // x1.C.a
    public void i(C c10) {
        this.f48837w.remove(c10);
        if (!this.f48837w.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (C c11 : this.f48834q) {
            i10 += c11.t().f49115a;
        }
        a0[] a0VarArr = new a0[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C[] cArr = this.f48834q;
            if (i11 >= cArr.length) {
                this.f48840z = new m0(a0VarArr);
                ((C.a) C1774a.f(this.f48839y)).i(this);
                return;
            }
            m0 m0VarT = cArr[i11].t();
            int i13 = m0VarT.f49115a;
            int i14 = 0;
            while (i14 < i13) {
                a0 a0VarB = m0VarT.b(i14);
                C1276u[] c1276uArr = new C1276u[a0VarB.f12075a];
                for (int i15 = 0; i15 < a0VarB.f12075a; i15++) {
                    C1276u c1276uC = a0VarB.c(i15);
                    C1276u.b bVarA = c1276uC.a();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(":");
                    String str = c1276uC.f12324a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    c1276uArr[i15] = bVarA.a0(sb2.toString()).K();
                }
                a0 a0Var = new a0(i11 + ":" + a0VarB.f12076b, c1276uArr);
                this.f48838x.put(a0Var, a0VarB);
                a0VarArr[i12] = a0Var;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // p356x1.C
    public void k() {
        for (C c10 : this.f48834q) {
            c10.k();
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f48833B.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f48839y = aVar;
        Collections.addAll(this.f48837w, this.f48834q);
        for (C c10 : this.f48834q) {
            c10.m(this, j10);
        }
    }

    @Override // p356x1.C
    public long n(long j10) {
        long jN = this.f48832A[0].n(j10);
        int i10 = 1;
        while (true) {
            C[] cArr = this.f48832A;
            if (i10 >= cArr.length) {
                return jN;
            }
            if (cArr[i10].n(jN) != jN) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    public C o(int i10) {
        C c10 = this.f48834q[i10];
        return c10 instanceof i0 ? ((i0) c10).a() : c10;
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) C1774a.f(this.f48839y)).g(this);
    }

    @Override // p356x1.C
    public long r() {
        long j10 = -9223372036854775807L;
        for (C c10 : this.f48832A) {
            long jR = c10.r();
            if (jR == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && c10.n(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (C c11 : this.f48832A) {
                    if (c11 == c10) {
                        break;
                    }
                    if (c11.n(jR) != jR) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jR;
            } else if (jR != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        Integer num;
        int[] iArr = new int[zVarArr.length];
        int[] iArr2 = new int[zVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            num = null;
            if (i11 >= zVarArr.length) {
                break;
            }
            b0 b0Var = b0VarArr[i11];
            num = b0Var != null ? this.f48835u.get(b0Var) : null;
            iArr[i11] = num == null ? -1 : num.intValue();
            z zVar = zVarArr[i11];
            if (zVar != null) {
                String str = zVar.e().f12076b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        this.f48835u.clear();
        int length = zVarArr.length;
        b0[] b0VarArr2 = new b0[length];
        b0[] b0VarArr3 = new b0[zVarArr.length];
        Object[] objArr = new z[zVarArr.length];
        ArrayList arrayList = new ArrayList(this.f48834q.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f48834q.length) {
            for (int i13 = i10; i13 < zVarArr.length; i13++) {
                b0VarArr3[i13] = iArr[i13] == i12 ? b0VarArr[i13] : num;
                if (iArr2[i13] == i12) {
                    z zVar2 = (z) C1774a.f(zVarArr[i13]);
                    objArr[i13] = new a(zVar2, (a0) C1774a.f(this.f48838x.get(zVar2.e())));
                } else {
                    objArr[i13] = num;
                }
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jS = this.f48834q[i12].s(objArr, zArr, b0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jS;
            } else if (jS != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < zVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    b0 b0Var2 = (b0) C1774a.f(b0VarArr3[i15]);
                    b0VarArr2[i15] = b0VarArr3[i15];
                    this.f48835u.put(b0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    C1774a.h(b0VarArr3[i15] == 0);
                }
            }
            if (z10) {
                arrayList2.add(this.f48834q[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            i10 = 0;
            num = null;
        }
        int i16 = i10;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(b0VarArr2, i16, b0VarArr, i16, length);
        this.f48832A = (C[]) arrayList3.toArray(new C[i16]);
        this.f48833B = this.f48836v.a(arrayList3, G.k(arrayList3, new f() { // from class: x1.M
            @Override // S8.f
            public final Object apply(Object obj) {
                return N.p((C) obj);
            }
        }));
        return j11;
    }

    @Override // p356x1.C
    public m0 t() {
        return (m0) C1774a.f(this.f48840z);
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        for (C c10 : this.f48832A) {
            c10.u(j10, z10);
        }
    }
}
