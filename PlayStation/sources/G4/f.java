package G4;

import java.util.Collection;

/* JADX INFO: compiled from: DiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: DiskStorage.java */
    public interface a {
        long a();

        long b();

        String getId();
    }

    /* JADX INFO: compiled from: DiskStorage.java */
    public interface b {
        boolean g();

        E4.a h(Object obj);

        void i(F4.j jVar, Object obj);
    }

    void a();

    void b();

    b c(String str, Object obj);

    boolean d(String str, Object obj);

    long e(a aVar);

    boolean f(String str, Object obj);

    E4.a g(String str, Object obj);

    Collection<a> h();

    boolean isExternal();

    long remove(String str);
}
