package p356x1;

import Z0.C1276u;
import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f48826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.b f48827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0575a> f48828c;

        /* JADX INFO: renamed from: x1.K$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        private static final class C0575a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f48829a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public K f48830b;

            public C0575a(Handler handler, K k10) {
                this.f48829a = handler;
                this.f48830b = k10;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(K k10, B b10) {
            k10.s(this.f48826a, this.f48827b, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(K k10, C3284y c3284y, B b10) {
            k10.r0(this.f48826a, this.f48827b, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(K k10, C3284y c3284y, B b10) {
            k10.X(this.f48826a, this.f48827b, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(K k10, C3284y c3284y, B b10, IOException iOException, boolean z10) {
            k10.R(this.f48826a, this.f48827b, c3284y, b10, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(K k10, C3284y c3284y, B b10) {
            k10.W(this.f48826a, this.f48827b, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(K k10, D.b bVar, B b10) {
            k10.I(this.f48826a, bVar, b10);
        }

        public void A(final C3284y c3284y, final B b10) {
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48804q.n(k10, c3284y, b10);
                    }
                });
            }
        }

        public void B(K k10) {
            for (C0575a c0575a : this.f48828c) {
                if (c0575a.f48830b == k10) {
                    this.f48828c.remove(c0575a);
                }
            }
        }

        public void C(int i10, long j10, long j11) {
            D(new B(1, i10, null, 3, null, S.M1(j10), S.M1(j11)));
        }

        public void D(final B b10) {
            final D.b bVar = (D.b) C1774a.f(this.f48827b);
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48822q.o(k10, bVar, b10);
                    }
                });
            }
        }

        public a E(int i10, D.b bVar) {
            return new a(this.f48828c, i10, bVar);
        }

        public void g(Handler handler, K k10) {
            C1774a.f(handler);
            C1774a.f(k10);
            this.f48828c.add(new C0575a(handler, k10));
        }

        public void h(int i10, C1276u c1276u, int i11, Object obj, long j10) {
            i(new B(1, i10, c1276u, i11, obj, S.M1(j10), -9223372036854775807L));
        }

        public void i(final B b10) {
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48801q.j(k10, b10);
                    }
                });
            }
        }

        public void p(C3284y c3284y, int i10) {
            q(c3284y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void q(C3284y c3284y, int i10, int i11, C1276u c1276u, int i12, Object obj, long j10, long j11) {
            r(c3284y, new B(i10, i11, c1276u, i12, obj, S.M1(j10), S.M1(j11)));
        }

        public void r(final C3284y c3284y, final B b10) {
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48818q.k(k10, c3284y, b10);
                    }
                });
            }
        }

        public void s(C3284y c3284y, int i10) {
            t(c3284y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void t(C3284y c3284y, int i10, int i11, C1276u c1276u, int i12, Object obj, long j10, long j11) {
            u(c3284y, new B(i10, i11, c1276u, i12, obj, S.M1(j10), S.M1(j11)));
        }

        public void u(final C3284y c3284y, final B b10) {
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48808q.l(k10, c3284y, b10);
                    }
                });
            }
        }

        public void v(C3284y c3284y, int i10, int i11, C1276u c1276u, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            x(c3284y, new B(i10, i11, c1276u, i12, obj, S.M1(j10), S.M1(j11)), iOException, z10);
        }

        public void w(C3284y c3284y, int i10, IOException iOException, boolean z10) {
            v(c3284y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void x(final C3284y c3284y, final B b10, final IOException iOException, final boolean z10) {
            for (C0575a c0575a : this.f48828c) {
                final K k10 = c0575a.f48830b;
                S.l1(c0575a.f48829a, new Runnable() { // from class: x1.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48812q.m(k10, c3284y, b10, iOException, z10);
                    }
                });
            }
        }

        public void y(C3284y c3284y, int i10) {
            z(c3284y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void z(C3284y c3284y, int i10, int i11, C1276u c1276u, int i12, Object obj, long j10, long j11) {
            A(c3284y, new B(i10, i11, c1276u, i12, obj, S.M1(j10), S.M1(j11)));
        }

        private a(CopyOnWriteArrayList<C0575a> copyOnWriteArrayList, int i10, D.b bVar) {
            this.f48828c = copyOnWriteArrayList;
            this.f48826a = i10;
            this.f48827b = bVar;
        }
    }

    default void I(int i10, D.b bVar, B b10) {
    }

    default void s(int i10, D.b bVar, B b10) {
    }

    default void W(int i10, D.b bVar, C3284y c3284y, B b10) {
    }

    default void X(int i10, D.b bVar, C3284y c3284y, B b10) {
    }

    default void r0(int i10, D.b bVar, C3284y c3284y, B b10) {
    }

    default void R(int i10, D.b bVar, C3284y c3284y, B b10, IOException iOException, boolean z10) {
    }
}
