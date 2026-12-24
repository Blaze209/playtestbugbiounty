package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l0;
import androidx.core.view.C1382f0;
import java.util.ArrayList;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: classes.dex */
class u extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final J f13906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f13907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final h.f f13908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f13909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f13912g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f13913h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f13914i;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.z();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return u.this.f13907b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements androidx.appcompat.view.menu.j.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f13917q;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (this.f13917q) {
                return;
            }
            this.f13917q = true;
            u.this.f13906a.h();
            u.this.f13907b.onPanelClosed(108, eVar);
            this.f13917q = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            u.this.f13907b.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements androidx.appcompat.view.menu.e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (u.this.f13906a.b()) {
                u.this.f13907b.onPanelClosed(108, eVar);
            } else if (u.this.f13907b.onPreparePanel(0, null, eVar)) {
                u.this.f13907b.onMenuOpened(108, eVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e implements h.f {
        e() {
        }

        @Override // androidx.appcompat.app.h.f
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            u uVar = u.this;
            if (uVar.f13909d) {
                return false;
            }
            uVar.f13906a.c();
            u.this.f13909d = true;
            return false;
        }

        @Override // androidx.appcompat.app.h.f
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(u.this.f13906a.getContext());
            }
            return null;
        }
    }

    u(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f13914i = bVar;
        p340w0.f.g(toolbar);
        l0 l0Var = new l0(toolbar, false);
        this.f13906a = l0Var;
        this.f13907b = (Window.Callback) p340w0.f.g(callback);
        l0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        l0Var.setWindowTitle(charSequence);
        this.f13908c = new e();
    }

    private Menu y() {
        if (!this.f13910e) {
            this.f13906a.p(new c(), new d());
            this.f13910e = true;
        }
        return this.f13906a.l();
    }

    public void A(int i10, int i11) {
        this.f13906a.k((i10 & i11) | ((~i11) & this.f13906a.t()));
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f13906a.f();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f13906a.j()) {
            return false;
        }
        this.f13906a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f13911f) {
            return;
        }
        this.f13911f = z10;
        int size = this.f13912g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13912g.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f13906a.t();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        return this.f13906a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f13906a.r().removeCallbacks(this.f13913h);
        C1382f0.f0(this.f13906a.r(), this.f13913h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f13906a.r().removeCallbacks(this.f13913h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuY = y();
        if (menuY == null) {
            return false;
        }
        menuY.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuY.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f13906a.g();
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        A(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(Drawable drawable) {
        this.f13906a.w(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f13906a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f13906a.setWindowTitle(charSequence);
    }

    void z() {
        Menu menuY = y();
        androidx.appcompat.view.menu.e eVar = menuY instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuY : null;
        if (eVar != null) {
            eVar.i0();
        }
        try {
            menuY.clear();
            if (!this.f13907b.onCreatePanelMenu(0, menuY) || !this.f13907b.onPreparePanel(0, null, menuY)) {
                menuY.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.h0();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
    }
}
