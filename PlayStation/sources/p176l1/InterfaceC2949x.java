package p176l1;

import Z0.C1276u;
import android.os.Handler;
import p037c1.C1774a;
import p037c1.S;
import p146j1.b;
import p146j1.c;

/* JADX INFO: renamed from: l1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2949x {

    /* JADX INFO: renamed from: l1.x$a */
    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f38957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2949x f38958b;

        public a(Handler handler, InterfaceC2949x interfaceC2949x) {
            this.f38957a = interfaceC2949x != null ? (Handler) C1774a.f(handler) : null;
            this.f38958b = interfaceC2949x;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(String str) {
            ((InterfaceC2949x) S.l(this.f38958b)).l(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B(b bVar) {
            bVar.c();
            ((InterfaceC2949x) S.l(this.f38958b)).y(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void C(b bVar) {
            ((InterfaceC2949x) S.l(this.f38958b)).n(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void D(C1276u c1276u, c cVar) {
            ((InterfaceC2949x) S.l(this.f38958b)).j(c1276u, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void E(long j10) {
            ((InterfaceC2949x) S.l(this.f38958b)).v(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void F(boolean z10) {
            ((InterfaceC2949x) S.l(this.f38958b)).q(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void G(int i10, long j10, long j11) {
            ((InterfaceC2949x) S.l(this.f38958b)).z(i10, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(Exception exc) {
            ((InterfaceC2949x) S.l(this.f38958b)).w(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Exception exc) {
            ((InterfaceC2949x) S.l(this.f38958b)).d(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(InterfaceC2950y.a aVar) {
            ((InterfaceC2949x) S.l(this.f38958b)).b(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(InterfaceC2950y.a aVar) {
            ((InterfaceC2949x) S.l(this.f38958b)).c(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(String str, long j10, long j11) {
            ((InterfaceC2949x) S.l(this.f38958b)).m(str, j10, j11);
        }

        public void H(final long j10) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38949q.E(j10);
                    }
                });
            }
        }

        public void I(final boolean z10) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38955q.F(z10);
                    }
                });
            }
        }

        public void J(final int i10, final long j10, final long j11) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38951q.G(i10, j10, j11);
                    }
                });
            }
        }

        public void m(final Exception exc) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38934q.v(exc);
                    }
                });
            }
        }

        public void n(final Exception exc) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38936q.w(exc);
                    }
                });
            }
        }

        public void o(final InterfaceC2950y.a aVar) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38930q.x(aVar);
                    }
                });
            }
        }

        public void p(final InterfaceC2950y.a aVar) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38932q.y(aVar);
                    }
                });
            }
        }

        public void q(final String str, final long j10, final long j11) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38941q.z(str, j10, j11);
                    }
                });
            }
        }

        public void r(final String str) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38945q.A(str);
                    }
                });
            }
        }

        public void s(final b bVar) {
            bVar.c();
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38947q.B(bVar);
                    }
                });
            }
        }

        public void t(final b bVar) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38928q.C(bVar);
                    }
                });
            }
        }

        public void u(final C1276u c1276u, final c cVar) {
            Handler handler = this.f38957a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38938q.D(c1276u, cVar);
                    }
                });
            }
        }
    }

    default void b(InterfaceC2950y.a aVar) {
    }

    default void c(InterfaceC2950y.a aVar) {
    }

    default void d(Exception exc) {
    }

    default void l(String str) {
    }

    default void n(b bVar) {
    }

    default void q(boolean z10) {
    }

    default void v(long j10) {
    }

    default void w(Exception exc) {
    }

    default void y(b bVar) {
    }

    default void j(C1276u c1276u, c cVar) {
    }

    default void m(String str, long j10, long j11) {
    }

    default void z(int i10, long j10, long j11) {
    }
}
