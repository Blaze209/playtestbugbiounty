package I3;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3649a = J3.c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3650b = J3.c.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    static F3.s a(J3.c cVar, C3296k c3296k) {
        ArrayList arrayList = new ArrayList();
        float fS = 0.0f;
        boolean zI = false;
        String strE0 = null;
        E3.b bVar = null;
        E3.a aVarC = null;
        E3.b bVarE = null;
        E3.d dVarH = null;
        F3.s.b bVar2 = null;
        F3.s.c cVar2 = null;
        while (cVar.D()) {
            switch (cVar.v0(f3649a)) {
                case 0:
                    strE0 = cVar.e0();
                    break;
                case 1:
                    aVarC = C0734d.c(cVar, c3296k);
                    break;
                case 2:
                    bVarE = C0734d.e(cVar, c3296k);
                    break;
                case 3:
                    dVarH = C0734d.h(cVar, c3296k);
                    break;
                case 4:
                    bVar2 = F3.s.b.values()[cVar.T() - 1];
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    cVar2 = F3.s.c.values()[cVar.T() - 1];
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    fS = (float) cVar.S();
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    zI = cVar.I();
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    cVar.c();
                    while (cVar.D()) {
                        cVar.p();
                        String strE1 = null;
                        E3.b bVarE2 = null;
                        while (cVar.D()) {
                            int iV0 = cVar.v0(f3650b);
                            if (iV0 == 0) {
                                strE1 = cVar.e0();
                            } else if (iV0 != 1) {
                                cVar.B0();
                                cVar.L0();
                            } else {
                                bVarE2 = C0734d.e(cVar, c3296k);
                            }
                        }
                        cVar.A();
                        strE1.hashCode();
                        switch (strE1) {
                            case "d":
                            case "g":
                                c3296k.u(true);
                                arrayList.add(bVarE2);
                                break;
                            case "o":
                                bVar = bVarE2;
                                break;
                        }
                    }
                    cVar.t();
                    if (arrayList.size() == 1) {
                        arrayList.add((E3.b) arrayList.get(0));
                    }
                    break;
                default:
                    cVar.L0();
                    break;
            }
        }
        return new F3.s(strE0, bVar, arrayList, aVarC, dVarH == null ? new E3.d(Collections.singletonList(new L3.a(100))) : dVarH, bVarE, bVar2 == null ? F3.s.b.BUTT : bVar2, cVar2 == null ? F3.s.c.MITER : cVar2, fS, zI);
    }
}
