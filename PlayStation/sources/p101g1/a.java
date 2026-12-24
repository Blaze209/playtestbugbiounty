package p101g1;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.java */
    public static class C0400a extends IOException {
        public C0400a(String str) {
            super(str);
        }

        public C0400a(Throwable th) {
            super(th);
        }

        public C0400a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: Cache.java */
    public interface b {
        void a(a aVar, i iVar);

        void c(a aVar, i iVar);

        void d(a aVar, i iVar, i iVar2);
    }

    File a(String str, long j10, long j11);

    void b(i iVar);

    l c(String str);

    void d(i iVar);

    i e(String str, long j10, long j11);

    i f(String str, long j10, long j11);

    void g(String str, m mVar);

    void h(File file, long j10);
}
