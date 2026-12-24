package p030ba;

import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: SocketInitiator.java */
/* JADX INFO: loaded from: classes2.dex */
public class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SocketFactory f22087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1741a f22088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f22090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumC1750j f22091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22092f;

    /* JADX INFO: compiled from: SocketInitiator.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f22093a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22094b;

        b(int i10) {
            this.f22094b = i10;
        }

        void a() throws InterruptedException {
            this.f22093a.await(this.f22094b, TimeUnit.MILLISECONDS);
        }

        void b() {
            this.f22093a.countDown();
        }

        boolean c() {
            return this.f22093a.getCount() == 0;
        }
    }

    /* JADX INFO: compiled from: SocketInitiator.java */
    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CountDownLatch f22096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f22097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Socket f22098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Exception f22099d;

        private c() {
        }

        Socket a(List<d> list) throws Exception {
            this.f22097b = list;
            this.f22096a = new CountDownLatch(this.f22097b.size());
            Iterator<d> it = this.f22097b.iterator();
            while (it.hasNext()) {
                it.next().start();
            }
            this.f22096a.await();
            Socket socket = this.f22098c;
            if (socket != null) {
                return socket;
            }
            Exception exc = this.f22099d;
            if (exc != null) {
                throw exc;
            }
            throw new T(S.SOCKET_CONNECT_ERROR, "No viable interface to connect");
        }

        synchronized boolean b() {
            return this.f22098c != null;
        }

        synchronized void c(Exception exc) {
            try {
                CountDownLatch countDownLatch = this.f22096a;
                if (countDownLatch == null || this.f22097b == null) {
                    throw new IllegalStateException("Cannot set exception before awaiting!");
                }
                if (this.f22099d == null) {
                    this.f22099d = exc;
                }
                countDownLatch.countDown();
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized void d(d dVar, Socket socket) {
            List<d> list;
            if (this.f22096a == null || (list = this.f22097b) == null) {
                throw new IllegalStateException("Cannot set socket before awaiting!");
            }
            if (this.f22098c == null) {
                this.f22098c = socket;
                for (d dVar2 : list) {
                    if (dVar2 != dVar) {
                        dVar2.a(new InterruptedException());
                        dVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            this.f22096a.countDown();
        }
    }

    /* JADX INFO: compiled from: SocketInitiator.java */
    private class d extends Thread {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f22102q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final SocketFactory f22103u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final SocketAddress f22104v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private String[] f22105w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f22106x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final b f22107y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final b f22108z;

        d(c cVar, SocketFactory socketFactory, SocketAddress socketAddress, String[] strArr, int i10, b bVar, b bVar2) {
            this.f22102q = cVar;
            this.f22103u = socketFactory;
            this.f22104v = socketAddress;
            this.f22105w = strArr;
            this.f22106x = i10;
            this.f22107y = bVar;
            this.f22108z = bVar2;
        }

        private void b(Socket socket) {
            synchronized (this.f22102q) {
                try {
                    if (this.f22108z.c()) {
                        return;
                    }
                    this.f22102q.d(this, socket);
                    this.f22108z.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void a(Exception exc) {
            synchronized (this.f22102q) {
                try {
                    if (this.f22108z.c()) {
                        return;
                    }
                    this.f22102q.c(exc);
                    this.f22108z.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Socket socketCreateSocket = null;
            try {
                b bVar = this.f22107y;
                if (bVar != null) {
                    bVar.a();
                }
                if (this.f22102q.b()) {
                    return;
                }
                socketCreateSocket = this.f22103u.createSocket();
                H.e(socketCreateSocket, this.f22105w);
                socketCreateSocket.connect(this.f22104v, this.f22106x);
                b(socketCreateSocket);
            } catch (Exception e10) {
                a(e10);
                if (socketCreateSocket != null) {
                    try {
                        socketCreateSocket.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public K(SocketFactory socketFactory, C1741a c1741a, int i10, String[] strArr, EnumC1750j enumC1750j, int i11) {
        this.f22087a = socketFactory;
        this.f22088b = c1741a;
        this.f22089c = i10;
        this.f22090d = strArr;
        this.f22091e = enumC1750j;
        this.f22092f = i11;
    }

    public Socket a(InetAddress[] inetAddressArr) {
        K k10 = this;
        c cVar = new c();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int length = inetAddressArr.length;
        int i10 = 0;
        b bVar = null;
        int i11 = 0;
        while (i11 < length) {
            InetAddress inetAddress = inetAddressArr[i11];
            EnumC1750j enumC1750j = k10.f22091e;
            if ((enumC1750j != EnumC1750j.IPV4_ONLY || (inetAddress instanceof Inet4Address)) && (enumC1750j != EnumC1750j.IPV6_ONLY || (inetAddress instanceof Inet6Address))) {
                int i12 = i10 + k10.f22092f;
                b bVar2 = k10.new b(i12);
                arrayList.add(new d(cVar, k10.f22087a, new InetSocketAddress(inetAddress, k10.f22088b.b()), k10.f22090d, k10.f22089c, bVar, bVar2));
                i10 = i12;
                bVar = bVar2;
            }
            i11++;
            k10 = this;
        }
        return cVar.a(arrayList);
    }
}
