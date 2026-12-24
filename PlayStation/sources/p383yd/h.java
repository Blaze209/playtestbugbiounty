package p383yd;

import Cd.e;
import Gd.b;
import Gd.c;
import Gd.d;
import Md.G0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Sc.p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.d0;
import Vc.h0;
import Vc.i0;
import Yc.C1241i;
import Yc.K;
import Yc.L;
import Yc.M;
import Yc.N;
import Yc.O;
import Yc.V;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collections;
import p323ud.f;
import p323ud.g;

/* JADX INFO: compiled from: DescriptorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: compiled from: DescriptorFactory.java */
    private static class a extends C1241i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1166e interfaceC1166e, i0 i0Var, boolean z10) {
            super(interfaceC1166e, null, Wc.h.f10353d.b(), true, InterfaceC1163b.a.DECLARATION, i0Var);
            if (interfaceC1166e == null) {
                G(0);
            }
            if (i0Var == null) {
                G(1);
            }
            q1(Collections.emptyList(), i.k(interfaceC1166e, z10));
        }

        private static /* synthetic */ void G(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "visibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "createSetter";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static d0 b(InterfaceC1162a interfaceC1162a, U u10, f fVar, Wc.h hVar, int i10) {
        if (interfaceC1162a == null) {
            a(32);
        }
        if (hVar == null) {
            a(33);
        }
        if (u10 == null) {
            return null;
        }
        return new N(interfaceC1162a, new c(interfaceC1162a, u10, fVar, null), hVar, g.a(i10));
    }

    public static d0 c(InterfaceC1166e interfaceC1166e, U u10, f fVar, Wc.h hVar, int i10) {
        if (interfaceC1166e == null) {
            a(34);
        }
        if (hVar == null) {
            a(35);
        }
        if (u10 == null) {
            return null;
        }
        return new N(interfaceC1166e, new b(interfaceC1166e, u10, fVar, null), hVar, g.a(i10));
    }

    public static L d(a0 a0Var, Wc.h hVar) {
        if (a0Var == null) {
            a(13);
        }
        if (hVar == null) {
            a(14);
        }
        return j(a0Var, hVar, true, false, false);
    }

    public static M e(a0 a0Var, Wc.h hVar, Wc.h hVar2) {
        if (a0Var == null) {
            a(0);
        }
        if (hVar == null) {
            a(1);
        }
        if (hVar2 == null) {
            a(2);
        }
        return n(a0Var, hVar, hVar2, true, false, false, a0Var.j());
    }

    public static a0 f(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(26);
        }
        I iG = i.g(interfaceC1166e);
        InterfaceC1166e interfaceC1166eA = w.a(iG).a(iG);
        if (interfaceC1166eA == null) {
            return null;
        }
        Wc.h.a aVar = Wc.h.f10353d;
        Wc.h hVarB = aVar.b();
        F f10 = F.FINAL;
        AbstractC1181u abstractC1181u = C1180t.f10136e;
        f fVar = p.f8295e;
        InterfaceC1163b.a aVar2 = InterfaceC1163b.a.SYNTHESIZED;
        K kO0 = K.O0(interfaceC1166e, hVarB, f10, abstractC1181u, false, fVar, aVar2, interfaceC1166e.j(), false, false, false, false, false, false);
        L l10 = new L(kO0, aVar.b(), f10, abstractC1181u, false, false, false, aVar2, null, interfaceC1166e.j());
        kO0.U0(l10, null);
        kO0.b1(X.i(u0.f6192u.j(), interfaceC1166eA.l(), Collections.singletonList(new G0(interfaceC1166e.t())), false), Collections.emptyList(), null, null, Collections.emptyList());
        l10.Q0(kO0.getReturnType());
        return kO0;
    }

    public static h0 g(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(24);
        }
        Wc.h.a aVar = Wc.h.f10353d;
        O oL1 = O.l1(interfaceC1166e, aVar.b(), p.f8296f, InterfaceC1163b.a.SYNTHESIZED, interfaceC1166e.j());
        O oN1 = oL1.R0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new V(oL1, null, 0, aVar.b(), f.j("value"), e.m(interfaceC1166e).W(), false, false, false, null, interfaceC1166e.j())), interfaceC1166e.t(), F.FINAL, C1180t.f10136e);
        if (oN1 == null) {
            a(25);
        }
        return oN1;
    }

    public static h0 h(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(22);
        }
        O oN1 = O.l1(interfaceC1166e, Wc.h.f10353d.b(), p.f8294d, InterfaceC1163b.a.SYNTHESIZED, interfaceC1166e.j()).R0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), e.m(interfaceC1166e).l(Q0.INVARIANT, interfaceC1166e.t()), F.FINAL, C1180t.f10136e);
        if (oN1 == null) {
            a(23);
        }
        return oN1;
    }

    public static d0 i(InterfaceC1162a interfaceC1162a, U u10, Wc.h hVar) {
        if (interfaceC1162a == null) {
            a(30);
        }
        if (hVar == null) {
            a(31);
        }
        if (u10 == null) {
            return null;
        }
        return new N(interfaceC1162a, new d(interfaceC1162a, u10, null), hVar);
    }

    public static L j(a0 a0Var, Wc.h hVar, boolean z10, boolean z11, boolean z12) {
        if (a0Var == null) {
            a(15);
        }
        if (hVar == null) {
            a(16);
        }
        return k(a0Var, hVar, z10, z11, z12, a0Var.j());
    }

    public static L k(a0 a0Var, Wc.h hVar, boolean z10, boolean z11, boolean z12, i0 i0Var) {
        if (a0Var == null) {
            a(17);
        }
        if (hVar == null) {
            a(18);
        }
        if (i0Var == null) {
            a(19);
        }
        return new L(a0Var, hVar, a0Var.m(), a0Var.getVisibility(), z10, z11, z12, InterfaceC1163b.a.DECLARATION, null, i0Var);
    }

    public static C1241i l(InterfaceC1166e interfaceC1166e, i0 i0Var) {
        if (interfaceC1166e == null) {
            a(20);
        }
        if (i0Var == null) {
            a(21);
        }
        return new a(interfaceC1166e, i0Var, false);
    }

    public static M m(a0 a0Var, Wc.h hVar, Wc.h hVar2, boolean z10, boolean z11, boolean z12, AbstractC1181u abstractC1181u, i0 i0Var) {
        if (a0Var == null) {
            a(7);
        }
        if (hVar == null) {
            a(8);
        }
        if (hVar2 == null) {
            a(9);
        }
        if (abstractC1181u == null) {
            a(10);
        }
        if (i0Var == null) {
            a(11);
        }
        M m10 = new M(a0Var, hVar, a0Var.m(), abstractC1181u, z10, z11, z12, InterfaceC1163b.a.DECLARATION, null, i0Var);
        m10.R0(M.P0(m10, a0Var.getType(), hVar2));
        return m10;
    }

    public static M n(a0 a0Var, Wc.h hVar, Wc.h hVar2, boolean z10, boolean z11, boolean z12, i0 i0Var) {
        if (a0Var == null) {
            a(3);
        }
        if (hVar == null) {
            a(4);
        }
        if (hVar2 == null) {
            a(5);
        }
        if (i0Var == null) {
            a(6);
        }
        return m(a0Var, hVar, hVar2, z10, z11, z12, a0Var.getVisibility(), i0Var);
    }

    private static boolean o(InterfaceC1186z interfaceC1186z) {
        if (interfaceC1186z == null) {
            a(29);
        }
        return interfaceC1186z.i() == InterfaceC1163b.a.SYNTHESIZED && i.A(interfaceC1186z.b());
    }

    public static boolean p(InterfaceC1186z interfaceC1186z) {
        if (interfaceC1186z == null) {
            a(28);
        }
        return interfaceC1186z.getName().equals(p.f8296f) && o(interfaceC1186z);
    }

    public static boolean q(InterfaceC1186z interfaceC1186z) {
        if (interfaceC1186z == null) {
            a(27);
        }
        return interfaceC1186z.getName().equals(p.f8294d) && o(interfaceC1186z);
    }
}
