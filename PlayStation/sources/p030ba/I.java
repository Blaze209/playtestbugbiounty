package p030ba;

import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Comparator;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SocketConnector.java */
/* JADX INFO: loaded from: classes2.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SocketFactory f22070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1741a f22071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f22074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E f22075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SSLSocketFactory f22076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f22077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f22078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private EnumC1750j f22079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Socket f22082m;

    /* JADX INFO: compiled from: SocketConnector.java */
    class a implements Comparator<InetAddress> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InetAddress inetAddress, InetAddress inetAddress2) {
            if (inetAddress.getClass() == inetAddress2.getClass()) {
                return 0;
            }
            return inetAddress instanceof Inet6Address ? -1 : 1;
        }
    }

    I(SocketFactory socketFactory, C1741a c1741a, int i10, String[] strArr, int i11) {
        this(socketFactory, c1741a, i10, i11, strArr, null, null, null, 0);
    }

    private void c() throws T {
        try {
            this.f22082m = new K(this.f22070a, this.f22071b, this.f22072c, this.f22074e, this.f22079j, this.f22080k).a(g());
        } catch (Exception e10) {
            throw new T(S.SOCKET_CONNECT_ERROR, String.format("Failed to connect to %s'%s': %s", this.f22075f != null ? "the proxy " : "", this.f22071b, e10.getMessage()), e10);
        }
    }

    private void d() throws T {
        boolean z10 = this.f22075f != null;
        c();
        int i10 = this.f22073d;
        if (i10 > 0) {
            i(i10);
        }
        Socket socket = this.f22082m;
        if (socket instanceof SSLSocket) {
            k((SSLSocket) socket, this.f22071b.a());
        }
        if (z10) {
            f();
        }
    }

    private void f() throws T {
        try {
            this.f22075f.e(this.f22082m);
            SSLSocketFactory sSLSocketFactory = this.f22076g;
            if (sSLSocketFactory == null) {
                return;
            }
            try {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(this.f22082m, this.f22077h, this.f22078i, true);
                this.f22082m = socketCreateSocket;
                try {
                    ((SSLSocket) socketCreateSocket).startHandshake();
                    k((SSLSocket) this.f22082m, this.f22075f.d());
                } catch (IOException e10) {
                    throw new T(S.SSL_HANDSHAKE_ERROR, String.format("SSL handshake with the WebSocket endpoint (%s) failed: %s", this.f22071b, e10.getMessage()), e10);
                }
            } catch (IOException e11) {
                throw new T(S.SOCKET_OVERLAY_ERROR, "Failed to overlay an existing socket: " + e11.getMessage(), e11);
            }
        } catch (IOException e12) {
            throw new T(S.PROXY_HANDSHAKE_ERROR, String.format("Handshake with the proxy server (%s) failed: %s", this.f22071b, e12.getMessage()), e12);
        }
    }

    private InetAddress[] g() throws T {
        InetAddress[] allByName;
        UnknownHostException e10 = null;
        try {
            allByName = InetAddress.getAllByName(this.f22071b.a());
            try {
                Arrays.sort(allByName, new a());
            } catch (UnknownHostException e11) {
                e10 = e11;
            }
        } catch (UnknownHostException e12) {
            allByName = null;
            e10 = e12;
        }
        if (allByName != null && allByName.length > 0) {
            return allByName;
        }
        if (e10 == null) {
            e10 = new UnknownHostException("No IP addresses found");
        }
        throw new T(S.SOCKET_CONNECT_ERROR, String.format("Failed to resolve hostname %s: %s", this.f22071b, e10.getMessage()), e10);
    }

    private void i(int i10) throws T {
        try {
            this.f22082m.setSoTimeout(i10);
        } catch (SocketException e10) {
            throw new T(S.SOCKET_CONNECT_ERROR, String.format("Failed to set SO_TIMEOUT: %s", e10.getMessage()), e10);
        }
    }

    private void k(SSLSocket sSLSocket, String str) throws C1757q {
        if (this.f22081l && !C1762w.f22284a.verify(str, sSLSocket.getSession())) {
            throw new C1757q(sSLSocket, str);
        }
    }

    void a() {
        Socket socket = this.f22082m;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public Socket b() throws T {
        try {
            d();
            return this.f22082m;
        } catch (T e10) {
            Socket socket = this.f22082m;
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            throw e10;
        }
    }

    public Socket e() {
        return this.f22082m;
    }

    I h(EnumC1750j enumC1750j, int i10) {
        this.f22079j = enumC1750j;
        this.f22080k = i10;
        return this;
    }

    I j(boolean z10) {
        this.f22081l = z10;
        return this;
    }

    I(SocketFactory socketFactory, C1741a c1741a, int i10, int i11, String[] strArr, E e10, SSLSocketFactory sSLSocketFactory, String str, int i12) {
        this.f22079j = EnumC1750j.BOTH;
        this.f22080k = 250;
        this.f22070a = socketFactory;
        this.f22071b = c1741a;
        this.f22072c = i10;
        this.f22073d = i11;
        this.f22074e = strArr;
        this.f22075f = e10;
        this.f22076g = sSLSocketFactory;
        this.f22077h = str;
        this.f22078i = i12;
    }
}
