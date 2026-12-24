package M;

import A.J;
import D.s;
import D.t;
import L.N;
import L.S;
import L.a0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p354x.C3236g0;
import p354x.y0;

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f5749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final J f5750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final J f5751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f5752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f5753e;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    class a implements F.c<y0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f5754a;

        a(N n10) {
            this.f5754a = n10;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (this.f5754a.t() == 2 && (th instanceof CancellationException)) {
                C3236g0.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C3236g0.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f5754a.t()), th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(y0 y0Var) {
            p340w0.f.g(y0Var);
            r.this.f5749a.a(y0Var);
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static abstract class b {
        public static b d(N n10, N n11, List<d> list) {
            return new M.b(n10, n11, list);
        }

        public abstract List<d> a();

        public abstract N b();

        public abstract N c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, N> {
    }

    public r(J j10, J j11, S s10) {
        this.f5750b = j10;
        this.f5751c = j11;
        this.f5749a = s10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void e(J j10, J j11, N n10, N n11, Map.Entry<d, N> entry) {
        N value = entry.getValue();
        Size sizeE = n10.s().e();
        Rect rectA = entry.getKey().a().a();
        if (!n10.u()) {
            j10 = null;
        }
        y0.a aVarF = y0.a.f(sizeE, rectA, j10, entry.getKey().a().c(), entry.getKey().a().g());
        Size sizeE2 = n11.s().e();
        Rect rectA2 = entry.getKey().b().a();
        if (!n11.u()) {
            j11 = null;
        }
        F.n.j(value.j(entry.getKey().a().b(), aVarF, y0.a.f(sizeE2, rectA2, j11, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), E.c.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        c cVar = this.f5752d;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    private void g(final J j10, final J j11, final N n10, final N n11, Map<d, N> map) {
        for (final Map.Entry<d, N> entry : map.entrySet()) {
            e(j10, j11, n10, n11, entry);
            entry.getValue().e(new Runnable() { // from class: M.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5743q.e(j10, j11, n10, n11, entry);
                }
            });
        }
    }

    private void h(J j10, N n10, Map<d, N> map, boolean z10) {
        this.f5749a.b(n10.l(j10, z10));
    }

    private N j(N n10, N.f fVar) {
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix();
        p340w0.f.a(t.j(t.f(rectA, iC), fVar.d()));
        Rect rectQ = t.q(fVar.d());
        return new N(fVar.e(), fVar.b(), n10.s().g().e(fVar.d()).a(), matrix, false, rectQ, n10.q() - iC, -1, n10.w() != zG);
    }

    public void f() {
        this.f5749a.release();
        s.f(new Runnable() { // from class: M.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f5742q.d();
            }
        });
    }

    public c i(b bVar) {
        s.b();
        this.f5753e = bVar;
        this.f5752d = new c();
        N nB = this.f5753e.b();
        N nC = this.f5753e.c();
        for (d dVar : this.f5753e.a()) {
            this.f5752d.put(dVar, j(nB, dVar.a()));
        }
        h(this.f5750b, nB, this.f5752d, true);
        h(this.f5751c, nC, this.f5752d, false);
        g(this.f5750b, this.f5751c, nB, nC, this.f5752d);
        return this.f5752d;
    }
}
