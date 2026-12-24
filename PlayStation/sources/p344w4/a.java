package p344w4;

import A4.b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Printer;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Set;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.xmlpull.v1.XmlPullParserException;
import p359x4.f;

/* JADX INFO: compiled from: TrustKit.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static a f48021b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f48022a;

    /* JADX INFO: renamed from: w4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TrustKit.java */
    class C0565a implements Printer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f48023a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f48024b = "networkSecurityConfigRes=0x";

        C0565a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int b() {
            return this.f48023a;
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (this.f48023a == -1 && str.contains("networkSecurityConfigRes=0x")) {
                this.f48023a = Integer.parseInt(str.substring(27), 16);
            }
        }
    }

    protected a(Context context, f fVar) {
        Set<Certificate> setB;
        boolean zE;
        String str;
        this.f48022a = fVar;
        if ((context.getApplicationInfo().flags & 2) != 0) {
            setB = fVar.b();
            if (setB != null) {
                A4.a.a("App is debuggable - processing <debug-overrides> configuration.");
            }
            zE = fVar.e();
        } else {
            setB = null;
            zE = false;
        }
        String packageName = context.getPackageName();
        try {
            str = context.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "N/A";
        }
        try {
            p374y4.f.c(setB, zE, new p389z4.a(context, packageName, str != null ? str : "N/A", b.a(context)));
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused2) {
            throw new p359x4.a("Could not parse <debug-overrides> certificates");
        }
    }

    public static a b() {
        a aVar = f48021b;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("TrustKit has not been initialized");
    }

    private static int c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        C0565a c0565a = new C0565a();
        applicationInfo.dump(c0565a, "");
        return c0565a.b();
    }

    public static synchronized a f(Context context) {
        return g(context, context.getResources().getIdentifier("network_security_config", "xml", context.getPackageName()));
    }

    public static synchronized a g(Context context, int i10) {
        a aVar;
        if (f48021b != null) {
            throw new IllegalStateException("TrustKit has already been initialized");
        }
        int iC = c(context);
        if (iC == -1) {
            throw new p359x4.a("TrustKit was initialized with a network policy that was not properly configured for Android N - make sure it is in the App's Manifest.");
        }
        if (iC != i10) {
            throw new p359x4.a("TrustKit was initialized with a different network policy than the one configured in the App's manifest.");
        }
        try {
            aVar = new a(context, f.a(context, context.getResources().getXml(i10)));
            f48021b = aVar;
        } catch (IOException | XmlPullParserException unused) {
            throw new p359x4.a("Could not parse network security policy file");
        } catch (CertificateException unused2) {
            throw new p359x4.a("Could not find the debug certificate in the network security police file");
        }
        return aVar;
    }

    public f a() {
        return this.f48022a;
    }

    public SSLSocketFactory d(String str) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{e(str)}, null);
            return sSLContext.getSocketFactory();
        } catch (KeyManagementException | NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            throw new IllegalStateException("Should not happen");
        }
    }

    public X509TrustManager e(String str) {
        return p374y4.f.b(str);
    }
}
