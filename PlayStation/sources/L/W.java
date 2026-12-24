package L;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p354x.C3236g0;
import p354x.J0;
import p354x.y0;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f5282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final A.J f5283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f5284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f5285d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    class a implements F.c<y0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f5286a;

        a(N n10) {
            this.f5286a = n10;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (this.f5286a.t() == 2 && (th instanceof CancellationException)) {
                C3236g0.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C3236g0.m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f5286a.t()), th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(y0 y0Var) {
            p340w0.f.g(y0Var);
            W.this.f5282a.a(y0Var);
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public static b c(N n10, List<N.f> list) {
            return new C0822c(n10, list);
        }

        public abstract List<N.f> a();

        public abstract N b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<N.f, N> {
    }

    public W(A.J j10, S s10) {
        this.f5283b = j10;
        this.f5282a = s10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void g(N n10, Map.Entry<N.f, N> entry) {
        N value = entry.getValue();
        F.n.j(value.j(entry.getKey().b(), y0.a.f(n10.s().e(), entry.getKey().a(), n10.u() ? this.f5283b : null, entry.getKey().c(), entry.getKey().g()), null), new a(value), E.c.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        c cVar = this.f5284c;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Map map, J0.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iB = hVar.b() - ((N.f) entry.getKey()).c();
            if (((N.f) entry.getKey()).g()) {
                iB = -iB;
            }
            ((N) entry.getValue()).D(D.t.v(iB), -1);
        }
    }

    private void j(final N n10, Map<N.f, N> map) {
        for (final Map.Entry<N.f, N> entry : map.entrySet()) {
            g(n10, entry);
            entry.getValue().e(new Runnable() { // from class: L.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5277q.g(n10, entry);
                }
            });
        }
    }

    private void k(N n10) {
        this.f5282a.b(n10.k(this.f5283b));
    }

    private N n(N n10, N.f fVar) {
        Rect rectQ;
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix(n10.r());
        Matrix matrixE = D.t.e(new RectF(rectA), D.t.s(fVar.d()), iC, zG);
        matrix.postConcat(matrixE);
        p340w0.f.a(D.t.j(D.t.f(rectA, iC), fVar.d()));
        if (fVar.k()) {
            p340w0.f.b(fVar.a().contains(n10.n()), String.format("Output crop rect %s must contain input crop rect %s", fVar.a(), n10.n()));
            rectQ = new Rect();
            RectF rectF = new RectF(n10.n());
            matrixE.mapRect(rectF);
            rectF.round(rectQ);
        } else {
            rectQ = D.t.q(fVar.d());
        }
        Rect rect = rectQ;
        return new N(fVar.e(), fVar.b(), n10.s().g().e(fVar.d()).a(), matrix, false, rect, n10.q() - iC, -1, n10.w() != zG);
    }

    public S e() {
        return this.f5282a;
    }

    public void i() {
        this.f5282a.release();
        D.s.f(new Runnable() { // from class: L.V
            @Override // java.lang.Runnable
            public final void run() {
                this.f5281q.f();
            }
        });
    }

    void l(N n10, final Map<N.f, N> map) {
        n10.f(new p340w0.a() { // from class: L.U
            @Override // p340w0.a
            public final void accept(Object obj) {
                W.h(map, (J0.h) obj);
            }
        });
    }

    public c m(b bVar) {
        D.s.b();
        this.f5285d = bVar;
        this.f5284c = new c();
        N nB = bVar.b();
        for (N.f fVar : bVar.a()) {
            this.f5284c.put(fVar, n(nB, fVar));
        }
        k(nB);
        j(nB, this.f5284c);
        l(nB, this.f5284c);
        return this.f5284c;
    }
}
