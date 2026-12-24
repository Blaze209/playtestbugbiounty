package Yc;

import Vc.InterfaceC1174m;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: ReceiverParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class N extends AbstractC1235c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC1174m f11446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Gd.g f11447w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC1174m interfaceC1174m, Gd.g gVar, Wc.h hVar) {
        this(interfaceC1174m, gVar, hVar, p323ud.h.f47569i);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (gVar == null) {
            G(1);
        }
        if (hVar == null) {
            G(2);
        }
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "name";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        InterfaceC1174m interfaceC1174m = this.f11446v;
        if (interfaceC1174m == null) {
            G(8);
        }
        return interfaceC1174m;
    }

    @Override // Vc.d0
    public Gd.g getValue() {
        Gd.g gVar = this.f11447w;
        if (gVar == null) {
            G(7);
        }
        return gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC1174m interfaceC1174m, Gd.g gVar, Wc.h hVar, p323ud.f fVar) {
        super(hVar, fVar);
        if (interfaceC1174m == null) {
            G(3);
        }
        if (gVar == null) {
            G(4);
        }
        if (hVar == null) {
            G(5);
        }
        if (fVar == null) {
            G(6);
        }
        this.f11446v = interfaceC1174m;
        this.f11447w = gVar;
    }
}
