package p356x1;

import Z0.Y;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p037c1.C1774a;
import p085f1.H;
import p161k1.B1;
import p221o1.t;

/* JADX INFO: renamed from: x1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3261a implements D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList<D.c> f48957q = new ArrayList<>(1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HashSet<D.c> f48958u = new HashSet<>(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final K.a f48959v = new K.a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final t.a f48960w = new t.a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Looper f48961x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Y f48962y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private B1 f48963z;

    protected final B1 B() {
        return (B1) C1774a.j(this.f48963z);
    }

    protected final boolean C() {
        return !this.f48958u.isEmpty();
    }

    protected abstract void D(H h10);

    protected final void E(Y y10) {
        this.f48962y = y10;
        Iterator<D.c> it = this.f48957q.iterator();
        while (it.hasNext()) {
            it.next().a(this, y10);
        }
    }

    protected abstract void F();

    @Override // p356x1.D
    public final void a(D.c cVar) {
        boolean zIsEmpty = this.f48958u.isEmpty();
        this.f48958u.remove(cVar);
        if (zIsEmpty || !this.f48958u.isEmpty()) {
            return;
        }
        z();
    }

    @Override // p356x1.D
    public final void d(Handler handler, K k10) {
        C1774a.f(handler);
        C1774a.f(k10);
        this.f48959v.g(handler, k10);
    }

    @Override // p356x1.D
    public final void g(D.c cVar) {
        this.f48957q.remove(cVar);
        if (!this.f48957q.isEmpty()) {
            a(cVar);
            return;
        }
        this.f48961x = null;
        this.f48962y = null;
        this.f48963z = null;
        this.f48958u.clear();
        F();
    }

    @Override // p356x1.D
    public final void h(t tVar) {
        this.f48960w.t(tVar);
    }

    @Override // p356x1.D
    public final void i(Handler handler, t tVar) {
        C1774a.f(handler);
        C1774a.f(tVar);
        this.f48960w.g(handler, tVar);
    }

    @Override // p356x1.D
    public final void r(D.c cVar, H h10, B1 b10) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f48961x;
        C1774a.a(looper == null || looper == looperMyLooper);
        this.f48963z = b10;
        Y y10 = this.f48962y;
        this.f48957q.add(cVar);
        if (this.f48961x == null) {
            this.f48961x = looperMyLooper;
            this.f48958u.add(cVar);
            D(h10);
        } else if (y10 != null) {
            s(cVar);
            cVar.a(this, y10);
        }
    }

    @Override // p356x1.D
    public final void s(D.c cVar) {
        C1774a.f(this.f48961x);
        boolean zIsEmpty = this.f48958u.isEmpty();
        this.f48958u.add(cVar);
        if (zIsEmpty) {
            A();
        }
    }

    @Override // p356x1.D
    public final void t(K k10) {
        this.f48959v.B(k10);
    }

    protected final t.a v(int i10, D.b bVar) {
        return this.f48960w.u(i10, bVar);
    }

    protected final t.a w(D.b bVar) {
        return this.f48960w.u(0, bVar);
    }

    protected final K.a x(int i10, D.b bVar) {
        return this.f48959v.E(i10, bVar);
    }

    protected final K.a y(D.b bVar) {
        return this.f48959v.E(0, bVar);
    }

    protected void A() {
    }

    protected void z() {
    }
}
