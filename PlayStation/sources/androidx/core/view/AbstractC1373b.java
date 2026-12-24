package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionProvider.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1373b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0210b f16371c;

    /* JADX INFO: renamed from: androidx.core.view.b$a */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface InterfaceC0210b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC1373b(Context context) {
        this.f16369a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f16371c = null;
        this.f16370b = null;
    }

    public void i(a aVar) {
        this.f16370b = aVar;
    }

    public void j(InterfaceC0210b interfaceC0210b) {
        if (this.f16371c != null && interfaceC0210b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f16371c = interfaceC0210b;
    }

    public void f(SubMenu subMenu) {
    }
}
