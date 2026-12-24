package androidx.work;

import G2.e;
import G2.v;
import android.content.Context;
import com.google.common.util.concurrent.q;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ListenableWorker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f21192q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private WorkerParameters f21193u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f21194v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21195w;

    /* JADX INFO: compiled from: ListenableWorker.java */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class C0264a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f21196a;

            public C0264a() {
                this(androidx.work.b.f21189c);
            }

            public androidx.work.b e() {
                return this.f21196a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0264a.class != obj.getClass()) {
                    return false;
                }
                return this.f21196a.equals(((C0264a) obj).f21196a);
            }

            public int hashCode() {
                return (C0264a.class.getName().hashCode() * 31) + this.f21196a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f21196a + '}';
            }

            public C0264a(androidx.work.b bVar) {
                this.f21196a = bVar;
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class C0265c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f21197a;

            public C0265c() {
                this(androidx.work.b.f21189c);
            }

            public androidx.work.b e() {
                return this.f21197a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0265c.class != obj.getClass()) {
                    return false;
                }
                return this.f21197a.equals(((C0265c) obj).f21197a);
            }

            public int hashCode() {
                return (C0265c.class.getName().hashCode() * 31) + this.f21197a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f21197a + '}';
            }

            public C0265c(androidx.work.b bVar) {
                this.f21197a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0264a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new C0265c();
        }

        public static a d(androidx.work.b bVar) {
            return new C0265c(bVar);
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f21192q = context;
        this.f21193u = workerParameters;
    }

    public final Context a() {
        return this.f21192q;
    }

    public Executor c() {
        return this.f21193u.a();
    }

    public q<e> d() {
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        cVarT.q(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVarT;
    }

    public final UUID f() {
        return this.f21193u.c();
    }

    public final b g() {
        return this.f21193u.d();
    }

    public v h() {
        return this.f21193u.e();
    }

    public final boolean i() {
        return this.f21194v;
    }

    public final boolean j() {
        return this.f21195w;
    }

    public final void l() {
        this.f21195w = true;
    }

    public abstract q<a> m();

    public final void n() {
        this.f21194v = true;
        k();
    }

    public void k() {
    }
}
