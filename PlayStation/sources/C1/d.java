package C1;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p037c1.C1774a;
import p085f1.H;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {

        /* JADX INFO: renamed from: C1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BandwidthMeter.java */
        public static final class C0016a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0017a> f1109a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: C1.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BandwidthMeter.java */
            static final class C0017a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f1110a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f1111b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f1112c;

                public C0017a(Handler handler, a aVar) {
                    this.f1110a = handler;
                    this.f1111b = aVar;
                }

                public void d() {
                    this.f1112c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0017a c0017a, int i10, long j10, long j11) {
                c0017a.f1111b.Q(i10, j10, j11);
            }

            public void b(Handler handler, a aVar) {
                C1774a.f(handler);
                C1774a.f(aVar);
                e(aVar);
                this.f1109a.add(new C0017a(handler, aVar));
            }

            public void c(final int i10, final long j10, final long j11) {
                for (final C0017a c0017a : this.f1109a) {
                    if (!c0017a.f1112c) {
                        c0017a.f1110a.post(new Runnable() { // from class: C1.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.a.C0016a.d(c0017a, i10, j10, j11);
                            }
                        });
                    }
                }
            }

            public void e(a aVar) {
                for (C0017a c0017a : this.f1109a) {
                    if (c0017a.f1111b == aVar) {
                        c0017a.d();
                        this.f1109a.remove(c0017a);
                    }
                }
            }
        }

        void Q(int i10, long j10, long j11);
    }

    void a(a aVar);

    default long b() {
        return -9223372036854775807L;
    }

    void c(Handler handler, a aVar);

    H d();

    long g();
}
