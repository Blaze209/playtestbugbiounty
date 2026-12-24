package Yc;

import Md.AbstractC0880f0;
import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1176o;
import Vc.Z;
import Vc.a0;
import Vc.c0;
import Vc.i0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PropertySetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class M extends J implements c0 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private u0 f11444F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final c0 f11445G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public M(a0 a0Var, Wc.h hVar, Vc.F f10, AbstractC1181u abstractC1181u, boolean z10, boolean z11, boolean z12, InterfaceC1163b.a aVar, c0 c0Var, i0 i0Var) {
        c0 c0Var2;
        M m10;
        super(f10, abstractC1181u, a0Var, hVar, p323ud.f.m("<set-" + a0Var.getName() + ">"), z10, z11, z12, aVar, i0Var);
        if (a0Var == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (f10 == null) {
            G(2);
        }
        if (abstractC1181u == null) {
            G(3);
        }
        if (aVar == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        if (c0Var != null) {
            m10 = this;
            c0Var2 = c0Var;
        } else {
            c0Var2 = this;
            m10 = c0Var2;
        }
        m10.f11445G = c0Var2;
    }

    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "parameter";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "setterDescriptor";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "type";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getValueParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "initialize";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static V P0(c0 c0Var, Md.U u10, Wc.h hVar) {
        if (c0Var == null) {
            G(7);
        }
        if (u10 == null) {
            G(8);
        }
        if (hVar == null) {
            G(9);
        }
        return new V(c0Var, null, 0, hVar, p323ud.h.f47575o, u10, false, false, false, null, i0.f10124a);
    }

    @Override // Yc.J, Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c0 K0() {
        c0 c0Var = this.f11445G;
        if (c0Var == null) {
            G(13);
        }
        return c0Var;
    }

    public void R0(u0 u0Var) {
        if (u0Var == null) {
            G(6);
        }
        this.f11444F = u0Var;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.b(this, d10);
    }

    @Override // Vc.InterfaceC1186z, Vc.InterfaceC1163b, Vc.InterfaceC1162a
    public Collection<? extends c0> e() {
        Collection<Z> collectionL0 = super.L0(false);
        if (collectionL0 == null) {
            G(10);
        }
        return collectionL0;
    }

    @Override // Vc.InterfaceC1162a
    public Md.U getReturnType() {
        AbstractC0880f0 abstractC0880f0Z = Cd.e.m(this).Z();
        if (abstractC0880f0Z == null) {
            G(12);
        }
        return abstractC0880f0Z;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        u0 u0Var = this.f11444F;
        if (u0Var == null) {
            throw new IllegalStateException();
        }
        List<u0> listSingletonList = Collections.singletonList(u0Var);
        if (listSingletonList == null) {
            G(11);
        }
        return listSingletonList;
    }
}
