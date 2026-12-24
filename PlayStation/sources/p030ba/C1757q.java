package p030ba;

import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: ba.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HostnameUnverifiedException.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1757q extends T {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final SSLSocket f22271u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f22272v;

    public C1757q(SSLSocket sSLSocket, String str) {
        super(S.HOSTNAME_UNVERIFIED, String.format("The certificate of the peer%s does not match the expected hostname (%s)", b(sSLSocket), str));
        this.f22271u = sSLSocket;
        this.f22272v = str;
    }

    private static String b(SSLSocket sSLSocket) {
        try {
            return String.format(" (%s)", sSLSocket.getSession().getPeerPrincipal().toString());
        } catch (Exception unused) {
            return "";
        }
    }
}
