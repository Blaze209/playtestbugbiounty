package p356x1;

import C1.e;
import C1.k;
import Z0.A;
import Z0.Y;
import android.os.Handler;
import p054d2.r;
import p085f1.H;
import p161k1.B1;
import p221o1.t;
import p221o1.w;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface D {

    /* JADX INFO: compiled from: MediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f48796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f48797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f48798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f48799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f48800e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f48796a.equals(obj) ? this : new b(obj, this.f48797b, this.f48798c, this.f48799d, this.f48800e);
        }

        public boolean b() {
            return this.f48797b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f48796a.equals(bVar.f48796a) && this.f48797b == bVar.f48797b && this.f48798c == bVar.f48798c && this.f48799d == bVar.f48799d && this.f48800e == bVar.f48800e;
        }

        public int hashCode() {
            return ((((((((527 + this.f48796a.hashCode()) * 31) + this.f48797b) * 31) + this.f48798c) * 31) + ((int) this.f48799d)) * 31) + this.f48800e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f48796a = obj;
            this.f48797b = i10;
            this.f48798c = i11;
            this.f48799d = j10;
            this.f48800e = i12;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface c {
        void a(D d10, Y y10);
    }

    void a(c cVar);

    C b(b bVar, C1.b bVar2, long j10);

    default boolean c(A a10) {
        return false;
    }

    void d(Handler handler, K k10);

    void e(C c10);

    void g(c cVar);

    void h(t tVar);

    void i(Handler handler, t tVar);

    A l();

    void m();

    default boolean n() {
        return true;
    }

    default Y o() {
        return null;
    }

    void r(c cVar, H h10, B1 b10);

    void s(c cVar);

    void t(K k10);

    /* JADX INFO: compiled from: MediaSource.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48795a = L.f48831b;

        D d(A a10);

        a e(w wVar);

        a f(k kVar);

        default a a(r.a aVar) {
            return this;
        }

        @Deprecated
        default a b(boolean z10) {
            return this;
        }

        default a c(e.a aVar) {
            return this;
        }
    }

    default void u(A a10) {
    }
}
