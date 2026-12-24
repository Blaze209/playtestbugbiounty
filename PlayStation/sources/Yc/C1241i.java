package Yc;

import Md.J0;
import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.InterfaceC1186z;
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

/* JADX INFO: renamed from: Yc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassConstructorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1241i extends AbstractC1250s implements InterfaceC1165d {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    protected final boolean f11506X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C1241i(InterfaceC1166e interfaceC1166e, InterfaceC1173l interfaceC1173l, Wc.h hVar, boolean z10, InterfaceC1163b.a aVar, i0 i0Var) {
        super(interfaceC1166e, interfaceC1173l, hVar, p323ud.h.f47570j, aVar, i0Var);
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
        this.f11506X = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 14:
                objArr[0] = "visibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "create";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    private List<d0> k1() {
        InterfaceC1166e interfaceC1166eB = b();
        if (interfaceC1166eB.G0().isEmpty()) {
            List<d0> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                G(16);
            }
            return listEmptyList;
        }
        List<d0> listG0 = interfaceC1166eB.G0();
        if (listG0 == null) {
            G(15);
        }
        return listG0;
    }

    public static C1241i n1(InterfaceC1166e interfaceC1166e, Wc.h hVar, boolean z10, i0 i0Var) {
        if (interfaceC1166e == null) {
            G(4);
        }
        if (hVar == null) {
            G(5);
        }
        if (i0Var == null) {
            G(6);
        }
        return new C1241i(interfaceC1166e, null, hVar, z10, InterfaceC1163b.a.DECLARATION, i0Var);
    }

    @Override // Vc.InterfaceC1173l
    public boolean A() {
        return this.f11506X;
    }

    @Override // Vc.InterfaceC1173l
    public InterfaceC1166e B() {
        InterfaceC1166e interfaceC1166eB = b();
        if (interfaceC1166eB == null) {
            G(18);
        }
        return interfaceC1166eB;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.d(this, d10);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z, Vc.InterfaceC1163b, Vc.InterfaceC1162a
    public Collection<? extends InterfaceC1186z> e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            G(21);
        }
        return setEmptySet;
    }

    public d0 l1() {
        InterfaceC1166e interfaceC1166eB = b();
        if (!interfaceC1166eB.K()) {
            return null;
        }
        InterfaceC1174m interfaceC1174mB = interfaceC1166eB.b();
        if (interfaceC1174mB instanceof InterfaceC1166e) {
            return ((InterfaceC1166e) interfaceC1174mB).J0();
        }
        return null;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1163b
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1165d u0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        InterfaceC1165d interfaceC1165d = (InterfaceC1165d) super.u0(interfaceC1174m, f10, abstractC1181u, aVar, z10);
        if (interfaceC1165d == null) {
            G(27);
        }
        return interfaceC1165d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.AbstractC1250s
    public C1241i o1(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a aVar, p323ud.f fVar, Wc.h hVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(23);
        }
        if (aVar == null) {
            G(24);
        }
        if (hVar == null) {
            G(25);
        }
        if (i0Var == null) {
            G(26);
        }
        InterfaceC1163b.a aVar2 = InterfaceC1163b.a.DECLARATION;
        if (aVar == aVar2 || aVar == InterfaceC1163b.a.SYNTHESIZED) {
            return new C1241i((InterfaceC1166e) interfaceC1174m, this, hVar, this.f11506X, aVar2, i0Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1174m + "\nkind: " + aVar);
    }

    @Override // Yc.AbstractC1246n, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e b() {
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) super.b();
        if (interfaceC1166e == null) {
            G(17);
        }
        return interfaceC1166e;
    }

    public C1241i q1(List<u0> list, AbstractC1181u abstractC1181u) {
        if (list == null) {
            G(13);
        }
        if (abstractC1181u == null) {
            G(14);
        }
        r1(list, abstractC1181u, b().v());
        return this;
    }

    public C1241i r1(List<u0> list, AbstractC1181u abstractC1181u, List<n0> list2) {
        if (list == null) {
            G(10);
        }
        if (abstractC1181u == null) {
            G(11);
        }
        if (list2 == null) {
            G(12);
        }
        super.R0(null, l1(), k1(), list2, list, null, Vc.F.FINAL, abstractC1181u);
        return this;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1163b
    public void x0(Collection<? extends InterfaceC1163b> collection) {
        if (collection == null) {
            G(22);
        }
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z, Vc.k0
    public InterfaceC1165d c(J0 j10) {
        if (j10 == null) {
            G(20);
        }
        return (InterfaceC1165d) super.c(j10);
    }

    @Override // Yc.AbstractC1250s, Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public InterfaceC1165d K0() {
        InterfaceC1165d interfaceC1165d = (InterfaceC1165d) super.K0();
        if (interfaceC1165d == null) {
            G(19);
        }
        return interfaceC1165d;
    }
}
