package I3;

import android.graphics.PointF;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p358x3.C3296k;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3639a = J3.c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    static F3.k a(J3.c cVar, C3296k c3296k, int i10) {
        boolean zI = false;
        boolean z10 = i10 == 3;
        String strE0 = null;
        F3.k.a aVarD = null;
        E3.b bVarF = null;
        E3.o<PointF, PointF> oVarB = null;
        E3.b bVarF2 = null;
        E3.b bVarE = null;
        E3.b bVarE2 = null;
        E3.b bVarF3 = null;
        E3.b bVarF4 = null;
        while (cVar.D()) {
            switch (cVar.v0(f3639a)) {
                case 0:
                    strE0 = cVar.e0();
                    break;
                case 1:
                    aVarD = F3.k.a.d(cVar.T());
                    break;
                case 2:
                    bVarF = C0734d.f(cVar, c3296k, false);
                    break;
                case 3:
                    oVarB = C0731a.b(cVar, c3296k);
                    break;
                case 4:
                    bVarF2 = C0734d.f(cVar, c3296k, false);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    bVarE2 = C0734d.e(cVar, c3296k);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    bVarF4 = C0734d.f(cVar, c3296k, false);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    bVarE = C0734d.e(cVar, c3296k);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    bVarF3 = C0734d.f(cVar, c3296k, false);
                    break;
                case 9:
                    zI = cVar.I();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    z10 = cVar.T() == 3;
                    break;
                default:
                    cVar.B0();
                    cVar.L0();
                    break;
            }
        }
        return new F3.k(strE0, aVarD, bVarF, oVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zI, z10);
    }
}
