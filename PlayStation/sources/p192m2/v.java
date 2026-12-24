package p192m2;

import V8.d;
import V8.e;
import Z0.J;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p037c1.B;
import p037c1.C1774a;

/* JADX INFO: compiled from: MpeghUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f40164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f40165c;
    }

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f40166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f40167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f40168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f40169d;

        private c(int i10, int i11, int i12, byte[] bArr) {
            this.f40166a = i10;
            this.f40167b = i11;
            this.f40168c = i12;
            this.f40169d = bArr;
        }
    }

    private static int a(int i10) throws J {
        if (i10 == 0) {
            return 768;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return 2048;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw J.d("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    private static double b(int i10) throws J {
        switch (i10) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw J.d("Unsupported sampling rate " + i10);
        }
    }

    private static int c(int i10) throws J {
        switch (i10) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 32000;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 24000;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 22050;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 16000;
            case 9:
                return 12000;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 11025;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 8000;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 7350;
            case 13:
            case 14:
            default:
                throw J.d("Unsupported sampling rate index " + i10);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int d(int i10) throws J {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw J.d("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    public static boolean e(int i10) {
        return (i10 & 16777215) == 12583333;
    }

    public static int f(B b10) {
        if (!b10.g()) {
            return 0;
        }
        b10.r(2);
        return b10.h(13);
    }

    public static boolean g(B b10, b bVar) throws J {
        b10.d();
        int iK = k(b10, 3, 8, 8);
        bVar.f40163a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(b10, 2, 8, 32);
        bVar.f40164b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw J.d("Contains sub-stream with an invalid packet label " + bVar.f40164b);
        }
        if (jL == 0) {
            int i10 = bVar.f40163a;
            if (i10 == 1) {
                throw J.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw J.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw J.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(b10, 11, 24, 24);
        bVar.f40165c = iK2;
        return iK2 != -1;
    }

    public static c h(B b10) throws J {
        int iH = b10.h(8);
        int iH2 = b10.h(5);
        int iH3 = iH2 == 31 ? b10.h(24) : c(iH2);
        int iH4 = b10.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        b10.r(2);
        p(b10);
        m(b10, j(b10), iD);
        byte[] bArr = null;
        if (b10.g()) {
            int iK = k(b10, 2, 4, 8) + 1;
            for (int i10 = 0; i10 < iK; i10++) {
                int iK2 = k(b10, 4, 8, 16);
                int iK3 = k(b10, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = b10.h(4) + 1;
                    b10.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i11 = 0; i11 < iH5; i11++) {
                        bArr2[i11] = (byte) b10.h(8);
                    }
                    bArr = bArr2;
                } else {
                    b10.r(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3);
    }

    private static boolean i(B b10) {
        b10.r(3);
        boolean zG = b10.g();
        if (zG) {
            b10.r(13);
        }
        return zG;
    }

    private static int j(B b10) {
        int iH = b10.h(5);
        int iK = 0;
        for (int i10 = 0; i10 < iH + 1; i10++) {
            int iH2 = b10.h(3);
            iK += k(b10, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && b10.g()) {
                p(b10);
            }
        }
        return iK;
    }

    private static int k(B b10, int i10, int i11, int i12) {
        C1774a.a(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        d.a(d.a(i13, i14), 1 << i12);
        if (b10.b() < i10) {
            return -1;
        }
        int iH = b10.h(i10);
        if (iH != i13) {
            return iH;
        }
        if (b10.b() < i11) {
            return -1;
        }
        int iH2 = b10.h(i11);
        int i15 = iH + iH2;
        if (iH2 != i14) {
            return i15;
        }
        if (b10.b() < i12) {
            return -1;
        }
        return i15 + b10.h(i12);
    }

    private static long l(B b10, int i10, int i11, int i12) {
        C1774a.a(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        e.a(e.a(j10, j11), 1 << i12);
        if (b10.b() < i10) {
            return -1L;
        }
        long j12 = b10.j(i10);
        if (j12 != j10) {
            return j12;
        }
        if (b10.b() < i11) {
            return -1L;
        }
        long j13 = b10.j(i11);
        long j14 = j12 + j13;
        if (j13 != j11) {
            return j14;
        }
        if (b10.b() < i12) {
            return -1L;
        }
        return j14 + b10.j(i12);
    }

    private static void m(B b10, int i10, int i11) {
        int iH;
        int iK = k(b10, 4, 8, 16) + 1;
        b10.q();
        for (int i12 = 0; i12 < iK; i12++) {
            int iH2 = b10.h(2);
            if (iH2 == 0) {
                i(b10);
                if (i11 > 0) {
                    o(b10);
                }
            } else if (iH2 == 1) {
                if (i(b10)) {
                    b10.q();
                }
                if (i11 > 0) {
                    o(b10);
                    iH = b10.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    b10.r(6);
                    int iH3 = b10.h(2);
                    b10.r(4);
                    if (b10.g()) {
                        b10.r(5);
                    }
                    if (iH == 2 || iH == 3) {
                        b10.r(6);
                    }
                    if (iH3 == 2) {
                        b10.q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int iH4 = b10.h(2);
                if (iH4 > 0 && b10.g()) {
                    b10.r(iFloor);
                }
                if (b10.g()) {
                    b10.r(iFloor);
                }
                if (i11 == 0 && iH4 == 0) {
                    b10.q();
                }
            } else if (iH2 == 3) {
                k(b10, 4, 8, 16);
                int iK2 = k(b10, 4, 8, 16);
                if (b10.g()) {
                    k(b10, 8, 16, 0);
                }
                b10.q();
                if (iK2 > 0) {
                    b10.r(iK2 * 8);
                }
            }
        }
    }

    private static void n(B b10, int i10) {
        int iH;
        boolean zG = b10.g();
        int i11 = zG ? 1 : 5;
        int i12 = zG ? 7 : 5;
        int i13 = zG ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (b10.g()) {
                b10.r(7);
                iH = 0;
            } else {
                if (b10.h(2) == 3 && b10.h(i12) * i11 != 0) {
                    b10.q();
                }
                iH = b10.h(i13) * i11;
                if (iH != 0 && iH != 180) {
                    b10.q();
                }
                b10.q();
            }
            if (iH != 0 && iH != 180 && b10.g()) {
                i14++;
            }
            i14++;
        }
    }

    private static void o(B b10) {
        b10.r(3);
        b10.r(8);
        boolean zG = b10.g();
        boolean zG2 = b10.g();
        if (zG) {
            b10.r(5);
        }
        if (zG2) {
            b10.r(6);
        }
    }

    private static void p(B b10) {
        int iH = b10.h(2);
        if (iH == 0) {
            b10.r(6);
            return;
        }
        int iK = k(b10, 5, 8, 16) + 1;
        if (iH == 1) {
            b10.r(iK * 7);
        } else if (iH == 2) {
            n(b10, iK);
        }
    }
}
