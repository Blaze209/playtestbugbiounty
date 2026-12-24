package G1;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2893a;
    }

    private static boolean a(p037c1.C c10, y yVar, int i10) {
        int iJ = j(c10, i10);
        return iJ != -1 && iJ <= yVar.f2898b;
    }

    private static boolean b(p037c1.C c10, int i10) {
        return c10.H() == p037c1.S.B(c10.e(), i10, c10.f() - 1, 0);
    }

    private static boolean c(p037c1.C c10, y yVar, boolean z10, a aVar) {
        try {
            long jO = c10.O();
            if (!z10) {
                jO *= (long) yVar.f2898b;
            }
            aVar.f2893a = jO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(p037c1.C c10, y yVar, int i10, a aVar) {
        int iF = c10.f();
        long J10 = c10.J();
        long j10 = J10 >>> 16;
        if (j10 != i10) {
            return false;
        }
        return g((int) ((J10 >> 4) & 15), yVar) && f((int) ((J10 >> 1) & 7), yVar) && !(((J10 & 1) > 1L ? 1 : ((J10 & 1) == 1L ? 0 : -1)) == 0) && c(c10, yVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(c10, yVar, (int) ((J10 >> 12) & 15)) && e(c10, yVar, (int) ((J10 >> 8) & 15)) && b(c10, iF);
    }

    private static boolean e(p037c1.C c10, y yVar, int i10) {
        int i11 = yVar.f2901e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == yVar.f2902f;
        }
        if (i10 == 12) {
            return c10.H() * 1000 == i11;
        }
        if (i10 > 14) {
            return false;
        }
        int iN = c10.N();
        if (i10 == 14) {
            iN *= 10;
        }
        return iN == i11;
    }

    private static boolean f(int i10, y yVar) {
        return i10 == 0 || i10 == yVar.f2905i;
    }

    private static boolean g(int i10, y yVar) {
        if (i10 <= 7) {
            return i10 == yVar.f2903g - 1;
        }
        return i10 <= 10 && yVar.f2903g == 2;
    }

    public static boolean h(InterfaceC0716q interfaceC0716q, y yVar, int i10, a aVar) {
        long jE = interfaceC0716q.e();
        byte[] bArr = new byte[2];
        interfaceC0716q.n(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC0716q.i();
            interfaceC0716q.f((int) (jE - interfaceC0716q.getPosition()));
            return false;
        }
        p037c1.C c10 = new p037c1.C(16);
        System.arraycopy(bArr, 0, c10.e(), 0, 2);
        c10.T(C0717s.c(interfaceC0716q, c10.e(), 2, 14));
        interfaceC0716q.i();
        interfaceC0716q.f((int) (jE - interfaceC0716q.getPosition()));
        return d(c10, yVar, i10, aVar);
    }

    public static long i(InterfaceC0716q interfaceC0716q, y yVar) throws Z0.J {
        interfaceC0716q.i();
        interfaceC0716q.f(1);
        byte[] bArr = new byte[1];
        interfaceC0716q.n(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC0716q.f(2);
        int i10 = z10 ? 7 : 6;
        p037c1.C c10 = new p037c1.C(i10);
        c10.T(C0717s.c(interfaceC0716q, c10.e(), 0, i10));
        interfaceC0716q.i();
        a aVar = new a();
        if (c(c10, yVar, z10, aVar)) {
            return aVar.f2893a;
        }
        throw Z0.J.a(null, null);
    }

    public static int j(p037c1.C c10, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 576 << (i10 - 2);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return c10.H() + 1;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return c10.N() + 1;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
