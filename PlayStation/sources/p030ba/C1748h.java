package p030ba;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: renamed from: ba.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeflateUtil.java */
/* JADX INFO: loaded from: classes2.dex */
class C1748h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int[] f22244a = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    C1748h() {
    }

    private static int a(int i10) {
        return f22244a[i10];
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:1: B:19:0x004b->B:20:0x004d, LOOP_END] */
    private static void b(C1743c c1743c, int[] iArr, int[] iArr2, r rVar) throws C1754n {
        int i10;
        int iN;
        int iN2;
        int i11;
        int i12 = 0;
        while (i12 < iArr2.length) {
            int iE = rVar.e(c1743c, iArr);
            if (iE < 0 || iE > 15) {
                switch (iE) {
                    case 16:
                        i10 = iArr2[i12 - 1];
                        iN = 3 + c1743c.n(iArr, 2);
                        for (i11 = 0; i11 < iN; i11++) {
                            iArr2[i12 + i11] = i10;
                        }
                        i12 += iN - 1;
                        break;
                    case 17:
                        iN2 = c1743c.n(iArr, 3) + 3;
                        iN = iN2;
                        i10 = 0;
                        while (i11 < iN) {
                            iArr2[i12 + i11] = i10;
                        }
                        i12 += iN - 1;
                        break;
                    case 18:
                        iN2 = c1743c.n(iArr, 7) + 11;
                        iN = iN2;
                        i10 = 0;
                        while (i11 < iN) {
                            iArr2[i12 + i11] = i10;
                        }
                        i12 += iN - 1;
                        break;
                    default:
                        throw new C1754n(String.format("[%s] Bad code length '%d' at the bit index '%d'.", C1748h.class.getSimpleName(), Integer.valueOf(iE), iArr));
                }
            } else {
                iArr2[i12] = iE;
            }
            i12++;
        }
    }

    public static int c(C1743c c1743c, int[] iArr, r rVar) throws C1754n {
        int i10;
        int iE = rVar.e(c1743c, iArr);
        int i11 = 2;
        int i12 = 5;
        switch (iE) {
            case 0:
            case 1:
            case 2:
            case 3:
                return iE + 1;
            case 4:
                i11 = 1;
                return i12 + c1743c.n(iArr, i11);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                i11 = 1;
                i12 = 7;
                return i12 + c1743c.n(iArr, i11);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                i12 = 9;
                return i12 + c1743c.n(iArr, i11);
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                i12 = 13;
                return i12 + c1743c.n(iArr, i11);
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                i12 = 17;
                i11 = 3;
                return i12 + c1743c.n(iArr, i11);
            case 9:
                i12 = 25;
                i11 = 3;
                return i12 + c1743c.n(iArr, i11);
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                i12 = 33;
                i11 = 4;
                return i12 + c1743c.n(iArr, i11);
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                i12 = 49;
                i11 = 4;
                return i12 + c1743c.n(iArr, i11);
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                i10 = 65;
                i11 = 5;
                i12 = i10;
                return i12 + c1743c.n(iArr, i11);
            case 13:
                i10 = 97;
                i11 = 5;
                i12 = i10;
                return i12 + c1743c.n(iArr, i11);
            case 14:
                i12 = 129;
                i11 = 6;
                return i12 + c1743c.n(iArr, i11);
            case 15:
                i12 = 193;
                i11 = 6;
                return i12 + c1743c.n(iArr, i11);
            case 16:
                i12 = 257;
                i11 = 7;
                return i12 + c1743c.n(iArr, i11);
            case 17:
                i12 = 385;
                i11 = 7;
                return i12 + c1743c.n(iArr, i11);
            case 18:
                i12 = 513;
                i11 = 8;
                return i12 + c1743c.n(iArr, i11);
            case 19:
                i12 = 769;
                i11 = 8;
                return i12 + c1743c.n(iArr, i11);
            case 20:
                i12 = 1025;
                i11 = 9;
                return i12 + c1743c.n(iArr, i11);
            case 21:
                i12 = 1537;
                i11 = 9;
                return i12 + c1743c.n(iArr, i11);
            case 22:
                i12 = 2049;
                i11 = 10;
                return i12 + c1743c.n(iArr, i11);
            case 23:
                i12 = 3073;
                i11 = 10;
                return i12 + c1743c.n(iArr, i11);
            case 24:
                i12 = 4097;
                i11 = 11;
                return i12 + c1743c.n(iArr, i11);
            case 25:
                i12 = 6145;
                i11 = 11;
                return i12 + c1743c.n(iArr, i11);
            case 26:
                i12 = 8193;
                i11 = 12;
                return i12 + c1743c.n(iArr, i11);
            case 27:
                i12 = 12289;
                i11 = 12;
                return i12 + c1743c.n(iArr, i11);
            case 28:
                i12 = 16385;
                i11 = 13;
                return i12 + c1743c.n(iArr, i11);
            case 29:
                i12 = 24577;
                i11 = 13;
                return i12 + c1743c.n(iArr, i11);
            default:
                throw new C1754n(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", C1748h.class.getSimpleName(), Integer.valueOf(iE), Integer.valueOf(iArr[0])));
        }
    }

    public static void d(C1743c c1743c, int[] iArr, r[] rVarArr) throws C1754n {
        int iN = c1743c.n(iArr, 5) + 257;
        int iN2 = c1743c.n(iArr, 5) + 1;
        int iN3 = c1743c.n(iArr, 4) + 4;
        int[] iArr2 = new int[19];
        for (int i10 = 0; i10 < iN3; i10++) {
            iArr2[a(i10)] = (byte) c1743c.n(iArr, 3);
        }
        r rVar = new r(iArr2);
        int[] iArr3 = new int[iN];
        b(c1743c, iArr, iArr3, rVar);
        r rVar2 = new r(iArr3);
        int[] iArr4 = new int[iN2];
        b(c1743c, iArr, iArr4, rVar);
        r rVar3 = new r(iArr4);
        rVarArr[0] = rVar2;
        rVarArr[1] = rVar3;
    }

    public static int e(C1743c c1743c, int[] iArr, int i10) throws C1754n {
        int i11;
        int i12 = 1;
        switch (i10) {
            case 257:
            case 258:
            case 259:
            case 260:
            case 261:
            case 262:
            case 263:
            case 264:
                return i10 - 254;
            case 265:
                i11 = 11;
                return i11 + c1743c.n(iArr, i12);
            case 266:
                i11 = 13;
                return i11 + c1743c.n(iArr, i12);
            case 267:
                i11 = 15;
                return i11 + c1743c.n(iArr, i12);
            case 268:
                i11 = 17;
                return i11 + c1743c.n(iArr, i12);
            case 269:
                i11 = 19;
                i12 = 2;
                return i11 + c1743c.n(iArr, i12);
            case 270:
                i11 = 23;
                i12 = 2;
                return i11 + c1743c.n(iArr, i12);
            case 271:
                i11 = 27;
                i12 = 2;
                return i11 + c1743c.n(iArr, i12);
            case 272:
                i11 = 31;
                i12 = 2;
                return i11 + c1743c.n(iArr, i12);
            case 273:
                i11 = 35;
                i12 = 3;
                return i11 + c1743c.n(iArr, i12);
            case 274:
                i11 = 43;
                i12 = 3;
                return i11 + c1743c.n(iArr, i12);
            case 275:
                i11 = 51;
                i12 = 3;
                return i11 + c1743c.n(iArr, i12);
            case 276:
                i11 = 59;
                i12 = 3;
                return i11 + c1743c.n(iArr, i12);
            case 277:
                i11 = 67;
                i12 = 4;
                return i11 + c1743c.n(iArr, i12);
            case 278:
                i11 = 83;
                i12 = 4;
                return i11 + c1743c.n(iArr, i12);
            case 279:
                i11 = 99;
                i12 = 4;
                return i11 + c1743c.n(iArr, i12);
            case 280:
                i11 = 115;
                i12 = 4;
                return i11 + c1743c.n(iArr, i12);
            case 281:
                i11 = 131;
                i12 = 5;
                return i11 + c1743c.n(iArr, i12);
            case 282:
                i11 = 163;
                i12 = 5;
                return i11 + c1743c.n(iArr, i12);
            case 283:
                i11 = 195;
                i12 = 5;
                return i11 + c1743c.n(iArr, i12);
            case 284:
                i11 = 227;
                i12 = 5;
                return i11 + c1743c.n(iArr, i12);
            case 285:
                return 258;
            default:
                throw new C1754n(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", C1748h.class.getSimpleName(), Integer.valueOf(i10), Integer.valueOf(iArr[0])));
        }
    }
}
