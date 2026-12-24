package p221o1;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p037c1.C1774a;
import p037c1.S;
import p356x1.D;

/* JADX INFO: compiled from: DrmSessionEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface t {

    /* JADX INFO: compiled from: DrmSessionEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f41633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.b f41634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0468a> f41635c;

        /* JADX INFO: renamed from: o1.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrmSessionEventListener.java */
        private static final class C0468a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f41636a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public t f41637b;

            public C0468a(Handler handler, t tVar) {
                this.f41636a = handler;
                this.f41637b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(t tVar) {
            tVar.i0(this.f41633a, this.f41634b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(t tVar) {
            tVar.a0(this.f41633a, this.f41634b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(t tVar) {
            tVar.o0(this.f41633a, this.f41634b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(t tVar, int i10) {
            tVar.f0(this.f41633a, this.f41634b);
            tVar.d0(this.f41633a, this.f41634b, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(t tVar, Exception exc) {
            tVar.k0(this.f41633a, this.f41634b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(t tVar) {
            tVar.s0(this.f41633a, this.f41634b);
        }

        public void g(Handler handler, t tVar) {
            C1774a.f(handler);
            C1774a.f(tVar);
            this.f41635c.add(new C0468a(handler, tVar));
        }

        public void h() {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41631q.n(tVar);
                    }
                });
            }
        }

        public void i() {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41627q.o(tVar);
                    }
                });
            }
        }

        public void j() {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41629q.p(tVar);
                    }
                });
            }
        }

        public void k(final int i10) {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41622q.q(tVar, i10);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41619q.r(tVar, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0468a c0468a : this.f41635c) {
                final t tVar = c0468a.f41637b;
                S.l1(c0468a.f41636a, new Runnable() { // from class: o1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41625q.s(tVar);
                    }
                });
            }
        }

        public void t(t tVar) {
            for (C0468a c0468a : this.f41635c) {
                if (c0468a.f41637b == tVar) {
                    this.f41635c.remove(c0468a);
                }
            }
        }

        public a u(int i10, D.b bVar) {
            return new a(this.f41635c, i10, bVar);
        }

        private a(CopyOnWriteArrayList<C0468a> copyOnWriteArrayList, int i10, D.b bVar) {
            this.f41635c = copyOnWriteArrayList;
            this.f41633a = i10;
            this.f41634b = bVar;
        }
    }

    default void a0(int i10, D.b bVar) {
    }

    @Deprecated
    default void f0(int i10, D.b bVar) {
    }

    default void i0(int i10, D.b bVar) {
    }

    default void o0(int i10, D.b bVar) {
    }

    default void s0(int i10, D.b bVar) {
    }

    default void d0(int i10, D.b bVar, int i11) {
    }

    default void k0(int i10, D.b bVar, Exception exc) {
    }
}
