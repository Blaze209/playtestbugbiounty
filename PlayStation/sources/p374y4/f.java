package p374y4;

import java.security.cert.Certificate;
import java.util.Set;
import javax.net.ssl.X509TrustManager;
import p359x4.b;
import p389z4.a;

/* JADX INFO: compiled from: TrustManagerBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static X509TrustManager f49874a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static boolean f49875b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static a f49876c;

    static a a() {
        a aVar = f49876c;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("TrustManagerBuilder has not been initialized");
    }

    public static X509TrustManager b(String str) {
        if (f49874a == null) {
            throw new IllegalStateException("TrustManagerBuilder has not been initialized");
        }
        b bVarC = p344w4.a.b().a().c(str);
        return (bVarC == null || f49875b) ? f49874a : new c(str, bVarC, f49874a);
    }

    public static void c(Set<Certificate> set, boolean z10, a aVar) {
        if (f49874a != null) {
            throw new IllegalStateException("TrustManagerBuilder has already been initialized");
        }
        f49874a = e.a();
        f49875b = z10;
        if (set != null) {
            set.size();
        }
        f49876c = aVar;
    }
}
