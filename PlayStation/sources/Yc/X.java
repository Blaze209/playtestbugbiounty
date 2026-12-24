package Yc;

import Vc.InterfaceC1174m;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Vc.v0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VariableDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class X extends AbstractC1246n implements v0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected Md.U f11470x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, Md.U u10, i0 i0Var) {
        super(interfaceC1174m, hVar, fVar, i0Var);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
        if (i0Var == null) {
            G(3);
        }
        this.f11470x = u10;
    }

    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[1] = "getOriginal";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[1] = "getValueParameters";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Vc.InterfaceC1162a
    public boolean F() {
        return false;
    }

    public void F0(Md.U u10) {
        this.f11470x = u10;
    }

    public d0 c0() {
        return null;
    }

    public Md.U getReturnType() {
        Md.U type = getType();
        if (type == null) {
            G(10);
        }
        return type;
    }

    @Override // Vc.t0
    public Md.U getType() {
        Md.U u10 = this.f11470x;
        if (u10 == null) {
            G(4);
        }
        return u10;
    }

    public List<n0> getTypeParameters() {
        List<n0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(8);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        List<u0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(6);
        }
        return listEmptyList;
    }

    public d0 j0() {
        return null;
    }
}
