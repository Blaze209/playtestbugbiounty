package Yc;

import Md.J0;
import Md.Q0;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1176o;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Yc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1235c extends AbstractC1245m implements d0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1235c(Wc.h hVar) {
        super(hVar, p323ud.h.f47569i);
        if (hVar == null) {
            G(0);
        }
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
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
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
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[1] = "getTypeParameters";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[1] = "getType";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getValueParameters";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getOriginal";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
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
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Vc.InterfaceC1162a
    public boolean F() {
        return false;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.h(this, d10);
    }

    @Override // Vc.InterfaceC1162a
    public d0 c0() {
        return null;
    }

    @Override // Vc.InterfaceC1162a
    public Collection<? extends InterfaceC1162a> e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            G(8);
        }
        return setEmptySet;
    }

    @Override // Vc.InterfaceC1162a
    public Md.U getReturnType() {
        return getType();
    }

    @Override // Vc.t0
    public Md.U getType() {
        Md.U type = getValue().getType();
        if (type == null) {
            G(6);
        }
        return type;
    }

    @Override // Vc.InterfaceC1162a
    public List<n0> getTypeParameters() {
        List<n0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(5);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = C1180t.f10137f;
        if (abstractC1181u == null) {
            G(9);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        List<u0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(7);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 i0Var = i0.f10124a;
        if (i0Var == null) {
            G(11);
        }
        return i0Var;
    }

    @Override // Vc.InterfaceC1162a
    public d0 j0() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1235c(Wc.h hVar, p323ud.f fVar) {
        super(hVar, fVar);
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
    }

    @Override // Vc.k0
    public d0 c(J0 j10) {
        if (j10 == null) {
            G(3);
        }
        if (j10.k()) {
            return this;
        }
        Md.U uP = b() instanceof InterfaceC1166e ? j10.p(getType(), Q0.OUT_VARIANCE) : j10.p(getType(), Q0.INVARIANT);
        if (uP == null) {
            return null;
        }
        return uP == getType() ? this : new N(b(), new Gd.j(uP), getAnnotations());
    }

    @Override // Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public Vc.X a() {
        return this;
    }
}
