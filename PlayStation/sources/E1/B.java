package E1;

import Z0.C1276u;
import Z0.l0;
import android.os.Handler;
import android.os.SystemClock;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface B {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f1806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f1807b;

        public a(Handler handler, B b10) {
            this.f1806a = b10 != null ? (Handler) C1774a.f(handler) : null;
            this.f1807b = b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j10, long j11) {
            ((B) S.l(this.f1807b)).f(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((B) S.l(this.f1807b)).e(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(p146j1.b bVar) {
            bVar.c();
            ((B) S.l(this.f1807b)).i(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i10, long j10) {
            ((B) S.l(this.f1807b)).o(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(p146j1.b bVar) {
            ((B) S.l(this.f1807b)).k(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(C1276u c1276u, p146j1.c cVar) {
            ((B) S.l(this.f1807b)).h(c1276u, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Object obj, long j10) {
            ((B) S.l(this.f1807b)).t(obj, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(long j10, int i10) {
            ((B) S.l(this.f1807b)).B(j10, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Exception exc) {
            ((B) S.l(this.f1807b)).x(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(l0 l0Var) {
            ((B) S.l(this.f1807b)).a(l0Var);
        }

        public void A(final Object obj) {
            if (this.f1806a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f1806a.post(new Runnable() { // from class: E1.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1990q.w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void B(final long j10, final int i10) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1993q.x(j10, i10);
                    }
                });
            }
        }

        public void C(final Exception exc) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1996q.y(exc);
                    }
                });
            }
        }

        public void D(final l0 l0Var) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1985q.z(l0Var);
                    }
                });
            }
        }

        public void k(final String str, final long j10, final long j11) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1981q.q(str, j10, j11);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1804q.r(str);
                    }
                });
            }
        }

        public void m(final p146j1.b bVar) {
            bVar.c();
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2003q.s(bVar);
                    }
                });
            }
        }

        public void n(final int i10, final long j10) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1987q.t(i10, j10);
                    }
                });
            }
        }

        public void o(final p146j1.b bVar) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1998q.u(bVar);
                    }
                });
            }
        }

        public void p(final C1276u c1276u, final p146j1.c cVar) {
            Handler handler = this.f1806a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: E1.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2000q.v(c1276u, cVar);
                    }
                });
            }
        }
    }

    default void a(l0 l0Var) {
    }

    default void e(String str) {
    }

    default void i(p146j1.b bVar) {
    }

    default void k(p146j1.b bVar) {
    }

    default void x(Exception exc) {
    }

    default void B(long j10, int i10) {
    }

    default void h(C1276u c1276u, p146j1.c cVar) {
    }

    default void o(int i10, long j10) {
    }

    default void t(Object obj, long j10) {
    }

    default void f(String str, long j10, long j11) {
    }
}
