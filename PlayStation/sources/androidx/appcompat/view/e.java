package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f13980A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f13981B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Context f13982v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ActionBarContextView f13983w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b.a f13984x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private WeakReference<View> f13985y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f13986z;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f13982v = context;
        this.f13983w = actionBarContextView;
        this.f13984x = aVar;
        androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).X(1);
        this.f13981B = eVarX;
        eVarX.W(this);
        this.f13980A = z10;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f13984x.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f13983w.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f13986z) {
            return;
        }
        this.f13986z = true;
        this.f13984x.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f13985y;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f13981B;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f13983w.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f13983w.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f13983w.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f13984x.c(this, this.f13981B);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f13983w.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f13983w.setCustomView(view);
        this.f13985y = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f13982v.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f13983w.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f13982v.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f13983w.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f13983w.setTitleOptional(z10);
    }
}
