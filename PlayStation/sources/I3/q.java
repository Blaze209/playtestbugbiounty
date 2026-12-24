package I3;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3684a = J3.c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3685b = J3.c.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final J3.c.a f3686c = J3.c.a.a("n", "v");

    static F3.f a(J3.c cVar, C3296k c3296k) {
        ArrayList arrayList = new ArrayList();
        float fS = 0.0f;
        String strE0 = null;
        F3.g gVar = null;
        E3.c cVarG = null;
        E3.f fVarI = null;
        E3.f fVarI2 = null;
        E3.b bVarE = null;
        F3.s.b bVar = null;
        F3.s.c cVar2 = null;
        E3.b bVar2 = null;
        boolean zI = false;
        E3.d dVar = null;
        while (cVar.D()) {
            switch (cVar.v0(f3684a)) {
                case 0:
                    strE0 = cVar.e0();
                    continue;
                case 1:
                    cVar.p();
                    int iT = -1;
                    while (cVar.D()) {
                        int iV0 = cVar.v0(f3685b);
                        if (iV0 == 0) {
                            iT = cVar.T();
                        } else if (iV0 != 1) {
                            cVar.B0();
                            cVar.L0();
                        } else {
                            cVarG = C0734d.g(cVar, c3296k, iT);
                        }
                        cVarG = cVarG;
                    }
                    cVar.A();
                    break;
                case 2:
                    dVar = C0734d.h(cVar, c3296k);
                    continue;
                case 3:
                    gVar = cVar.T() == 1 ? F3.g.LINEAR : F3.g.RADIAL;
                    break;
                case 4:
                    fVarI = C0734d.i(cVar, c3296k);
                    continue;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    fVarI2 = C0734d.i(cVar, c3296k);
                    continue;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    bVarE = C0734d.e(cVar, c3296k);
                    continue;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    bVar = F3.s.b.values()[cVar.T() - 1];
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    cVar2 = F3.s.c.values()[cVar.T() - 1];
                    break;
                case 9:
                    fS = (float) cVar.S();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    zI = cVar.I();
                    continue;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    cVar.c();
                    while (cVar.D()) {
                        cVar.p();
                        String strE1 = null;
                        E3.b bVarE2 = null;
                        while (cVar.D()) {
                            int iV1 = cVar.v0(f3686c);
                            if (iV1 != 0) {
                                E3.b bVar3 = bVar2;
                                if (iV1 != 1) {
                                    cVar.B0();
                                    cVar.L0();
                                } else {
                                    bVarE2 = C0734d.e(cVar, c3296k);
                                }
                                bVar2 = bVar3;
                            } else {
                                strE1 = cVar.e0();
                            }
                        }
                        E3.b bVar4 = bVar2;
                        cVar.A();
                        if (strE1.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strE1.equals("d") || strE1.equals("g")) {
                                c3296k.u(true);
                                arrayList.add(bVarE2);
                            }
                            bVar2 = bVar4;
                        }
                    }
                    E3.b bVar5 = bVar2;
                    cVar.t();
                    if (arrayList.size() == 1) {
                        arrayList.add((E3.b) arrayList.get(0));
                    }
                    bVar2 = bVar5;
                    continue;
                default:
                    cVar.B0();
                    cVar.L0();
                    continue;
            }
            strE0 = strE0;
        }
        String str = strE0;
        if (dVar == null) {
            dVar = new E3.d(Collections.singletonList(new L3.a(100)));
        }
        return new F3.f(str, gVar, cVarG, dVar, fVarI, fVarI2, bVarE, bVar, cVar2, fS, arrayList, bVar2, zI);
    }
}
