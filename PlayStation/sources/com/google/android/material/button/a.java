package com.google.android.material.button;

import G8.c;
import J8.g;
import J8.k;
import J8.n;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.u;
import p243p8.b;
import p243p8.l;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f27304u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f27305v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f27306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f27307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f27314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f27315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f27316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f27317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f27318m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f27322q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LayerDrawable f27324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27325t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f27319n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27320o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f27321p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27323r = true;

    a(MaterialButton materialButton, k kVar) {
        this.f27306a = materialButton;
        this.f27307b = kVar;
    }

    private void G(int i10, int i11) {
        int iE = C1382f0.E(this.f27306a);
        int paddingTop = this.f27306a.getPaddingTop();
        int iD = C1382f0.D(this.f27306a);
        int paddingBottom = this.f27306a.getPaddingBottom();
        int i12 = this.f27310e;
        int i13 = this.f27311f;
        this.f27311f = i11;
        this.f27310e = i10;
        if (!this.f27320o) {
            H();
        }
        C1382f0.D0(this.f27306a, iE, (paddingTop + i10) - i12, iD, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f27306a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.Y(this.f27325t);
            gVarF.setState(this.f27306a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f27305v && !this.f27320o) {
            int iE = C1382f0.E(this.f27306a);
            int paddingTop = this.f27306a.getPaddingTop();
            int iD = C1382f0.D(this.f27306a);
            int paddingBottom = this.f27306a.getPaddingBottom();
            H();
            C1382f0.D0(this.f27306a, iE, paddingTop, iD, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void J() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.e0(this.f27313h, this.f27316k);
            if (gVarN != null) {
                gVarN.d0(this.f27313h, this.f27319n ? p393z8.a.d(this.f27306a, b.f42525s) : 0);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f27308c, this.f27310e, this.f27309d, this.f27311f);
    }

    private Drawable a() {
        g gVar = new g(this.f27307b);
        gVar.O(this.f27306a.getContext());
        androidx.core.graphics.drawable.a.o(gVar, this.f27315j);
        PorterDuff.Mode mode = this.f27314i;
        if (mode != null) {
            androidx.core.graphics.drawable.a.p(gVar, mode);
        }
        gVar.e0(this.f27313h, this.f27316k);
        g gVar2 = new g(this.f27307b);
        gVar2.setTint(0);
        gVar2.d0(this.f27313h, this.f27319n ? p393z8.a.d(this.f27306a, b.f42525s) : 0);
        if (f27304u) {
            g gVar3 = new g(this.f27307b);
            this.f27318m = gVar3;
            androidx.core.graphics.drawable.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(H8.b.d(this.f27317l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f27318m);
            this.f27324s = rippleDrawable;
            return rippleDrawable;
        }
        H8.a aVar = new H8.a(this.f27307b);
        this.f27318m = aVar;
        androidx.core.graphics.drawable.a.o(aVar, H8.b.d(this.f27317l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f27318m});
        this.f27324s = layerDrawable;
        return K(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f27324s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f27304u ? (g) ((LayerDrawable) ((InsetDrawable) this.f27324s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f27324s.getDrawable(!z10 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(boolean z10) {
        this.f27319n = z10;
        J();
    }

    void B(ColorStateList colorStateList) {
        if (this.f27316k != colorStateList) {
            this.f27316k = colorStateList;
            J();
        }
    }

    void C(int i10) {
        if (this.f27313h != i10) {
            this.f27313h = i10;
            J();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.f27315j != colorStateList) {
            this.f27315j = colorStateList;
            if (f() != null) {
                androidx.core.graphics.drawable.a.o(f(), this.f27315j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.f27314i != mode) {
            this.f27314i = mode;
            if (f() == null || this.f27314i == null) {
                return;
            }
            androidx.core.graphics.drawable.a.p(f(), this.f27314i);
        }
    }

    void F(boolean z10) {
        this.f27323r = z10;
    }

    int b() {
        return this.f27312g;
    }

    public int c() {
        return this.f27311f;
    }

    public int d() {
        return this.f27310e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f27324s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f27324s.getNumberOfLayers() > 2 ? (n) this.f27324s.getDrawable(2) : (n) this.f27324s.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f27317l;
    }

    k i() {
        return this.f27307b;
    }

    ColorStateList j() {
        return this.f27316k;
    }

    int k() {
        return this.f27313h;
    }

    ColorStateList l() {
        return this.f27315j;
    }

    PorterDuff.Mode m() {
        return this.f27314i;
    }

    boolean o() {
        return this.f27320o;
    }

    boolean p() {
        return this.f27322q;
    }

    boolean q() {
        return this.f27323r;
    }

    void r(TypedArray typedArray) {
        this.f27308c = typedArray.getDimensionPixelOffset(l.f42925S2, 0);
        this.f27309d = typedArray.getDimensionPixelOffset(l.f42934T2, 0);
        this.f27310e = typedArray.getDimensionPixelOffset(l.f42943U2, 0);
        this.f27311f = typedArray.getDimensionPixelOffset(l.f42952V2, 0);
        if (typedArray.hasValue(l.f42988Z2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(l.f42988Z2, -1);
            this.f27312g = dimensionPixelSize;
            z(this.f27307b.w(dimensionPixelSize));
            this.f27321p = true;
        }
        this.f27313h = typedArray.getDimensionPixelSize(l.f43084j3, 0);
        this.f27314i = u.i(typedArray.getInt(l.f42979Y2, -1), PorterDuff.Mode.SRC_IN);
        this.f27315j = c.a(this.f27306a.getContext(), typedArray, l.f42970X2);
        this.f27316k = c.a(this.f27306a.getContext(), typedArray, l.f43075i3);
        this.f27317l = c.a(this.f27306a.getContext(), typedArray, l.f43066h3);
        this.f27322q = typedArray.getBoolean(l.f42961W2, false);
        this.f27325t = typedArray.getDimensionPixelSize(l.f42998a3, 0);
        this.f27323r = typedArray.getBoolean(l.f43093k3, true);
        int iE = C1382f0.E(this.f27306a);
        int paddingTop = this.f27306a.getPaddingTop();
        int iD = C1382f0.D(this.f27306a);
        int paddingBottom = this.f27306a.getPaddingBottom();
        if (typedArray.hasValue(l.f42916R2)) {
            t();
        } else {
            H();
        }
        C1382f0.D0(this.f27306a, iE + this.f27308c, paddingTop + this.f27310e, iD + this.f27309d, paddingBottom + this.f27311f);
    }

    void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    void t() {
        this.f27320o = true;
        this.f27306a.setSupportBackgroundTintList(this.f27315j);
        this.f27306a.setSupportBackgroundTintMode(this.f27314i);
    }

    void u(boolean z10) {
        this.f27322q = z10;
    }

    void v(int i10) {
        if (this.f27321p && this.f27312g == i10) {
            return;
        }
        this.f27312g = i10;
        this.f27321p = true;
        z(this.f27307b.w(i10));
    }

    public void w(int i10) {
        G(this.f27310e, i10);
    }

    public void x(int i10) {
        G(i10, this.f27311f);
    }

    void y(ColorStateList colorStateList) {
        if (this.f27317l != colorStateList) {
            this.f27317l = colorStateList;
            boolean z10 = f27304u;
            if (z10 && (this.f27306a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f27306a.getBackground()).setColor(H8.b.d(colorStateList));
            } else {
                if (z10 || !(this.f27306a.getBackground() instanceof H8.a)) {
                    return;
                }
                ((H8.a) this.f27306a.getBackground()).setTintList(H8.b.d(colorStateList));
            }
        }
    }

    void z(k kVar) {
        this.f27307b = kVar;
        I(kVar);
    }
}
