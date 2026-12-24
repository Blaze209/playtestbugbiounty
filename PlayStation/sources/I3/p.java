package I3;

import android.graphics.Path;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3682a = J3.c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3683b = J3.c.a.a("p", "k");

    static F3.e a(J3.c cVar, C3296k c3296k) {
        E3.d dVarH = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strE0 = null;
        F3.g gVar = null;
        E3.c cVarG = null;
        E3.f fVarI = null;
        E3.f fVarI2 = null;
        boolean zI = false;
        while (cVar.D()) {
            switch (cVar.v0(f3682a)) {
                case 0:
                    strE0 = cVar.e0();
                    break;
                case 1:
                    cVar.p();
                    int iT = -1;
                    while (cVar.D()) {
                        int iV0 = cVar.v0(f3683b);
                        if (iV0 == 0) {
                            iT = cVar.T();
                        } else if (iV0 != 1) {
                            cVar.B0();
                            cVar.L0();
                        } else {
                            cVarG = C0734d.g(cVar, c3296k, iT);
                        }
                    }
                    cVar.A();
                    break;
                case 2:
                    dVarH = C0734d.h(cVar, c3296k);
                    break;
                case 3:
                    gVar = cVar.T() == 1 ? F3.g.LINEAR : F3.g.RADIAL;
                    break;
                case 4:
                    fVarI = C0734d.i(cVar, c3296k);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    fVarI2 = C0734d.i(cVar, c3296k);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    fillType = cVar.T() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    zI = cVar.I();
                    break;
                default:
                    cVar.B0();
                    cVar.L0();
                    break;
            }
        }
        return new F3.e(strE0, gVar, fillType, cVarG, dVarH == null ? new E3.d(Collections.singletonList(new L3.a(100))) : dVarH, fVarI, fVarI2, null, null, zI);
    }
}
