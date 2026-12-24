package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f20263A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f20264B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f20265C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f20266D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final a f20267E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f20268F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20269G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f20270H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f20271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f20272t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f20273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f20276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f20278z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f20279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f20282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f20283e;

        a() {
            e();
        }

        void a() {
            this.f20281c = this.f20282d ? this.f20279a.i() : this.f20279a.m();
        }

        public void b(View view, int i10) {
            if (this.f20282d) {
                this.f20281c = this.f20279a.d(view) + this.f20279a.o();
            } else {
                this.f20281c = this.f20279a.g(view);
            }
            this.f20280b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f20279a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f20280b = i10;
            if (this.f20282d) {
                int i11 = (this.f20279a.i() - iO) - this.f20279a.d(view);
                this.f20281c = this.f20279a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f20281c - this.f20279a.e(view);
                    int iM = this.f20279a.m();
                    int iMin = iE - (iM + Math.min(this.f20279a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f20281c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f20279a.g(view);
            int iM2 = iG - this.f20279a.m();
            this.f20281c = iG;
            if (iM2 > 0) {
                int i12 = (this.f20279a.i() - Math.min(0, (this.f20279a.i() - iO) - this.f20279a.d(view))) - (iG + this.f20279a.e(view));
                if (i12 < 0) {
                    this.f20281c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.B b10) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < b10.b();
        }

        void e() {
            this.f20280b = -1;
            this.f20281c = Integer.MIN_VALUE;
            this.f20282d = false;
            this.f20283e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f20280b + ", mCoordinate=" + this.f20281c + ", mLayoutFromEnd=" + this.f20282d + ", mValid=" + this.f20283e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f20285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f20286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20287d;

        protected b() {
        }

        void a() {
            this.f20284a = 0;
            this.f20285b = false;
            this.f20286c = false;
            this.f20287d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f20292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20293f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f20294g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20298k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f20300m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20288a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f20295h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f20296i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f20297j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<RecyclerView.F> f20299l = null;

        c() {
        }

        private View e() {
            int size = this.f20299l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f20299l.get(i10).f20432a;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f20291d == qVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f20291d = -1;
            } else {
                this.f20291d = ((RecyclerView.q) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.B b10) {
            int i10 = this.f20291d;
            return i10 >= 0 && i10 < b10.b();
        }

        View d(RecyclerView.w wVar) {
            if (this.f20299l != null) {
                return e();
            }
            View viewO = wVar.o(this.f20291d);
            this.f20291d += this.f20292e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f20299l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f20299l.get(i11).f20432a;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (iA = (qVar.a() - this.f20291d) * this.f20292e) >= 0 && iA < i10) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    }
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f20301q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f20302u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f20303v;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f20301q >= 0;
        }

        void b() {
            this.f20301q = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f20301q);
            parcel.writeInt(this.f20302u);
            parcel.writeInt(this.f20303v ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f20301q = parcel.readInt();
            this.f20302u = parcel.readInt();
            this.f20303v = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public d(d dVar) {
            this.f20301q = dVar.f20301q;
            this.f20302u = dVar.f20302u;
            this.f20303v = dVar.f20303v;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i10, boolean z10) {
        this.f20271s = 1;
        this.f20275w = false;
        this.f20276x = false;
        this.f20277y = false;
        this.f20278z = true;
        this.f20263A = -1;
        this.f20264B = Integer.MIN_VALUE;
        this.f20266D = null;
        this.f20267E = new a();
        this.f20268F = new b();
        this.f20269G = 2;
        this.f20270H = new int[2];
        C2(i10);
        D2(z10);
    }

    private void A2() {
        if (this.f20271s == 1 || !q2()) {
            this.f20276x = this.f20275w;
        } else {
            this.f20276x = !this.f20275w;
        }
    }

    private boolean F2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        View viewJ2;
        boolean z10 = false;
        if (O() == 0) {
            return false;
        }
        View viewA0 = a0();
        if (viewA0 != null && aVar.d(viewA0, b10)) {
            aVar.c(viewA0, l0(viewA0));
            return true;
        }
        boolean z11 = this.f20274v;
        boolean z12 = this.f20277y;
        if (z11 != z12 || (viewJ2 = j2(wVar, b10, aVar.f20282d, z12)) == null) {
            return false;
        }
        aVar.b(viewJ2, l0(viewJ2));
        if (!b10.e() && P1()) {
            int iG = this.f20273u.g(viewJ2);
            int iD = this.f20273u.d(viewJ2);
            int iM = this.f20273u.m();
            int i10 = this.f20273u.i();
            boolean z13 = iD <= iM && iG < iM;
            if (iG >= i10 && iD > i10) {
                z10 = true;
            }
            if (z13 || z10) {
                if (aVar.f20282d) {
                    iM = i10;
                }
                aVar.f20281c = iM;
            }
        }
        return true;
    }

    private boolean G2(RecyclerView.B b10, a aVar) {
        int i10;
        if (!b10.e() && (i10 = this.f20263A) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                aVar.f20280b = this.f20263A;
                d dVar = this.f20266D;
                if (dVar != null && dVar.a()) {
                    boolean z10 = this.f20266D.f20303v;
                    aVar.f20282d = z10;
                    if (z10) {
                        aVar.f20281c = this.f20273u.i() - this.f20266D.f20302u;
                    } else {
                        aVar.f20281c = this.f20273u.m() + this.f20266D.f20302u;
                    }
                    return true;
                }
                if (this.f20264B != Integer.MIN_VALUE) {
                    boolean z11 = this.f20276x;
                    aVar.f20282d = z11;
                    if (z11) {
                        aVar.f20281c = this.f20273u.i() - this.f20264B;
                    } else {
                        aVar.f20281c = this.f20273u.m() + this.f20264B;
                    }
                    return true;
                }
                View viewH = H(this.f20263A);
                if (viewH == null) {
                    if (O() > 0) {
                        aVar.f20282d = (this.f20263A < l0(N(0))) == this.f20276x;
                    }
                    aVar.a();
                } else {
                    if (this.f20273u.e(viewH) > this.f20273u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f20273u.g(viewH) - this.f20273u.m() < 0) {
                        aVar.f20281c = this.f20273u.m();
                        aVar.f20282d = false;
                        return true;
                    }
                    if (this.f20273u.i() - this.f20273u.d(viewH) < 0) {
                        aVar.f20281c = this.f20273u.i();
                        aVar.f20282d = true;
                        return true;
                    }
                    aVar.f20281c = aVar.f20282d ? this.f20273u.d(viewH) + this.f20273u.o() : this.f20273u.g(viewH);
                }
                return true;
            }
            this.f20263A = -1;
            this.f20264B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void H2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        if (G2(b10, aVar) || F2(wVar, b10, aVar)) {
            return;
        }
        aVar.a();
        aVar.f20280b = this.f20277y ? b10.b() - 1 : 0;
    }

    private void I2(int i10, int i11, boolean z10, RecyclerView.B b10) {
        int iM;
        this.f20272t.f20300m = z2();
        this.f20272t.f20293f = i10;
        int[] iArr = this.f20270H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(b10, iArr);
        int iMax = Math.max(0, this.f20270H[0]);
        int iMax2 = Math.max(0, this.f20270H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f20272t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f20295h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f20296i = iMax;
        if (z11) {
            cVar.f20295h = i12 + this.f20273u.j();
            View viewM2 = m2();
            c cVar2 = this.f20272t;
            cVar2.f20292e = this.f20276x ? -1 : 1;
            int iL0 = l0(viewM2);
            c cVar3 = this.f20272t;
            cVar2.f20291d = iL0 + cVar3.f20292e;
            cVar3.f20289b = this.f20273u.d(viewM2);
            iM = this.f20273u.d(viewM2) - this.f20273u.i();
        } else {
            View viewN2 = n2();
            this.f20272t.f20295h += this.f20273u.m();
            c cVar4 = this.f20272t;
            cVar4.f20292e = this.f20276x ? 1 : -1;
            int iL1 = l0(viewN2);
            c cVar5 = this.f20272t;
            cVar4.f20291d = iL1 + cVar5.f20292e;
            cVar5.f20289b = this.f20273u.g(viewN2);
            iM = (-this.f20273u.g(viewN2)) + this.f20273u.m();
        }
        c cVar6 = this.f20272t;
        cVar6.f20290c = i11;
        if (z10) {
            cVar6.f20290c = i11 - iM;
        }
        cVar6.f20294g = iM;
    }

    private void J2(int i10, int i11) {
        this.f20272t.f20290c = this.f20273u.i() - i11;
        c cVar = this.f20272t;
        cVar.f20292e = this.f20276x ? -1 : 1;
        cVar.f20291d = i10;
        cVar.f20293f = 1;
        cVar.f20289b = i11;
        cVar.f20294g = Integer.MIN_VALUE;
    }

    private void K2(a aVar) {
        J2(aVar.f20280b, aVar.f20281c);
    }

    private void L2(int i10, int i11) {
        this.f20272t.f20290c = i11 - this.f20273u.m();
        c cVar = this.f20272t;
        cVar.f20291d = i10;
        cVar.f20292e = this.f20276x ? 1 : -1;
        cVar.f20293f = -1;
        cVar.f20289b = i11;
        cVar.f20294g = Integer.MIN_VALUE;
    }

    private void M2(a aVar) {
        L2(aVar.f20280b, aVar.f20281c);
    }

    private int S1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.a(b10, this.f20273u, b2(!this.f20278z, true), a2(!this.f20278z, true), this, this.f20278z);
    }

    private int T1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.b(b10, this.f20273u, b2(!this.f20278z, true), a2(!this.f20278z, true), this, this.f20278z, this.f20276x);
    }

    private int U1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.c(b10, this.f20273u, b2(!this.f20278z, true), a2(!this.f20278z, true), this, this.f20278z);
    }

    private View Z1() {
        return f2(0, O());
    }

    private View d2() {
        return f2(O() - 1, -1);
    }

    private View h2() {
        return this.f20276x ? Z1() : d2();
    }

    private View i2() {
        return this.f20276x ? d2() : Z1();
    }

    private int k2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i11;
        int i12 = this.f20273u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -B2(-i12, wVar, b10);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f20273u.i() - i14) <= 0) {
            return i13;
        }
        this.f20273u.r(i11);
        return i11 + i13;
    }

    private int l2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iM2 = i10 - this.f20273u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -B2(iM2, wVar, b10);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f20273u.m()) <= 0) {
            return i11;
        }
        this.f20273u.r(-iM);
        return i11 - iM;
    }

    private View m2() {
        return N(this.f20276x ? 0 : O() - 1);
    }

    private View n2() {
        return N(this.f20276x ? O() - 1 : 0);
    }

    private void t2(RecyclerView.w wVar, RecyclerView.B b10, int i10, int i11) {
        if (!b10.g() || O() == 0 || b10.e() || !P1()) {
            return;
        }
        List<RecyclerView.F> listK = wVar.k();
        int size = listK.size();
        int iL0 = l0(N(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.F f10 = listK.get(i12);
            if (!f10.v()) {
                if ((f10.m() < iL0) != this.f20276x) {
                    iE += this.f20273u.e(f10.f20432a);
                } else {
                    iE2 += this.f20273u.e(f10.f20432a);
                }
            }
        }
        this.f20272t.f20299l = listK;
        if (iE > 0) {
            L2(l0(n2()), i10);
            c cVar = this.f20272t;
            cVar.f20295h = iE;
            cVar.f20290c = 0;
            cVar.a();
            Y1(wVar, this.f20272t, b10, false);
        }
        if (iE2 > 0) {
            J2(l0(m2()), i11);
            c cVar2 = this.f20272t;
            cVar2.f20295h = iE2;
            cVar2.f20290c = 0;
            cVar2.a();
            Y1(wVar, this.f20272t, b10, false);
        }
        this.f20272t.f20299l = null;
    }

    private void v2(RecyclerView.w wVar, c cVar) {
        if (!cVar.f20288a || cVar.f20300m) {
            return;
        }
        int i10 = cVar.f20294g;
        int i11 = cVar.f20296i;
        if (cVar.f20293f == -1) {
            x2(wVar, i10, i11);
        } else {
            y2(wVar, i10, i11);
        }
    }

    private void w2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                r1(i10, wVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                r1(i12, wVar);
            }
        }
    }

    private void x2(RecyclerView.w wVar, int i10, int i11) {
        int iO = O();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f20273u.h() - i10) + i11;
        if (this.f20276x) {
            for (int i12 = 0; i12 < iO; i12++) {
                View viewN = N(i12);
                if (this.f20273u.g(viewN) < iH || this.f20273u.q(viewN) < iH) {
                    w2(wVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iO - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewN2 = N(i14);
            if (this.f20273u.g(viewN2) < iH || this.f20273u.q(viewN2) < iH) {
                w2(wVar, i13, i14);
                return;
            }
        }
    }

    private void y2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iO = O();
        if (!this.f20276x) {
            for (int i13 = 0; i13 < iO; i13++) {
                View viewN = N(i13);
                if (this.f20273u.d(viewN) > i12 || this.f20273u.p(viewN) > i12) {
                    w2(wVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iO - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewN2 = N(i15);
            if (this.f20273u.d(viewN2) > i12 || this.f20273u.p(viewN2) > i12) {
                w2(wVar, i14, i15);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int A(RecyclerView.B b10) {
        return U1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f20271s == 1) {
            return 0;
        }
        return B2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        this.f20263A = i10;
        this.f20264B = Integer.MIN_VALUE;
        d dVar = this.f20266D;
        if (dVar != null) {
            dVar.b();
        }
        x1();
    }

    int B2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        X1();
        this.f20272t.f20288a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        I2(i11, iAbs, true, b10);
        c cVar = this.f20272t;
        int iY1 = cVar.f20294g + Y1(wVar, cVar, b10, false);
        if (iY1 < 0) {
            return 0;
        }
        if (iAbs > iY1) {
            i10 = i11 * iY1;
        }
        this.f20273u.r(-i10);
        this.f20272t.f20298k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f20271s == 0) {
            return 0;
        }
        return B2(i10, wVar, b10);
    }

    public void C2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        if (i10 != this.f20271s || this.f20273u == null) {
            i iVarB = i.b(this, i10);
            this.f20273u = iVarB;
            this.f20267E.f20279a = iVarB;
            this.f20271s = i10;
            x1();
        }
    }

    public void D2(boolean z10) {
        l(null);
        if (z10 == this.f20275w) {
            return;
        }
        this.f20275w = z10;
        x1();
    }

    public void E2(boolean z10) {
        l(null);
        if (this.f20277y == z10) {
            return;
        }
        this.f20277y = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View H(int i10) {
        int iO = O();
        if (iO == 0) {
            return null;
        }
        int iL0 = i10 - l0(N(0));
        if (iL0 >= 0 && iL0 < iO) {
            View viewN = N(iL0);
            if (l0(viewN) == i10) {
                return viewN;
            }
        }
        return super.H(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.q I() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void M0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.M0(recyclerView, wVar);
        if (this.f20265C) {
            o1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void M1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View N0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        int iV1;
        A2();
        if (O() == 0 || (iV1 = V1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        I2(iV1, (int) (this.f20273u.n() * 0.33333334f), false, b10);
        c cVar = this.f20272t;
        cVar.f20294g = Integer.MIN_VALUE;
        cVar.f20288a = false;
        Y1(wVar, cVar, b10, true);
        View viewI2 = iV1 == -1 ? i2() : h2();
        View viewN2 = iV1 == -1 ? n2() : m2();
        if (!viewN2.hasFocusable()) {
            return viewI2;
        }
        if (viewI2 == null) {
            return null;
        }
        return viewN2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(c2());
            accessibilityEvent.setToIndex(e2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f20266D == null && this.f20274v == this.f20277y;
    }

    protected void Q1(RecyclerView.B b10, int[] iArr) {
        int i10;
        int iO2 = o2(b10);
        if (this.f20272t.f20293f == -1) {
            i10 = 0;
        } else {
            i10 = iO2;
            iO2 = 0;
        }
        iArr[0] = iO2;
        iArr[1] = i10;
    }

    void R1(RecyclerView.B b10, c cVar, RecyclerView.p.c cVar2) {
        int i10 = cVar.f20291d;
        if (i10 < 0 || i10 >= b10.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f20294g));
    }

    int V1(int i10) {
        if (i10 == 1) {
            return (this.f20271s != 1 && q2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f20271s != 1 && q2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f20271s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f20271s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f20271s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f20271s == 0 ? 1 : Integer.MIN_VALUE;
    }

    c W1() {
        return new c();
    }

    void X1() {
        if (this.f20272t == null) {
            this.f20272t = W1();
        }
    }

    int Y1(RecyclerView.w wVar, c cVar, RecyclerView.B b10, boolean z10) {
        int i10 = cVar.f20290c;
        int i11 = cVar.f20294g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f20294g = i11 + i10;
            }
            v2(wVar, cVar);
        }
        int i12 = cVar.f20290c + cVar.f20295h;
        b bVar = this.f20268F;
        while (true) {
            if ((!cVar.f20300m && i12 <= 0) || !cVar.c(b10)) {
                break;
            }
            bVar.a();
            s2(wVar, b10, cVar, bVar);
            if (!bVar.f20285b) {
                cVar.f20289b += bVar.f20284a * cVar.f20293f;
                if (!bVar.f20286c || cVar.f20299l != null || !b10.e()) {
                    int i13 = cVar.f20290c;
                    int i14 = bVar.f20284a;
                    cVar.f20290c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f20294g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f20284a;
                    cVar.f20294g = i16;
                    int i17 = cVar.f20290c;
                    if (i17 < 0) {
                        cVar.f20294g = i16 + i17;
                    }
                    v2(wVar, cVar);
                }
                if (z10 && bVar.f20287d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f20290c;
    }

    View a2(boolean z10, boolean z11) {
        return this.f20276x ? g2(0, O(), z10, z11) : g2(O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iK2;
        int i14;
        View viewH;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.f20266D == null && this.f20263A == -1) && b10.b() == 0) {
            o1(wVar);
            return;
        }
        d dVar = this.f20266D;
        if (dVar != null && dVar.a()) {
            this.f20263A = this.f20266D.f20301q;
        }
        X1();
        this.f20272t.f20288a = false;
        A2();
        View viewA0 = a0();
        a aVar = this.f20267E;
        if (!aVar.f20283e || this.f20263A != -1 || this.f20266D != null) {
            aVar.e();
            a aVar2 = this.f20267E;
            aVar2.f20282d = this.f20276x ^ this.f20277y;
            H2(wVar, b10, aVar2);
            this.f20267E.f20283e = true;
        } else if (viewA0 != null && (this.f20273u.g(viewA0) >= this.f20273u.i() || this.f20273u.d(viewA0) <= this.f20273u.m())) {
            this.f20267E.c(viewA0, l0(viewA0));
        }
        c cVar = this.f20272t;
        cVar.f20293f = cVar.f20298k >= 0 ? 1 : -1;
        int[] iArr = this.f20270H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(b10, iArr);
        int iMax = Math.max(0, this.f20270H[0]) + this.f20273u.m();
        int iMax2 = Math.max(0, this.f20270H[1]) + this.f20273u.j();
        if (b10.e() && (i14 = this.f20263A) != -1 && this.f20264B != Integer.MIN_VALUE && (viewH = H(i14)) != null) {
            if (this.f20276x) {
                i15 = this.f20273u.i() - this.f20273u.d(viewH);
                iG = this.f20264B;
            } else {
                iG = this.f20273u.g(viewH) - this.f20273u.m();
                i15 = this.f20264B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.f20267E;
        if (!aVar3.f20282d ? !this.f20276x : this.f20276x) {
            i16 = 1;
        }
        u2(wVar, b10, aVar3, i16);
        B(wVar);
        this.f20272t.f20300m = z2();
        this.f20272t.f20297j = b10.e();
        this.f20272t.f20296i = 0;
        a aVar4 = this.f20267E;
        if (aVar4.f20282d) {
            M2(aVar4);
            c cVar2 = this.f20272t;
            cVar2.f20295h = iMax;
            Y1(wVar, cVar2, b10, false);
            c cVar3 = this.f20272t;
            i11 = cVar3.f20289b;
            int i18 = cVar3.f20291d;
            int i19 = cVar3.f20290c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            K2(this.f20267E);
            c cVar4 = this.f20272t;
            cVar4.f20295h = iMax2;
            cVar4.f20291d += cVar4.f20292e;
            Y1(wVar, cVar4, b10, false);
            c cVar5 = this.f20272t;
            i10 = cVar5.f20289b;
            int i20 = cVar5.f20290c;
            if (i20 > 0) {
                L2(i18, i11);
                c cVar6 = this.f20272t;
                cVar6.f20295h = i20;
                Y1(wVar, cVar6, b10, false);
                i11 = this.f20272t.f20289b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.f20272t;
            cVar7.f20295h = iMax2;
            Y1(wVar, cVar7, b10, false);
            c cVar8 = this.f20272t;
            i10 = cVar8.f20289b;
            int i21 = cVar8.f20291d;
            int i22 = cVar8.f20290c;
            if (i22 > 0) {
                iMax += i22;
            }
            M2(this.f20267E);
            c cVar9 = this.f20272t;
            cVar9.f20295h = iMax;
            cVar9.f20291d += cVar9.f20292e;
            Y1(wVar, cVar9, b10, false);
            c cVar10 = this.f20272t;
            i11 = cVar10.f20289b;
            int i23 = cVar10.f20290c;
            if (i23 > 0) {
                J2(i21, i10);
                c cVar11 = this.f20272t;
                cVar11.f20295h = i23;
                Y1(wVar, cVar11, b10, false);
                i10 = this.f20272t.f20289b;
            }
        }
        if (O() > 0) {
            if (this.f20276x ^ this.f20277y) {
                int iK3 = k2(i10, wVar, b10, true);
                i12 = i11 + iK3;
                i13 = i10 + iK3;
                iK2 = l2(i12, wVar, b10, false);
            } else {
                int iL2 = l2(i11, wVar, b10, true);
                i12 = i11 + iL2;
                i13 = i10 + iL2;
                iK2 = k2(i13, wVar, b10, false);
            }
            i11 = i12 + iK2;
            i10 = i13 + iK2;
        }
        t2(wVar, b10, i11, i10);
        if (b10.e()) {
            this.f20267E.e();
        } else {
            this.f20273u.s();
        }
        this.f20274v = this.f20277y;
    }

    View b2(boolean z10, boolean z11) {
        return this.f20276x ? g2(O() - 1, -1, z10, z11) : g2(0, O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    @SuppressLint({"UnknownNullness"})
    public PointF c(int i10) {
        if (O() == 0) {
            return null;
        }
        int i11 = (i10 < l0(N(0))) != this.f20276x ? -1 : 1;
        return this.f20271s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        this.f20266D = null;
        this.f20263A = -1;
        this.f20264B = Integer.MIN_VALUE;
        this.f20267E.e();
    }

    public int c2() {
        View viewG2 = g2(0, O(), false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    public int e2() {
        View viewG2 = g2(O() - 1, -1, false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    View f2(int i10, int i11) {
        int i12;
        int i13;
        X1();
        if (i11 <= i10 && i11 >= i10) {
            return N(i10);
        }
        if (this.f20273u.g(N(i10)) < this.f20273u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f20271s == 0 ? this.f20479e.a(i10, i11, i12, i13) : this.f20480f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f20266D = dVar;
            if (this.f20263A != -1) {
                dVar.b();
            }
            x1();
        }
    }

    View g2(int i10, int i11, boolean z10, boolean z11) {
        X1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f20271s == 0 ? this.f20479e.a(i10, i11, i12, i13) : this.f20480f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public Parcelable h1() {
        if (this.f20266D != null) {
            return new d(this.f20266D);
        }
        d dVar = new d();
        if (O() > 0) {
            X1();
            boolean z10 = this.f20274v ^ this.f20276x;
            dVar.f20303v = z10;
            if (z10) {
                View viewM2 = m2();
                dVar.f20302u = this.f20273u.i() - this.f20273u.d(viewM2);
                dVar.f20301q = l0(viewM2);
            } else {
                View viewN2 = n2();
                dVar.f20301q = l0(viewN2);
                dVar.f20302u = this.f20273u.g(viewN2) - this.f20273u.m();
            }
        } else {
            dVar.b();
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View j2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10, boolean z11) {
        int i10;
        int iO;
        int i11;
        X1();
        int iO2 = O();
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
            i11 = 1;
        }
        int iB = b10.b();
        int iM = this.f20273u.m();
        int i12 = this.f20273u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            int iG = this.f20273u.g(viewN);
            int iD = this.f20273u.d(viewN);
            if (iL0 >= 0 && iL0 < iB) {
                if (!((RecyclerView.q) viewN.getLayoutParams()).c()) {
                    boolean z12 = iD <= iM && iG < iM;
                    boolean z13 = iG >= i12 && iD > i12;
                    if (!z12 && !z13) {
                        return viewN;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewN;
                        } else if (view == null) {
                            view = viewN;
                        }
                    } else if (z12) {
                        view2 = viewN;
                    } else if (view == null) {
                        view = viewN;
                    }
                } else if (view3 == null) {
                    view3 = viewN;
                }
            }
            iO += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void l(String str) {
        if (this.f20266D == null) {
            super.l(str);
        }
    }

    @Deprecated
    protected int o2(RecyclerView.B b10) {
        if (b10.d()) {
            return this.f20273u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f20271s == 0;
    }

    public int p2() {
        return this.f20271s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f20271s == 1;
    }

    protected boolean q2() {
        return d0() == 1;
    }

    public boolean r2() {
        return this.f20278z;
    }

    void s2(RecyclerView.w wVar, RecyclerView.B b10, c cVar, b bVar) {
        int i10;
        int i11;
        int i12;
        int iI0;
        int iF;
        View viewD = cVar.d(wVar);
        if (viewD == null) {
            bVar.f20285b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) viewD.getLayoutParams();
        if (cVar.f20299l == null) {
            if (this.f20276x == (cVar.f20293f == -1)) {
                i(viewD);
            } else {
                j(viewD, 0);
            }
        } else {
            if (this.f20276x == (cVar.f20293f == -1)) {
                g(viewD);
            } else {
                h(viewD, 0);
            }
        }
        E0(viewD, 0, 0);
        bVar.f20284a = this.f20273u.e(viewD);
        if (this.f20271s == 1) {
            if (q2()) {
                iF = s0() - j0();
                iI0 = iF - this.f20273u.f(viewD);
            } else {
                iI0 = i0();
                iF = this.f20273u.f(viewD) + iI0;
            }
            if (cVar.f20293f == -1) {
                int i13 = cVar.f20289b;
                i12 = i13;
                i11 = iF;
                i10 = i13 - bVar.f20284a;
            } else {
                int i14 = cVar.f20289b;
                i10 = i14;
                i11 = iF;
                i12 = bVar.f20284a + i14;
            }
        } else {
            int iK0 = k0();
            int iF2 = this.f20273u.f(viewD) + iK0;
            if (cVar.f20293f == -1) {
                int i15 = cVar.f20289b;
                i11 = i15;
                i10 = iK0;
                i12 = iF2;
                iI0 = i15 - bVar.f20284a;
            } else {
                int i16 = cVar.f20289b;
                i10 = iK0;
                i11 = bVar.f20284a + i16;
                i12 = iF2;
                iI0 = i16;
            }
        }
        D0(viewD, iI0, i10, i11, i12);
        if (qVar.c() || qVar.b()) {
            bVar.f20286c = true;
        }
        bVar.f20287d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void t(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        if (this.f20271s != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        X1();
        I2(i10 > 0 ? 1 : -1, Math.abs(i10), true, b10);
        R1(b10, this.f20272t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void u(int i10, RecyclerView.p.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.f20266D;
        if (dVar == null || !dVar.a()) {
            A2();
            z10 = this.f20276x;
            i11 = this.f20263A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            d dVar2 = this.f20266D;
            z10 = dVar2.f20303v;
            i11 = dVar2.f20301q;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f20269G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int v(RecyclerView.B b10) {
        return S1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int w(RecyclerView.B b10) {
        return T1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int x(RecyclerView.B b10) {
        return U1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int y(RecyclerView.B b10) {
        return S1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int z(RecyclerView.B b10) {
        return T1(b10);
    }

    boolean z2() {
        return this.f20273u.k() == 0 && this.f20273u.h() == 0;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f20271s = 1;
        this.f20275w = false;
        this.f20276x = false;
        this.f20277y = false;
        this.f20278z = true;
        this.f20263A = -1;
        this.f20264B = Integer.MIN_VALUE;
        this.f20266D = null;
        this.f20267E = new a();
        this.f20268F = new b();
        this.f20269G = 2;
        this.f20270H = new int[2];
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        C2(dVarM0.f20495a);
        D2(dVarM0.f20497c);
        E2(dVarM0.f20498d);
    }

    void u2(RecyclerView.w wVar, RecyclerView.B b10, a aVar, int i10) {
    }
}
