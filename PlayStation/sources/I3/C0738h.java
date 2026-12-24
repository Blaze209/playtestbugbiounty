package I3;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes.dex */
class C0738h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3662a = J3.c.a.a("ty", "d");

    static F3.c a(J3.c cVar, C3296k c3296k) {
        F3.c cVarA;
        String strE0;
        byte b10 = 1;
        cVar.p();
        int iT = 2;
        while (true) {
            cVarA = null;
            if (!cVar.D()) {
                strE0 = null;
                break;
            }
            int iV0 = cVar.v0(f3662a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
                break;
            }
            if (iV0 != 1) {
                cVar.B0();
                cVar.L0();
            } else {
                iT = cVar.T();
            }
        }
        if (strE0 == null) {
            return null;
        }
        switch (strE0.hashCode()) {
            case 3239:
                b10 = !strE0.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strE0.equals("fl")) {
                    b10 = -1;
                }
                break;
            case 3295:
                b10 = !strE0.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b10 = !strE0.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strE0.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strE0.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strE0.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strE0.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strE0.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strE0.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strE0.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strE0.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b10 = !strE0.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b10 = !strE0.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                cVarA = C0736f.a(cVar, c3296k, iT);
                break;
            case 1:
                cVarA = I.a(cVar, c3296k);
                break;
            case 2:
                cVarA = p.a(cVar, c3296k);
                break;
            case 3:
                cVarA = J.a(cVar, c3296k);
                break;
            case 4:
                cVarA = q.a(cVar, c3296k);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                cVarA = y.a(cVar);
                c3296k.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                cVarA = D.a(cVar, c3296k);
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                cVarA = F.a(cVar, c3296k);
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                cVarA = E.a(cVar, c3296k);
                break;
            case 9:
                cVarA = K.a(cVar, c3296k);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                cVarA = C.a(cVar, c3296k, iT);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                cVarA = L.a(cVar, c3296k);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                cVarA = M.a(cVar, c3296k);
                break;
            case 13:
                cVarA = C0733c.g(cVar, c3296k);
                break;
            default:
                K3.d.c("Unknown shape type " + strE0);
                break;
        }
        while (cVar.D()) {
            cVar.L0();
        }
        cVar.A();
        return cVarA;
    }
}
