package Yc;

import Vc.AbstractC1181u;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.h0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SimpleFunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class O extends AbstractC1250s implements h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected O(InterfaceC1174m interfaceC1174m, h0 h0Var, Wc.h hVar, p323ud.f fVar, InterfaceC1163b.a aVar, i0 i0Var) {
        super(interfaceC1174m, h0Var, hVar, fVar, aVar, i0Var);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
        if (aVar == null) {
            G(3);
        }
        if (i0Var == null) {
            G(4);
        }
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[2] = "create";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static O l1(InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, InterfaceC1163b.a aVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(5);
        }
        if (hVar == null) {
            G(6);
        }
        if (fVar == null) {
            G(7);
        }
        if (aVar == null) {
            G(8);
        }
        if (i0Var == null) {
            G(9);
        }
        return new O(interfaceC1174m, null, hVar, fVar, aVar, i0Var);
    }

    @Override // Yc.AbstractC1250s
    /* JADX INFO: renamed from: L0 */
    protected AbstractC1250s o1(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a aVar, p323ud.f fVar, Wc.h hVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(25);
        }
        if (aVar == null) {
            G(26);
        }
        if (hVar == null) {
            G(27);
        }
        if (i0Var == null) {
            G(28);
        }
        h0 h0Var = (h0) interfaceC1186z;
        if (fVar == null) {
            fVar = getName();
        }
        return new O(interfaceC1174m, h0Var, hVar, fVar, aVar, i0Var);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1163b
    /* JADX INFO: renamed from: k1 */
    public h0 u0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        h0 h0Var = (h0) super.u0(interfaceC1174m, f10, abstractC1181u, aVar, z10);
        if (h0Var == null) {
            G(29);
        }
        return h0Var;
    }

    @Override // Yc.AbstractC1250s, Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public h0 K0() {
        h0 h0Var = (h0) super.K0();
        if (h0Var == null) {
            G(24);
        }
        return h0Var;
    }

    @Override // Yc.AbstractC1250s
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public O R0(d0 d0Var, d0 d0Var2, List<d0> list, List<? extends n0> list2, List<u0> list3, Md.U u10, Vc.F f10, AbstractC1181u abstractC1181u) {
        if (list == null) {
            G(14);
        }
        if (list2 == null) {
            G(15);
        }
        if (list3 == null) {
            G(16);
        }
        if (abstractC1181u == null) {
            G(17);
        }
        O oO1 = o1(d0Var, d0Var2, list, list2, list3, u10, f10, abstractC1181u, null);
        if (oO1 == null) {
            G(18);
        }
        return oO1;
    }

    public O o1(d0 d0Var, d0 d0Var2, List<d0> list, List<? extends n0> list2, List<u0> list3, Md.U u10, Vc.F f10, AbstractC1181u abstractC1181u, Map<? extends InterfaceC1162a.InterfaceC0146a<?>, ?> map) {
        if (list == null) {
            G(19);
        }
        if (list2 == null) {
            G(20);
        }
        if (list3 == null) {
            G(21);
        }
        if (abstractC1181u == null) {
            G(22);
        }
        super.R0(d0Var, d0Var2, list, list2, list3, u10, f10, abstractC1181u);
        if (map != null && !map.isEmpty()) {
            this.f11560W = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z, Vc.h0
    public InterfaceC1186z.a<? extends h0> u() {
        InterfaceC1186z.a aVarU = super.u();
        if (aVarU == null) {
            G(30);
        }
        return aVarU;
    }
}
