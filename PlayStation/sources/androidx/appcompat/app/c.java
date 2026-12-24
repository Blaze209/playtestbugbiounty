package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.n0;
import androidx.p018lifecycle.C1430V;
import androidx.p018lifecycle.View;
import p002a.M;

/* JADX INFO: compiled from: AppCompatActivity.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.fragment.app.j implements d, androidx.core.app.x.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private f f13770U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Resources f13771V;

    /* JADX INFO: compiled from: AppCompatActivity.java */
    class a implements w2.d.c {
        a() {
        }

        @Override // w2.d.c
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.t0().D(bundle);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: AppCompatActivity.java */
    class b implements p019b.b {
        b() {
        }

        @Override // p019b.b
        public void a(Context context) {
            f fVarT0 = c.this.t0();
            fVarT0.u();
            fVarT0.z(c.this.A().b("androidx:appcompat"));
        }
    }

    public c() {
        v0();
    }

    private boolean D0(KeyEvent keyEvent) {
        return false;
    }

    private void v0() {
        A().h("androidx:appcompat", new a());
        S(new b());
    }

    private void w0() {
        View.a(getWindow().getDecorView(), this);
        C1430V.a(getWindow().getDecorView(), this);
        p342w2.g.a(getWindow().getDecorView(), this);
        M.a(getWindow().getDecorView(), this);
    }

    public boolean C0() {
        Intent intentN = n();
        if (intentN == null) {
            return false;
        }
        if (!G0(intentN)) {
            F0(intentN);
            return true;
        }
        androidx.core.app.x xVarM = androidx.core.app.x.m(this);
        x0(xVarM);
        A0(xVarM);
        xVarM.n();
        try {
            androidx.core.app.b.r(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void E0(Toolbar toolbar) {
        t0().O(toolbar);
    }

    public void F0(Intent intent) {
        androidx.core.app.k.e(this, intent);
    }

    public boolean G0(Intent intent) {
        return androidx.core.app.k.f(this, intent);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void addContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        w0();
        t0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(t0().i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarU0 = u0();
        if (getWindow().hasFeature(0)) {
            if (aVarU0 == null || !aVarU0.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.i, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarU0 = u0();
        if (keyCode == 82 && aVarU0 != null && aVarU0.p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends android.view.View> T findViewById(int i10) {
        return (T) t0().l(i10);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return t0().r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f13771V == null && n0.c()) {
            this.f13771V = new n0(this, super.getResources());
        }
        Resources resources = this.f13771V;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        t0().v();
    }

    @Override // androidx.core.app.x.a
    public Intent n() {
        return androidx.core.app.k.a(this);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        t0().y(configuration);
        if (this.f13771V != null) {
            this.f13771V.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        B0();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        t0().A();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (D0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarU0 = u0();
        if (menuItem.getItemId() != 16908332 || aVarU0 == null || (aVarU0.j() & 4) == 0) {
            return false;
        }
        return C0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        t0().B(bundle);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        t0().C();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStart() {
        super.onStart();
        t0().E();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStop() {
        super.onStop();
        t0().F();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        t0().Q(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarU0 = u0();
        if (getWindow().hasFeature(0)) {
            if (aVarU0 == null || !aVarU0.q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b q(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void setContentView(int i10) {
        w0();
        t0().J(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        t0().P(i10);
    }

    public f t0() {
        if (this.f13770U == null) {
            this.f13770U = f.j(this, this);
        }
        return this.f13770U;
    }

    public androidx.appcompat.app.a u0() {
        return t0().t();
    }

    public void x0(androidx.core.app.x xVar) {
        xVar.c(this);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void setContentView(android.view.View view) {
        w0();
        t0().K(view);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void setContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        w0();
        t0().L(view, layoutParams);
    }

    @Deprecated
    public void B0() {
    }

    public void A0(androidx.core.app.x xVar) {
    }

    @Override // androidx.appcompat.app.d
    public void h(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void j(androidx.appcompat.view.b bVar) {
    }

    protected void y0(androidx.core.os.h hVar) {
    }

    protected void z0(int i10) {
    }
}
