package p113gd;

import Md.U;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.i0;
import Wc.h;
import Yc.C1241i;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import p262qc.n;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: JavaClassConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends C1241i implements a {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Boolean f35333Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Boolean f35334Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(InterfaceC1166e interfaceC1166e, b bVar, h hVar, boolean z10, InterfaceC1163b.a aVar, i0 i0Var) {
        super(interfaceC1166e, bVar, hVar, z10, aVar, i0Var);
        if (interfaceC1166e == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (aVar == null) {
            G(2);
        }
        if (i0Var == null) {
            G(3);
        }
        this.f35333Y = null;
        this.f35334Z = null;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "newOwner";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "createJavaConstructor";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 18:
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b t1(InterfaceC1166e interfaceC1166e, h hVar, boolean z10, i0 i0Var) {
        if (interfaceC1166e == null) {
            G(4);
        }
        if (hVar == null) {
            G(5);
        }
        if (i0Var == null) {
            G(6);
        }
        return new b(interfaceC1166e, null, hVar, z10, InterfaceC1163b.a.DECLARATION, i0Var);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1162a
    public boolean F() {
        return this.f35334Z.booleanValue();
    }

    @Override // Yc.AbstractC1250s
    public boolean Q0() {
        return this.f35333Y.booleanValue();
    }

    @Override // Yc.AbstractC1250s
    public void Y0(boolean z10) {
        this.f35333Y = Boolean.valueOf(z10);
    }

    @Override // Yc.AbstractC1250s
    public void Z0(boolean z10) {
        this.f35334Z = Boolean.valueOf(z10);
    }

    protected b s1(InterfaceC1166e interfaceC1166e, b bVar, InterfaceC1163b.a aVar, i0 i0Var, h hVar) {
        if (interfaceC1166e == null) {
            G(12);
        }
        if (aVar == null) {
            G(13);
        }
        if (i0Var == null) {
            G(14);
        }
        if (hVar == null) {
            G(15);
        }
        return new b(interfaceC1166e, bVar, hVar, this.f11506X, aVar, i0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.C1241i
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public b o1(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a aVar, f fVar, h hVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(7);
        }
        if (aVar == null) {
            G(8);
        }
        if (hVar == null) {
            G(9);
        }
        if (i0Var == null) {
            G(10);
        }
        if (aVar == InterfaceC1163b.a.DECLARATION || aVar == InterfaceC1163b.a.SYNTHESIZED) {
            b bVarS1 = s1((InterfaceC1166e) interfaceC1174m, (b) interfaceC1186z, aVar, i0Var, hVar);
            bVarS1.Y0(Q0());
            bVarS1.Z0(F());
            return bVarS1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1174m + "\nkind: " + aVar);
    }

    @Override // p113gd.a
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public b v0(U u10, List<U> list, U u11, n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVar) {
        if (list == null) {
            G(16);
        }
        if (u11 == null) {
            G(17);
        }
        b bVarO1 = o1(b(), null, i(), null, getAnnotations(), j());
        bVarO1.R0(u10 == null ? null : p383yd.h.i(bVarO1, u10, h.f10353d.b()), c0(), C3181o.l(), getTypeParameters(), h.a(list, h(), bVarO1), u11, m(), getVisibility());
        if (nVar != null) {
            bVarO1.U0(nVar.c(), nVar.d());
        }
        return bVarO1;
    }
}
