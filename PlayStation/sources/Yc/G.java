package Yc;

import Md.AbstractC0880f0;
import Md.C0907v;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.EnumC1167f;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.i0;
import Vc.n0;
import Vc.s0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MutableClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class G extends AbstractC1242j {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final EnumC1167f f11387B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f11388C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Vc.F f11389D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private AbstractC1181u f11390E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private y0 f11391F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List<n0> f11392G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Collection<Md.U> f11393H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Ld.n f11394I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC1174m interfaceC1174m, EnumC1167f enumC1167f, boolean z10, boolean z11, p323ud.f fVar, i0 i0Var, Ld.n nVar) {
        super(nVar, interfaceC1174m, fVar, i0Var, z11);
        if (interfaceC1174m == null) {
            A0(0);
        }
        if (enumC1167f == null) {
            A0(1);
        }
        if (fVar == null) {
            A0(2);
        }
        if (i0Var == null) {
            A0(3);
        }
        if (nVar == null) {
            A0(4);
        }
        this.f11393H = new ArrayList();
        this.f11394I = nVar;
        this.f11387B = enumC1167f;
        this.f11388C = z10;
    }

    private static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[1] = "getAnnotations";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getModality";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "getKind";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getVisibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        return false;
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1166e> I() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(19);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        return false;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return this.f11388C;
    }

    public void K0() {
        this.f11391F = new C0907v(this, this.f11392G, this.f11393H, this.f11394I);
        Iterator<InterfaceC1165d> it = n().iterator();
        while (it.hasNext()) {
            ((C1241i) it.next()).g1(t());
        }
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public Set<InterfaceC1165d> n() {
        Set<InterfaceC1165d> setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            A0(13);
        }
        return setEmptySet;
    }

    public void M0(Vc.F f10) {
        if (f10 == null) {
            A0(6);
        }
        this.f11389D = f10;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return null;
    }

    public void N0(List<n0> list) {
        if (list == null) {
            A0(14);
        }
        if (this.f11392G == null) {
            this.f11392G = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k O() {
        Fd.k.b bVar = Fd.k.b.f2600b;
        if (bVar == null) {
            A0(18);
        }
        return bVar;
    }

    public void O0(AbstractC1181u abstractC1181u) {
        if (abstractC1181u == null) {
            A0(9);
        }
        this.f11390E = abstractC1181u;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return null;
    }

    @Override // Yc.z
    public Fd.k Y(Nd.g gVar) {
        if (gVar == null) {
            A0(16);
        }
        Fd.k.b bVar = Fd.k.b.f2600b;
        if (bVar == null) {
            A0(17);
        }
        return bVar;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        Wc.h hVarB = Wc.h.f10353d.b();
        if (hVarB == null) {
            A0(5);
        }
        return hVarB;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = this.f11390E;
        if (abstractC1181u == null) {
            A0(10);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        EnumC1167f enumC1167f = this.f11387B;
        if (enumC1167f == null) {
            A0(8);
        }
        return enumC1167f;
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return false;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        y0 y0Var = this.f11391F;
        if (y0Var == null) {
            A0(11);
        }
        return y0Var;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public Vc.F m() {
        Vc.F f10 = this.f11389D;
        if (f10 == null) {
            A0(7);
        }
        return f10;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return false;
    }

    public String toString() {
        return AbstractC1245m.Y(this);
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        List<n0> list = this.f11392G;
        if (list == null) {
            A0(15);
        }
        return list;
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        return null;
    }
}
