package E1;

import Z0.C1276u;
import Z0.InterfaceC1272p;
import Z0.l0;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import p037c1.E;

/* JADX INFO: compiled from: VideoSink.java */
/* JADX INFO: loaded from: classes.dex */
public interface C {

    /* JADX INFO: compiled from: VideoSink.java */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final C1276u f1809q;

        public b(Throwable th, C1276u c1276u) {
            super(th);
            this.f1809q = c1276u;
        }
    }

    void d(float f10);

    boolean f();

    boolean g();

    boolean h();

    Surface i();

    void j();

    void k(long j10, long j11);

    void l();

    void m(Surface surface, E e10);

    void n(int i10, C1276u c1276u);

    void o(C1276u c1276u);

    void p();

    void q();

    void r(m mVar);

    void release();

    long s(long j10, boolean z10);

    void t(boolean z10);

    void u();

    void v(List<InterfaceC1272p> list);

    void w(long j10, long j11);

    boolean x();

    void y(a aVar, Executor executor);

    void z(boolean z10);

    /* JADX INFO: compiled from: VideoSink.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1808a = new C0031a();

        void a(C c10);

        void b(C c10, l0 l0Var);

        void c(C c10);

        /* JADX INFO: renamed from: E1.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoSink.java */
        class C0031a implements a {
            C0031a() {
            }

            @Override // E1.C.a
            public void a(C c10) {
            }

            @Override // E1.C.a
            public void c(C c10) {
            }

            @Override // E1.C.a
            public void b(C c10, l0 l0Var) {
            }
        }
    }
}
