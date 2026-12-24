package p383yd;

import Cd.e;
import Md.M0;
import Md.U;
import Md.Y;
import Md.y0;
import Od.l;
import Sc.j;
import Sc.t;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1177p;
import Vc.InterfaceC1178q;
import Vc.O;
import Vc.W;
import Vc.c0;
import Vc.d0;
import Vc.j0;
import Vc.v0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p323ud.c;
import p323ud.d;
import p323ud.h;

/* JADX INFO: compiled from: DescriptorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f50076a = new c("kotlin.jvm.JvmName");

    public static boolean A(InterfaceC1174m interfaceC1174m) {
        return D(interfaceC1174m, EnumC1167f.ENUM_CLASS);
    }

    public static boolean B(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(36);
        }
        return D(interfaceC1174m, EnumC1167f.ENUM_ENTRY);
    }

    public static boolean C(InterfaceC1174m interfaceC1174m) {
        return D(interfaceC1174m, EnumC1167f.INTERFACE);
    }

    private static boolean D(InterfaceC1174m interfaceC1174m, EnumC1167f enumC1167f) {
        if (enumC1167f == null) {
            a(37);
        }
        return (interfaceC1174m instanceof InterfaceC1166e) && ((InterfaceC1166e) interfaceC1174m).i() == enumC1167f;
    }

    public static boolean E(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(1);
        }
        while (interfaceC1174m != null) {
            if (u(interfaceC1174m) || y(interfaceC1174m)) {
                return true;
            }
            interfaceC1174m = interfaceC1174m.b();
        }
        return false;
    }

    private static boolean F(U u10, InterfaceC1174m interfaceC1174m) {
        if (u10 == null) {
            a(30);
        }
        if (interfaceC1174m == null) {
            a(31);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT == null) {
            return false;
        }
        InterfaceC1174m interfaceC1174mA = interfaceC1169hT.K0();
        return (interfaceC1174mA instanceof InterfaceC1169h) && (interfaceC1174m instanceof InterfaceC1169h) && ((InterfaceC1169h) interfaceC1174m).l().equals(((InterfaceC1169h) interfaceC1174mA).l());
    }

    public static boolean G(InterfaceC1174m interfaceC1174m) {
        return (D(interfaceC1174m, EnumC1167f.CLASS) || D(interfaceC1174m, EnumC1167f.INTERFACE)) && ((InterfaceC1166e) interfaceC1174m).m() == F.SEALED;
    }

    public static boolean H(InterfaceC1166e interfaceC1166e, InterfaceC1166e interfaceC1166e2) {
        if (interfaceC1166e == null) {
            a(28);
        }
        if (interfaceC1166e2 == null) {
            a(29);
        }
        return I(interfaceC1166e.t(), interfaceC1166e2.K0());
    }

    public static boolean I(U u10, InterfaceC1174m interfaceC1174m) {
        if (u10 == null) {
            a(32);
        }
        if (interfaceC1174m == null) {
            a(33);
        }
        if (F(u10, interfaceC1174m)) {
            return true;
        }
        Iterator<U> it = u10.N0().r().iterator();
        while (it.hasNext()) {
            if (I(it.next(), interfaceC1174m)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(InterfaceC1174m interfaceC1174m) {
        return interfaceC1174m != null && (interfaceC1174m.b() instanceof O);
    }

    public static boolean K(v0 v0Var, U u10) {
        if (v0Var == null) {
            a(66);
        }
        if (u10 == null) {
            a(67);
        }
        if (v0Var.g0() || Y.a(u10)) {
            return false;
        }
        if (M0.b(u10)) {
            return true;
        }
        j jVarM = e.m(v0Var);
        if (!j.s0(u10)) {
            Nd.e eVar = Nd.e.f6346a;
            if (!eVar.d(jVarM.W(), u10) && !eVar.d(jVarM.K().t(), u10) && !eVar.d(jVarM.i(), u10) && !t.d(u10)) {
                return false;
            }
        }
        return true;
    }

    public static <D extends InterfaceC1163b> D L(D d10) {
        if (d10 == null) {
            a(59);
        }
        while (d10.i() == InterfaceC1163b.a.FAKE_OVERRIDE) {
            Collection<? extends InterfaceC1163b> collectionE = d10.e();
            if (collectionE.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
            d10 = (D) collectionE.iterator().next();
        }
        return d10;
    }

    public static <D extends InterfaceC1178q> D M(D d10) {
        if (d10 == null) {
            a(64);
        }
        if (d10 instanceof InterfaceC1163b) {
            return L((InterfaceC1163b) d10);
        }
        if (d10 == null) {
            a(65);
        }
        return d10;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "getFqNameUnsafe";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        if (interfaceC1174m == null) {
            a(16);
        }
        if (interfaceC1174m2 == null) {
            a(17);
        }
        return g(interfaceC1174m).equals(g(interfaceC1174m2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <D extends InterfaceC1162a> void c(D d10, Set<D> set) {
        if (d10 == null) {
            a(73);
        }
        if (set == 0) {
            a(74);
        }
        if (set.contains(d10)) {
            return;
        }
        Iterator<? extends InterfaceC1162a> it = d10.K0().e().iterator();
        while (it.hasNext()) {
            InterfaceC1162a interfaceC1162aA = it.next().K0();
            c(interfaceC1162aA, set);
            set.add(interfaceC1162aA);
        }
    }

    public static <D extends InterfaceC1162a> Set<D> d(D d10) {
        if (d10 == null) {
            a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c(d10.K0(), linkedHashSet);
        return linkedHashSet;
    }

    public static InterfaceC1166e e(U u10) {
        if (u10 == null) {
            a(45);
        }
        return f(u10.N0());
    }

    public static InterfaceC1166e f(y0 y0Var) {
        if (y0Var == null) {
            a(46);
        }
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) y0Var.t();
        if (interfaceC1166e == null) {
            a(47);
        }
        return interfaceC1166e;
    }

    public static I g(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(21);
        }
        I i10 = i(interfaceC1174m);
        if (i10 == null) {
            a(22);
        }
        return i10;
    }

    public static I h(U u10) {
        if (u10 == null) {
            a(20);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT == null) {
            return null;
        }
        return i(interfaceC1169hT);
    }

    public static I i(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(23);
        }
        while (interfaceC1174m != null) {
            if (interfaceC1174m instanceof I) {
                return (I) interfaceC1174m;
            }
            if (interfaceC1174m instanceof W) {
                return ((W) interfaceC1174m).t0();
            }
            interfaceC1174m = interfaceC1174m.b();
        }
        return null;
    }

    public static j0 j(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(82);
        }
        if (interfaceC1174m instanceof c0) {
            interfaceC1174m = ((c0) interfaceC1174m).B0();
        }
        if (interfaceC1174m instanceof InterfaceC1177p) {
            j0 j0VarA = ((InterfaceC1177p) interfaceC1174m).j().a();
            if (j0VarA == null) {
                a(83);
            }
            return j0VarA;
        }
        j0 j0Var = j0.f10126a;
        if (j0Var == null) {
            a(84);
        }
        return j0Var;
    }

    public static AbstractC1181u k(InterfaceC1166e interfaceC1166e, boolean z10) {
        if (interfaceC1166e == null) {
            a(48);
        }
        EnumC1167f enumC1167fI = interfaceC1166e.i();
        if (enumC1167fI == EnumC1167f.ENUM_CLASS || enumC1167fI.d()) {
            AbstractC1181u abstractC1181u = C1180t.f10132a;
            if (abstractC1181u == null) {
                a(49);
            }
            return abstractC1181u;
        }
        if (G(interfaceC1166e)) {
            if (z10) {
                AbstractC1181u abstractC1181u2 = C1180t.f10134c;
                if (abstractC1181u2 == null) {
                    a(50);
                }
                return abstractC1181u2;
            }
            AbstractC1181u abstractC1181u3 = C1180t.f10132a;
            if (abstractC1181u3 == null) {
                a(51);
            }
            return abstractC1181u3;
        }
        if (u(interfaceC1166e)) {
            AbstractC1181u abstractC1181u4 = C1180t.f10143l;
            if (abstractC1181u4 == null) {
                a(52);
            }
            return abstractC1181u4;
        }
        AbstractC1181u abstractC1181u5 = C1180t.f10136e;
        if (abstractC1181u5 == null) {
            a(53);
        }
        return abstractC1181u5;
    }

    public static d0 l(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(0);
        }
        if (interfaceC1174m instanceof InterfaceC1166e) {
            return ((InterfaceC1166e) interfaceC1174m).J0();
        }
        return null;
    }

    public static d m(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(2);
        }
        c cVarO = o(interfaceC1174m);
        return cVarO != null ? cVarO.j() : p(interfaceC1174m);
    }

    public static c n(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(3);
        }
        c cVarO = o(interfaceC1174m);
        if (cVarO == null) {
            cVarO = p(interfaceC1174m).l();
        }
        if (cVarO == null) {
            a(4);
        }
        return cVarO;
    }

    private static c o(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(5);
        }
        if ((interfaceC1174m instanceof I) || l.m(interfaceC1174m)) {
            return c.f47545c;
        }
        if (interfaceC1174m instanceof W) {
            return ((W) interfaceC1174m).d();
        }
        if (interfaceC1174m instanceof O) {
            return ((O) interfaceC1174m).d();
        }
        return null;
    }

    private static d p(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(6);
        }
        d dVarC = m(interfaceC1174m.b()).c(interfaceC1174m.getName());
        if (dVarC == null) {
            a(7);
        }
        return dVarC;
    }

    public static <D extends InterfaceC1174m> D q(InterfaceC1174m interfaceC1174m, Class<D> cls) {
        if (cls == null) {
            a(18);
        }
        return (D) r(interfaceC1174m, cls, true);
    }

    public static <D extends InterfaceC1174m> D r(InterfaceC1174m interfaceC1174m, Class<D> cls, boolean z10) {
        if (cls == null) {
            a(19);
        }
        if (interfaceC1174m == null) {
            return null;
        }
        if (z10) {
            interfaceC1174m = (D) interfaceC1174m.b();
        }
        while (interfaceC1174m != null) {
            if (cls.isInstance(interfaceC1174m)) {
                return (D) interfaceC1174m;
            }
            interfaceC1174m = (D) interfaceC1174m.b();
        }
        return null;
    }

    public static InterfaceC1166e s(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(44);
        }
        Iterator<U> it = interfaceC1166e.l().r().iterator();
        while (it.hasNext()) {
            InterfaceC1166e interfaceC1166eE = e(it.next());
            if (interfaceC1166eE.i() != EnumC1167f.INTERFACE) {
                return interfaceC1166eE;
            }
        }
        return null;
    }

    public static boolean t(InterfaceC1174m interfaceC1174m) {
        return D(interfaceC1174m, EnumC1167f.ANNOTATION_CLASS);
    }

    public static boolean u(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(34);
        }
        return v(interfaceC1174m) && interfaceC1174m.getName().equals(h.f47562b);
    }

    public static boolean v(InterfaceC1174m interfaceC1174m) {
        return D(interfaceC1174m, EnumC1167f.CLASS);
    }

    public static boolean w(InterfaceC1174m interfaceC1174m) {
        return v(interfaceC1174m) || A(interfaceC1174m);
    }

    public static boolean x(InterfaceC1174m interfaceC1174m) {
        return D(interfaceC1174m, EnumC1167f.OBJECT) && ((InterfaceC1166e) interfaceC1174m).x();
    }

    public static boolean y(InterfaceC1174m interfaceC1174m) {
        return (interfaceC1174m instanceof InterfaceC1178q) && ((InterfaceC1178q) interfaceC1174m).getVisibility() == C1180t.f10137f;
    }

    public static boolean z(InterfaceC1166e interfaceC1166e, InterfaceC1166e interfaceC1166e2) {
        if (interfaceC1166e == null) {
            a(26);
        }
        if (interfaceC1166e2 == null) {
            a(27);
        }
        Iterator<U> it = interfaceC1166e.l().r().iterator();
        while (it.hasNext()) {
            if (F(it.next(), interfaceC1166e2.K0())) {
                return true;
            }
        }
        return false;
    }
}
