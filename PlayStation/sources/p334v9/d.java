package p334v9;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f47847b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f47848a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar = f47847b;
        if (dVar == null) {
            synchronized (d.class) {
                try {
                    dVar = f47847b;
                    if (dVar == null) {
                        dVar = new d();
                        f47847b = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    Set<f> b() {
        Set<f> setUnmodifiableSet;
        synchronized (this.f47848a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f47848a);
        }
        return setUnmodifiableSet;
    }
}
