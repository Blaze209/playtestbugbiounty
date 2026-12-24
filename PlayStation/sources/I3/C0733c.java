package I3;

import android.graphics.PointF;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0733c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3656a = J3.c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3657b = J3.c.a.a("k");

    private static boolean a(E3.e eVar) {
        return eVar == null || (eVar.i() && eVar.k().get(0).f5562b.equals(0.0f, 0.0f));
    }

    private static boolean b(E3.o<PointF, PointF> oVar) {
        return oVar == null || (!(oVar instanceof E3.i) && oVar.i() && oVar.k().get(0).f5562b.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(E3.b bVar) {
        return bVar == null || (bVar.i() && ((Float) ((L3.a) bVar.k().get(0)).f5562b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(E3.g gVar) {
        return gVar == null || (gVar.i() && ((L3.d) ((L3.a) gVar.k().get(0)).f5562b).a(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(E3.b bVar) {
        return bVar == null || (bVar.i() && ((Float) ((L3.a) bVar.k().get(0)).f5562b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(E3.b bVar) {
        return bVar == null || (bVar.i() && ((Float) ((L3.a) bVar.k().get(0)).f5562b).floatValue() == 0.0f);
    }

    public static E3.n g(J3.c cVar, C3296k c3296k) {
        boolean z10;
        boolean z11 = false;
        boolean z12 = cVar.j0() == J3.c.b.BEGIN_OBJECT;
        if (z12) {
            cVar.p();
        }
        E3.b bVar = null;
        E3.e eVarA = null;
        E3.o<PointF, PointF> oVarB = null;
        E3.g gVarJ = null;
        E3.b bVarF = null;
        E3.b bVarF2 = null;
        E3.d dVarH = null;
        E3.b bVarF3 = null;
        E3.b bVarF4 = null;
        while (cVar.D()) {
            switch (cVar.v0(f3656a)) {
                case 0:
                    boolean z13 = z11;
                    cVar.p();
                    while (cVar.D()) {
                        if (cVar.v0(f3657b) != 0) {
                            cVar.B0();
                            cVar.L0();
                        } else {
                            eVarA = C0731a.a(cVar, c3296k);
                        }
                    }
                    cVar.A();
                    z11 = z13;
                    continue;
                case 1:
                    oVarB = C0731a.b(cVar, c3296k);
                    continue;
                case 2:
                    gVarJ = C0734d.j(cVar, c3296k);
                    continue;
                case 3:
                    c3296k.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    dVarH = C0734d.h(cVar, c3296k);
                    continue;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    bVarF3 = C0734d.f(cVar, c3296k, z11);
                    continue;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    bVarF4 = C0734d.f(cVar, c3296k, z11);
                    continue;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    bVarF = C0734d.f(cVar, c3296k, z11);
                    continue;
                case 9:
                    bVarF2 = C0734d.f(cVar, c3296k, z11);
                    continue;
                default:
                    cVar.B0();
                    cVar.L0();
                    continue;
            }
            E3.b bVarF5 = C0734d.f(cVar, c3296k, z11);
            if (bVarF5.k().isEmpty()) {
                bVarF5.k().add(new L3.a(c3296k, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c3296k.f())));
            } else {
                if (((L3.a) bVarF5.k().get(0)).f5562b == 0) {
                    z10 = false;
                    bVarF5.k().set(0, new L3.a(c3296k, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c3296k.f())));
                }
                z11 = z10;
                bVar = bVarF5;
            }
            z10 = false;
            z11 = z10;
            bVar = bVarF5;
        }
        if (z12) {
            cVar.A();
        }
        E3.e eVar = a(eVarA) ? null : eVarA;
        E3.o<PointF, PointF> oVar = b(oVarB) ? null : oVarB;
        E3.b bVar2 = c(bVar) ? null : bVar;
        if (d(gVarJ)) {
            gVarJ = null;
        }
        return new E3.n(eVar, oVar, gVarJ, bVar2, dVarH, bVarF3, bVarF4, f(bVarF) ? null : bVarF, e(bVarF2) ? null : bVarF2);
    }
}
