package p374y4;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import p359x4.b;
import p359x4.d;

/* JADX INFO: compiled from: PinningTrustManager.java */
/* JADX INFO: loaded from: classes.dex */
class c implements X509TrustManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X509TrustManagerExtensions f49863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f49864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f49865c;

    public c(String str, b bVar, X509TrustManager x509TrustManager) {
        this.f49864b = str;
        this.f49865c = bVar;
        this.f49863a = new X509TrustManagerExtensions(x509TrustManager);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        boolean z10;
        boolean z11;
        List<X509Certificate> listCheckServerTrusted;
        List<X509Certificate> listAsList = Arrays.asList(x509CertificateArr);
        boolean z12 = !b.f49862a.b(this.f49864b, x509CertificateArr[0]);
        try {
            listCheckServerTrusted = this.f49863a.checkServerTrusted(x509CertificateArr, str, this.f49864b);
            z10 = z12;
            z11 = false;
        } catch (CertificateException e10) {
            if (e10.getMessage().startsWith("Pin verification failed")) {
                z10 = z12;
                z11 = true;
            } else {
                z10 = true;
                z11 = false;
            }
            listCheckServerTrusted = listAsList;
        }
        if (z10 || z11) {
            d dVar = d.FAILED;
            if (z10) {
                dVar = d.FAILED_CERTIFICATE_CHAIN_NOT_TRUSTED;
            }
            f.a().c(this.f49864b, 0, listAsList, listCheckServerTrusted, this.f49865c, dVar);
        }
        if (z10) {
            throw new CertificateException("Certificate validation failed for " + this.f49864b);
        }
        if (z11 && this.f49865c.d()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pin verification failed");
            sb2.append("\n  Configured pins: ");
            Iterator<d> it = this.f49865c.b().iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(" ");
            }
            sb2.append("\n  Peer certificate chain: ");
            for (X509Certificate x509Certificate : listCheckServerTrusted) {
                sb2.append("\n    ");
                sb2.append(new d(x509Certificate));
                sb2.append(" - ");
                sb2.append(x509Certificate.getSubjectDN());
            }
            throw new CertificateException(sb2.toString());
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
