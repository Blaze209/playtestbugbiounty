package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1442l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f16307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<F> f16308b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<F, a> f16309c = new HashMap();

    /* JADX INFO: compiled from: MenuHostHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC1440j f16310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC1442l f16311b;

        void a() {
            this.f16310a.c(this.f16311b);
            this.f16311b = null;
        }
    }

    public C(Runnable runnable) {
        this.f16307a = runnable;
    }

    public void a(F f10) {
        this.f16308b.add(f10);
        this.f16307a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator<F> it = this.f16308b.iterator();
        while (it.hasNext()) {
            it.next().c(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator<F> it = this.f16308b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator<F> it = this.f16308b.iterator();
        while (it.hasNext()) {
            if (it.next().a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator<F> it = this.f16308b.iterator();
        while (it.hasNext()) {
            it.next().d(menu);
        }
    }

    public void f(F f10) {
        this.f16308b.remove(f10);
        a aVarRemove = this.f16309c.remove(f10);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f16307a.run();
    }
}
