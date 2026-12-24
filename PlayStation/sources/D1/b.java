package D1;

import C1.l;
import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: SntpClient.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1550a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1551b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f1552c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f1553d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f1554e = "time.android.com";

    /* JADX INFO: renamed from: D1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SntpClient.java */
    public interface InterfaceC0026b {
        void a();

        void b(IOException iOException);
    }

    private static void g(byte b10, byte b11, int i10, long j10) throws IOException {
        if (b10 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b11));
        }
        if (i10 != 0 && i10 <= 15) {
            if (j10 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i10);
        }
    }

    public static long h() {
        long j10;
        synchronized (f1551b) {
            try {
                j10 = f1552c ? f1553d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static String i() {
        String str;
        synchronized (f1551b) {
            str = f1554e;
        }
        return str;
    }

    public static void j(l lVar, InterfaceC0026b interfaceC0026b) {
        if (k()) {
            if (interfaceC0026b != null) {
                interfaceC0026b.a();
            }
        } else {
            if (lVar == null) {
                lVar = new l("SntpClient");
            }
            lVar.n(new d(), new c(interfaceC0026b), 1);
        }
    }

    public static boolean k() {
        boolean z10;
        synchronized (f1551b) {
            z10 = f1552c;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long l() throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            o(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j10 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b10 = bArr[0];
            int i10 = bArr[1] & 255;
            long jN = n(bArr, 24);
            long jN2 = n(bArr, 32);
            long jN3 = n(bArr, 40);
            g((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i10, jN3);
            long j11 = (j10 + (((jN2 - jN) + (jN3 - j10)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j11;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static long m(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & 127) + 128;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    private static long n(byte[] bArr, int i10) {
        long jM = m(bArr, i10);
        long jM2 = m(bArr, i10 + 4);
        if (jM == 0 && jM2 == 0) {
            return 0L;
        }
        return ((jM - 2208988800L) * 1000) + ((jM2 * 1000) / 4294967296L);
    }

    private static void o(byte[] bArr, int i10, long j10) {
        if (j10 == 0) {
            Arrays.fill(bArr, i10, i10 + 8, (byte) 0);
            return;
        }
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        long j13 = j11 + 2208988800L;
        bArr[i10] = (byte) (j13 >> 24);
        bArr[i10 + 1] = (byte) (j13 >> 16);
        bArr[i10 + 2] = (byte) (j13 >> 8);
        bArr[i10 + 3] = (byte) j13;
        long j14 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j14 >> 24);
        bArr[i10 + 5] = (byte) (j14 >> 16);
        bArr[i10 + 6] = (byte) (j14 >> 8);
        bArr[i10 + 7] = (byte) (Math.random() * 255.0d);
    }

    /* JADX INFO: compiled from: SntpClient.java */
    private static final class d implements l.e {
        private d() {
        }

        @Override // C1.l.e
        public void b() {
            synchronized (b.f1550a) {
                synchronized (b.f1551b) {
                    if (b.f1552c) {
                        return;
                    }
                    long jL = b.l();
                    synchronized (b.f1551b) {
                        long unused = b.f1553d = jL;
                        boolean unused2 = b.f1552c = true;
                    }
                }
            }
        }

        @Override // C1.l.e
        public void c() {
        }
    }

    /* JADX INFO: compiled from: SntpClient.java */
    private static final class c implements l.b<l.e> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final InterfaceC0026b f1555q;

        public c(InterfaceC0026b interfaceC0026b) {
            this.f1555q = interfaceC0026b;
        }

        @Override // C1.l.b
        public l.c p(l.e eVar, long j10, long j11, IOException iOException, int i10) {
            InterfaceC0026b interfaceC0026b = this.f1555q;
            if (interfaceC0026b != null) {
                interfaceC0026b.b(iOException);
            }
            return l.f1226f;
        }

        @Override // C1.l.b
        public void q(l.e eVar, long j10, long j11) {
            if (this.f1555q != null) {
                if (b.k()) {
                    this.f1555q.a();
                } else {
                    this.f1555q.b(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // C1.l.b
        public void j(l.e eVar, long j10, long j11, boolean z10) {
        }
    }
}
