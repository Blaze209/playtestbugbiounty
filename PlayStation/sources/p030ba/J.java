package p030ba;

import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SocketFactorySettings.java */
/* JADX INFO: loaded from: classes2.dex */
class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SocketFactory f22084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocketFactory f22085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SSLContext f22086c;

    public SocketFactory a(boolean z10) {
        if (!z10) {
            SocketFactory socketFactory = this.f22084a;
            return socketFactory != null ? socketFactory : SocketFactory.getDefault();
        }
        SSLContext sSLContext = this.f22086c;
        if (sSLContext != null) {
            return sSLContext.getSocketFactory();
        }
        SSLSocketFactory sSLSocketFactory = this.f22085b;
        return sSLSocketFactory != null ? sSLSocketFactory : SSLSocketFactory.getDefault();
    }

    public void b(SSLSocketFactory sSLSocketFactory) {
        this.f22085b = sSLSocketFactory;
    }
}
