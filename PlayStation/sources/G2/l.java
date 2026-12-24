package G2;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f2953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0044b f2954b;

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f2955a;

            public a(Throwable th) {
                this.f2955a = th;
            }

            public Throwable a() {
                return this.f2955a;
            }

            public String toString() {
                return "FAILURE (" + this.f2955a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: G2.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C0044b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0044b() {
            }
        }

        /* JADX INFO: compiled from: Operation.java */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f2953a = new b.c();
        f2954b = new b.C0044b();
    }
}
