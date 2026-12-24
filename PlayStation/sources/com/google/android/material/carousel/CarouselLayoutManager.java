package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p243p8.l;

/* JADX INFO: loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.p implements com.google.android.material.carousel.b, RecyclerView.A.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f27333A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Map<Integer, f> f27334B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.google.android.material.carousel.c f27335C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View.OnLayoutChangeListener f27336D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f27337E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f27338F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27339G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f27340s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f27341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f27342u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27343v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f27344w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.material.carousel.d f27345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private g f27346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f27347z;

    class a extends androidx.recyclerview.widget.g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.A
        public PointF a(int i10) {
            return CarouselLayoutManager.this.c(i10);
        }

        @Override // androidx.recyclerview.widget.g
        public int t(View view, int i10) {
            if (CarouselLayoutManager.this.f27346y == null || !CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }

        @Override // androidx.recyclerview.widget.g
        public int u(View view, int i10) {
            if (CarouselLayoutManager.this.f27346y == null || CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f27349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f27350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f27351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f27352d;

        b(View view, float f10, float f11, d dVar) {
            this.f27349a = view;
            this.f27350b = f10;
            this.f27351c = f11;
            this.f27352d = dVar;
        }
    }

    private static class c extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f27353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<f.c> f27354b;

        c() {
            Paint paint = new Paint();
            this.f27353a = paint;
            this.f27354b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
            super.i(canvas, recyclerView, b10);
            this.f27353a.setStrokeWidth(recyclerView.getResources().getDimension(p243p8.d.f42613y));
            for (f.c cVar : this.f27354b) {
                this.f27353a.setColor(androidx.core.graphics.c.c(-65281, -16776961, cVar.f27385c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).f()) {
                    canvas.drawLine(cVar.f27384b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).A2(), cVar.f27384b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).v2(), this.f27353a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).x2(), cVar.f27384b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y2(), cVar.f27384b, this.f27353a);
                }
            }
        }

        void j(List<f.c> list) {
            this.f27354b = Collections.unmodifiableList(list);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f.c f27355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f.c f27356b;

        d(f.c cVar, f.c cVar2) {
            p340w0.f.a(cVar.f27383a <= cVar2.f27383a);
            this.f27355a = cVar;
            this.f27356b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A2() {
        return this.f27335C.l();
    }

    private int B2() {
        if (R() || !this.f27345x.f()) {
            return 0;
        }
        return u2() == 1 ? h0() : j0();
    }

    private int C2(int i10, f fVar) {
        return F2() ? (int) (((n2() - fVar.h().f27383a) - (i10 * fVar.f())) - (fVar.f() / 2.0f)) : (int) (((i10 * fVar.f()) - fVar.a().f27383a) + (fVar.f() / 2.0f));
    }

    private int D2(int i10, f fVar) {
        int i11 = Integer.MAX_VALUE;
        for (f.c cVar : fVar.e()) {
            float f10 = (i10 * fVar.f()) + (fVar.f() / 2.0f);
            int iN2 = (F2() ? (int) ((n2() - cVar.f27383a) - f10) : (int) (f10 - cVar.f27383a)) - this.f27340s;
            if (Math.abs(i11) > Math.abs(iN2)) {
                i11 = iN2;
            }
        }
        return i11;
    }

    private static d E2(List<f.c> list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            f.c cVar = list.get(i14);
            float f15 = z10 ? cVar.f27384b : cVar.f27383a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d(list.get(i10), list.get(i12));
    }

    private boolean G2(float f10, d dVar) {
        float fZ1 = Z1(f10, s2(f10, dVar) / 2.0f);
        if (F2()) {
            if (fZ1 >= 0.0f) {
                return false;
            }
        } else if (fZ1 <= n2()) {
            return false;
        }
        return true;
    }

    private boolean H2(float f10, d dVar) {
        float fY1 = Y1(f10, s2(f10, dVar) / 2.0f);
        if (F2()) {
            if (fY1 <= n2()) {
                return false;
            }
        } else if (fY1 >= 0.0f) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I2(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        view.post(new Runnable() { // from class: u8.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f47522q.N2();
            }
        });
    }

    private void J2() {
        if (this.f27343v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < O(); i10++) {
                View viewN = N(i10);
                Log.d("CarouselLayoutManager", "item position " + l0(viewN) + ", center:" + o2(viewN) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b K2(RecyclerView.w wVar, float f10, int i10) {
        View viewO = wVar.o(i10);
        E0(viewO, 0, 0);
        float fY1 = Y1(f10, this.f27347z.f() / 2.0f);
        d dVarE2 = E2(this.f27347z.g(), fY1, false);
        return new b(viewO, fY1, d2(viewO, fY1, dVarE2), dVarE2);
    }

    private float L2(View view, float f10, float f11, Rect rect) {
        float fY1 = Y1(f10, f11);
        d dVarE2 = E2(this.f27347z.g(), fY1, false);
        float fD2 = d2(view, fY1, dVarE2);
        super.U(view, rect);
        V2(view, fY1, dVarE2);
        this.f27335C.o(view, rect, f11, fD2);
        return fD2;
    }

    private void M2(RecyclerView.w wVar) {
        View viewO = wVar.o(0);
        E0(viewO, 0, 0);
        f fVarG = this.f27345x.g(this, viewO);
        if (F2()) {
            fVarG = f.n(fVarG, n2());
        }
        this.f27346y = g.f(this, fVarG, p2(), r2(), B2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N2() {
        this.f27346y = null;
        x1();
    }

    private void O2(RecyclerView.w wVar) {
        while (O() > 0) {
            View viewN = N(0);
            float fO2 = o2(viewN);
            if (!H2(fO2, E2(this.f27347z.g(), fO2, true))) {
                break;
            } else {
                q1(viewN, wVar);
            }
        }
        while (O() - 1 >= 0) {
            View viewN2 = N(O() - 1);
            float fO3 = o2(viewN2);
            if (!G2(fO3, E2(this.f27347z.g(), fO3, true))) {
                return;
            } else {
                q1(viewN2, wVar);
            }
        }
    }

    private int P2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f27346y == null) {
            M2(wVar);
        }
        int iH2 = h2(i10, this.f27340s, this.f27341t, this.f27342u);
        this.f27340s += iH2;
        W2(this.f27346y);
        float f10 = this.f27347z.f() / 2.0f;
        float fE2 = e2(l0(N(0)));
        Rect rect = new Rect();
        float f11 = F2() ? this.f27347z.h().f27384b : this.f27347z.a().f27384b;
        float f12 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < O(); i11++) {
            View viewN = N(i11);
            float fAbs = Math.abs(f11 - L2(viewN, fE2, f10, rect));
            if (viewN != null && fAbs < f12) {
                this.f27338F = l0(viewN);
                f12 = fAbs;
            }
            fE2 = Y1(fE2, this.f27347z.f());
        }
        k2(wVar, b10);
        return iH2;
    }

    private void Q2(RecyclerView recyclerView, int i10) {
        if (f()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    private void S2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f42887O0);
            R2(typedArrayObtainStyledAttributes.getInt(l.f42896P0, 0));
            U2(typedArrayObtainStyledAttributes.getInt(l.f43122n5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V2(View view, float f10, d dVar) {
        if (view instanceof h) {
            f.c cVar = dVar.f27355a;
            float f11 = cVar.f27385c;
            f.c cVar2 = dVar.f27356b;
            float fB = p258q8.a.b(f11, cVar2.f27385c, cVar.f27383a, cVar2.f27383a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFF = this.f27335C.f(height, width, p258q8.a.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), p258q8.a.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fD2 = d2(view, f10, dVar);
            RectF rectF = new RectF(fD2 - (rectFF.width() / 2.0f), fD2 - (rectFF.height() / 2.0f), fD2 + (rectFF.width() / 2.0f), (rectFF.height() / 2.0f) + fD2);
            RectF rectF2 = new RectF(x2(), A2(), y2(), v2());
            if (this.f27345x.f()) {
                this.f27335C.a(rectFF, rectF, rectF2);
            }
            this.f27335C.n(rectFF, rectF, rectF2);
            ((h) view).a(rectFF);
        }
    }

    private void W2(g gVar) {
        int i10 = this.f27342u;
        int i11 = this.f27341t;
        if (i10 <= i11) {
            this.f27347z = F2() ? gVar.h() : gVar.l();
        } else {
            this.f27347z = gVar.j(this.f27340s, i11, i10);
        }
        this.f27344w.j(this.f27347z.g());
    }

    private void X1(View view, int i10, b bVar) {
        float f10 = this.f27347z.f() / 2.0f;
        j(view, i10);
        float f11 = bVar.f27351c;
        this.f27335C.m(view, (int) (f11 - f10), (int) (f11 + f10));
        V2(view, bVar.f27350b, bVar.f27352d);
    }

    private void X2() {
        int iE = e();
        int i10 = this.f27337E;
        if (iE == i10 || this.f27346y == null) {
            return;
        }
        if (this.f27345x.h(this, i10)) {
            N2();
        }
        this.f27337E = iE;
    }

    private float Y1(float f10, float f11) {
        return F2() ? f10 - f11 : f10 + f11;
    }

    private void Y2() {
        if (!this.f27343v || O() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < O() - 1) {
            int iL0 = l0(N(i10));
            int i11 = i10 + 1;
            int iL1 = l0(N(i11));
            if (iL0 > iL1) {
                J2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iL0 + "] and child at index [" + i11 + "] had adapter position [" + iL1 + "].");
            }
            i10 = i11;
        }
    }

    private float Z1(float f10, float f11) {
        return F2() ? f10 + f11 : f10 - f11;
    }

    private void a2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 < 0 || i10 >= e()) {
            return;
        }
        b bVarK2 = K2(wVar, e2(i10), i10);
        X1(bVarK2.f27349a, i11, bVarK2);
    }

    private void b2(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        float fE2 = e2(i10);
        while (i10 < b10.b()) {
            b bVarK2 = K2(wVar, fE2, i10);
            if (G2(bVarK2.f27351c, bVarK2.f27352d)) {
                return;
            }
            fE2 = Y1(fE2, this.f27347z.f());
            if (!H2(bVarK2.f27351c, bVarK2.f27352d)) {
                X1(bVarK2.f27349a, -1, bVarK2);
            }
            i10++;
        }
    }

    private void c2(RecyclerView.w wVar, int i10) {
        float fE2 = e2(i10);
        while (i10 >= 0) {
            b bVarK2 = K2(wVar, fE2, i10);
            if (H2(bVarK2.f27351c, bVarK2.f27352d)) {
                return;
            }
            fE2 = Z1(fE2, this.f27347z.f());
            if (!G2(bVarK2.f27351c, bVarK2.f27352d)) {
                X1(bVarK2.f27349a, 0, bVarK2);
            }
            i10--;
        }
    }

    private float d2(View view, float f10, d dVar) {
        f.c cVar = dVar.f27355a;
        float f11 = cVar.f27384b;
        f.c cVar2 = dVar.f27356b;
        float fB = p258q8.a.b(f11, cVar2.f27384b, cVar.f27383a, cVar2.f27383a, f10);
        if (dVar.f27356b != this.f27347z.c() && dVar.f27355a != this.f27347z.j()) {
            return fB;
        }
        float fE = this.f27335C.e((RecyclerView.q) view.getLayoutParams()) / this.f27347z.f();
        f.c cVar3 = dVar.f27356b;
        return fB + ((f10 - cVar3.f27383a) * ((1.0f - cVar3.f27385c) + fE));
    }

    private float e2(int i10) {
        return Y1(z2() - this.f27340s, this.f27347z.f() * i10);
    }

    private int f2(RecyclerView.B b10, g gVar) {
        boolean zF2 = F2();
        f fVarL = zF2 ? gVar.l() : gVar.h();
        f.c cVarA = zF2 ? fVarL.a() : fVarL.h();
        int iB = (int) (((((b10.b() - 1) * fVarL.f()) * (zF2 ? -1.0f : 1.0f)) - (cVarA.f27383a - z2())) + (w2() - cVarA.f27383a) + (zF2 ? -cVarA.f27389g : cVarA.f27390h));
        return zF2 ? Math.min(0, iB) : Math.max(0, iB);
    }

    private static int h2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    private int i2(g gVar) {
        boolean zF2 = F2();
        f fVarH = zF2 ? gVar.h() : gVar.l();
        return (int) (z2() - Z1((zF2 ? fVarH.h() : fVarH.a()).f27383a, fVarH.f() / 2.0f));
    }

    private int j2(int i10) {
        int iU2 = u2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iU2 == 0) {
                return F2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return iU2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            if (iU2 == 0) {
                return F2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 130) {
            return iU2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
        return Integer.MIN_VALUE;
    }

    private void k2(RecyclerView.w wVar, RecyclerView.B b10) {
        O2(wVar);
        if (O() == 0) {
            c2(wVar, this.f27333A - 1);
            b2(wVar, b10, this.f27333A);
        } else {
            int iL0 = l0(N(0));
            int iL1 = l0(N(O() - 1));
            c2(wVar, iL0 - 1);
            b2(wVar, b10, iL1 + 1);
        }
        Y2();
    }

    private View l2() {
        return N(F2() ? 0 : O() - 1);
    }

    private View m2() {
        return N(F2() ? O() - 1 : 0);
    }

    private int n2() {
        return f() ? a() : b();
    }

    private float o2(View view) {
        Rect rect = new Rect();
        super.U(view, rect);
        return f() ? rect.centerX() : rect.centerY();
    }

    private int p2() {
        int i10;
        int i11;
        if (O() <= 0) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) N(0).getLayoutParams();
        if (this.f27335C.f27365a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) qVar).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) qVar).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }
        return i10 + i11;
    }

    private f q2(int i10) {
        f fVar;
        Map<Integer, f> map = this.f27334B;
        return (map == null || (fVar = map.get(Integer.valueOf(p295t0.a.b(i10, 0, Math.max(0, e() + (-1)))))) == null) ? this.f27346y.g() : fVar;
    }

    private int r2() {
        if (R() || !this.f27345x.f()) {
            return 0;
        }
        return u2() == 1 ? k0() : i0();
    }

    private float s2(float f10, d dVar) {
        f.c cVar = dVar.f27355a;
        float f11 = cVar.f27386d;
        f.c cVar2 = dVar.f27356b;
        return p258q8.a.b(f11, cVar2.f27386d, cVar.f27384b, cVar2.f27384b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v2() {
        return this.f27335C.g();
    }

    private int w2() {
        return this.f27335C.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x2() {
        return this.f27335C.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y2() {
        return this.f27335C.j();
    }

    private int z2() {
        return this.f27335C.k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.B b10) {
        return this.f27342u - this.f27341t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (p()) {
            return P2(i10, wVar, b10);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        this.f27338F = i10;
        if (this.f27346y == null) {
            return;
        }
        this.f27340s = C2(i10, q2(i10));
        this.f27333A = p295t0.a.b(i10, 0, Math.max(0, e() - 1));
        W2(this.f27346y);
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (q()) {
            return P2(i10, wVar, b10);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void E0(View view, int i10, int i11) {
        if (!(view instanceof h)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        Rect rect = new Rect();
        o(view, rect);
        int i12 = i10 + rect.left + rect.right;
        int i13 = i11 + rect.top + rect.bottom;
        g gVar = this.f27346y;
        float f10 = (gVar == null || this.f27335C.f27365a != 0) ? ((ViewGroup.MarginLayoutParams) qVar).width : gVar.g().f();
        g gVar2 = this.f27346y;
        view.measure(RecyclerView.p.P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i12, (int) f10, p()), RecyclerView.p.P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i13, (int) ((gVar2 == null || this.f27335C.f27365a != 1) ? ((ViewGroup.MarginLayoutParams) qVar).height : gVar2.g().f()), q()));
    }

    boolean F2() {
        return f() && d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(RecyclerView recyclerView) {
        super.K0(recyclerView);
        this.f27345x.e(recyclerView.getContext());
        N2();
        recyclerView.addOnLayoutChangeListener(this.f27336D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.M0(recyclerView, wVar);
        recyclerView.removeOnLayoutChangeListener(this.f27336D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i10);
        N1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        int iJ2;
        if (O() == 0 || (iJ2 = j2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iJ2 == -1) {
            if (l0(view) == 0) {
                return null;
            }
            a2(wVar, l0(N(0)) - 1, 0);
            return m2();
        }
        if (l0(view) == e() - 1) {
            return null;
        }
        a2(wVar, l0(N(O() - 1)) + 1, -1);
        return l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(l0(N(0)));
            accessibilityEvent.setToIndex(l0(N(O() - 1)));
        }
    }

    public void R2(int i10) {
        this.f27339G = i10;
        N2();
    }

    public void T2(com.google.android.material.carousel.d dVar) {
        this.f27345x = dVar;
        N2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U(View view, Rect rect) {
        super.U(view, rect);
        float fCenterY = rect.centerY();
        if (f()) {
            fCenterY = rect.centerX();
        }
        float fS2 = s2(fCenterY, E2(this.f27347z.g(), fCenterY, true));
        float fWidth = f() ? (rect.width() - fS2) / 2.0f : 0.0f;
        float fHeight = f() ? 0.0f : (rect.height() - fS2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public void U2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        com.google.android.material.carousel.c cVar = this.f27335C;
        if (cVar == null || i10 != cVar.f27365a) {
            this.f27335C = com.google.android.material.carousel.c.c(this, i10);
            N2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        super.V0(recyclerView, i10, i11);
        X2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        super.Y0(recyclerView, i10, i11);
        X2();
    }

    @Override // com.google.android.material.carousel.b
    public int a() {
        return s0();
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return b0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        if (b10.b() <= 0 || n2() <= 0.0f) {
            o1(wVar);
            this.f27333A = 0;
            return;
        }
        boolean zF2 = F2();
        boolean z10 = this.f27346y == null;
        if (z10) {
            M2(wVar);
        }
        int iI2 = i2(this.f27346y);
        int iF2 = f2(b10, this.f27346y);
        this.f27341t = zF2 ? iF2 : iI2;
        if (zF2) {
            iF2 = iI2;
        }
        this.f27342u = iF2;
        if (z10) {
            this.f27340s = iI2;
            this.f27334B = this.f27346y.i(e(), this.f27341t, this.f27342u, F2());
            int i10 = this.f27338F;
            if (i10 != -1) {
                this.f27340s = C2(i10, q2(i10));
            }
        }
        int i11 = this.f27340s;
        this.f27340s = i11 + h2(0, i11, this.f27341t, this.f27342u);
        this.f27333A = p295t0.a.b(this.f27333A, 0, b10.b());
        W2(this.f27346y);
        B(wVar);
        k2(wVar, b10);
        this.f27337E = e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF c(int i10) {
        if (this.f27346y == null) {
            return null;
        }
        int iT2 = t2(i10, q2(i10));
        return f() ? new PointF(iT2, 0.0f) : new PointF(0.0f, iT2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        if (O() == 0) {
            this.f27333A = 0;
        } else {
            this.f27333A = l0(N(0));
        }
        Y2();
    }

    @Override // com.google.android.material.carousel.b
    public int d() {
        return this.f27339G;
    }

    @Override // com.google.android.material.carousel.b
    public boolean f() {
        return this.f27335C.f27365a == 0;
    }

    int g2(int i10) {
        return (int) (this.f27340s - C2(i10, q2(i10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return !f();
    }

    int t2(int i10, f fVar) {
        return C2(i10, fVar) - this.f27340s;
    }

    public int u2() {
        return this.f27335C.f27365a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.B b10) {
        if (O() == 0 || this.f27346y == null || e() <= 1) {
            return 0;
        }
        return (int) (s0() * (this.f27346y.g().f() / x(b10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.B b10) {
        return this.f27340s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iD2;
        if (this.f27346y == null || (iD2 = D2(l0(view), q2(l0(view)))) == 0) {
            return false;
        }
        Q2(recyclerView, D2(l0(view), this.f27346y.j(this.f27340s + h2(iD2, this.f27340s, this.f27341t, this.f27342u), this.f27341t, this.f27342u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.B b10) {
        return this.f27342u - this.f27341t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.B b10) {
        if (O() == 0 || this.f27346y == null || e() <= 1) {
            return 0;
        }
        return (int) (b0() * (this.f27346y.g().f() / A(b10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.B b10) {
        return this.f27340s;
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar) {
        this(dVar, 0);
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar, int i10) {
        this.f27343v = false;
        this.f27344w = new c();
        this.f27333A = 0;
        this.f27336D = new View.OnLayoutChangeListener() { // from class: u8.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                this.f47521q.I2(view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f27338F = -1;
        this.f27339G = 0;
        T2(dVar);
        U2(i10);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f27343v = false;
        this.f27344w = new c();
        this.f27333A = 0;
        this.f27336D = new View.OnLayoutChangeListener() { // from class: u8.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                this.f47521q.I2(view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f27338F = -1;
        this.f27339G = 0;
        T2(new i());
        S2(context, attributeSet);
    }
}
