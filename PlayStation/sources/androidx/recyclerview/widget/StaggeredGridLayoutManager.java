package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private BitSet f20521B;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f20526G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f20527H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f20528I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f20529J;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int[] f20534O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f20537t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f20538u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    i f20539v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f20541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f20542y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20536s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f20543z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f20520A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f20522C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f20523D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    d f20524E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f20525F = 2;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Rect f20530K = new Rect();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final b f20531L = new b();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f20532M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f20533N = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f20535P = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.W1();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f20547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f20548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f20549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f20550f;

        b() {
            c();
        }

        void a() {
            this.f20546b = this.f20547c ? StaggeredGridLayoutManager.this.f20538u.i() : StaggeredGridLayoutManager.this.f20538u.m();
        }

        void b(int i10) {
            if (this.f20547c) {
                this.f20546b = StaggeredGridLayoutManager.this.f20538u.i() - i10;
            } else {
                this.f20546b = StaggeredGridLayoutManager.this.f20538u.m() + i10;
            }
        }

        void c() {
            this.f20545a = -1;
            this.f20546b = Integer.MIN_VALUE;
            this.f20547c = false;
            this.f20548d = false;
            this.f20549e = false;
            int[] iArr = this.f20550f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f20550f;
            if (iArr == null || iArr.length < length) {
                this.f20550f = new int[StaggeredGridLayoutManager.this.f20537t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f20550f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f20552e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f20553f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f20553f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f20560A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f20561B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f20562C;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f20563q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f20564u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f20565v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int[] f20566w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f20567x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f20568y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        List<d.a> f20569z;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void a() {
            this.f20566w = null;
            this.f20565v = 0;
            this.f20563q = -1;
            this.f20564u = -1;
        }

        void b() {
            this.f20566w = null;
            this.f20565v = 0;
            this.f20567x = 0;
            this.f20568y = null;
            this.f20569z = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f20563q);
            parcel.writeInt(this.f20564u);
            parcel.writeInt(this.f20565v);
            if (this.f20565v > 0) {
                parcel.writeIntArray(this.f20566w);
            }
            parcel.writeInt(this.f20567x);
            if (this.f20567x > 0) {
                parcel.writeIntArray(this.f20568y);
            }
            parcel.writeInt(this.f20560A ? 1 : 0);
            parcel.writeInt(this.f20561B ? 1 : 0);
            parcel.writeInt(this.f20562C ? 1 : 0);
            parcel.writeList(this.f20569z);
        }

        e(Parcel parcel) {
            this.f20563q = parcel.readInt();
            this.f20564u = parcel.readInt();
            int i10 = parcel.readInt();
            this.f20565v = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f20566w = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f20567x = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f20568y = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f20560A = parcel.readInt() == 1;
            this.f20561B = parcel.readInt() == 1;
            this.f20562C = parcel.readInt() == 1;
            this.f20569z = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f20565v = eVar.f20565v;
            this.f20563q = eVar.f20563q;
            this.f20564u = eVar.f20564u;
            this.f20566w = eVar.f20566w;
            this.f20567x = eVar.f20567x;
            this.f20568y = eVar.f20568y;
            this.f20560A = eVar.f20560A;
            this.f20561B = eVar.f20561B;
            this.f20562C = eVar.f20562C;
            this.f20569z = eVar.f20569z;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f20570a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20571b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20572c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20573d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f20574e;

        f(int i10) {
            this.f20574e = i10;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f20552e = this;
            this.f20570a.add(view);
            this.f20572c = Integer.MIN_VALUE;
            if (this.f20570a.size() == 1) {
                this.f20571b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f20573d += StaggeredGridLayoutManager.this.f20538u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int iL = z10 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iL >= StaggeredGridLayoutManager.this.f20538u.i()) {
                if (z10 || iL <= StaggeredGridLayoutManager.this.f20538u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iL += i10;
                    }
                    this.f20572c = iL;
                    this.f20571b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.f20570a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f20572c = StaggeredGridLayoutManager.this.f20538u.d(view);
            if (cVarN.f20553f && (aVarF = StaggeredGridLayoutManager.this.f20524E.f(cVarN.a())) != null && aVarF.f20557u == 1) {
                this.f20572c += aVarF.a(this.f20574e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.f20570a.get(0);
            c cVarN = n(view);
            this.f20571b = StaggeredGridLayoutManager.this.f20538u.g(view);
            if (cVarN.f20553f && (aVarF = StaggeredGridLayoutManager.this.f20524E.f(cVarN.a())) != null && aVarF.f20557u == -1) {
                this.f20571b -= aVarF.a(this.f20574e);
            }
        }

        void e() {
            this.f20570a.clear();
            q();
            this.f20573d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f20543z ? i(this.f20570a.size() - 1, -1, true) : i(0, this.f20570a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f20543z ? i(0, this.f20570a.size(), true) : i(this.f20570a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iM = StaggeredGridLayoutManager.this.f20538u.m();
            int i12 = StaggeredGridLayoutManager.this.f20538u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f20570a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f20538u.g(view);
                int iD = StaggeredGridLayoutManager.this.f20538u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iM : iD >= iM) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iM && iD <= i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                        if (iG < iM || iD > i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f20573d;
        }

        int k() {
            int i10 = this.f20572c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f20572c;
        }

        int l(int i10) {
            int i11 = this.f20572c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f20570a.size() == 0) {
                return i10;
            }
            c();
            return this.f20572c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f20570a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f20570a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f20543z && staggeredGridLayoutManager.l0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f20543z && staggeredGridLayoutManager2.l0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f20570a.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = this.f20570a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f20543z && staggeredGridLayoutManager3.l0(view3) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f20543z && staggeredGridLayoutManager4.l0(view3) >= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f20571b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f20571b;
        }

        int p(int i10) {
            int i11 = this.f20571b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f20570a.size() == 0) {
                return i10;
            }
            d();
            return this.f20571b;
        }

        void q() {
            this.f20571b = Integer.MIN_VALUE;
            this.f20572c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f20571b;
            if (i11 != Integer.MIN_VALUE) {
                this.f20571b = i11 + i10;
            }
            int i12 = this.f20572c;
            if (i12 != Integer.MIN_VALUE) {
                this.f20572c = i12 + i10;
            }
        }

        void s() {
            int size = this.f20570a.size();
            View viewRemove = this.f20570a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.f20552e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f20573d -= StaggeredGridLayoutManager.this.f20538u.e(viewRemove);
            }
            if (size == 1) {
                this.f20571b = Integer.MIN_VALUE;
            }
            this.f20572c = Integer.MIN_VALUE;
        }

        void t() {
            View viewRemove = this.f20570a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.f20552e = null;
            if (this.f20570a.size() == 0) {
                this.f20572c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f20573d -= StaggeredGridLayoutManager.this.f20538u.e(viewRemove);
            }
            this.f20571b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f20552e = this;
            this.f20570a.add(0, view);
            this.f20571b = Integer.MIN_VALUE;
            if (this.f20570a.size() == 1) {
                this.f20572c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f20573d += StaggeredGridLayoutManager.this.f20538u.e(view);
            }
        }

        void v(int i10) {
            this.f20571b = i10;
            this.f20572c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        L2(dVarM0.f20495a);
        N2(dVarM0.f20496b);
        M2(dVarM0.f20497c);
        this.f20542y = new androidx.recyclerview.widget.f();
        e2();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void A2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        boolean z11;
        e eVar;
        b bVar = this.f20531L;
        if (!(this.f20528I == null && this.f20522C == -1) && b10.b() == 0) {
            o1(wVar);
            bVar.c();
            return;
        }
        boolean z12 = (bVar.f20549e && this.f20522C == -1 && this.f20528I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.f20528I != null) {
                R1(bVar);
            } else {
                I2();
                bVar.f20547c = this.f20520A;
            }
            R2(b10, bVar);
            bVar.f20549e = true;
        }
        if (this.f20528I == null && this.f20522C == -1 && (bVar.f20547c != this.f20526G || x2() != this.f20527H)) {
            this.f20524E.b();
            bVar.f20548d = true;
        }
        if (O() > 0 && ((eVar = this.f20528I) == null || eVar.f20565v < 1)) {
            if (bVar.f20548d) {
                for (int i10 = 0; i10 < this.f20536s; i10++) {
                    this.f20537t[i10].e();
                    int i11 = bVar.f20546b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f20537t[i10].v(i11);
                    }
                }
            } else if (z12 || this.f20531L.f20550f == null) {
                for (int i12 = 0; i12 < this.f20536s; i12++) {
                    this.f20537t[i12].b(this.f20520A, bVar.f20546b);
                }
                this.f20531L.d(this.f20537t);
            } else {
                for (int i13 = 0; i13 < this.f20536s; i13++) {
                    f fVar = this.f20537t[i13];
                    fVar.e();
                    fVar.v(this.f20531L.f20550f[i13]);
                }
            }
        }
        B(wVar);
        this.f20542y.f20695a = false;
        this.f20532M = false;
        T2(this.f20539v.n());
        S2(bVar.f20545a, b10);
        if (bVar.f20547c) {
            K2(-1);
            f2(wVar, this.f20542y, b10);
            K2(1);
            androidx.recyclerview.widget.f fVar2 = this.f20542y;
            fVar2.f20697c = bVar.f20545a + fVar2.f20698d;
            f2(wVar, fVar2, b10);
        } else {
            K2(1);
            f2(wVar, this.f20542y, b10);
            K2(-1);
            androidx.recyclerview.widget.f fVar3 = this.f20542y;
            fVar3.f20697c = bVar.f20545a + fVar3.f20698d;
            f2(wVar, fVar3, b10);
        }
        H2();
        if (O() > 0) {
            if (this.f20520A) {
                l2(wVar, b10, true);
                m2(wVar, b10, false);
            } else {
                m2(wVar, b10, true);
                l2(wVar, b10, false);
            }
        }
        if (z10 && !b10.e() && this.f20525F != 0 && O() > 0 && (this.f20532M || v2() != null)) {
            s1(this.f20535P);
            z11 = W1();
        }
        if (b10.e()) {
            this.f20531L.c();
        }
        this.f20526G = bVar.f20547c;
        this.f20527H = x2();
        if (z11) {
            this.f20531L.c();
            A2(wVar, b10, false);
        }
    }

    private boolean B2(int i10) {
        if (this.f20540w == 0) {
            return (i10 == -1) != this.f20520A;
        }
        return ((i10 == -1) == this.f20520A) == x2();
    }

    private void D2(View view) {
        for (int i10 = this.f20536s - 1; i10 >= 0; i10--) {
            this.f20537t[i10].u(view);
        }
    }

    private void E2(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.f20695a || fVar.f20703i) {
            return;
        }
        if (fVar.f20696b == 0) {
            if (fVar.f20699e == -1) {
                F2(wVar, fVar.f20701g);
                return;
            } else {
                G2(wVar, fVar.f20700f);
                return;
            }
        }
        if (fVar.f20699e == -1) {
            int i10 = fVar.f20700f;
            int iQ2 = i10 - q2(i10);
            F2(wVar, iQ2 < 0 ? fVar.f20701g : fVar.f20701g - Math.min(iQ2, fVar.f20696b));
        } else {
            int iR2 = r2(fVar.f20701g) - fVar.f20701g;
            if (iR2 < 0) {
                iMin = fVar.f20700f;
            } else {
                iMin = Math.min(iR2, fVar.f20696b) + fVar.f20700f;
            }
            G2(wVar, iMin);
        }
    }

    private void F2(RecyclerView.w wVar, int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            if (this.f20538u.g(viewN) < i10 || this.f20538u.q(viewN) < i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f20553f) {
                for (int i11 = 0; i11 < this.f20536s; i11++) {
                    if (this.f20537t[i11].f20570a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f20536s; i12++) {
                    this.f20537t[i12].s();
                }
            } else if (cVar.f20552e.f20570a.size() == 1) {
                return;
            } else {
                cVar.f20552e.s();
            }
            q1(viewN, wVar);
        }
    }

    private void G2(RecyclerView.w wVar, int i10) {
        while (O() > 0) {
            View viewN = N(0);
            if (this.f20538u.d(viewN) > i10 || this.f20538u.p(viewN) > i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f20553f) {
                for (int i11 = 0; i11 < this.f20536s; i11++) {
                    if (this.f20537t[i11].f20570a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f20536s; i12++) {
                    this.f20537t[i12].t();
                }
            } else if (cVar.f20552e.f20570a.size() == 1) {
                return;
            } else {
                cVar.f20552e.t();
            }
            q1(viewN, wVar);
        }
    }

    private void H2() {
        if (this.f20539v.k() == 1073741824) {
            return;
        }
        int iO = O();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iO; i10++) {
            View viewN = N(i10);
            float fE = this.f20539v.e(viewN);
            if (fE >= fMax) {
                if (((c) viewN.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.f20536s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f20541x;
        int iRound = Math.round(fMax * this.f20536s);
        if (this.f20539v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f20539v.n());
        }
        T2(iRound);
        if (this.f20541x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iO; i12++) {
            View viewN2 = N(i12);
            c cVar = (c) viewN2.getLayoutParams();
            if (!cVar.f20553f) {
                if (x2() && this.f20540w == 1) {
                    int i13 = this.f20536s;
                    int i14 = cVar.f20552e.f20574e;
                    viewN2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f20541x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f20552e.f20574e;
                    int i16 = this.f20541x * i15;
                    int i17 = i15 * i11;
                    if (this.f20540w == 1) {
                        viewN2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewN2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void I2() {
        if (this.f20540w == 1 || !x2()) {
            this.f20520A = this.f20543z;
        } else {
            this.f20520A = !this.f20543z;
        }
    }

    private void K2(int i10) {
        androidx.recyclerview.widget.f fVar = this.f20542y;
        fVar.f20699e = i10;
        fVar.f20698d = this.f20520A != (i10 == -1) ? -1 : 1;
    }

    private void O2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f20536s; i12++) {
            if (!this.f20537t[i12].f20570a.isEmpty()) {
                U2(this.f20537t[i12], i10, i11);
            }
        }
    }

    private boolean P2(RecyclerView.B b10, b bVar) {
        bVar.f20545a = this.f20526G ? k2(b10.b()) : g2(b10.b());
        bVar.f20546b = Integer.MIN_VALUE;
        return true;
    }

    private void Q1(View view) {
        for (int i10 = this.f20536s - 1; i10 >= 0; i10--) {
            this.f20537t[i10].a(view);
        }
    }

    private void R1(b bVar) {
        e eVar = this.f20528I;
        int i10 = eVar.f20565v;
        if (i10 > 0) {
            if (i10 == this.f20536s) {
                for (int i11 = 0; i11 < this.f20536s; i11++) {
                    this.f20537t[i11].e();
                    e eVar2 = this.f20528I;
                    int i12 = eVar2.f20566w[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f20561B ? this.f20538u.i() : this.f20538u.m();
                    }
                    this.f20537t[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.f20528I;
                eVar3.f20563q = eVar3.f20564u;
            }
        }
        e eVar4 = this.f20528I;
        this.f20527H = eVar4.f20562C;
        M2(eVar4.f20560A);
        I2();
        e eVar5 = this.f20528I;
        int i13 = eVar5.f20563q;
        if (i13 != -1) {
            this.f20522C = i13;
            bVar.f20547c = eVar5.f20561B;
        } else {
            bVar.f20547c = this.f20520A;
        }
        if (eVar5.f20567x > 1) {
            d dVar = this.f20524E;
            dVar.f20554a = eVar5.f20568y;
            dVar.f20555b = eVar5.f20569z;
        }
    }

    private void S2(int i10, RecyclerView.B b10) {
        int iN;
        int iN2;
        int iC;
        androidx.recyclerview.widget.f fVar = this.f20542y;
        boolean z10 = false;
        fVar.f20696b = 0;
        fVar.f20697c = i10;
        if (!B0() || (iC = b10.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.f20520A == (iC < i10)) {
                iN = this.f20538u.n();
                iN2 = 0;
            } else {
                iN2 = this.f20538u.n();
                iN = 0;
            }
        }
        if (R()) {
            this.f20542y.f20700f = this.f20538u.m() - iN2;
            this.f20542y.f20701g = this.f20538u.i() + iN;
        } else {
            this.f20542y.f20701g = this.f20538u.h() + iN;
            this.f20542y.f20700f = -iN2;
        }
        androidx.recyclerview.widget.f fVar2 = this.f20542y;
        fVar2.f20702h = false;
        fVar2.f20695a = true;
        if (this.f20538u.k() == 0 && this.f20538u.h() == 0) {
            z10 = true;
        }
        fVar2.f20703i = z10;
    }

    private void U1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f20699e == 1) {
            if (cVar.f20553f) {
                Q1(view);
                return;
            } else {
                cVar.f20552e.a(view);
                return;
            }
        }
        if (cVar.f20553f) {
            D2(view);
        } else {
            cVar.f20552e.u(view);
        }
    }

    private void U2(f fVar, int i10, int i11) {
        int iJ = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + iJ <= i11) {
                this.f20521B.set(fVar.f20574e, false);
            }
        } else if (fVar.k() - iJ >= i11) {
            this.f20521B.set(fVar.f20574e, false);
        }
    }

    private int V1(int i10) {
        if (O() == 0) {
            return this.f20520A ? 1 : -1;
        }
        return (i10 < n2()) != this.f20520A ? -1 : 1;
    }

    private int V2(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean X1(f fVar) {
        if (this.f20520A) {
            if (fVar.k() < this.f20538u.i()) {
                ArrayList<View> arrayList = fVar.f20570a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f20553f;
            }
        } else if (fVar.o() > this.f20538u.m()) {
            return !fVar.n(fVar.f20570a.get(0)).f20553f;
        }
        return false;
    }

    private int Y1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.a(b10, this.f20538u, i2(!this.f20533N), h2(!this.f20533N), this, this.f20533N);
    }

    private int Z1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.b(b10, this.f20538u, i2(!this.f20533N), h2(!this.f20533N), this, this.f20533N, this.f20520A);
    }

    private int a2(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.c(b10, this.f20538u, i2(!this.f20533N), h2(!this.f20533N), this, this.f20533N);
    }

    private int b2(int i10) {
        if (i10 == 1) {
            return (this.f20540w != 1 && x2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f20540w != 1 && x2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f20540w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f20540w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f20540w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f20540w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private d.a c2(int i10) {
        d.a aVar = new d.a();
        aVar.f20558v = new int[this.f20536s];
        for (int i11 = 0; i11 < this.f20536s; i11++) {
            aVar.f20558v[i11] = i10 - this.f20537t[i11].l(i10);
        }
        return aVar;
    }

    private d.a d2(int i10) {
        d.a aVar = new d.a();
        aVar.f20558v = new int[this.f20536s];
        for (int i11 = 0; i11 < this.f20536s; i11++) {
            aVar.f20558v[i11] = this.f20537t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void e2() {
        this.f20538u = i.b(this, this.f20540w);
        this.f20539v = i.b(this, 1 - this.f20540w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r16v0, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int f2(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar, RecyclerView.B b10) {
        int i10;
        int iP2;
        f fVarT2;
        int iE;
        int i11;
        int iE2;
        int iE3;
        boolean z10;
        ?? r10 = 0;
        this.f20521B.set(0, this.f20536s, true);
        if (this.f20542y.f20703i) {
            i10 = fVar.f20699e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = fVar.f20699e == 1 ? fVar.f20701g + fVar.f20696b : fVar.f20700f - fVar.f20696b;
        }
        int i12 = i10;
        O2(fVar.f20699e, i12);
        int i13 = this.f20520A ? this.f20538u.i() : this.f20538u.m();
        ?? r11 = false;
        while (fVar.a(b10) && (this.f20542y.f20703i || !this.f20521B.isEmpty())) {
            View viewB = fVar.b(wVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = this.f20524E.g(iA);
            ?? r12 = iG == -1 ? 1 : r10;
            if (r12 != 0) {
                fVarT2 = cVar.f20553f ? this.f20537t[r10] : t2(fVar);
                this.f20524E.n(iA, fVarT2);
            } else {
                fVarT2 = this.f20537t[iG];
            }
            f fVar2 = fVarT2;
            cVar.f20552e = fVar2;
            if (fVar.f20699e == 1) {
                i(viewB);
            } else {
                j(viewB, r10);
            }
            z2(viewB, cVar, r10);
            if (fVar.f20699e == 1) {
                int iP3 = cVar.f20553f ? p2(i13) : fVar2.l(i13);
                int iE4 = this.f20538u.e(viewB) + iP3;
                if (r12 != 0 && cVar.f20553f) {
                    d.a aVarC2 = c2(iP3);
                    aVarC2.f20557u = -1;
                    aVarC2.f20556q = iA;
                    this.f20524E.a(aVarC2);
                }
                i11 = iE4;
                iE = iP3;
            } else {
                int iS2 = cVar.f20553f ? s2(i13) : fVar2.p(i13);
                iE = iS2 - this.f20538u.e(viewB);
                if (r12 != 0 && cVar.f20553f) {
                    d.a aVarD2 = d2(iS2);
                    aVarD2.f20557u = 1;
                    aVarD2.f20556q = iA;
                    this.f20524E.a(aVarD2);
                }
                i11 = iS2;
            }
            if (cVar.f20553f && fVar.f20698d == -1) {
                if (r12 != 0) {
                    this.f20532M = true;
                } else {
                    if (!(fVar.f20699e == 1 ? S1() : T1())) {
                        d.a aVarF = this.f20524E.f(iA);
                        if (aVarF != null) {
                            aVarF.f20559w = true;
                        }
                        this.f20532M = true;
                    }
                }
            }
            U1(viewB, cVar, fVar);
            if (x2() && this.f20540w == 1) {
                int i14 = cVar.f20553f ? this.f20539v.i() : this.f20539v.i() - (((this.f20536s - 1) - fVar2.f20574e) * this.f20541x);
                iE3 = i14;
                iE2 = i14 - this.f20539v.e(viewB);
            } else {
                int iM = cVar.f20553f ? this.f20539v.m() : (fVar2.f20574e * this.f20541x) + this.f20539v.m();
                iE2 = iM;
                iE3 = this.f20539v.e(viewB) + iM;
            }
            if (this.f20540w == 1) {
                D0(viewB, iE2, iE, iE3, i11);
            } else {
                D0(viewB, iE, iE2, i11, iE3);
            }
            if (cVar.f20553f) {
                O2(this.f20542y.f20699e, i12);
            } else {
                U2(fVar2, this.f20542y.f20699e, i12);
            }
            E2(wVar, this.f20542y);
            if (!this.f20542y.f20702h || !viewB.hasFocusable()) {
                z10 = false;
            } else if (cVar.f20553f) {
                this.f20521B.clear();
                z10 = false;
            } else {
                z10 = false;
                this.f20521B.set(fVar2.f20574e, false);
            }
            r10 = z10;
            r11 = true;
        }
        ?? r13 = r10;
        if (r11 == false) {
            E2(wVar, this.f20542y);
        }
        if (this.f20542y.f20699e == -1) {
            iP2 = this.f20538u.m() - s2(this.f20538u.m());
        } else {
            iP2 = p2(this.f20538u.i()) - this.f20538u.i();
        }
        return iP2 > 0 ? Math.min(fVar.f20696b, iP2) : r13 == true ? 1 : 0;
    }

    private int g2(int i10) {
        int iO = O();
        for (int i11 = 0; i11 < iO; i11++) {
            int iL0 = l0(N(i11));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private int k2(int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            int iL0 = l0(N(iO));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private void l2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i10;
        int iP2 = p2(Integer.MIN_VALUE);
        if (iP2 != Integer.MIN_VALUE && (i10 = this.f20538u.i() - iP2) > 0) {
            int i11 = i10 - (-J2(-i10, wVar, b10));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f20538u.r(i11);
        }
    }

    private void m2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iS2 = s2(Integer.MAX_VALUE);
        if (iS2 != Integer.MAX_VALUE && (iM = iS2 - this.f20538u.m()) > 0) {
            int iJ2 = iM - J2(iM, wVar, b10);
            if (!z10 || iJ2 <= 0) {
                return;
            }
            this.f20538u.r(-iJ2);
        }
    }

    private int p2(int i10) {
        int iL = this.f20537t[0].l(i10);
        for (int i11 = 1; i11 < this.f20536s; i11++) {
            int iL2 = this.f20537t[i11].l(i10);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int q2(int i10) {
        int iP = this.f20537t[0].p(i10);
        for (int i11 = 1; i11 < this.f20536s; i11++) {
            int iP2 = this.f20537t[i11].p(i10);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int r2(int i10) {
        int iL = this.f20537t[0].l(i10);
        for (int i11 = 1; i11 < this.f20536s; i11++) {
            int iL2 = this.f20537t[i11].l(i10);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int s2(int i10) {
        int iP = this.f20537t[0].p(i10);
        for (int i11 = 1; i11 < this.f20536s; i11++) {
            int iP2 = this.f20537t[i11].p(i10);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f t2(androidx.recyclerview.widget.f fVar) {
        int i10;
        int i11;
        int i12;
        if (B2(fVar.f20699e)) {
            i11 = this.f20536s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f20536s;
            i11 = 0;
            i12 = 1;
        }
        f fVar2 = null;
        if (fVar.f20699e == 1) {
            int iM = this.f20538u.m();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                f fVar3 = this.f20537t[i11];
                int iL = fVar3.l(iM);
                if (iL < i13) {
                    fVar2 = fVar3;
                    i13 = iL;
                }
                i11 += i12;
            }
            return fVar2;
        }
        int i14 = this.f20538u.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            f fVar4 = this.f20537t[i11];
            int iP = fVar4.p(i14);
            if (iP > i15) {
                fVar2 = fVar4;
                i15 = iP;
            }
            i11 += i12;
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    private void u2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iO2;
        int iO3 = this.f20520A ? o2() : n2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f20524E.h(i14);
            if (i12 != 1) {
                this.f20524E.j(i10, i11);
            } else if (i12 != 2) {
                this.f20524E.k(i10, i11);
            } else if (i12 == 8) {
                this.f20524E.k(i10, 1);
                this.f20524E.j(i11, 1);
            }
            if (i13 <= iO3) {
                return;
            }
            if (this.f20520A) {
                iO2 = n2();
            } else {
                iO2 = o2();
            }
            if (i14 <= iO2) {
                x1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f20524E.h(i14);
        if (i12 != 1) {
            this.f20524E.j(i10, i11);
        } else if (i12 != 2) {
            this.f20524E.k(i10, i11);
        } else if (i12 == 8) {
            this.f20524E.k(i10, 1);
            this.f20524E.j(i11, 1);
        }
        if (i13 <= iO3) {
            return;
        }
        if (this.f20520A) {
            iO2 = n2();
        } else {
            iO2 = o2();
        }
        if (i14 <= iO2) {
            x1();
        }
    }

    private void y2(View view, int i10, int i11, boolean z10) {
        o(view, this.f20530K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f20530K;
        int iV2 = V2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f20530K;
        int iV3 = V2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? L1(view, iV2, iV3, cVar) : J1(view, iV2, iV3, cVar)) {
            view.measure(iV2, iV3);
        }
    }

    private void z2(View view, c cVar, boolean z10) {
        if (cVar.f20553f) {
            if (this.f20540w == 1) {
                y2(view, this.f20529J, RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f20529J, z10);
                return;
            }
        }
        if (this.f20540w == 1) {
            y2(view, RecyclerView.p.P(this.f20541x, t0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.P(this.f20541x, c0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.B b10) {
        return a2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return J2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        e eVar = this.f20528I;
        if (eVar != null && eVar.f20563q != i10) {
            eVar.a();
        }
        this.f20522C = i10;
        this.f20523D = Integer.MIN_VALUE;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return J2(i10, wVar, b10);
    }

    void C2(int i10, RecyclerView.B b10) {
        int iN2;
        int i11;
        if (i10 > 0) {
            iN2 = o2();
            i11 = 1;
        } else {
            iN2 = n2();
            i11 = -1;
        }
        this.f20542y.f20695a = true;
        S2(iN2, b10);
        K2(i11);
        androidx.recyclerview.widget.f fVar = this.f20542y;
        fVar.f20697c = iN2 + fVar.f20698d;
        fVar.f20696b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G0(int i10) {
        super.G0(i10);
        for (int i11 = 0; i11 < this.f20536s; i11++) {
            this.f20537t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(Rect rect, int i10, int i11) {
        int iS;
        int iS2;
        int iI0 = i0() + j0();
        int iK0 = k0() + h0();
        if (this.f20540w == 1) {
            iS2 = RecyclerView.p.s(i11, rect.height() + iK0, f0());
            iS = RecyclerView.p.s(i10, (this.f20541x * this.f20536s) + iI0, g0());
        } else {
            iS = RecyclerView.p.s(i10, rect.width() + iI0, g0());
            iS2 = RecyclerView.p.s(i11, (this.f20541x * this.f20536s) + iK0, f0());
        }
        F1(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void H0(int i10) {
        super.H0(i10);
        for (int i11 = 0; i11 < this.f20536s; i11++) {
            this.f20537t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return this.f20540w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.f20524E.b();
        for (int i10 = 0; i10 < this.f20536s; i10++) {
            this.f20537t[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q J(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    int J2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        C2(i10, b10);
        int iF2 = f2(wVar, this.f20542y, b10);
        if (this.f20542y.f20696b >= iF2) {
            i10 = i10 < 0 ? -iF2 : iF2;
        }
        this.f20538u.r(-i10);
        this.f20526G = this.f20520A;
        androidx.recyclerview.widget.f fVar = this.f20542y;
        fVar.f20696b = 0;
        E2(wVar, fVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public void L2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        l(null);
        if (i10 == this.f20540w) {
            return;
        }
        this.f20540w = i10;
        i iVar = this.f20538u;
        this.f20538u = this.f20539v;
        this.f20539v = iVar;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.M0(recyclerView, wVar);
        s1(this.f20535P);
        for (int i10 = 0; i10 < this.f20536s; i10++) {
            this.f20537t[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    public void M2(boolean z10) {
        l(null);
        e eVar = this.f20528I;
        if (eVar != null && eVar.f20560A != z10) {
            eVar.f20560A = z10;
        }
        this.f20543z = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        View viewG;
        View viewM;
        if (O() == 0 || (viewG = G(view)) == null) {
            return null;
        }
        I2();
        int iB2 = b2(i10);
        if (iB2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewG.getLayoutParams();
        boolean z10 = cVar.f20553f;
        f fVar = cVar.f20552e;
        int iO2 = iB2 == 1 ? o2() : n2();
        S2(iO2, b10);
        K2(iB2);
        androidx.recyclerview.widget.f fVar2 = this.f20542y;
        fVar2.f20697c = fVar2.f20698d + iO2;
        fVar2.f20696b = (int) (this.f20538u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f20542y;
        fVar3.f20702h = true;
        fVar3.f20695a = false;
        f2(wVar, fVar3, b10);
        this.f20526G = this.f20520A;
        if (!z10 && (viewM = fVar.m(iO2, iB2)) != null && viewM != viewG) {
            return viewM;
        }
        if (B2(iB2)) {
            for (int i11 = this.f20536s - 1; i11 >= 0; i11--) {
                View viewM2 = this.f20537t[i11].m(iO2, iB2);
                if (viewM2 != null && viewM2 != viewG) {
                    return viewM2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f20536s; i12++) {
                View viewM3 = this.f20537t[i12].m(iO2, iB2);
                if (viewM3 != null && viewM3 != viewG) {
                    return viewM3;
                }
            }
        }
        boolean z11 = (this.f20543z ^ true) == (iB2 == -1);
        if (!z10) {
            View viewH = H(z11 ? fVar.f() : fVar.g());
            if (viewH != null && viewH != viewG) {
                return viewH;
            }
        }
        if (B2(iB2)) {
            for (int i13 = this.f20536s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f20574e) {
                    View viewH2 = H(z11 ? this.f20537t[i13].f() : this.f20537t[i13].g());
                    if (viewH2 != null && viewH2 != viewG) {
                        return viewH2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f20536s; i14++) {
                View viewH3 = H(z11 ? this.f20537t[i14].f() : this.f20537t[i14].g());
                if (viewH3 != null && viewH3 != viewG) {
                    return viewH3;
                }
            }
        }
        return null;
    }

    public void N2(int i10) {
        l(null);
        if (i10 != this.f20536s) {
            w2();
            this.f20536s = i10;
            this.f20521B = new BitSet(this.f20536s);
            this.f20537t = new f[this.f20536s];
            for (int i11 = 0; i11 < this.f20536s; i11++) {
                this.f20537t[i11] = new f(i11);
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            View viewI2 = i2(false);
            View viewH2 = h2(false);
            if (viewI2 == null || viewH2 == null) {
                return;
            }
            int iL0 = l0(viewI2);
            int iL1 = l0(viewH2);
            if (iL0 < iL1) {
                accessibilityEvent.setFromIndex(iL0);
                accessibilityEvent.setToIndex(iL1);
            } else {
                accessibilityEvent.setFromIndex(iL1);
                accessibilityEvent.setToIndex(iL0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f20528I == null;
    }

    boolean Q2(RecyclerView.B b10, b bVar) {
        int i10;
        if (!b10.e() && (i10 = this.f20522C) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                e eVar = this.f20528I;
                if (eVar == null || eVar.f20563q == -1 || eVar.f20565v < 1) {
                    View viewH = H(this.f20522C);
                    if (viewH != null) {
                        bVar.f20545a = this.f20520A ? o2() : n2();
                        if (this.f20523D != Integer.MIN_VALUE) {
                            if (bVar.f20547c) {
                                bVar.f20546b = (this.f20538u.i() - this.f20523D) - this.f20538u.d(viewH);
                            } else {
                                bVar.f20546b = (this.f20538u.m() + this.f20523D) - this.f20538u.g(viewH);
                            }
                            return true;
                        }
                        if (this.f20538u.e(viewH) > this.f20538u.n()) {
                            bVar.f20546b = bVar.f20547c ? this.f20538u.i() : this.f20538u.m();
                            return true;
                        }
                        int iG = this.f20538u.g(viewH) - this.f20538u.m();
                        if (iG < 0) {
                            bVar.f20546b = -iG;
                            return true;
                        }
                        int i11 = this.f20538u.i() - this.f20538u.d(viewH);
                        if (i11 < 0) {
                            bVar.f20546b = i11;
                            return true;
                        }
                        bVar.f20546b = Integer.MIN_VALUE;
                    } else {
                        int i12 = this.f20522C;
                        bVar.f20545a = i12;
                        int i13 = this.f20523D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f20547c = V1(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f20548d = true;
                    }
                } else {
                    bVar.f20546b = Integer.MIN_VALUE;
                    bVar.f20545a = this.f20522C;
                }
                return true;
            }
            this.f20522C = -1;
            this.f20523D = Integer.MIN_VALUE;
        }
        return false;
    }

    void R2(RecyclerView.B b10, b bVar) {
        if (Q2(b10, bVar) || P2(b10, bVar)) {
            return;
        }
        bVar.a();
        bVar.f20545a = 0;
    }

    boolean S1() {
        int iL = this.f20537t[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f20536s; i10++) {
            if (this.f20537t[i10].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    boolean T1() {
        int iP = this.f20537t[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f20536s; i10++) {
            if (this.f20537t[i10].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void T2(int i10) {
        this.f20541x = i10 / this.f20536s;
        this.f20529J = View.MeasureSpec.makeMeasureSpec(i10, this.f20539v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView) {
        this.f20524E.b();
        x1();
    }

    boolean W1() {
        int iN2;
        int iO2;
        if (O() == 0 || this.f20525F == 0 || !v0()) {
            return false;
        }
        if (this.f20520A) {
            iN2 = o2();
            iO2 = n2();
        } else {
            iN2 = n2();
            iO2 = o2();
        }
        if (iN2 == 0 && v2() != null) {
            this.f20524E.b();
            y1();
            x1();
            return true;
        }
        if (!this.f20532M) {
            return false;
        }
        int i10 = this.f20520A ? -1 : 1;
        int i11 = iO2 + 1;
        d.a aVarE = this.f20524E.e(iN2, i11, i10, true);
        if (aVarE == null) {
            this.f20532M = false;
            this.f20524E.d(i11);
            return false;
        }
        d.a aVarE2 = this.f20524E.e(iN2, aVarE.f20556q, i10 * (-1), true);
        if (aVarE2 == null) {
            this.f20524E.d(aVarE.f20556q);
        } else {
            this.f20524E.d(aVarE2.f20556q + 1);
        }
        y1();
        x1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        u2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        u2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        A2(wVar, b10, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF c(int i10) {
        int iV1 = V1(i10);
        PointF pointF = new PointF();
        if (iV1 == 0) {
            return null;
        }
        if (this.f20540w == 0) {
            pointF.x = iV1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iV1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        this.f20522C = -1;
        this.f20523D = Integer.MIN_VALUE;
        this.f20528I = null;
        this.f20531L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f20528I = eVar;
            if (this.f20522C != -1) {
                eVar.a();
                this.f20528I.b();
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable h1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f20528I != null) {
            return new e(this.f20528I);
        }
        e eVar = new e();
        eVar.f20560A = this.f20543z;
        eVar.f20561B = this.f20526G;
        eVar.f20562C = this.f20527H;
        d dVar = this.f20524E;
        if (dVar == null || (iArr = dVar.f20554a) == null) {
            eVar.f20567x = 0;
        } else {
            eVar.f20568y = iArr;
            eVar.f20567x = iArr.length;
            eVar.f20569z = dVar.f20555b;
        }
        if (O() > 0) {
            eVar.f20563q = this.f20526G ? o2() : n2();
            eVar.f20564u = j2();
            int i10 = this.f20536s;
            eVar.f20565v = i10;
            eVar.f20566w = new int[i10];
            for (int i11 = 0; i11 < this.f20536s; i11++) {
                if (this.f20526G) {
                    iP = this.f20537t[i11].l(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f20538u.i();
                        iP -= iM;
                    }
                } else {
                    iP = this.f20537t[i11].p(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f20538u.m();
                        iP -= iM;
                    }
                }
                eVar.f20566w[i11] = iP;
            }
        } else {
            eVar.f20563q = -1;
            eVar.f20564u = -1;
            eVar.f20565v = 0;
        }
        return eVar;
    }

    View h2(boolean z10) {
        int iM = this.f20538u.m();
        int i10 = this.f20538u.i();
        View view = null;
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            int iG = this.f20538u.g(viewN);
            int iD = this.f20538u.d(viewN);
            if (iD > iM && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void i1(int i10) {
        if (i10 == 0) {
            W1();
        }
    }

    View i2(boolean z10) {
        int iM = this.f20538u.m();
        int i10 = this.f20538u.i();
        int iO = O();
        View view = null;
        for (int i11 = 0; i11 < iO; i11++) {
            View viewN = N(i11);
            int iG = this.f20538u.g(viewN);
            if (this.f20538u.d(viewN) > iM && iG < i10) {
                if (iG >= iM || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    int j2() {
        View viewH2 = this.f20520A ? h2(true) : i2(true);
        if (viewH2 == null) {
            return -1;
        }
        return l0(viewH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void l(String str) {
        if (this.f20528I == null) {
            super.l(str);
        }
    }

    int n2() {
        if (O() == 0) {
            return 0;
        }
        return l0(N(0));
    }

    int o2() {
        int iO = O();
        if (iO == 0) {
            return 0;
        }
        return l0(N(iO - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f20540w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f20540w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void t(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.f20540w != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        C2(i10, b10);
        int[] iArr = this.f20534O;
        if (iArr == null || iArr.length < this.f20536s) {
            this.f20534O = new int[this.f20536s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f20536s; i13++) {
            androidx.recyclerview.widget.f fVar = this.f20542y;
            if (fVar.f20698d == -1) {
                iL = fVar.f20700f;
                iP = this.f20537t[i13].p(iL);
            } else {
                iL = this.f20537t[i13].l(fVar.f20701g);
                iP = this.f20542y.f20701g;
            }
            int i14 = iL - iP;
            if (i14 >= 0) {
                this.f20534O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f20534O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f20542y.a(b10); i15++) {
            cVar.a(this.f20542y.f20697c, this.f20534O[i15]);
            androidx.recyclerview.widget.f fVar2 = this.f20542y;
            fVar2.f20697c += fVar2.f20698d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.B b10) {
        return Y1(b10);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View v2() {
        int i10;
        boolean z10;
        boolean z11;
        int iO = O();
        int i11 = iO - 1;
        BitSet bitSet = new BitSet(this.f20536s);
        bitSet.set(0, this.f20536s, true);
        byte b10 = (this.f20540w == 1 && x2()) ? (byte) 1 : (byte) -1;
        if (this.f20520A) {
            iO = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iO ? 1 : -1;
        while (i11 != iO) {
            View viewN = N(i11);
            c cVar = (c) viewN.getLayoutParams();
            if (bitSet.get(cVar.f20552e.f20574e)) {
                if (X1(cVar.f20552e)) {
                    return viewN;
                }
                bitSet.clear(cVar.f20552e.f20574e);
            }
            if (!cVar.f20553f && (i10 = i11 + i12) != iO) {
                View viewN2 = N(i10);
                if (this.f20520A) {
                    int iD = this.f20538u.d(viewN);
                    int iD2 = this.f20538u.d(viewN2);
                    if (iD < iD2) {
                        return viewN;
                    }
                    if (iD == iD2) {
                        if (cVar.f20552e.f20574e - ((c) viewN2.getLayoutParams()).f20552e.f20574e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewN;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iG = this.f20538u.g(viewN);
                    int iG2 = this.f20538u.g(viewN2);
                    if (iG > iG2) {
                        return viewN;
                    }
                    if (iG == iG2) {
                        if (cVar.f20552e.f20574e - ((c) viewN2.getLayoutParams()).f20552e.f20574e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewN;
                        }
                    } else {
                        continue;
                    }
                }
            }
            i11 += i12;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.B b10) {
        return Z1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return this.f20525F != 0;
    }

    public void w2() {
        this.f20524E.b();
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.B b10) {
        return a2(b10);
    }

    boolean x2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.B b10) {
        return Y1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.B b10) {
        return Z1(b10);
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f20554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f20555b;

        d() {
        }

        private int i(int i10) {
            if (this.f20555b == null) {
                return -1;
            }
            a aVarF = f(i10);
            if (aVarF != null) {
                this.f20555b.remove(aVarF);
            }
            int size = this.f20555b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (this.f20555b.get(i11).f20556q >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = this.f20555b.get(i11);
            this.f20555b.remove(i11);
            return aVar.f20556q;
        }

        private void l(int i10, int i11) {
            List<a> list = this.f20555b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f20555b.get(size);
                int i12 = aVar.f20556q;
                if (i12 >= i10) {
                    aVar.f20556q = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List<a> list = this.f20555b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f20555b.get(size);
                int i13 = aVar.f20556q;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f20555b.remove(size);
                    } else {
                        aVar.f20556q = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f20555b == null) {
                this.f20555b = new ArrayList();
            }
            int size = this.f20555b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f20555b.get(i10);
                if (aVar2.f20556q == aVar.f20556q) {
                    this.f20555b.remove(i10);
                }
                if (aVar2.f20556q >= aVar.f20556q) {
                    this.f20555b.add(i10, aVar);
                    return;
                }
            }
            this.f20555b.add(aVar);
        }

        void b() {
            int[] iArr = this.f20554a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f20555b = null;
        }

        void c(int i10) {
            int[] iArr = this.f20554a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f20554a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f20554a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f20554a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List<a> list = this.f20555b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f20555b.get(size).f20556q >= i10) {
                        this.f20555b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List<a> list = this.f20555b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f20555b.get(i13);
                int i14 = aVar.f20556q;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f20557u == i12 || (z10 && aVar.f20559w))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List<a> list = this.f20555b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f20555b.get(size);
                if (aVar.f20556q == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f20554a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f20554a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f20554a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f20554a.length;
            }
            int iMin = Math.min(i11 + 1, this.f20554a.length);
            Arrays.fill(this.f20554a, i10, iMin, -1);
            return iMin;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f20554a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f20554a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f20554a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f20554a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f20554a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f20554a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f20554a[i10] = fVar.f20574e;
        }

        int o(int i10) {
            int length = this.f20554a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0250a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f20556q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f20557u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int[] f20558v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            boolean f20559w;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0250a implements Parcelable.Creator<a> {
                C0250a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f20556q = parcel.readInt();
                this.f20557u = parcel.readInt();
                this.f20559w = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f20558v = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f20558v;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f20556q + ", mGapDir=" + this.f20557u + ", mHasUnwantedGapAfter=" + this.f20559w + ", mGapPerSpan=" + Arrays.toString(this.f20558v) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f20556q);
                parcel.writeInt(this.f20557u);
                parcel.writeInt(this.f20559w ? 1 : 0);
                int[] iArr = this.f20558v;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f20558v);
                }
            }

            a() {
            }
        }
    }
}
