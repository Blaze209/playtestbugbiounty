package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.W;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final int f14218O = p067e.g.f31393m;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f14219A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final W f14220B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private PopupWindow.OnDismissListener f14223E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private View f14224F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    View f14225G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private j.a f14226H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    ViewTreeObserver f14227I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f14228J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f14229K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f14230L;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f14232N;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f14233u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final e f14234v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d f14235w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f14236x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f14237y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f14238z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f14221C = new a();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f14222D = new b();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f14231M = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.a() || l.this.f14220B.B()) {
                return;
            }
            View view = l.this.f14225G;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f14220B.b();
            }
        }
    }

    public l(Context context, e eVar, View view, int i10, int i11, boolean z10) {
        this.f14233u = context;
        this.f14234v = eVar;
        this.f14236x = z10;
        this.f14235w = new d(eVar, LayoutInflater.from(context), z10, f14218O);
        this.f14238z = i10;
        this.f14219A = i11;
        Resources resources = context.getResources();
        this.f14237y = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p067e.d.f31286d));
        this.f14224F = view;
        this.f14220B = new W(context, null, i10, i11);
        eVar.c(this, context);
    }

    private boolean B() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f14228J || (view = this.f14224F) == null) {
            return false;
        }
        this.f14225G = view;
        this.f14220B.K(this);
        this.f14220B.L(this);
        this.f14220B.J(true);
        View view2 = this.f14225G;
        boolean z10 = this.f14227I == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f14227I = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f14221C);
        }
        view2.addOnAttachStateChangeListener(this.f14222D);
        this.f14220B.D(view2);
        this.f14220B.G(this.f14231M);
        if (!this.f14229K) {
            this.f14230L = h.q(this.f14235w, null, this.f14233u, this.f14237y);
            this.f14229K = true;
        }
        this.f14220B.F(this.f14230L);
        this.f14220B.I(2);
        this.f14220B.H(p());
        this.f14220B.b();
        ListView listViewK = this.f14220B.k();
        listViewK.setOnKeyListener(this);
        if (this.f14232N && this.f14234v.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f14233u).inflate(p067e.g.f31392l, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f14234v.z());
            }
            frameLayout.setEnabled(false);
            listViewK.addHeaderView(frameLayout, null, false);
        }
        this.f14220B.p(this.f14235w);
        this.f14220B.b();
        return true;
    }

    @Override // p144j.e
    public boolean a() {
        return !this.f14228J && this.f14220B.a();
    }

    @Override // p144j.e
    public void b() {
        if (!B()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        if (eVar != this.f14234v) {
            return;
        }
        dismiss();
        j.a aVar = this.f14226H;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        this.f14229K = false;
        d dVar = this.f14235w;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // p144j.e
    public void dismiss() {
        if (a()) {
            this.f14220B.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f14226H = aVar;
    }

    @Override // p144j.e
    public ListView k() {
        return this.f14220B.k();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f14233u, mVar, this.f14225G, this.f14236x, this.f14238z, this.f14219A);
            iVar.j(this.f14226H);
            iVar.g(h.z(mVar));
            iVar.i(this.f14223E);
            this.f14223E = null;
            this.f14234v.e(false);
            int iD = this.f14220B.d();
            int iO = this.f14220B.o();
            if ((Gravity.getAbsoluteGravity(this.f14231M, this.f14224F.getLayoutDirection()) & 7) == 5) {
                iD += this.f14224F.getWidth();
            }
            if (iVar.n(iD, iO)) {
                j.a aVar = this.f14226H;
                if (aVar == null) {
                    return true;
                }
                aVar.d(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f14228J = true;
        this.f14234v.close();
        ViewTreeObserver viewTreeObserver = this.f14227I;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f14227I = this.f14225G.getViewTreeObserver();
            }
            this.f14227I.removeGlobalOnLayoutListener(this.f14221C);
            this.f14227I = null;
        }
        this.f14225G.removeOnAttachStateChangeListener(this.f14222D);
        PopupWindow.OnDismissListener onDismissListener = this.f14223E;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(View view) {
        this.f14224F = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z10) {
        this.f14235w.d(z10);
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i10) {
        this.f14231M = i10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i10) {
        this.f14220B.f(i10);
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f14223E = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void x(boolean z10) {
        this.f14232N = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void y(int i10) {
        this.f14220B.l(i10);
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f14227I;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f14227I = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f14227I.removeGlobalOnLayoutListener(lVar.f14221C);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(e eVar) {
    }
}
