package p251q1;

import android.net.Uri;
import java.io.IOException;
import p356x1.K;

/* JADX INFO: compiled from: HlsPlaylistTracker.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: HlsPlaylistTracker.java */
    public interface a {
        k a(p236p1.d dVar, C1.k kVar, j jVar);
    }

    /* JADX INFO: compiled from: HlsPlaylistTracker.java */
    public interface b {
        void a();

        boolean e(Uri uri, C1.k.c cVar, boolean z10);
    }

    /* JADX INFO: compiled from: HlsPlaylistTracker.java */
    public static final class c extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Uri f44762q;

        public c(Uri uri) {
            this.f44762q = uri;
        }
    }

    /* JADX INFO: compiled from: HlsPlaylistTracker.java */
    public static final class d extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Uri f44763q;

        public d(Uri uri) {
            this.f44763q = uri;
        }
    }

    /* JADX INFO: compiled from: HlsPlaylistTracker.java */
    public interface e {
        void f(f fVar);
    }

    boolean a(Uri uri);

    void c(Uri uri);

    long d();

    boolean e();

    g f();

    void g(b bVar);

    boolean h(Uri uri, long j10);

    void i();

    void k(Uri uri);

    void l(b bVar);

    f m(Uri uri, boolean z10);

    void n(Uri uri, K.a aVar, e eVar);

    void stop();

    default void b(Uri uri) {
    }
}
