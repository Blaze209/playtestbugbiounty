package Md;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: DescriptorSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class D {
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static J0 b(List<Vc.n0> list, H0 h10, InterfaceC1174m interfaceC1174m, List<Vc.n0> list2) {
        if (list == null) {
            a(0);
        }
        if (h10 == null) {
            a(1);
        }
        if (interfaceC1174m == null) {
            a(2);
        }
        if (list2 == null) {
            a(3);
        }
        J0 j0C = c(list, h10, interfaceC1174m, list2, null);
        if (j0C != null) {
            return j0C;
        }
        throw new AssertionError("Substitution failed");
    }

    public static J0 c(List<Vc.n0> list, H0 h10, InterfaceC1174m interfaceC1174m, List<Vc.n0> list2, boolean[] zArr) {
        if (list == null) {
            a(5);
        }
        if (h10 == null) {
            a(6);
        }
        if (interfaceC1174m == null) {
            a(7);
        }
        if (list2 == null) {
            a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i10 = 0;
        for (Vc.n0 n0Var : list) {
            Yc.U uP0 = Yc.U.P0(interfaceC1174m, n0Var.getAnnotations(), n0Var.E(), n0Var.p(), n0Var.getName(), i10, Vc.i0.f10124a, n0Var.e0());
            map.put(n0Var.l(), new G0(uP0.t()));
            map2.put(n0Var, uP0);
            list2.add(uP0);
            i10++;
        }
        z0 z0VarJ = z0.j(map);
        J0 j0H = J0.h(h10, z0VarJ);
        J0 j0H2 = J0.h(h10.h(), z0VarJ);
        for (Vc.n0 n0Var2 : list) {
            Yc.U u10 = (Yc.U) map2.get(n0Var2);
            for (U u11 : n0Var2.getUpperBounds()) {
                InterfaceC1169h interfaceC1169hT = u11.N0().t();
                U uP = (((interfaceC1169hT instanceof Vc.n0) && Rd.d.p((Vc.n0) interfaceC1169hT)) ? j0H : j0H2).p(u11, Q0.OUT_VARIANCE);
                if (uP == null) {
                    return null;
                }
                if (uP != u11 && zArr != null) {
                    zArr[0] = true;
                }
                u10.M0(uP);
            }
            u10.V0();
        }
        return j0H;
    }
}
