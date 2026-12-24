package p024b4;

import X3.f;
import java.io.File;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCache.java */
    public interface InterfaceC0274a {
        a b();
    }

    /* JADX INFO: compiled from: DiskCache.java */
    public interface b {
        boolean a(File file);
    }

    void a(f fVar, b bVar);

    File b(f fVar);

    void clear();
}
