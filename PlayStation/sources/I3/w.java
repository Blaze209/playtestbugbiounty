package I3;

import android.graphics.Rect;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p358x3.C3296k;
import p358x3.O;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3699a = J3.c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static J3.c.a f3700b = J3.c.a.a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final J3.c.a f3701c = J3.c.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final J3.c.a f3702d = J3.c.a.a("cm", "tm", "dr");

    public static C3296k a(J3.c cVar) {
        float fE = K3.j.e();
        p145j0.h<G3.e> hVar = new p145j0.h<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        p145j0.l<D3.d> lVar = new p145j0.l<>();
        C3296k c3296k = new C3296k();
        cVar.p();
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        int iT = 0;
        int iT2 = 0;
        while (cVar.D()) {
            switch (cVar.v0(f3699a)) {
                case 0:
                    iT2 = cVar.T();
                    continue;
                case 1:
                    iT = cVar.T();
                    continue;
                case 2:
                    fS = (float) cVar.S();
                    continue;
                case 3:
                    fS2 = ((float) cVar.S()) - 0.01f;
                    break;
                case 4:
                    fS3 = (float) cVar.S();
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    String[] strArrSplit = cVar.e0().split("\\.");
                    if (!K3.j.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c3296k.a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    e(cVar, c3296k, arrayList, hVar);
                    continue;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    b(cVar, c3296k, map, map2);
                    continue;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    d(cVar, map3);
                    continue;
                case 9:
                    c(cVar, c3296k, lVar);
                    continue;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    f(cVar, arrayList2);
                    continue;
                default:
                    cVar.B0();
                    cVar.L0();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        c3296k.s(new Rect(0, 0, (int) (iT2 * fE), (int) (iT * fE)), fS, fS2, fS3, arrayList, hVar, map, map2, K3.j.e(), lVar, map3, arrayList2, iT2, iT);
        return c3296k;
    }

    private static void b(J3.c cVar, C3296k c3296k, Map<String, List<G3.e>> map, Map<String, O> map2) {
        cVar.c();
        while (cVar.D()) {
            ArrayList arrayList = new ArrayList();
            p145j0.h hVar = new p145j0.h();
            cVar.p();
            int iT = 0;
            int iT2 = 0;
            String strE0 = null;
            String strE1 = null;
            String strE2 = null;
            while (cVar.D()) {
                int iV0 = cVar.v0(f3700b);
                if (iV0 == 0) {
                    strE0 = cVar.e0();
                } else if (iV0 == 1) {
                    cVar.c();
                    while (cVar.D()) {
                        G3.e eVarA = v.a(cVar, c3296k);
                        hVar.i(eVarA.e(), eVarA);
                        arrayList.add(eVarA);
                    }
                    cVar.t();
                } else if (iV0 == 2) {
                    iT = cVar.T();
                } else if (iV0 == 3) {
                    iT2 = cVar.T();
                } else if (iV0 == 4) {
                    strE1 = cVar.e0();
                } else if (iV0 != 5) {
                    cVar.B0();
                    cVar.L0();
                } else {
                    strE2 = cVar.e0();
                }
            }
            cVar.A();
            if (strE1 != null) {
                O o10 = new O(iT, iT2, strE0, strE1, strE2);
                map2.put(o10.e(), o10);
            } else {
                map.put(strE0, arrayList);
            }
        }
        cVar.t();
    }

    private static void c(J3.c cVar, C3296k c3296k, p145j0.l<D3.d> lVar) {
        cVar.c();
        while (cVar.D()) {
            D3.d dVarA = C0743m.a(cVar, c3296k);
            lVar.k(dVarA.hashCode(), dVarA);
        }
        cVar.t();
    }

    private static void d(J3.c cVar, Map<String, D3.c> map) {
        cVar.p();
        while (cVar.D()) {
            if (cVar.v0(f3701c) != 0) {
                cVar.B0();
                cVar.L0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    D3.c cVarA = C0744n.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.t();
            }
        }
        cVar.A();
    }

    private static void e(J3.c cVar, C3296k c3296k, List<G3.e> list, p145j0.h<G3.e> hVar) {
        cVar.c();
        int i10 = 0;
        while (cVar.D()) {
            G3.e eVarA = v.a(cVar, c3296k);
            if (eVarA.g() == G3.e.a.IMAGE) {
                i10++;
            }
            list.add(eVarA);
            hVar.i(eVarA.e(), eVarA);
            if (i10 > 4) {
                K3.d.c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.t();
    }

    private static void f(J3.c cVar, List<D3.h> list) {
        cVar.c();
        while (cVar.D()) {
            cVar.p();
            float fS = 0.0f;
            String strE0 = null;
            float fS2 = 0.0f;
            while (cVar.D()) {
                int iV0 = cVar.v0(f3702d);
                if (iV0 == 0) {
                    strE0 = cVar.e0();
                } else if (iV0 == 1) {
                    fS = (float) cVar.S();
                } else if (iV0 != 2) {
                    cVar.B0();
                    cVar.L0();
                } else {
                    fS2 = (float) cVar.S();
                }
            }
            cVar.A();
            list.add(new D3.h(strE0, fS, fS2));
        }
        cVar.t();
    }
}
