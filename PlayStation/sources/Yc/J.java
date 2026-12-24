package Yc;

import Md.J0;
import Vc.AbstractC1181u;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.Z;
import Vc.a0;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PropertyAccessorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class J extends AbstractC1246n implements Z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final a0 f11401A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f11402B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final InterfaceC1163b.a f11403C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private AbstractC1181u f11404D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private InterfaceC1186z f11405E;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f11407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Vc.F f11408z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Vc.F f10, AbstractC1181u abstractC1181u, a0 a0Var, Wc.h hVar, p323ud.f fVar, boolean z10, boolean z11, boolean z12, InterfaceC1163b.a aVar, i0 i0Var) {
        super(a0Var.b(), hVar, fVar, i0Var);
        if (f10 == null) {
            G(0);
        }
        if (abstractC1181u == null) {
            G(1);
        }
        if (a0Var == null) {
            G(2);
        }
        if (hVar == null) {
            G(3);
        }
        if (fVar == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        this.f11405E = null;
        this.f11408z = f10;
        this.f11404D = abstractC1181u;
        this.f11401A = a0Var;
        this.f11406x = z10;
        this.f11407y = z11;
        this.f11402B = z12;
        this.f11403C = aVar;
    }

    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[1] = "getKind";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getModality";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getVisibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Vc.Z
    public a0 B0() {
        a0 a0Var = this.f11401A;
        if (a0Var == null) {
            G(13);
        }
        return a0Var;
    }

    @Override // Vc.InterfaceC1186z
    public boolean C0() {
        return false;
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.InterfaceC1162a
    public boolean F() {
        return false;
    }

    @Override // Vc.InterfaceC1163b
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public Z u0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // Vc.InterfaceC1162a
    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a) {
        return null;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    public abstract Z K0();

    protected Collection<Z> L0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        for (a0 a0Var : B0().e()) {
            Vc.K kF = z10 ? a0Var.f() : a0Var.g();
            if (kF != null) {
                arrayList.add(kF);
            }
        }
        return arrayList;
    }

    @Override // Vc.InterfaceC1186z
    public boolean M() {
        return false;
    }

    public void M0(boolean z10) {
        this.f11406x = z10;
    }

    public void N0(InterfaceC1186z interfaceC1186z) {
        this.f11405E = interfaceC1186z;
    }

    public void O0(AbstractC1181u abstractC1181u) {
        this.f11404D = abstractC1181u;
    }

    @Override // Vc.Z
    public boolean R() {
        return this.f11406x;
    }

    @Override // Vc.InterfaceC1186z
    public InterfaceC1186z a0() {
        return this.f11405E;
    }

    @Override // Vc.k0
    public InterfaceC1186z c(J0 j10) {
        if (j10 == null) {
            G(7);
        }
        return this;
    }

    @Override // Vc.InterfaceC1162a
    public d0 c0() {
        return B0().c0();
    }

    @Override // Vc.InterfaceC1162a
    public List<n0> getTypeParameters() {
        List<n0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(9);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = this.f11404D;
        if (abstractC1181u == null) {
            G(11);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1163b
    public InterfaceC1163b.a i() {
        InterfaceC1163b.a aVar = this.f11403C;
        if (aVar == null) {
            G(6);
        }
        return aVar;
    }

    @Override // Vc.E
    public boolean isExternal() {
        return this.f11407y;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isInfix() {
        return false;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isInline() {
        return this.f11402B;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isOperator() {
        return false;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isSuspend() {
        return false;
    }

    @Override // Vc.InterfaceC1162a
    public d0 j0() {
        return B0().j0();
    }

    @Override // Vc.E
    public Vc.F m() {
        Vc.F f10 = this.f11408z;
        if (f10 == null) {
            G(10);
        }
        return f10;
    }

    @Override // Vc.InterfaceC1162a
    public List<d0> o0() {
        List<d0> listO0 = B0().o0();
        if (listO0 == null) {
            G(14);
        }
        return listO0;
    }

    @Override // Vc.InterfaceC1186z
    public boolean w0() {
        return false;
    }

    @Override // Vc.InterfaceC1163b
    public void x0(Collection<? extends InterfaceC1163b> collection) {
        if (collection == null) {
            G(16);
        }
    }
}
