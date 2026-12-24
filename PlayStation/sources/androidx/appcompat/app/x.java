package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a0;
import androidx.core.view.C1382f0;
import androidx.core.view.C1402p0;
import androidx.core.view.C1405r0;
import androidx.core.view.InterfaceC1404q0;
import androidx.core.view.InterfaceC1407s0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Interpolator f13931E = new AccelerateInterpolator();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Interpolator f13932F = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f13933A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f13937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f13939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f13940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f13941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    J f13942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f13943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f13944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a0 f13945i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f13949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f13950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f13951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13952p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13954r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f13957u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f13958v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f13959w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f13961y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f13962z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f13946j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13947k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f13953q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13955s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f13956t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f13960x = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final InterfaceC1404q0 f13934B = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final InterfaceC1404q0 f13935C = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final InterfaceC1407s0 f13936D = new c();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends C1405r0 {
        a() {
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            View view2;
            x xVar = x.this;
            if (xVar.f13956t && (view2 = xVar.f13944h) != null) {
                view2.setTranslationY(0.0f);
                x.this.f13941e.setTranslationY(0.0f);
            }
            x.this.f13941e.setVisibility(8);
            x.this.f13941e.setTransitioning(false);
            x xVar2 = x.this;
            xVar2.f13961y = null;
            xVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = x.this.f13940d;
            if (actionBarOverlayLayout != null) {
                C1382f0.k0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends C1405r0 {
        b() {
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            x xVar = x.this;
            xVar.f13961y = null;
            xVar.f13941e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements InterfaceC1407s0 {
        c() {
        }

        @Override // androidx.core.view.InterfaceC1407s0
        public void a(View view) {
            ((View) x.this.f13941e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final Context f13966v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f13967w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private androidx.appcompat.view.b.a f13968x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private WeakReference<View> f13969y;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f13966v = context;
            this.f13968x = aVar;
            androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(context).X(1);
            this.f13967w = eVarX;
            eVarX.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f13968x;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f13968x == null) {
                return;
            }
            k();
            x.this.f13943g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            x xVar = x.this;
            if (xVar.f13949m != this) {
                return;
            }
            if (x.z(xVar.f13957u, xVar.f13958v, false)) {
                this.f13968x.a(this);
            } else {
                x xVar2 = x.this;
                xVar2.f13950n = this;
                xVar2.f13951o = this.f13968x;
            }
            this.f13968x = null;
            x.this.y(false);
            x.this.f13943g.g();
            x xVar3 = x.this;
            xVar3.f13940d.setHideOnContentScrollEnabled(xVar3.f13933A);
            x.this.f13949m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f13969y;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f13967w;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f13966v);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return x.this.f13943g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return x.this.f13943g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (x.this.f13949m != this) {
                return;
            }
            this.f13967w.i0();
            try {
                this.f13968x.c(this, this.f13967w);
            } finally {
                this.f13967w.h0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return x.this.f13943g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            x.this.f13943g.setCustomView(view);
            this.f13969y = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(x.this.f13937a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            x.this.f13943g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(x.this.f13937a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            x.this.f13943g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            x.this.f13943g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f13967w.i0();
            try {
                return this.f13968x.b(this, this.f13967w);
            } finally {
                this.f13967w.h0();
            }
        }
    }

    public x(Activity activity, boolean z10) {
        this.f13939c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z10) {
            return;
        }
        this.f13944h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J D(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    private void F() {
        if (this.f13959w) {
            this.f13959w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f13940d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(p067e.f.f31371q);
        this.f13940d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f13942f = D(view.findViewById(p067e.f.f31355a));
        this.f13943g = (ActionBarContextView) view.findViewById(p067e.f.f31361g);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(p067e.f.f31357c);
        this.f13941e = actionBarContainer;
        J j10 = this.f13942f;
        if (j10 == null || this.f13943g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f13937a = j10.getContext();
        boolean z10 = (this.f13942f.t() & 4) != 0;
        if (z10) {
            this.f13948l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f13937a);
        L(aVarB.a() || z10);
        J(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f13937a.obtainStyledAttributes(null, p067e.j.f31539a, p067e.a.f31250c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31589k, false)) {
            K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p067e.j.f31579i, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void J(boolean z10) {
        this.f13954r = z10;
        if (z10) {
            this.f13941e.setTabContainer(null);
            this.f13942f.i(this.f13945i);
        } else {
            this.f13942f.i(null);
            this.f13941e.setTabContainer(this.f13945i);
        }
        boolean z11 = E() == 2;
        a0 a0Var = this.f13945i;
        if (a0Var != null) {
            if (z11) {
                a0Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f13940d;
                if (actionBarOverlayLayout != null) {
                    C1382f0.k0(actionBarOverlayLayout);
                }
            } else {
                a0Var.setVisibility(8);
            }
        }
        this.f13942f.x(!this.f13954r && z11);
        this.f13940d.setHasNonEmbeddedTabs(!this.f13954r && z11);
    }

    private boolean M() {
        return this.f13941e.isLaidOut();
    }

    private void N() {
        if (this.f13959w) {
            return;
        }
        this.f13959w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f13940d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z10) {
        if (z(this.f13957u, this.f13958v, this.f13959w)) {
            if (this.f13960x) {
                return;
            }
            this.f13960x = true;
            C(z10);
            return;
        }
        if (this.f13960x) {
            this.f13960x = false;
            B(z10);
        }
    }

    static boolean z(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    void A() {
        androidx.appcompat.view.b.a aVar = this.f13951o;
        if (aVar != null) {
            aVar.a(this.f13950n);
            this.f13950n = null;
            this.f13951o = null;
        }
    }

    public void B(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f13961y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f13955s != 0 || (!this.f13962z && !z10)) {
            this.f13934B.b(null);
            return;
        }
        this.f13941e.setAlpha(1.0f);
        this.f13941e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f13941e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f13941e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C1402p0 c1402p0M = C1382f0.e(this.f13941e).m(f10);
        c1402p0M.k(this.f13936D);
        hVar2.c(c1402p0M);
        if (this.f13956t && (view = this.f13944h) != null) {
            hVar2.c(C1382f0.e(view).m(f10));
        }
        hVar2.f(f13931E);
        hVar2.e(250L);
        hVar2.g(this.f13934B);
        this.f13961y = hVar2;
        hVar2.h();
    }

    public void C(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f13961y;
        if (hVar != null) {
            hVar.a();
        }
        this.f13941e.setVisibility(0);
        if (this.f13955s == 0 && (this.f13962z || z10)) {
            this.f13941e.setTranslationY(0.0f);
            float f10 = -this.f13941e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f13941e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f13941e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            C1402p0 c1402p0M = C1382f0.e(this.f13941e).m(0.0f);
            c1402p0M.k(this.f13936D);
            hVar2.c(c1402p0M);
            if (this.f13956t && (view2 = this.f13944h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(C1382f0.e(this.f13944h).m(0.0f));
            }
            hVar2.f(f13932F);
            hVar2.e(250L);
            hVar2.g(this.f13935C);
            this.f13961y = hVar2;
            hVar2.h();
        } else {
            this.f13941e.setAlpha(1.0f);
            this.f13941e.setTranslationY(0.0f);
            if (this.f13956t && (view = this.f13944h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f13935C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f13940d;
        if (actionBarOverlayLayout != null) {
            C1382f0.k0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f13942f.n();
    }

    public void H(int i10, int i11) {
        int iT = this.f13942f.t();
        if ((i11 & 4) != 0) {
            this.f13948l = true;
        }
        this.f13942f.k((i10 & i11) | ((~i11) & iT));
    }

    public void I(float f10) {
        C1382f0.v0(this.f13941e, f10);
    }

    public void K(boolean z10) {
        if (z10 && !this.f13940d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f13933A = z10;
        this.f13940d.setHideOnContentScrollEnabled(z10);
    }

    public void L(boolean z10) {
        this.f13942f.s(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f13958v) {
            this.f13958v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f13956t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f13958v) {
            return;
        }
        this.f13958v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f13961y;
        if (hVar != null) {
            hVar.a();
            this.f13961y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i10) {
        this.f13955s = i10;
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        J j10 = this.f13942f;
        if (j10 == null || !j10.j()) {
            return false;
        }
        this.f13942f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f13952p) {
            return;
        }
        this.f13952p = z10;
        int size = this.f13953q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13953q.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f13942f.t();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f13938b == null) {
            TypedValue typedValue = new TypedValue();
            this.f13937a.getTheme().resolveAttribute(p067e.a.f31254g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f13938b = new ContextThemeWrapper(this.f13937a, i10);
            } else {
                this.f13938b = this.f13937a;
            }
        }
        return this.f13938b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f13937a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f13949m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        if (this.f13948l) {
            return;
        }
        s(z10);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        H(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(Drawable drawable) {
        this.f13942f.w(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f13962z = z10;
        if (z10 || (hVar = this.f13961y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f13942f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f13942f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f13949m;
        if (dVar != null) {
            dVar.c();
        }
        this.f13940d.setHideOnContentScrollEnabled(false);
        this.f13943g.k();
        d dVar2 = new d(this.f13943g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f13949m = dVar2;
        dVar2.k();
        this.f13943g.h(dVar2);
        y(true);
        return dVar2;
    }

    public void y(boolean z10) {
        C1402p0 c1402p0O;
        C1402p0 c1402p0F;
        if (z10) {
            N();
        } else {
            F();
        }
        if (!M()) {
            if (z10) {
                this.f13942f.q(4);
                this.f13943g.setVisibility(0);
                return;
            } else {
                this.f13942f.q(0);
                this.f13943g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c1402p0F = this.f13942f.o(4, 100L);
            c1402p0O = this.f13943g.f(0, 200L);
        } else {
            c1402p0O = this.f13942f.o(0, 200L);
            c1402p0F = this.f13943g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(c1402p0F, c1402p0O);
        hVar.h();
    }

    public x(Dialog dialog) {
        G(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
