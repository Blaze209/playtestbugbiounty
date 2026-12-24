package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import p355x0.v;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f20248I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f20249J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    int[] f20250K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    View[] f20251L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final SparseIntArray f20252M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final SparseIntArray f20253N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    c f20254O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    final Rect f20255P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f20256Q;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f20259a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f20260b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20261c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20262d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (!this.f20262d) {
                return d(i10, i11);
            }
            int i12 = this.f20260b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iD = d(i10, i11);
            this.f20260b.put(i10, iD);
            return iD;
        }

        int c(int i10, int i11) {
            if (!this.f20261c) {
                return e(i10, i11);
            }
            int i12 = this.f20259a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iE = e(i10, i11);
            this.f20259a.put(i10, iE);
            return iE;
        }

        public int d(int i10, int i11) {
            int i12;
            int i13;
            int iC;
            int iA;
            if (!this.f20262d || (iA = a(this.f20260b, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                iC = 0;
            } else {
                i12 = this.f20260b.get(iA);
                i13 = iA + 1;
                iC = c(iA, i11) + f(iA);
                if (iC == i11) {
                    i12++;
                    iC = 0;
                }
            }
            int iF = f(i10);
            while (i13 < i10) {
                int iF2 = f(i13);
                iC += iF2;
                if (iC == i11) {
                    i12++;
                    iC = 0;
                } else if (iC > i11) {
                    i12++;
                    iC = iF2;
                }
                i13++;
            }
            return iC + iF > i11 ? i12 + 1 : i12;
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f20260b.clear();
        }

        public void h() {
            this.f20259a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20248I = false;
        this.f20249J = -1;
        this.f20252M = new SparseIntArray();
        this.f20253N = new SparseIntArray();
        this.f20254O = new a();
        this.f20255P = new Rect();
        e3(RecyclerView.p.m0(context, attributeSet, i10, i11).f20496b);
    }

    private void N2(RecyclerView.w wVar, RecyclerView.B b10, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f20251L[i11];
            b bVar = (b) view.getLayoutParams();
            int iA3 = a3(wVar, b10, l0(view));
            bVar.f20258f = iA3;
            bVar.f20257e = i14;
            i14 += iA3;
            i11 += i13;
        }
    }

    private void O2() {
        int iO = O();
        for (int i10 = 0; i10 < iO; i10++) {
            b bVar = (b) N(i10).getLayoutParams();
            int iA = bVar.a();
            this.f20252M.put(iA, bVar.f());
            this.f20253N.put(iA, bVar.e());
        }
    }

    private void P2(int i10) {
        this.f20250K = Q2(this.f20250K, this.f20249J, i10);
    }

    static int[] Q2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void R2() {
        this.f20252M.clear();
        this.f20253N.clear();
    }

    private int S2(RecyclerView.B b10) {
        if (O() != 0 && b10.b() != 0) {
            X1();
            boolean zR2 = r2();
            View viewB2 = b2(!zR2, true);
            View viewA2 = a2(!zR2, true);
            if (viewB2 != null && viewA2 != null) {
                int iB = this.f20254O.b(l0(viewB2), this.f20249J);
                int iB2 = this.f20254O.b(l0(viewA2), this.f20249J);
                int iMax = this.f20276x ? Math.max(0, ((this.f20254O.b(b10.b() - 1, this.f20249J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zR2) {
                    return Math.round((iMax * (Math.abs(this.f20273u.d(viewA2) - this.f20273u.g(viewB2)) / ((this.f20254O.b(l0(viewA2), this.f20249J) - this.f20254O.b(l0(viewB2), this.f20249J)) + 1))) + (this.f20273u.m() - this.f20273u.g(viewB2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int T2(RecyclerView.B b10) {
        if (O() != 0 && b10.b() != 0) {
            X1();
            View viewB2 = b2(!r2(), true);
            View viewA2 = a2(!r2(), true);
            if (viewB2 != null && viewA2 != null) {
                if (!r2()) {
                    return this.f20254O.b(b10.b() - 1, this.f20249J) + 1;
                }
                return (int) (((this.f20273u.d(viewA2) - this.f20273u.g(viewB2)) / ((this.f20254O.b(l0(viewA2), this.f20249J) - this.f20254O.b(l0(viewB2), this.f20249J)) + 1)) * (this.f20254O.b(b10.b() - 1, this.f20249J) + 1));
            }
        }
        return 0;
    }

    private void U2(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int iZ2 = Z2(wVar, b10, aVar.f20280b);
        if (z10) {
            while (iZ2 > 0) {
                int i11 = aVar.f20280b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f20280b = i12;
                iZ2 = Z2(wVar, b10, i12);
            }
            return;
        }
        int iB = b10.b() - 1;
        int i13 = aVar.f20280b;
        while (i13 < iB) {
            int i14 = i13 + 1;
            int iZ3 = Z2(wVar, b10, i14);
            if (iZ3 <= iZ2) {
                break;
            }
            i13 = i14;
            iZ2 = iZ3;
        }
        aVar.f20280b = i13;
    }

    private void V2() {
        View[] viewArr = this.f20251L;
        if (viewArr == null || viewArr.length != this.f20249J) {
            this.f20251L = new View[this.f20249J];
        }
    }

    private int Y2(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f20254O.b(i10, this.f20249J);
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f20254O.b(iF, this.f20249J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int Z2(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f20254O.c(i10, this.f20249J);
        }
        int i11 = this.f20253N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f20254O.c(iF, this.f20249J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int a3(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f20254O.f(i10);
        }
        int i11 = this.f20252M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f20254O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void b3(float f10, int i10) {
        P2(Math.max(Math.round(f10 * this.f20249J), i10));
    }

    private void c3(View view, int i10, boolean z10) {
        int iP;
        int iP2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f20500b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iW2 = W2(bVar.f20257e, bVar.f20258f);
        if (this.f20271s == 1) {
            iP2 = RecyclerView.p.P(iW2, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iP = RecyclerView.p.P(this.f20273u.n(), c0(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iP3 = RecyclerView.p.P(iW2, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iP4 = RecyclerView.p.P(this.f20273u.n(), t0(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iP = iP3;
            iP2 = iP4;
        }
        d3(view, iP2, iP, z10);
    }

    private void d3(View view, int i10, int i11, boolean z10) {
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z10 ? L1(view, i10, i11, qVar) : J1(view, i10, i11, qVar)) {
            view.measure(i10, i11);
        }
    }

    private void f3() {
        int iB0;
        int iK0;
        if (p2() == 1) {
            iB0 = s0() - j0();
            iK0 = i0();
        } else {
            iB0 = b0() - h0();
            iK0 = k0();
        }
        P2(iB0 - iK0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.B b10) {
        return this.f20256Q ? T2(b10) : super.A(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        f3();
        V2();
        return super.A1(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        f3();
        V2();
        return super.C1(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(Rect rect, int i10, int i11) {
        int iS;
        int iS2;
        if (this.f20250K == null) {
            super.G1(rect, i10, i11);
        }
        int iI0 = i0() + j0();
        int iK0 = k0() + h0();
        if (this.f20271s == 1) {
            iS2 = RecyclerView.p.s(i11, rect.height() + iK0, f0());
            int[] iArr = this.f20250K;
            iS = RecyclerView.p.s(i10, iArr[iArr.length - 1] + iI0, g0());
        } else {
            iS = RecyclerView.p.s(i10, rect.width() + iI0, g0());
            int[] iArr2 = this.f20250K;
            iS2 = RecyclerView.p.s(i11, iArr2[iArr2.length - 1] + iK0, f0());
        }
        F1(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return this.f20271s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q J(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View N0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.w r26, androidx.recyclerview.widget.RecyclerView.B r27) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.N0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$B):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f20266D == null && !this.f20248I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(RecyclerView.w wVar, RecyclerView.B b10, v vVar) {
        super.Q0(wVar, b10, vVar);
        vVar.k0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void R1(RecyclerView.B b10, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int iF = this.f20249J;
        for (int i10 = 0; i10 < this.f20249J && cVar.c(b10) && iF > 0; i10++) {
            int i11 = cVar.f20291d;
            cVar2.a(i11, Math.max(0, cVar.f20294g));
            iF -= this.f20254O.f(i11);
            cVar.f20291d += cVar.f20292e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int S(RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f20271s == 1) {
            return this.f20249J;
        }
        if (b10.b() < 1) {
            return 0;
        }
        return Y2(wVar, b10, b10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void T0(RecyclerView.w wVar, RecyclerView.B b10, View view, v vVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.S0(view, vVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iY2 = Y2(wVar, b10, bVar.a());
        if (this.f20271s == 0) {
            vVar.n0(v.f.b(bVar.e(), bVar.f(), iY2, 1, false, false));
        } else {
            vVar.n0(v.f.b(iY2, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        this.f20254O.h();
        this.f20254O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView) {
        this.f20254O.h();
        this.f20254O.g();
    }

    int W2(int i10, int i11) {
        if (this.f20271s != 1 || !q2()) {
            int[] iArr = this.f20250K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f20250K;
        int i12 = this.f20249J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f20254O.h();
        this.f20254O.g();
    }

    public int X2() {
        return this.f20249J;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        this.f20254O.h();
        this.f20254O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f20254O.h();
        this.f20254O.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        if (b10.e()) {
            O2();
        }
        super.b1(wVar, b10);
        R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        this.f20248I = false;
    }

    public void e3(int i10) {
        if (i10 == this.f20249J) {
            return;
        }
        this.f20248I = true;
        if (i10 >= 1) {
            this.f20249J = i10;
            this.f20254O.h();
            x1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View j2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10, boolean z11) {
        int i10;
        int iO;
        int iO2 = O();
        int i11 = 1;
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
        }
        int iB = b10.b();
        X1();
        int iM = this.f20273u.m();
        int i12 = this.f20273u.i();
        View view = null;
        View view2 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            if (iL0 >= 0 && iL0 < iB && Z2(wVar, b10, iL0) == 0) {
                if (((RecyclerView.q) viewN.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewN;
                    }
                } else {
                    if (this.f20273u.g(viewN) < i12 && this.f20273u.d(viewN) >= iM) {
                        return viewN;
                    }
                    if (view == null) {
                        view = viewN;
                    }
                }
            }
            iO += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int o0(RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f20271s == 0) {
            return this.f20249J;
        }
        if (b10.b() < 1) {
            return 0;
        }
        return Y2(wVar, b10, b10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void s2(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iF;
        int i15;
        int iF2;
        int iF3;
        int i16;
        int iP;
        int iP2;
        View viewD;
        int iL = this.f20273u.l();
        boolean z10 = iL != 1073741824;
        int i17 = O() > 0 ? this.f20250K[this.f20249J] : 0;
        if (z10) {
            f3();
        }
        boolean z11 = cVar.f20292e == 1;
        int iZ2 = this.f20249J;
        if (!z11) {
            iZ2 = Z2(wVar, b10, cVar.f20291d) + a3(wVar, b10, cVar.f20291d);
        }
        int i18 = 0;
        while (i18 < this.f20249J && cVar.c(b10) && iZ2 > 0) {
            int i19 = cVar.f20291d;
            int iA3 = a3(wVar, b10, i19);
            if (iA3 > this.f20249J) {
                throw new IllegalArgumentException("Item at position " + i19 + " requires " + iA3 + " spans but GridLayoutManager has only " + this.f20249J + " spans.");
            }
            iZ2 -= iA3;
            if (iZ2 < 0 || (viewD = cVar.d(wVar)) == null) {
                break;
            }
            this.f20251L[i18] = viewD;
            i18++;
        }
        if (i18 == 0) {
            bVar.f20285b = true;
            return;
        }
        N2(wVar, b10, i18, z11);
        float f10 = 0.0f;
        int i20 = 0;
        for (int i21 = 0; i21 < i18; i21++) {
            View view = this.f20251L[i21];
            if (cVar.f20299l == null) {
                if (z11) {
                    i(view);
                } else {
                    j(view, 0);
                }
            } else if (z11) {
                g(view);
            } else {
                h(view, 0);
            }
            o(view, this.f20255P);
            c3(view, iL, false);
            int iE = this.f20273u.e(view);
            if (iE > i20) {
                i20 = iE;
            }
            float f11 = (this.f20273u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f20258f;
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            b3(f10, i17);
            i20 = 0;
            for (int i22 = 0; i22 < i18; i22++) {
                View view2 = this.f20251L[i22];
                c3(view2, 1073741824, true);
                int iE2 = this.f20273u.e(view2);
                if (iE2 > i20) {
                    i20 = iE2;
                }
            }
        }
        for (int i23 = 0; i23 < i18; i23++) {
            View view3 = this.f20251L[i23];
            if (this.f20273u.e(view3) != i20) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f20500b;
                int i24 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i25 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iW2 = W2(bVar2.f20257e, bVar2.f20258f);
                if (this.f20271s == 1) {
                    iP2 = RecyclerView.p.P(iW2, 1073741824, i25, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iP = View.MeasureSpec.makeMeasureSpec(i20 - i24, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i20 - i25, 1073741824);
                    iP = RecyclerView.p.P(iW2, 1073741824, i24, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iP2 = iMakeMeasureSpec;
                }
                d3(view3, iP2, iP, true);
            }
        }
        bVar.f20284a = i20;
        if (this.f20271s == 1) {
            if (cVar.f20293f == -1) {
                iF = cVar.f20289b;
                i16 = iF - i20;
            } else {
                i16 = cVar.f20289b;
                iF = i16 + i20;
            }
            i13 = i16;
            i14 = 0;
            i12 = 0;
        } else {
            if (cVar.f20293f == -1) {
                i11 = cVar.f20289b;
                i10 = i11 - i20;
            } else {
                i10 = cVar.f20289b;
                i11 = i10 + i20;
            }
            i12 = i10;
            i13 = 0;
            i14 = i11;
            iF = 0;
        }
        int i26 = 0;
        while (i26 < i18) {
            View view4 = this.f20251L[i26];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f20271s == 1) {
                if (q2()) {
                    int iI0 = i0() + this.f20250K[this.f20249J - bVar3.f20257e];
                    iF2 = iI0;
                    iF3 = iI0 - this.f20273u.f(view4);
                } else {
                    int iI1 = i0() + this.f20250K[bVar3.f20257e];
                    iF3 = iI1;
                    iF2 = this.f20273u.f(view4) + iI1;
                }
                i15 = i13;
            } else {
                int iK0 = k0() + this.f20250K[bVar3.f20257e];
                i15 = iK0;
                iF2 = i14;
                iF3 = i12;
                iF = this.f20273u.f(view4) + iK0;
            }
            D0(view4, iF3, i15, iF2, iF);
            if (bVar3.c() || bVar3.b()) {
                bVar.f20286c = true;
            }
            bVar.f20287d |= view4.hasFocusable();
            i26++;
            iF = iF;
            i14 = iF2;
            i12 = iF3;
            i13 = i15;
        }
        Arrays.fill(this.f20251L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void u2(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.a aVar, int i10) {
        super.u2(wVar, b10, aVar, i10);
        f3();
        if (b10.b() > 0 && !b10.e()) {
            U2(wVar, b10, aVar, i10);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.B b10) {
        return this.f20256Q ? S2(b10) : super.w(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.B b10) {
        return this.f20256Q ? T2(b10) : super.x(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.B b10) {
        return this.f20256Q ? S2(b10) : super.z(b10);
    }

    public static class b extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f20257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20258f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20257e = -1;
            this.f20258f = 0;
        }

        public int e() {
            return this.f20257e;
        }

        public int f() {
            return this.f20258f;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f20257e = -1;
            this.f20258f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f20257e = -1;
            this.f20258f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f20257e = -1;
            this.f20258f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f20248I = false;
        this.f20249J = -1;
        this.f20252M = new SparseIntArray();
        this.f20253N = new SparseIntArray();
        this.f20254O = new a();
        this.f20255P = new Rect();
        e3(i10);
    }
}
