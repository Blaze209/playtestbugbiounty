package p085f1;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p037c1.C1774a;

/* JADX INFO: compiled from: UdpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class I extends AbstractC2171b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f32366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f32367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f32368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f32369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f32370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f32371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f32373m;

    /* JADX INFO: compiled from: UdpDataSource.java */
    public static final class a extends l {
        public a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public I() {
        this(2000);
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws a {
        Uri uri = oVar.f32408a;
        this.f32368h = uri;
        String str = (String) C1774a.f(uri.getHost());
        int port = this.f32368h.getPort();
        q(oVar);
        try {
            this.f32371k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f32371k, port);
            if (this.f32371k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f32370j = multicastSocket;
                multicastSocket.joinGroup(this.f32371k);
                this.f32369i = this.f32370j;
            } else {
                this.f32369i = new DatagramSocket(inetSocketAddress);
            }
            this.f32369i.setSoTimeout(this.f32365e);
            this.f32372l = true;
            r(oVar);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, 2006);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f32368h = null;
        MulticastSocket multicastSocket = this.f32370j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C1774a.f(this.f32371k));
            } catch (IOException unused) {
            }
            this.f32370j = null;
        }
        DatagramSocket datagramSocket = this.f32369i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f32369i = null;
        }
        this.f32371k = null;
        this.f32373m = 0;
        if (this.f32372l) {
            this.f32372l = false;
            p();
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32368h;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f32373m == 0) {
            try {
                ((DatagramSocket) C1774a.f(this.f32369i)).receive(this.f32367g);
                int length = this.f32367g.getLength();
                this.f32373m = length;
                o(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f32367g.getLength();
        int i12 = this.f32373m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f32366f, length2 - i12, bArr, i10, iMin);
        this.f32373m -= iMin;
        return iMin;
    }

    public I(int i10) {
        this(i10, 8000);
    }

    public I(int i10, int i11) {
        super(true);
        this.f32365e = i11;
        byte[] bArr = new byte[i10];
        this.f32366f = bArr;
        this.f32367g = new DatagramPacket(bArr, 0, i10);
    }
}
