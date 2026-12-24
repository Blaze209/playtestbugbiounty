package B1;

import Z0.C1259c;
import Z0.Y;
import Z0.d0;
import androidx.media3.exoplayer.u0;
import androidx.media3.exoplayer.v0;
import p037c1.C1774a;
import p356x1.m0;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C1.d f729b;

    protected final C1.d b() {
        return (C1.d) C1774a.j(this.f729b);
    }

    public d0 c() {
        return d0.f12102C;
    }

    public v0.a d() {
        return null;
    }

    public void e(a aVar, C1.d dVar) {
        this.f728a = aVar;
        this.f729b = dVar;
    }

    protected final void f() {
        a aVar = this.f728a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected final void g(u0 u0Var) {
        a aVar = this.f728a;
        if (aVar != null) {
            aVar.a(u0Var);
        }
    }

    public boolean h() {
        return false;
    }

    public abstract void i(Object obj);

    public void j() {
        this.f728a = null;
        this.f729b = null;
    }

    public abstract G k(v0[] v0VarArr, m0 m0Var, x1.D.b bVar, Y y10);

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        void b();

        default void a(u0 u0Var) {
        }
    }

    public void l(C1259c c1259c) {
    }

    public void m(d0 d0Var) {
    }
}
