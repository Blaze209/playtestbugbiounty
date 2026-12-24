package Yc;

import Md.Q0;
import Vc.InterfaceC1174m;
import Vc.i0;
import Vc.l0;
import Vc.n0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TypeParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class U extends AbstractC1240h {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Function1<Md.U, Void> f11458D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List<Md.U> f11459E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f11460F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private U(InterfaceC1174m interfaceC1174m, Wc.h hVar, boolean z10, Q0 q10, p323ud.f fVar, int i10, i0 i0Var, Function1<Md.U, Void> function1, l0 l0Var, Ld.n nVar) {
        super(nVar, interfaceC1174m, hVar, fVar, q10, z10, i10, i0Var, l0Var);
        if (interfaceC1174m == null) {
            G(19);
        }
        if (hVar == null) {
            G(20);
        }
        if (q10 == null) {
            G(21);
        }
        if (fVar == null) {
            G(22);
        }
        if (i0Var == null) {
            G(23);
        }
        if (l0Var == null) {
            G(24);
        }
        if (nVar == null) {
            G(25);
        }
        this.f11459E = new ArrayList(1);
        this.f11460F = false;
        this.f11458D = function1;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case 28:
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private void N0() {
        if (this.f11460F) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + U0());
    }

    private void O0() {
        if (this.f11460F) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + U0());
        }
    }

    public static U P0(InterfaceC1174m interfaceC1174m, Wc.h hVar, boolean z10, Q0 q10, p323ud.f fVar, int i10, i0 i0Var, Ld.n nVar) {
        if (interfaceC1174m == null) {
            G(6);
        }
        if (hVar == null) {
            G(7);
        }
        if (q10 == null) {
            G(8);
        }
        if (fVar == null) {
            G(9);
        }
        if (i0Var == null) {
            G(10);
        }
        if (nVar == null) {
            G(11);
        }
        return Q0(interfaceC1174m, hVar, z10, q10, fVar, i10, i0Var, null, l0.a.f10127a, nVar);
    }

    public static U Q0(InterfaceC1174m interfaceC1174m, Wc.h hVar, boolean z10, Q0 q10, p323ud.f fVar, int i10, i0 i0Var, Function1<Md.U, Void> function1, l0 l0Var, Ld.n nVar) {
        if (interfaceC1174m == null) {
            G(12);
        }
        if (hVar == null) {
            G(13);
        }
        if (q10 == null) {
            G(14);
        }
        if (fVar == null) {
            G(15);
        }
        if (i0Var == null) {
            G(16);
        }
        if (l0Var == null) {
            G(17);
        }
        if (nVar == null) {
            G(18);
        }
        return new U(interfaceC1174m, hVar, z10, q10, fVar, i10, i0Var, function1, l0Var, nVar);
    }

    public static n0 R0(InterfaceC1174m interfaceC1174m, Wc.h hVar, boolean z10, Q0 q10, p323ud.f fVar, int i10, Ld.n nVar) {
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (q10 == null) {
            G(2);
        }
        if (fVar == null) {
            G(3);
        }
        if (nVar == null) {
            G(4);
        }
        U uP0 = P0(interfaceC1174m, hVar, z10, q10, fVar, i10, i0.f10124a, nVar);
        uP0.M0(Cd.e.m(interfaceC1174m).y());
        uP0.V0();
        return uP0;
    }

    private void S0(Md.U u10) {
        if (Md.Y.a(u10)) {
            return;
        }
        this.f11459E.add(u10);
    }

    private String U0() {
        return getName() + " declared in " + p383yd.i.m(b());
    }

    @Override // Yc.AbstractC1240h
    protected void K0(Md.U u10) {
        if (u10 == null) {
            G(27);
        }
        Function1<Md.U, Void> function1 = this.f11458D;
        if (function1 == null) {
            return;
        }
        function1.invoke(u10);
    }

    @Override // Yc.AbstractC1240h
    protected List<Md.U> L0() {
        N0();
        List<Md.U> list = this.f11459E;
        if (list == null) {
            G(28);
        }
        return list;
    }

    public void M0(Md.U u10) {
        if (u10 == null) {
            G(26);
        }
        O0();
        S0(u10);
    }

    public boolean T0() {
        return this.f11460F;
    }

    public void V0() {
        O0();
        this.f11460F = true;
    }
}
