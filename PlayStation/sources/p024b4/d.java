package p024b4;

import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements p024b4.a.InterfaceC0274a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f21873b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f21872a = j10;
        this.f21873b = aVar;
    }

    @Override // p024b4.a.InterfaceC0274a
    public p024b4.a b() {
        File fileA = this.f21873b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f21872a);
        }
        return null;
    }
}
