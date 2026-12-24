package A;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: A.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0630n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f290a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Object, D> f291b = new HashMap();

    public static D a(Object obj) {
        D d10;
        synchronized (f290a) {
            d10 = f291b.get(obj);
        }
        return d10 == null ? D.f14a : d10;
    }
}
