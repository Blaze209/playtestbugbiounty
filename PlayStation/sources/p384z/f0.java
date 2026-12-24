package p384z;

import D.s;
import F.c;
import F.n;
import android.util.Log;
import androidx.camera.core.e;
import com.google.common.util.concurrent.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p340w0.f;
import p354x.C3236g0;
import p354x.Y;

/* JADX INFO: compiled from: TakePictureManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 implements b0, e.a, l0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C f50309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    D f50310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Y f50311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Y> f50312e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<l0> f50308a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f50313f = false;

    /* JADX INFO: compiled from: TakePictureManagerImpl.java */
    class a implements c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3335m f50314a;

        a(C3335m c3335m) {
            this.f50314a = c3335m;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (this.f50314a.b()) {
                return;
            }
            int iF = this.f50314a.a().get(0).f();
            if (th instanceof Y) {
                f0.this.f50310c.j(b0.a.c(iF, (Y) th));
            } else {
                f0.this.f50310c.j(b0.a.c(iF, new Y(2, "Failed to submit capture request", th)));
            }
            f0.this.f50309b.c();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            f0.this.f50309b.c();
        }
    }

    public f0(C c10) {
        s.b();
        this.f50309b = c10;
        this.f50312e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f50311d = null;
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Y y10) {
        this.f50312e.remove(y10);
    }

    private q<Void> n(C3335m c3335m) {
        s.b();
        this.f50309b.b();
        q<Void> qVarA = this.f50309b.a(c3335m.a());
        n.j(qVarA, new a(c3335m), E.c.e());
        return qVarA;
    }

    private void o(final Y y10) {
        f.i(!j());
        this.f50311d = y10;
        y10.o().d(new Runnable() { // from class: z.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50299q.l();
            }
        }, E.c.b());
        this.f50312e.add(y10);
        y10.p().d(new Runnable() { // from class: z.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50302q.m(y10);
            }
        }, E.c.b());
    }

    @Override // p384z.b0
    public void a() {
        s.b();
        this.f50313f = true;
        Y y10 = this.f50311d;
        if (y10 != null) {
            y10.m();
        }
    }

    @Override // p384z.b0
    public void b(D d10) {
        s.b();
        this.f50310c = d10;
        d10.k(this);
    }

    @Override // androidx.camera.core.e.a
    public void c(androidx.camera.core.n nVar) {
        E.c.e().execute(new Runnable() { // from class: z.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50296q.k();
            }
        });
    }

    @Override // p384z.b0
    public void d() {
        s.b();
        this.f50313f = false;
        k();
    }

    @Override // p384z.b0
    public void e() {
        s.b();
        Y y10 = new Y(3, "Camera is closed.", null);
        Iterator<l0> it = this.f50308a.iterator();
        while (it.hasNext()) {
            it.next().C(y10);
        }
        this.f50308a.clear();
        Iterator it2 = new ArrayList(this.f50312e).iterator();
        while (it2.hasNext()) {
            ((Y) it2.next()).l(y10);
        }
    }

    @Override // z.l0.a
    public void f(l0 l0Var) {
        s.b();
        C3236g0.a("TakePictureManagerImpl", "Add a new request for retrying.");
        this.f50308a.addFirst(l0Var);
        k();
    }

    @Override // p384z.b0
    public void g(l0 l0Var) {
        s.b();
        this.f50308a.offer(l0Var);
        k();
    }

    public boolean j() {
        return this.f50311d != null;
    }

    void k() {
        s.b();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (j()) {
            Log.d("TakePictureManagerImpl", "There is already a request in-flight.");
            return;
        }
        if (this.f50313f) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        if (this.f50310c.h() == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        l0 l0VarPoll = this.f50308a.poll();
        if (l0VarPoll == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
            return;
        }
        Y y10 = new Y(l0VarPoll, this);
        o(y10);
        p340w0.c<C3335m, V> cVarE = this.f50310c.e(l0VarPoll, y10, y10.o());
        C3335m c3335m = cVarE.f47942a;
        Objects.requireNonNull(c3335m);
        V v10 = cVarE.f47943b;
        Objects.requireNonNull(v10);
        this.f50310c.m(v10);
        y10.u(n(c3335m));
    }
}
