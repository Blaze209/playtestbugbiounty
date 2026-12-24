package T;

import android.annotation.SuppressLint;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3241j;
import p354x.InterfaceC3250o;
import p354x.K0;

/* JADX INFO: compiled from: LifecycleCamera.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class b implements InterfaceC1443m, InterfaceC3239i {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC1444n f8445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final G.f f8446v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f8444q = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile boolean f8447w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f8448x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f8449y = false;

    b(InterfaceC1444n interfaceC1444n, G.f fVar) {
        this.f8445u = interfaceC1444n;
        this.f8446v = fVar;
        if (interfaceC1444n.p().getState().d(AbstractC1440j.b.STARTED)) {
            fVar.n();
        } else {
            fVar.A();
        }
        interfaceC1444n.p().a(this);
    }

    @Override // p354x.InterfaceC3239i
    public InterfaceC3241j a() {
        return this.f8446v.a();
    }

    @Override // p354x.InterfaceC3239i
    public InterfaceC3250o d() {
        return this.f8446v.d();
    }

    void f(Collection<K0> collection) {
        synchronized (this.f8444q) {
            this.f8446v.g(collection);
        }
    }

    public G.f g() {
        return this.f8446v;
    }

    public InterfaceC1444n n() {
        InterfaceC1444n interfaceC1444n;
        synchronized (this.f8444q) {
            interfaceC1444n = this.f8445u;
        }
        return interfaceC1444n;
    }

    @y(AbstractC1440j.a.ON_DESTROY)
    public void onDestroy(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8444q) {
            G.f fVar = this.f8446v;
            fVar.a0(fVar.J());
        }
    }

    @y(AbstractC1440j.a.ON_PAUSE)
    public void onPause(InterfaceC1444n interfaceC1444n) {
        this.f8446v.j(false);
    }

    @y(AbstractC1440j.a.ON_RESUME)
    public void onResume(InterfaceC1444n interfaceC1444n) {
        this.f8446v.j(true);
    }

    @y(AbstractC1440j.a.ON_START)
    public void onStart(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8444q) {
            try {
                if (!this.f8448x && !this.f8449y) {
                    this.f8446v.n();
                    this.f8447w = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @y(AbstractC1440j.a.ON_STOP)
    public void onStop(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8444q) {
            try {
                if (!this.f8448x && !this.f8449y) {
                    this.f8446v.A();
                    this.f8447w = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    InterfaceC3250o s() {
        return this.f8446v.G();
    }

    public List<K0> t() {
        List<K0> listUnmodifiableList;
        synchronized (this.f8444q) {
            listUnmodifiableList = Collections.unmodifiableList(this.f8446v.J());
        }
        return listUnmodifiableList;
    }

    public boolean u(K0 k10) {
        boolean zContains;
        synchronized (this.f8444q) {
            zContains = this.f8446v.J().contains(k10);
        }
        return zContains;
    }

    public void v() {
        synchronized (this.f8444q) {
            try {
                if (this.f8448x) {
                    return;
                }
                onStop(this.f8445u);
                this.f8448x = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(Collection<K0> collection) {
        synchronized (this.f8444q) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f8446v.J());
            this.f8446v.a0(arrayList);
        }
    }

    void x() {
        synchronized (this.f8444q) {
            G.f fVar = this.f8446v;
            fVar.a0(fVar.J());
        }
    }

    public void y() {
        synchronized (this.f8444q) {
            try {
                if (this.f8448x) {
                    this.f8448x = false;
                    if (this.f8445u.p().getState().d(AbstractC1440j.b.STARTED)) {
                        onStart(this.f8445u);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
