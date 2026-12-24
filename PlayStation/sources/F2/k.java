package F2;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: StartupApiFeature.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<k> f2256c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2258b;

    /* JADX INFO: compiled from: StartupApiFeature.java */
    public static class a extends k {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: compiled from: StartupApiFeature.java */
    public static class b extends k {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    k(String str, String str2) {
        this.f2257a = str;
        this.f2258b = str2;
        f2256c.add(this);
    }
}
