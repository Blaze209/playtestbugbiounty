package Yc;

import Md.AbstractC0880f0;
import Md.C0907v;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.C1180t;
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
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Yc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1243k extends AbstractC1242j {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Vc.F f11510B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final EnumC1167f f11511C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final y0 f11512D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Fd.k f11513E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Set<InterfaceC1165d> f11514F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private InterfaceC1165d f11515G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1243k(InterfaceC1174m interfaceC1174m, p323ud.f fVar, Vc.F f10, EnumC1167f enumC1167f, Collection<Md.U> collection, i0 i0Var, boolean z10, Ld.n nVar) {
        super(nVar, interfaceC1174m, fVar, i0Var, z10);
        if (interfaceC1174m == null) {
            A0(0);
        }
        if (fVar == null) {
            A0(1);
        }
        if (f10 == null) {
            A0(2);
        }
        if (enumC1167f == null) {
            A0(3);
        }
        if (collection == null) {
            A0(4);
        }
        if (i0Var == null) {
            A0(5);
        }
        if (nVar == null) {
            A0(6);
        }
        this.f11510B = f10;
        this.f11511C = enumC1167f;
        this.f11512D = new C0907v(this, Collections.emptyList(), collection, nVar);
    }

    private static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "storageManager";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "constructors";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getTypeConstructor";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getConstructors";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "initialize";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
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
        return false;
    }

    public final void K0(Fd.k kVar, Set<InterfaceC1165d> set, InterfaceC1165d interfaceC1165d) {
        if (kVar == null) {
            A0(7);
        }
        if (set == null) {
            A0(8);
        }
        this.f11513E = kVar;
        this.f11514F = set;
        this.f11515G = interfaceC1165d;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return this.f11515G;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k O() {
        Fd.k.b bVar = Fd.k.b.f2600b;
        if (bVar == null) {
            A0(14);
        }
        return bVar;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return null;
    }

    @Override // Yc.z
    public Fd.k Y(Nd.g gVar) {
        if (gVar == null) {
            A0(12);
        }
        Fd.k kVar = this.f11513E;
        if (kVar == null) {
            A0(13);
        }
        return kVar;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        Wc.h hVarB = Wc.h.f10353d.b();
        if (hVarB == null) {
            A0(9);
        }
        return hVarB;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = C1180t.f10136e;
        if (abstractC1181u == null) {
            A0(17);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        EnumC1167f enumC1167f = this.f11511C;
        if (enumC1167f == null) {
            A0(15);
        }
        return enumC1167f;
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return false;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        y0 y0Var = this.f11512D;
        if (y0Var == null) {
            A0(10);
        }
        return y0Var;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public Vc.F m() {
        Vc.F f10 = this.f11510B;
        if (f10 == null) {
            A0(16);
        }
        return f10;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1165d> n() {
        Set<InterfaceC1165d> set = this.f11514F;
        if (set == null) {
            A0(11);
        }
        return set;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        List<n0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(18);
        }
        return listEmptyList;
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
