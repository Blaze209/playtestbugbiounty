package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.C1382f0;
import androidx.core.view.C1402p0;
import androidx.core.view.C1405r0;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class l0 implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f14874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f14876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f14877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f14878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f14879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f14880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f14882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f14883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f14884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f14885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f14886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1348c f14887n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f14890q;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final p144j.a f14891q;

        a() {
            this.f14891q = new p144j.a(l0.this.f14874a.getContext(), 0, R.id.home, 0, 0, l0.this.f14882i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            Window.Callback callback = l0Var.f14885l;
            if (callback == null || !l0Var.f14886m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f14891q);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends C1405r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14893a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14894b;

        b(int i10) {
            this.f14894b = i10;
        }

        @Override // androidx.core.view.C1405r0, androidx.core.view.InterfaceC1404q0
        public void a(View view) {
            this.f14893a = true;
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            if (this.f14893a) {
                return;
            }
            l0.this.f14874a.setVisibility(this.f14894b);
        }

        @Override // androidx.core.view.C1405r0, androidx.core.view.InterfaceC1404q0
        public void c(View view) {
            l0.this.f14874a.setVisibility(0);
        }
    }

    public l0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, p067e.h.f31400a, p067e.e.f31326n);
    }

    private void F(CharSequence charSequence) {
        this.f14882i = charSequence;
        if ((this.f14875b & 8) != 0) {
            this.f14874a.setTitle(charSequence);
            if (this.f14881h) {
                C1382f0.q0(this.f14874a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f14875b & 4) != 0) {
            if (TextUtils.isEmpty(this.f14884k)) {
                this.f14874a.setNavigationContentDescription(this.f14889p);
            } else {
                this.f14874a.setNavigationContentDescription(this.f14884k);
            }
        }
    }

    private void H() {
        if ((this.f14875b & 4) == 0) {
            this.f14874a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f14874a;
        Drawable drawable = this.f14880g;
        if (drawable == null) {
            drawable = this.f14890q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i10 = this.f14875b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f14879f) == null) {
            drawable = this.f14878e;
        }
        this.f14874a.setLogo(drawable);
    }

    private int y() {
        if (this.f14874a.getNavigationIcon() == null) {
            return 11;
        }
        this.f14890q = this.f14874a.getNavigationIcon();
        return 15;
    }

    public void A(int i10) {
        if (i10 == this.f14889p) {
            return;
        }
        this.f14889p = i10;
        if (TextUtils.isEmpty(this.f14874a.getNavigationContentDescription())) {
            C(this.f14889p);
        }
    }

    public void B(Drawable drawable) {
        this.f14879f = drawable;
        I();
    }

    public void C(int i10) {
        D(i10 == 0 ? null : getContext().getString(i10));
    }

    public void D(CharSequence charSequence) {
        this.f14884k = charSequence;
        G();
    }

    public void E(CharSequence charSequence) {
        this.f14883j = charSequence;
        if ((this.f14875b & 8) != 0) {
            this.f14874a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.J
    public void a(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        if (this.f14887n == null) {
            C1348c c1348c = new C1348c(this.f14874a.getContext());
            this.f14887n = c1348c;
            c1348c.r(p067e.f.f31362h);
        }
        this.f14887n.h(aVar);
        this.f14874a.M((androidx.appcompat.view.menu.e) menu, this.f14887n);
    }

    @Override // androidx.appcompat.widget.J
    public boolean b() {
        return this.f14874a.D();
    }

    @Override // androidx.appcompat.widget.J
    public void c() {
        this.f14886m = true;
    }

    @Override // androidx.appcompat.widget.J
    public void collapseActionView() {
        this.f14874a.f();
    }

    @Override // androidx.appcompat.widget.J
    public boolean d() {
        return this.f14874a.d();
    }

    @Override // androidx.appcompat.widget.J
    public boolean e() {
        return this.f14874a.C();
    }

    @Override // androidx.appcompat.widget.J
    public boolean f() {
        return this.f14874a.y();
    }

    @Override // androidx.appcompat.widget.J
    public boolean g() {
        return this.f14874a.S();
    }

    @Override // androidx.appcompat.widget.J
    public Context getContext() {
        return this.f14874a.getContext();
    }

    @Override // androidx.appcompat.widget.J
    public CharSequence getTitle() {
        return this.f14874a.getTitle();
    }

    @Override // androidx.appcompat.widget.J
    public void h() {
        this.f14874a.g();
    }

    @Override // androidx.appcompat.widget.J
    public void i(a0 a0Var) {
        View view = this.f14876c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f14874a;
            if (parent == toolbar) {
                toolbar.removeView(this.f14876c);
            }
        }
        this.f14876c = a0Var;
        if (a0Var == null || this.f14888o != 2) {
            return;
        }
        this.f14874a.addView(a0Var, 0);
        Toolbar.g gVar = (Toolbar.g) this.f14876c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f13766a = 8388691;
        a0Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.J
    public boolean j() {
        return this.f14874a.x();
    }

    @Override // androidx.appcompat.widget.J
    public void k(int i10) {
        View view;
        int i11 = this.f14875b ^ i10;
        this.f14875b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i11 & 3) != 0) {
                I();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f14874a.setTitle(this.f14882i);
                    this.f14874a.setSubtitle(this.f14883j);
                } else {
                    this.f14874a.setTitle((CharSequence) null);
                    this.f14874a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f14877d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f14874a.addView(view);
            } else {
                this.f14874a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.J
    public Menu l() {
        return this.f14874a.getMenu();
    }

    @Override // androidx.appcompat.widget.J
    public void m(int i10) {
        B(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.J
    public int n() {
        return this.f14888o;
    }

    @Override // androidx.appcompat.widget.J
    public C1402p0 o(int i10, long j10) {
        return C1382f0.e(this.f14874a).b(i10 == 0 ? 1.0f : 0.0f).f(j10).h(new b(i10));
    }

    @Override // androidx.appcompat.widget.J
    public void p(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f14874a.N(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.J
    public void q(int i10) {
        this.f14874a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.J
    public ViewGroup r() {
        return this.f14874a;
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.J
    public void setTitle(CharSequence charSequence) {
        this.f14881h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowCallback(Window.Callback callback) {
        this.f14885l = callback;
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f14881h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public int t() {
        return this.f14875b;
    }

    @Override // androidx.appcompat.widget.J
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void w(Drawable drawable) {
        this.f14880g = drawable;
        H();
    }

    @Override // androidx.appcompat.widget.J
    public void x(boolean z10) {
        this.f14874a.setCollapsible(z10);
    }

    public void z(View view) {
        View view2 = this.f14877d;
        if (view2 != null && (this.f14875b & 16) != 0) {
            this.f14874a.removeView(view2);
        }
        this.f14877d = view;
        if (view == null || (this.f14875b & 16) == 0) {
            return;
        }
        this.f14874a.addView(view);
    }

    public l0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f14888o = 0;
        this.f14889p = 0;
        this.f14874a = toolbar;
        this.f14882i = toolbar.getTitle();
        this.f14883j = toolbar.getSubtitle();
        this.f14881h = this.f14882i != null;
        this.f14880g = toolbar.getNavigationIcon();
        h0 h0VarV = h0.v(toolbar.getContext(), null, p067e.j.f31539a, p067e.a.f31250c, 0);
        this.f14890q = h0VarV.g(p067e.j.f31594l);
        if (z10) {
            CharSequence charSequenceP = h0VarV.p(p067e.j.f31624r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                setTitle(charSequenceP);
            }
            CharSequence charSequenceP2 = h0VarV.p(p067e.j.f31614p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                E(charSequenceP2);
            }
            Drawable drawableG = h0VarV.g(p067e.j.f31604n);
            if (drawableG != null) {
                B(drawableG);
            }
            Drawable drawableG2 = h0VarV.g(p067e.j.f31599m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f14880g == null && (drawable = this.f14890q) != null) {
                w(drawable);
            }
            k(h0VarV.k(p067e.j.f31574h, 0));
            int iN = h0VarV.n(p067e.j.f31569g, 0);
            if (iN != 0) {
                z(LayoutInflater.from(this.f14874a.getContext()).inflate(iN, (ViewGroup) this.f14874a, false));
                k(this.f14875b | 16);
            }
            int iM = h0VarV.m(p067e.j.f31584j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f14874a.getLayoutParams();
                layoutParams.height = iM;
                this.f14874a.setLayoutParams(layoutParams);
            }
            int iE = h0VarV.e(p067e.j.f31564f, -1);
            int iE2 = h0VarV.e(p067e.j.f31559e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f14874a.L(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = h0VarV.n(p067e.j.f31629s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f14874a;
                toolbar2.P(toolbar2.getContext(), iN2);
            }
            int iN3 = h0VarV.n(p067e.j.f31619q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f14874a;
                toolbar3.O(toolbar3.getContext(), iN3);
            }
            int iN4 = h0VarV.n(p067e.j.f31609o, 0);
            if (iN4 != 0) {
                this.f14874a.setPopupTheme(iN4);
            }
        } else {
            this.f14875b = y();
        }
        h0VarV.x();
        A(i10);
        this.f14884k = this.f14874a.getNavigationContentDescription();
        this.f14874a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(Drawable drawable) {
        this.f14878e = drawable;
        I();
    }

    @Override // androidx.appcompat.widget.J
    public void s(boolean z10) {
    }
}
