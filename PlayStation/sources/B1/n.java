package B1;

import T8.AbstractC1085p;
import T8.AbstractC1093y;
import T8.Q;
import Z0.C1259c;
import Z0.C1276u;
import Z0.Y;
import Z0.a0;
import Z0.b0;
import Z0.d0;
import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.exoplayer.u0;
import androidx.media3.exoplayer.v0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import p037c1.C1774a;
import p037c1.C1777d;
import p037c1.S;
import p356x1.m0;

/* JADX INFO: compiled from: DefaultTrackSelector.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends B implements v0.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Q<Integer> f778k = Q.b(new Comparator() { // from class: B1.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n.U((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z.b f781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C1259c f785j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class b extends i<b> implements Comparable<b> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final e f786A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final boolean f787B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final int f788C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final int f789D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final int f790E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final boolean f791F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private final boolean f792G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final int f793H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final int f794I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private final boolean f795J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private final int f796K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private final int f797L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private final int f798M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private final int f799N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private final boolean f800O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private final boolean f801P;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f802x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f803y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final String f804z;

        public b(int i10, a0 a0Var, int i11, e eVar, int i12, boolean z10, S8.o<C1276u> oVar, int i13) {
            int i14;
            int I10;
            int I11;
            super(i10, a0Var, i11);
            this.f786A = eVar;
            int i15 = eVar.f839s0 ? 24 : 16;
            this.f791F = eVar.f835o0 && (i13 & i15) != 0;
            this.f804z = n.Z(this.f888w.f12327d);
            this.f787B = v0.o(i12, false);
            int i16 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i16 >= eVar.f12150n.size()) {
                    I10 = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    I10 = n.I(this.f888w, eVar.f12150n.get(i16), false);
                    if (I10 > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f789D = i16;
            this.f788C = I10;
            this.f790E = n.M(this.f888w.f12329f, eVar.f12151o);
            C1276u c1276u = this.f888w;
            int i17 = c1276u.f12329f;
            this.f792G = i17 == 0 || (i17 & 1) != 0;
            this.f795J = (c1276u.f12328e & 1) != 0;
            int i18 = c1276u.f12313B;
            this.f796K = i18;
            this.f797L = c1276u.f12314C;
            int i19 = c1276u.f12332i;
            this.f798M = i19;
            this.f803y = (i19 == -1 || i19 <= eVar.f12153q) && (i18 == -1 || i18 <= eVar.f12152p) && oVar.apply(c1276u);
            String[] strArrW0 = S.w0();
            int i20 = 0;
            while (true) {
                if (i20 >= strArrW0.length) {
                    I11 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    I11 = n.I(this.f888w, strArrW0[i20], false);
                    if (I11 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f793H = i20;
            this.f794I = I11;
            for (int i21 = 0; i21 < eVar.f12154r.size(); i21++) {
                String str = this.f888w.f12337n;
                if (str != null && str.equals(eVar.f12154r.get(i21))) {
                    i14 = i21;
                    break;
                }
            }
            this.f799N = i14;
            this.f800O = v0.l(i12) == 128;
            this.f801P = v0.s(i12) == 64;
            this.f802x = j(i12, z10, i15);
        }

        public static int e(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static AbstractC1093y<b> h(int i10, a0 a0Var, e eVar, int[] iArr, boolean z10, S8.o<C1276u> oVar, int i11) {
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            for (int i12 = 0; i12 < a0Var.f12075a; i12++) {
                aVarS.a(new b(i10, a0Var, i12, eVar, iArr[i12], z10, oVar, i11));
            }
            return aVarS.k();
        }

        private int j(int i10, boolean z10, int i11) {
            if (!v0.o(i10, this.f786A.f841u0)) {
                return 0;
            }
            if (!this.f803y && !this.f786A.f834n0) {
                return 0;
            }
            e eVar = this.f786A;
            if (eVar.f12155s.f12167a == 2 && !n.a0(eVar, i10, this.f888w)) {
                return 0;
            }
            if (v0.o(i10, false) && this.f803y && this.f888w.f12332i != -1) {
                e eVar2 = this.f786A;
                if (!eVar2.f12162z && !eVar2.f12161y && ((eVar2.f843w0 || !z10) && eVar2.f12155s.f12167a != 2 && (i10 & i11) != 0)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // B1.n.i
        public int b() {
            return this.f802x;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            Q qG = (this.f803y && this.f787B) ? n.f778k : n.f778k.g();
            AbstractC1085p abstractC1085pF = AbstractC1085p.j().g(this.f787B, bVar.f787B).f(Integer.valueOf(this.f789D), Integer.valueOf(bVar.f789D), Q.d().g()).d(this.f788C, bVar.f788C).d(this.f790E, bVar.f790E).g(this.f795J, bVar.f795J).g(this.f792G, bVar.f792G).f(Integer.valueOf(this.f793H), Integer.valueOf(bVar.f793H), Q.d().g()).d(this.f794I, bVar.f794I).g(this.f803y, bVar.f803y).f(Integer.valueOf(this.f799N), Integer.valueOf(bVar.f799N), Q.d().g());
            if (this.f786A.f12161y) {
                abstractC1085pF = abstractC1085pF.f(Integer.valueOf(this.f798M), Integer.valueOf(bVar.f798M), n.f778k.g());
            }
            AbstractC1085p abstractC1085pF2 = abstractC1085pF.g(this.f800O, bVar.f800O).g(this.f801P, bVar.f801P).f(Integer.valueOf(this.f796K), Integer.valueOf(bVar.f796K), qG).f(Integer.valueOf(this.f797L), Integer.valueOf(bVar.f797L), qG);
            if (S.f(this.f804z, bVar.f804z)) {
                abstractC1085pF2 = abstractC1085pF2.f(Integer.valueOf(this.f798M), Integer.valueOf(bVar.f798M), qG);
            }
            return abstractC1085pF2.i();
        }

        @Override // B1.n.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean d(b bVar) {
            int i10;
            String str;
            int i11;
            if ((this.f786A.f837q0 || ((i11 = this.f888w.f12313B) != -1 && i11 == bVar.f888w.f12313B)) && (this.f791F || ((str = this.f888w.f12337n) != null && TextUtils.equals(str, bVar.f888w.f12337n)))) {
                e eVar = this.f786A;
                if ((eVar.f836p0 || ((i10 = this.f888w.f12314C) != -1 && i10 == bVar.f888w.f12314C)) && (eVar.f838r0 || (this.f800O == bVar.f800O && this.f801P == bVar.f801P))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class c extends i<c> implements Comparable<c> {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f805x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f806y;

        public c(int i10, a0 a0Var, int i11, e eVar, int i12) {
            super(i10, a0Var, i11);
            this.f805x = v0.o(i12, eVar.f841u0) ? 1 : 0;
            this.f806y = this.f888w.f();
        }

        public static int e(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static AbstractC1093y<c> h(int i10, a0 a0Var, e eVar, int[] iArr) {
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            for (int i11 = 0; i11 < a0Var.f12075a; i11++) {
                aVarS.a(new c(i10, a0Var, i11, eVar, iArr[i11]));
            }
            return aVarS.k();
        }

        @Override // B1.n.i
        public int b() {
            return this.f805x;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f806y, cVar.f806y);
        }

        @Override // B1.n.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean d(c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f807q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f808u;

        public d(C1276u c1276u, int i10) {
            this.f807q = (c1276u.f12328e & 1) != 0;
            this.f808u = v0.o(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return AbstractC1085p.j().g(this.f808u, dVar.f808u).g(this.f807q, dVar.f807q).i();
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class e extends d0 {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public static final e f809A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        @Deprecated
        public static final e f810B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        private static final String f811C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        private static final String f812D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        private static final String f813E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        private static final String f814F0;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        private static final String f815G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        private static final String f816H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        private static final String f817I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        private static final String f818J0;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        private static final String f819K0;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        private static final String f820L0;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        private static final String f821M0;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        private static final String f822N0;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        private static final String f823O0;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        private static final String f824P0;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        private static final String f825Q0;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        private static final String f826R0;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        private static final String f827S0;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        private static final String f828T0;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        private static final String f829U0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final boolean f830j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public final boolean f831k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public final boolean f832l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final boolean f833m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f834n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final boolean f835o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f836p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final boolean f837q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final boolean f838r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final boolean f839s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final boolean f840t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final boolean f841u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final boolean f842v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f843w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f844x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private final SparseArray<Map<m0, f>> f845y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private final SparseBooleanArray f846z0;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public static final class a extends d0.c {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private boolean f847C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private boolean f848D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private boolean f849E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private boolean f850F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private boolean f851G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            private boolean f852H;

            /* JADX INFO: renamed from: I, reason: collision with root package name */
            private boolean f853I;

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            private boolean f854J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            private boolean f855K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            private boolean f856L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            private boolean f857M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            private boolean f858N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            private boolean f859O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            private boolean f860P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            private boolean f861Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            private final SparseArray<Map<m0, f>> f862R;

            /* JADX INFO: renamed from: S, reason: collision with root package name */
            private final SparseBooleanArray f863S;

            private static SparseArray<Map<m0, f>> j0(SparseArray<Map<m0, f>> sparseArray) {
                SparseArray<Map<m0, f>> sparseArray2 = new SparseArray<>();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap(sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void k0() {
                this.f847C = true;
                this.f848D = false;
                this.f849E = true;
                this.f850F = false;
                this.f851G = true;
                this.f852H = false;
                this.f853I = false;
                this.f854J = false;
                this.f855K = false;
                this.f856L = true;
                this.f857M = true;
                this.f858N = true;
                this.f859O = false;
                this.f860P = true;
                this.f861Q = false;
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public a C(b0 b0Var) {
                super.C(b0Var);
                return this;
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public e D() {
                return new e(this);
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public a E() {
                super.E();
                return this;
            }

            public a i0(int i10) {
                super.F(i10);
                return this;
            }

            protected a l0(d0 d0Var) {
                super.J(d0Var);
                return this;
            }

            public a m0(boolean z10) {
                this.f851G = z10;
                return this;
            }

            public a n0(boolean z10) {
                this.f858N = z10;
                return this;
            }

            public a o0(boolean z10) {
                this.f847C = z10;
                return this;
            }

            public a p0(int i10) {
                super.K(i10);
                return this;
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public a L(Context context) {
                super.L(context);
                return this;
            }

            public a r0(int i10, boolean z10) {
                if (this.f863S.get(i10) == z10) {
                    return this;
                }
                if (z10) {
                    this.f863S.put(i10, true);
                } else {
                    this.f863S.delete(i10);
                }
                return this;
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public a M(int i10, int i11, boolean z10) {
                super.M(i10, i11, z10);
                return this;
            }

            @Override // Z0.d0.c
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public a N(Context context, boolean z10) {
                super.N(context, z10);
                return this;
            }

            @Deprecated
            public a() {
                this.f862R = new SparseArray<>();
                this.f863S = new SparseBooleanArray();
                k0();
            }

            public a(Context context) {
                super(context);
                this.f862R = new SparseArray<>();
                this.f863S = new SparseBooleanArray();
                k0();
            }

            private a(e eVar) {
                super(eVar);
                this.f847C = eVar.f830j0;
                this.f848D = eVar.f831k0;
                this.f849E = eVar.f832l0;
                this.f850F = eVar.f833m0;
                this.f851G = eVar.f834n0;
                this.f852H = eVar.f835o0;
                this.f853I = eVar.f836p0;
                this.f854J = eVar.f837q0;
                this.f855K = eVar.f838r0;
                this.f856L = eVar.f839s0;
                this.f857M = eVar.f840t0;
                this.f858N = eVar.f841u0;
                this.f859O = eVar.f842v0;
                this.f860P = eVar.f843w0;
                this.f861Q = eVar.f844x0;
                this.f862R = j0(eVar.f845y0);
                this.f863S = eVar.f846z0.clone();
            }
        }

        static {
            e eVarD = new a().D();
            f809A0 = eVarD;
            f810B0 = eVarD;
            f811C0 = S.L0(1000);
            f812D0 = S.L0(1001);
            f813E0 = S.L0(1002);
            f814F0 = S.L0(1003);
            f815G0 = S.L0(1004);
            f816H0 = S.L0(1005);
            f817I0 = S.L0(1006);
            f818J0 = S.L0(1007);
            f819K0 = S.L0(1008);
            f820L0 = S.L0(1009);
            f821M0 = S.L0(1010);
            f822N0 = S.L0(1011);
            f823O0 = S.L0(1012);
            f824P0 = S.L0(1013);
            f825Q0 = S.L0(1014);
            f826R0 = S.L0(1015);
            f827S0 = S.L0(1016);
            f828T0 = S.L0(1017);
            f829U0 = S.L0(1018);
        }

        private static boolean K(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean L(SparseArray<Map<m0, f>> sparseArray, SparseArray<Map<m0, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !M(sparseArray.valueAt(i10), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean M(Map<m0, f> map, Map<m0, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<m0, f> entry : map.entrySet()) {
                m0 key = entry.getKey();
                if (!map2.containsKey(key) || !S.f(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static e O(Context context) {
            return new a(context).D();
        }

        private static int[] P(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        private static void T(Bundle bundle, SparseArray<Map<m0, f>> sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry<m0, f> entry : sparseArray.valueAt(i10).entrySet()) {
                    f value = entry.getValue();
                    if (value != null) {
                        sparseArray2.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(f821M0, W8.f.m(arrayList));
                bundle.putParcelableArrayList(f822N0, C1777d.h(arrayList2, new S8.f() { // from class: B1.o
                    @Override // S8.f
                    public final Object apply(Object obj) {
                        return ((m0) obj).f();
                    }
                }));
                bundle.putSparseParcelableArray(f823O0, C1777d.j(sparseArray2, new S8.f() { // from class: B1.p
                    @Override // S8.f
                    public final Object apply(Object obj) {
                        return ((n.f) obj).a();
                    }
                }));
            }
        }

        @Override // Z0.d0
        public Bundle H() {
            Bundle bundleH = super.H();
            bundleH.putBoolean(f811C0, this.f830j0);
            bundleH.putBoolean(f812D0, this.f831k0);
            bundleH.putBoolean(f813E0, this.f832l0);
            bundleH.putBoolean(f825Q0, this.f833m0);
            bundleH.putBoolean(f814F0, this.f834n0);
            bundleH.putBoolean(f815G0, this.f835o0);
            bundleH.putBoolean(f816H0, this.f836p0);
            bundleH.putBoolean(f817I0, this.f837q0);
            bundleH.putBoolean(f826R0, this.f838r0);
            bundleH.putBoolean(f829U0, this.f839s0);
            bundleH.putBoolean(f827S0, this.f840t0);
            bundleH.putBoolean(f818J0, this.f841u0);
            bundleH.putBoolean(f819K0, this.f842v0);
            bundleH.putBoolean(f820L0, this.f843w0);
            bundleH.putBoolean(f828T0, this.f844x0);
            T(bundleH, this.f845y0);
            bundleH.putIntArray(f824P0, P(this.f846z0));
            return bundleH;
        }

        @Override // Z0.d0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public a F() {
            return new a();
        }

        public boolean Q(int i10) {
            return this.f846z0.get(i10);
        }

        @Deprecated
        public f R(int i10, m0 m0Var) {
            Map<m0, f> map = this.f845y0.get(i10);
            if (map != null) {
                return map.get(m0Var);
            }
            return null;
        }

        @Deprecated
        public boolean S(int i10, m0 m0Var) {
            Map<m0, f> map = this.f845y0.get(i10);
            return map != null && map.containsKey(m0Var);
        }

        @Override // Z0.d0
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return super.equals(eVar) && this.f830j0 == eVar.f830j0 && this.f831k0 == eVar.f831k0 && this.f832l0 == eVar.f832l0 && this.f833m0 == eVar.f833m0 && this.f834n0 == eVar.f834n0 && this.f835o0 == eVar.f835o0 && this.f836p0 == eVar.f836p0 && this.f837q0 == eVar.f837q0 && this.f838r0 == eVar.f838r0 && this.f839s0 == eVar.f839s0 && this.f840t0 == eVar.f840t0 && this.f841u0 == eVar.f841u0 && this.f842v0 == eVar.f842v0 && this.f843w0 == eVar.f843w0 && this.f844x0 == eVar.f844x0 && K(this.f846z0, eVar.f846z0) && L(this.f845y0, eVar.f845y0);
        }

        @Override // Z0.d0
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f830j0 ? 1 : 0)) * 31) + (this.f831k0 ? 1 : 0)) * 31) + (this.f832l0 ? 1 : 0)) * 31) + (this.f833m0 ? 1 : 0)) * 31) + (this.f834n0 ? 1 : 0)) * 31) + (this.f835o0 ? 1 : 0)) * 31) + (this.f836p0 ? 1 : 0)) * 31) + (this.f837q0 ? 1 : 0)) * 31) + (this.f838r0 ? 1 : 0)) * 31) + (this.f839s0 ? 1 : 0)) * 31) + (this.f840t0 ? 1 : 0)) * 31) + (this.f841u0 ? 1 : 0)) * 31) + (this.f842v0 ? 1 : 0)) * 31) + (this.f843w0 ? 1 : 0)) * 31) + (this.f844x0 ? 1 : 0);
        }

        private e(a aVar) {
            super(aVar);
            this.f830j0 = aVar.f847C;
            this.f831k0 = aVar.f848D;
            this.f832l0 = aVar.f849E;
            this.f833m0 = aVar.f850F;
            this.f834n0 = aVar.f851G;
            this.f835o0 = aVar.f852H;
            this.f836p0 = aVar.f853I;
            this.f837q0 = aVar.f854J;
            this.f838r0 = aVar.f855K;
            this.f839s0 = aVar.f856L;
            this.f840t0 = aVar.f857M;
            this.f841u0 = aVar.f858N;
            this.f842v0 = aVar.f859O;
            this.f843w0 = aVar.f860P;
            this.f844x0 = aVar.f861Q;
            this.f845y0 = aVar.f862R;
            this.f846z0 = aVar.f863S;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f864d = S.L0(0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f865e = S.L0(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f866f = S.L0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f869c;

        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putInt(f864d, this.f867a);
            bundle.putIntArray(f865e, this.f868b);
            bundle.putInt(f866f, this.f869c);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f867a == fVar.f867a && Arrays.equals(this.f868b, fVar.f868b) && this.f869c == fVar.f869c;
        }

        public int hashCode() {
            return (((this.f867a * 31) + Arrays.hashCode(this.f868b)) * 31) + this.f869c;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Spatializer$OnSpatializerStateChangedListener f873d;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f874a;

            a(n nVar) {
                this.f874a = nVar;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f874a.X();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f874a.X();
            }
        }

        private g(Spatializer spatializer) {
            this.f870a = spatializer;
            this.f871b = spatializer.getImmersiveAudioLevel() != 0;
        }

        public static g g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new g(audioManager.getSpatializer());
        }

        public boolean a(C1259c c1259c, C1276u c1276u) {
            int iR = S.R(("audio/eac3-joc".equals(c1276u.f12337n) && c1276u.f12313B == 16) ? 12 : c1276u.f12313B);
            if (iR == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iR);
            int i10 = c1276u.f12314C;
            if (i10 != -1) {
                channelMask.setSampleRate(i10);
            }
            return this.f870a.canBeSpatialized(c1259c.b().f12096a, channelMask.build());
        }

        public void b(n nVar, Looper looper) {
            if (this.f873d == null && this.f872c == null) {
                this.f873d = new a(nVar);
                Handler handler = new Handler(looper);
                this.f872c = handler;
                Spatializer spatializer = this.f870a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new M0.a(handler), this.f873d);
            }
        }

        public boolean c() {
            return this.f870a.isAvailable();
        }

        public boolean d() {
            return this.f870a.isEnabled();
        }

        public boolean e() {
            return this.f871b;
        }

        public void f() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f873d;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f872c == null) {
                return;
            }
            this.f870a.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) S.l(this.f872c)).removeCallbacksAndMessages(null);
            this.f872c = null;
            this.f873d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class h extends i<h> implements Comparable<h> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final boolean f876A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final int f877B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final int f878C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final int f879D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final int f880E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final boolean f881F;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f882x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f883y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final boolean f884z;

        public h(int i10, a0 a0Var, int i11, e eVar, int i12, String str) {
            int I10;
            super(i10, a0Var, i11);
            int i13 = 0;
            this.f883y = v0.o(i12, false);
            int i14 = this.f888w.f12328e & (~eVar.f12158v);
            this.f884z = (i14 & 1) != 0;
            this.f876A = (i14 & 2) != 0;
            AbstractC1093y<String> abstractC1093yA = eVar.f12156t.isEmpty() ? AbstractC1093y.A("") : eVar.f12156t;
            int i15 = 0;
            while (true) {
                if (i15 >= abstractC1093yA.size()) {
                    i15 = Integer.MAX_VALUE;
                    I10 = 0;
                    break;
                } else {
                    I10 = n.I(this.f888w, abstractC1093yA.get(i15), eVar.f12159w);
                    if (I10 > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f877B = i15;
            this.f878C = I10;
            int iM = n.M(this.f888w.f12329f, eVar.f12157u);
            this.f879D = iM;
            this.f881F = (this.f888w.f12329f & 1088) != 0;
            int I11 = n.I(this.f888w, str, n.Z(str) == null);
            this.f880E = I11;
            boolean z10 = I10 > 0 || (eVar.f12156t.isEmpty() && iM > 0) || this.f884z || (this.f876A && I11 > 0);
            if (v0.o(i12, eVar.f841u0) && z10) {
                i13 = 1;
            }
            this.f882x = i13;
        }

        public static int e(List<h> list, List<h> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static AbstractC1093y<h> h(int i10, a0 a0Var, e eVar, int[] iArr, String str) {
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            for (int i11 = 0; i11 < a0Var.f12075a; i11++) {
                aVarS.a(new h(i10, a0Var, i11, eVar, iArr[i11], str));
            }
            return aVarS.k();
        }

        @Override // B1.n.i
        public int b() {
            return this.f882x;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC1085p abstractC1085pD = AbstractC1085p.j().g(this.f883y, hVar.f883y).f(Integer.valueOf(this.f877B), Integer.valueOf(hVar.f877B), Q.d().g()).d(this.f878C, hVar.f878C).d(this.f879D, hVar.f879D).g(this.f884z, hVar.f884z).f(Boolean.valueOf(this.f876A), Boolean.valueOf(hVar.f876A), this.f878C == 0 ? Q.d() : Q.d().g()).d(this.f880E, hVar.f880E);
            if (this.f879D == 0) {
                abstractC1085pD = abstractC1085pD.h(this.f881F, hVar.f881F);
            }
            return abstractC1085pD.i();
        }

        @Override // B1.n.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean d(h hVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static abstract class i<T extends i<T>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f885q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final a0 f886u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f887v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final C1276u f888w;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public interface a<T extends i<T>> {
            List<T> a(int i10, a0 a0Var, int[] iArr);
        }

        public i(int i10, a0 a0Var, int i11) {
            this.f885q = i10;
            this.f886u = a0Var;
            this.f887v = i11;
            this.f888w = a0Var.c(i11);
        }

        public abstract int b();

        public abstract boolean d(T t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class j extends i<j> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final boolean f889A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final boolean f890B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final int f891C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final int f892D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final int f893E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final int f894F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private final boolean f895G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final boolean f896H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final int f897I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private final boolean f898J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private final boolean f899K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private final int f900L;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f901x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final e f902y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final boolean f903z;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public j(int i10, a0 a0Var, int i11, e eVar, int i12, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            C1276u c1276u;
            int i14;
            int i15;
            int i16;
            C1276u c1276u2;
            int i17;
            int i18;
            int i19;
            super(i10, a0Var, i11);
            this.f902y = eVar;
            int i20 = eVar.f832l0 ? 24 : 16;
            this.f896H = eVar.f831k0 && (i13 & i20) != 0;
            if (!z10 || (((i17 = (c1276u2 = this.f888w).f12343t) != -1 && i17 > eVar.f12137a) || ((i18 = c1276u2.f12344u) != -1 && i18 > eVar.f12138b))) {
                z11 = false;
            } else {
                float f10 = c1276u2.f12345v;
                if ((f10 == -1.0f || f10 <= eVar.f12139c) && ((i19 = c1276u2.f12332i) == -1 || i19 <= eVar.f12140d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f901x = z11;
            if (!z10 || (((i14 = (c1276u = this.f888w).f12343t) != -1 && i14 < eVar.f12141e) || ((i15 = c1276u.f12344u) != -1 && i15 < eVar.f12142f))) {
                z12 = false;
            } else {
                float f11 = c1276u.f12345v;
                if ((f11 == -1.0f || f11 >= eVar.f12143g) && ((i16 = c1276u.f12332i) == -1 || i16 >= eVar.f12144h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f903z = z12;
            this.f889A = v0.o(i12, false);
            C1276u c1276u3 = this.f888w;
            float f12 = c1276u3.f12345v;
            this.f890B = f12 != -1.0f && f12 >= 10.0f;
            this.f891C = c1276u3.f12332i;
            this.f892D = c1276u3.f();
            this.f894F = n.M(this.f888w.f12329f, eVar.f12149m);
            int i21 = this.f888w.f12329f;
            this.f895G = i21 == 0 || (i21 & 1) != 0;
            int i22 = 0;
            while (true) {
                if (i22 >= eVar.f12148l.size()) {
                    i22 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f888w.f12337n;
                if (str != null && str.equals(eVar.f12148l.get(i22))) {
                    break;
                } else {
                    i22++;
                }
            }
            this.f893E = i22;
            this.f898J = v0.l(i12) == 128;
            this.f899K = v0.s(i12) == 64;
            this.f900L = n.N(this.f888w.f12337n);
            this.f897I = m(i12, i20);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int h(j jVar, j jVar2) {
            AbstractC1085p abstractC1085pG = AbstractC1085p.j().g(jVar.f889A, jVar2.f889A).d(jVar.f894F, jVar2.f894F).g(jVar.f895G, jVar2.f895G).g(jVar.f890B, jVar2.f890B).g(jVar.f901x, jVar2.f901x).g(jVar.f903z, jVar2.f903z).f(Integer.valueOf(jVar.f893E), Integer.valueOf(jVar2.f893E), Q.d().g()).g(jVar.f898J, jVar2.f898J).g(jVar.f899K, jVar2.f899K);
            if (jVar.f898J && jVar.f899K) {
                abstractC1085pG = abstractC1085pG.d(jVar.f900L, jVar2.f900L);
            }
            return abstractC1085pG.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int j(j jVar, j jVar2) {
            Q qG = (jVar.f901x && jVar.f889A) ? n.f778k : n.f778k.g();
            AbstractC1085p abstractC1085pJ = AbstractC1085p.j();
            if (jVar.f902y.f12161y) {
                abstractC1085pJ = abstractC1085pJ.f(Integer.valueOf(jVar.f891C), Integer.valueOf(jVar2.f891C), n.f778k.g());
            }
            return abstractC1085pJ.f(Integer.valueOf(jVar.f892D), Integer.valueOf(jVar2.f892D), qG).f(Integer.valueOf(jVar.f891C), Integer.valueOf(jVar2.f891C), qG).i();
        }

        public static int k(List<j> list, List<j> list2) {
            return AbstractC1085p.j().f((j) Collections.max(list, new Comparator() { // from class: B1.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.h((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: B1.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.h((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: B1.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.h((n.j) obj, (n.j) obj2);
                }
            }).d(list.size(), list2.size()).f((j) Collections.max(list, new Comparator() { // from class: B1.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: B1.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: B1.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }).i();
        }

        public static AbstractC1093y<j> l(int i10, a0 a0Var, e eVar, int[] iArr, int i11) {
            int iJ = n.J(a0Var, eVar.f12145i, eVar.f12146j, eVar.f12147k);
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            for (int i12 = 0; i12 < a0Var.f12075a; i12++) {
                int iF = a0Var.c(i12).f();
                aVarS.a(new j(i10, a0Var, i12, eVar, iArr[i12], i11, iJ == Integer.MAX_VALUE || (iF != -1 && iF <= iJ)));
            }
            return aVarS.k();
        }

        private int m(int i10, int i11) {
            if ((this.f888w.f12329f & 16384) != 0 || !v0.o(i10, this.f902y.f841u0)) {
                return 0;
            }
            if (!this.f901x && !this.f902y.f830j0) {
                return 0;
            }
            if (v0.o(i10, false) && this.f903z && this.f901x && this.f888w.f12332i != -1) {
                e eVar = this.f902y;
                if (!eVar.f12162z && !eVar.f12161y && (i10 & i11) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // B1.n.i
        public int b() {
            return this.f897I;
        }

        @Override // B1.n.i
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean d(j jVar) {
            return (this.f896H || S.f(this.f888w.f12337n, jVar.f888w.f12337n)) && (this.f902y.f833m0 || (this.f898J == jVar.f898J && this.f899K == jVar.f899K));
        }
    }

    public n(Context context) {
        this(context, new C0685a.b());
    }

    private static void E(B.a aVar, e eVar, z.a[] aVarArr) {
        int iD = aVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            m0 m0VarF = aVar.f(i10);
            if (eVar.S(i10, m0VarF)) {
                f fVarR = eVar.R(i10, m0VarF);
                aVarArr[i10] = (fVarR == null || fVarR.f868b.length == 0) ? null : new z.a(m0VarF.b(fVarR.f867a), fVarR.f868b, fVarR.f869c);
            }
        }
    }

    private static void F(B.a aVar, d0 d0Var, z.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < iD; i10++) {
            H(aVar.f(i10), d0Var, map);
        }
        H(aVar.h(), d0Var, map);
        for (int i11 = 0; i11 < iD; i11++) {
            b0 b0Var = (b0) map.get(Integer.valueOf(aVar.e(i11)));
            if (b0Var != null) {
                aVarArr[i11] = (b0Var.f12083b.isEmpty() || aVar.f(i11).d(b0Var.f12082a) == -1) ? null : new z.a(b0Var.f12082a, W8.f.m(b0Var.f12083b));
            }
        }
    }

    private static void H(m0 m0Var, d0 d0Var, Map<Integer, b0> map) {
        b0 b0Var;
        for (int i10 = 0; i10 < m0Var.f49115a; i10++) {
            b0 b0Var2 = d0Var.f12135A.get(m0Var.b(i10));
            if (b0Var2 != null && ((b0Var = map.get(Integer.valueOf(b0Var2.b()))) == null || (b0Var.f12083b.isEmpty() && !b0Var2.f12083b.isEmpty()))) {
                map.put(Integer.valueOf(b0Var2.b()), b0Var2);
            }
        }
    }

    protected static int I(C1276u c1276u, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c1276u.f12327d)) {
            return 4;
        }
        String strZ = Z(str);
        String strZ2 = Z(c1276u.f12327d);
        if (strZ2 == null || strZ == null) {
            return (z10 && strZ2 == null) ? 1 : 0;
        }
        if (strZ2.startsWith(strZ) || strZ.startsWith(strZ2)) {
            return 3;
        }
        return S.D1(strZ2, "-")[0].equals(S.D1(strZ, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int J(a0 a0Var, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < a0Var.f12075a; i14++) {
                C1276u c1276uC = a0Var.c(i14);
                int i15 = c1276uC.f12343t;
                if (i15 > 0 && (i12 = c1276uC.f12344u) > 0) {
                    Point pointK = K(z10, i10, i11, i15, i12);
                    int i16 = c1276uC.f12343t;
                    int i17 = c1276uC.f12344u;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointK.x * 0.98f)) && i17 >= ((int) (pointK.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    private static Point K(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, S.n(i15, i12)) : new Point(S.n(i14, i13), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int M(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int N(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(C1276u c1276u) {
        boolean z10;
        g gVar;
        g gVar2;
        synchronized (this.f779d) {
            try {
                if (this.f783h.f840t0 && !this.f782g && c1276u.f12313B > 2 && (!P(c1276u) || (S.f22447a >= 32 && (gVar2 = this.f784i) != null && gVar2.e()))) {
                    z10 = S.f22447a >= 32 && (gVar = this.f784i) != null && gVar.e() && this.f784i.c() && this.f784i.d() && this.f784i.a(this.f785j, c1276u);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    private static boolean P(C1276u c1276u) {
        String str = c1276u.f12337n;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List Q(e eVar, boolean z10, int[] iArr, int i10, a0 a0Var, int[] iArr2) {
        return b.h(i10, a0Var, eVar, iArr2, z10, new S8.o() { // from class: B1.m
            @Override // S8.o
            public final boolean apply(Object obj) {
                return this.f777q.O((C1276u) obj);
            }
        }, iArr[i10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List R(e eVar, int i10, a0 a0Var, int[] iArr) {
        return c.h(i10, a0Var, eVar, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List S(e eVar, String str, int i10, a0 a0Var, int[] iArr) {
        return h.h(i10, a0Var, eVar, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List T(e eVar, int[] iArr, int i10, a0 a0Var, int[] iArr2) {
        return j.l(i10, a0Var, eVar, iArr2, iArr[i10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int U(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    private static void V(e eVar, B.a aVar, int[][][] iArr, p146j1.u[] uVarArr, z[] zVarArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.d(); i12++) {
            int iE = aVar.e(i12);
            z zVar = zVarArr[i12];
            if (iE != 1 && zVar != null) {
                return;
            }
            if (iE == 1 && zVar != null && zVar.length() == 1) {
                if (a0(eVar, iArr[i12][aVar.f(i12).d(zVar.e())][zVar.i(0)], zVar.m())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = eVar.f12155s.f12168b ? 1 : 2;
            p146j1.u uVar = uVarArr[i10];
            if (uVar != null && uVar.f37515b) {
                z10 = true;
            }
            uVarArr[i10] = new p146j1.u(i13, z10);
        }
    }

    private static void W(B.a aVar, int[][][] iArr, p146j1.u[] uVarArr, z[] zVarArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= aVar.d()) {
                z10 = true;
                break;
            }
            int iE = aVar.e(i12);
            z zVar = zVarArr[i12];
            if ((iE == 1 || iE == 2) && zVar != null && b0(iArr[i12], aVar.f(i12), zVar)) {
                if (iE == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            p146j1.u uVar = new p146j1.u(0, true);
            uVarArr[i11] = uVar;
            uVarArr[i10] = uVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        boolean z10;
        g gVar;
        synchronized (this.f779d) {
            try {
                z10 = this.f783h.f840t0 && !this.f782g && S.f22447a >= 32 && (gVar = this.f784i) != null && gVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            f();
        }
    }

    private void Y(u0 u0Var) {
        boolean z10;
        synchronized (this.f779d) {
            z10 = this.f783h.f844x0;
        }
        if (z10) {
            g(u0Var);
        }
    }

    protected static String Z(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a0(e eVar, int i10, C1276u c1276u) {
        if (v0.K(i10) == 0) {
            return false;
        }
        if (eVar.f12155s.f12169c && (v0.K(i10) & 2048) == 0) {
            return false;
        }
        if (eVar.f12155s.f12168b) {
            return !(c1276u.f12316E != 0 || c1276u.f12317F != 0) || ((v0.K(i10) & 1024) != 0);
        }
        return true;
    }

    private static boolean b0(int[][] iArr, m0 m0Var, z zVar) {
        if (zVar == null) {
            return false;
        }
        int iD = m0Var.d(zVar.e());
        for (int i10 = 0; i10 < zVar.length(); i10++) {
            if (v0.u(iArr[iD][zVar.i(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private <T extends i<T>> Pair<z.a, Integer> h0(int i10, B.a aVar, int[][][] iArr, i.a<T> aVar2, Comparator<List<T>> comparator) {
        int i11;
        RandomAccess randomAccessA;
        ArrayList arrayList = new ArrayList();
        int iD = aVar.d();
        int i12 = 0;
        while (i12 < iD) {
            if (i10 == aVar.e(i12)) {
                m0 m0VarF = aVar.f(i12);
                for (int i13 = 0; i13 < m0VarF.f49115a; i13++) {
                    a0 a0VarB = m0VarF.b(i13);
                    List<T> listA = aVar2.a(i12, a0VarB, iArr[i12][i13]);
                    boolean[] zArr = new boolean[a0VarB.f12075a];
                    int i14 = 0;
                    while (i14 < a0VarB.f12075a) {
                        T t10 = listA.get(i14);
                        int iB = t10.b();
                        if (zArr[i14] || iB == 0) {
                            i11 = iD;
                        } else {
                            if (iB == 1) {
                                randomAccessA = AbstractC1093y.A(t10);
                                i11 = iD;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t10);
                                int i15 = i14 + 1;
                                while (i15 < a0VarB.f12075a) {
                                    T t11 = listA.get(i15);
                                    int i16 = iD;
                                    if (t11.b() == 2 && t10.d(t11)) {
                                        arrayList2.add(t11);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iD = i16;
                                }
                                i11 = iD;
                                randomAccessA = arrayList2;
                            }
                            arrayList.add(randomAccessA);
                        }
                        i14++;
                        iD = i11;
                    }
                }
            }
            i12++;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((i) list.get(i17)).f887v;
        }
        i iVar = (i) list.get(0);
        return Pair.create(new z.a(iVar.f886u, iArr2), Integer.valueOf(iVar.f885q));
    }

    private void k0(e eVar) {
        boolean zEquals;
        C1774a.f(eVar);
        synchronized (this.f779d) {
            zEquals = this.f783h.equals(eVar);
            this.f783h = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f840t0 && this.f780e == null) {
            p037c1.r.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public e.a G() {
        return c().F();
    }

    @Override // B1.F
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.f779d) {
            eVar = this.f783h;
        }
        return eVar;
    }

    @Override // androidx.media3.exoplayer.v0.a
    public void a(u0 u0Var) {
        Y(u0Var);
    }

    protected z.a[] c0(B.a aVar, int[][][] iArr, int[] iArr2, e eVar) {
        int iD = aVar.d();
        z.a[] aVarArr = new z.a[iD];
        Pair<z.a, Integer> pairI0 = i0(aVar, iArr, iArr2, eVar);
        String str = null;
        Pair<z.a, Integer> pairE0 = (eVar.f12160x || pairI0 == null) ? e0(aVar, iArr, eVar) : null;
        if (pairE0 != null) {
            aVarArr[((Integer) pairE0.second).intValue()] = (z.a) pairE0.first;
        } else if (pairI0 != null) {
            aVarArr[((Integer) pairI0.second).intValue()] = (z.a) pairI0.first;
        }
        Pair<z.a, Integer> pairD0 = d0(aVar, iArr, iArr2, eVar);
        if (pairD0 != null) {
            aVarArr[((Integer) pairD0.second).intValue()] = (z.a) pairD0.first;
        }
        if (pairD0 != null) {
            Object obj = pairD0.first;
            str = ((z.a) obj).f904a.c(((z.a) obj).f905b[0]).f12327d;
        }
        Pair<z.a, Integer> pairG0 = g0(aVar, iArr, eVar, str);
        if (pairG0 != null) {
            aVarArr[((Integer) pairG0.second).intValue()] = (z.a) pairG0.first;
        }
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                aVarArr[i10] = f0(iE, aVar.f(i10), iArr[i10], eVar);
            }
        }
        return aVarArr;
    }

    protected Pair<z.a, Integer> d0(B.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        final boolean z10 = false;
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            if (2 == aVar.e(i10) && aVar.f(i10).f49115a > 0) {
                z10 = true;
                break;
            }
        }
        return h0(1, aVar, iArr, new i.a() { // from class: B1.g
            @Override // B1.n.i.a
            public final List a(int i11, a0 a0Var, int[] iArr3) {
                return this.f769a.Q(eVar, z10, iArr2, i11, a0Var, iArr3);
            }
        }, new Comparator() { // from class: B1.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.b.e((List) obj, (List) obj2);
            }
        });
    }

    protected Pair<z.a, Integer> e0(B.a aVar, int[][][] iArr, final e eVar) {
        if (eVar.f12155s.f12167a == 2) {
            return null;
        }
        return h0(4, aVar, iArr, new i.a() { // from class: B1.e
            @Override // B1.n.i.a
            public final List a(int i10, a0 a0Var, int[] iArr2) {
                return n.R(eVar, i10, a0Var, iArr2);
            }
        }, new Comparator() { // from class: B1.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.c.e((List) obj, (List) obj2);
            }
        });
    }

    protected z.a f0(int i10, m0 m0Var, int[][] iArr, e eVar) {
        if (eVar.f12155s.f12167a == 2) {
            return null;
        }
        int i11 = 0;
        a0 a0Var = null;
        d dVar = null;
        for (int i12 = 0; i12 < m0Var.f49115a; i12++) {
            a0 a0VarB = m0Var.b(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < a0VarB.f12075a; i13++) {
                if (v0.o(iArr2[i13], eVar.f841u0)) {
                    d dVar2 = new d(a0VarB.c(i13), iArr2[i13]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        a0Var = a0VarB;
                        i11 = i13;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (a0Var == null) {
            return null;
        }
        return new z.a(a0Var, i11);
    }

    protected Pair<z.a, Integer> g0(B.a aVar, int[][][] iArr, final e eVar, final String str) {
        if (eVar.f12155s.f12167a == 2) {
            return null;
        }
        return h0(3, aVar, iArr, new i.a() { // from class: B1.k
            @Override // B1.n.i.a
            public final List a(int i10, a0 a0Var, int[] iArr2) {
                return n.S(eVar, str, i10, a0Var, iArr2);
            }
        }, new Comparator() { // from class: B1.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.h.e((List) obj, (List) obj2);
            }
        });
    }

    @Override // B1.F
    public boolean h() {
        return true;
    }

    protected Pair<z.a, Integer> i0(B.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        if (eVar.f12155s.f12167a == 2) {
            return null;
        }
        return h0(2, aVar, iArr, new i.a() { // from class: B1.i
            @Override // B1.n.i.a
            public final List a(int i10, a0 a0Var, int[] iArr3) {
                return n.T(eVar, iArr2, i10, a0Var, iArr3);
            }
        }, new Comparator() { // from class: B1.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.j.k((List) obj, (List) obj2);
            }
        });
    }

    @Override // B1.F
    public void j() {
        g gVar;
        synchronized (this.f779d) {
            try {
                if (S.f22447a >= 32 && (gVar = this.f784i) != null) {
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.j();
    }

    public void j0(e.a aVar) {
        k0(aVar.D());
    }

    @Override // B1.F
    public void l(C1259c c1259c) {
        boolean zEquals;
        synchronized (this.f779d) {
            zEquals = this.f785j.equals(c1259c);
            this.f785j = c1259c;
        }
        if (zEquals) {
            return;
        }
        X();
    }

    @Override // B1.F
    public void m(d0 d0Var) {
        if (d0Var instanceof e) {
            k0((e) d0Var);
        }
        k0(new e.a().l0(d0Var).D());
    }

    @Override // B1.B
    protected final Pair<p146j1.u[], z[]> r(B.a aVar, int[][][] iArr, int[] iArr2, x1.D.b bVar, Y y10) {
        e eVar;
        g gVar;
        synchronized (this.f779d) {
            try {
                eVar = this.f783h;
                if (eVar.f840t0 && S.f22447a >= 32 && (gVar = this.f784i) != null) {
                    gVar.b(this, (Looper) C1774a.j(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iD = aVar.d();
        z.a[] aVarArrC0 = c0(aVar, iArr, iArr2, eVar);
        F(aVar, eVar, aVarArrC0);
        E(aVar, eVar, aVarArrC0);
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (eVar.Q(i10) || eVar.f12136B.contains(Integer.valueOf(iE))) {
                aVarArrC0[i10] = null;
            }
        }
        z[] zVarArrA = this.f781f.a(aVarArrC0, b(), bVar, y10);
        p146j1.u[] uVarArr = new p146j1.u[iD];
        for (int i11 = 0; i11 < iD; i11++) {
            uVarArr[i11] = (eVar.Q(i11) || eVar.f12136B.contains(Integer.valueOf(aVar.e(i11))) || (aVar.e(i11) != -2 && zVarArrA[i11] == null)) ? null : p146j1.u.f37513c;
        }
        if (eVar.f842v0) {
            W(aVar, iArr, uVarArr, zVarArrA);
        }
        if (eVar.f12155s.f12167a != 0) {
            V(eVar, aVar, iArr, uVarArr, zVarArrA);
        }
        return Pair.create(uVarArr, zVarArrA);
    }

    public n(Context context, z.b bVar) {
        this(context, e.O(context), bVar);
    }

    public n(Context context, d0 d0Var, z.b bVar) {
        this(d0Var, bVar, context);
    }

    private n(d0 d0Var, z.b bVar, Context context) {
        this.f779d = new Object();
        this.f780e = context != null ? context.getApplicationContext() : null;
        this.f781f = bVar;
        if (d0Var instanceof e) {
            this.f783h = (e) d0Var;
        } else {
            this.f783h = (context == null ? e.f809A0 : e.O(context)).F().l0(d0Var).D();
        }
        this.f785j = C1259c.f12084g;
        boolean z10 = context != null && S.T0(context);
        this.f782g = z10;
        if (!z10 && context != null && S.f22447a >= 32) {
            this.f784i = g.g(context);
        }
        if (this.f783h.f840t0 && context == null) {
            p037c1.r.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // B1.F
    public v0.a d() {
        return this;
    }
}
