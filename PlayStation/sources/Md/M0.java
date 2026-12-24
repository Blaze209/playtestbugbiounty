package Md;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC0880f0 f6084a = Od.l.d(Od.k.f6782X, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC0880f0 f6085b = Od.l.d(Od.k.f6768Q, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC0880f0 f6086c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC0880f0 f6087d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a extends B {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f6088u;

        public a(String str) {
            this.f6088u = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        private static /* synthetic */ void Z0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // Md.P0
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public AbstractC0880f0 R0(boolean z10) {
            throw new IllegalStateException(this.f6088u);
        }

        @Override // Md.P0
        /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
        public AbstractC0880f0 T0(u0 u0Var) {
            if (u0Var == null) {
                Z0(0);
            }
            throw new IllegalStateException(this.f6088u);
        }

        @Override // Md.B
        protected AbstractC0880f0 W0() {
            throw new IllegalStateException(this.f6088u);
        }

        @Override // Md.B
        public B Y0(AbstractC0880f0 abstractC0880f0) {
            if (abstractC0880f0 == null) {
                Z0(2);
            }
            throw new IllegalStateException(this.f6088u);
        }

        @Override // Md.B
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a X0(Nd.g gVar) {
            if (gVar == null) {
                Z0(3);
            }
            return this;
        }

        @Override // Md.AbstractC0880f0
        public String toString() {
            String str = this.f6088u;
            if (str == null) {
                Z0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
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
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "canHaveSubtypes";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(U u10) {
        if (u10 == null) {
            a(28);
        }
        if (u10.O0()) {
            return true;
        }
        return N.b(u10) && b(N.a(u10).W0());
    }

    public static boolean c(U u10, Function1<P0, Boolean> function1) {
        if (function1 == null) {
            a(43);
        }
        return d(u10, function1, null);
    }

    private static boolean d(U u10, Function1<P0, Boolean> function1, Wd.l<U> lVar) {
        if (function1 == null) {
            a(44);
        }
        if (u10 == null) {
            return false;
        }
        P0 p0Q0 = u10.Q0();
        if (w(u10)) {
            return function1.invoke(p0Q0).booleanValue();
        }
        if (lVar != null && lVar.contains(u10)) {
            return false;
        }
        if (function1.invoke(p0Q0).booleanValue()) {
            return true;
        }
        if (lVar == null) {
            lVar = Wd.l.c();
        }
        lVar.add(u10);
        K k10 = p0Q0 instanceof K ? (K) p0Q0 : null;
        if (k10 != null && (d(k10.V0(), function1, lVar) || d(k10.W0(), function1, lVar))) {
            return true;
        }
        if ((p0Q0 instanceof C0911z) && d(((C0911z) p0Q0).Z0(), function1, lVar)) {
            return true;
        }
        y0 y0VarN0 = u10.N0();
        if (y0VarN0 instanceof T) {
            Iterator<U> it = ((T) y0VarN0).r().iterator();
            while (it.hasNext()) {
                if (d(it.next(), function1, lVar)) {
                    return true;
                }
            }
            return false;
        }
        for (E0 e10 : u10.L0()) {
            if (!e10.b() && d(e10.getType(), function1, lVar)) {
                return true;
            }
        }
        return false;
    }

    public static U e(U u10, U u11, J0 j10) {
        if (u10 == null) {
            a(20);
        }
        if (u11 == null) {
            a(21);
        }
        if (j10 == null) {
            a(22);
        }
        U uP = j10.p(u11, Q0.INVARIANT);
        if (uP != null) {
            return q(uP, u10.O0());
        }
        return null;
    }

    public static InterfaceC1166e f(U u10) {
        if (u10 == null) {
            a(30);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hT;
        }
        return null;
    }

    public static List<E0> g(List<Vc.n0> list) {
        if (list == null) {
            a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Vc.n0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new G0(it.next().t()));
        }
        List<E0> listP0 = C3181o.P0(arrayList);
        if (listP0 == null) {
            a(17);
        }
        return listP0;
    }

    public static List<U> h(U u10) {
        if (u10 == null) {
            a(18);
        }
        J0 j0F = J0.f(u10);
        Collection<U> collectionR = u10.N0().r();
        ArrayList arrayList = new ArrayList(collectionR.size());
        Iterator<U> it = collectionR.iterator();
        while (it.hasNext()) {
            U uE = e(u10, it.next(), j0F);
            if (uE != null) {
                arrayList.add(uE);
            }
        }
        return arrayList;
    }

    public static Vc.n0 i(U u10) {
        if (u10 == null) {
            a(63);
        }
        if (u10.N0().t() instanceof Vc.n0) {
            return (Vc.n0) u10.N0().t();
        }
        return null;
    }

    public static boolean j(U u10) {
        if (u10 == null) {
            a(29);
        }
        if (u10.N0().t() instanceof InterfaceC1166e) {
            return false;
        }
        Iterator<U> it = h(u10).iterator();
        while (it.hasNext()) {
            if (l(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(U u10) {
        return u10 != null && u10.N0() == f6084a.N0();
    }

    public static boolean l(U u10) {
        if (u10 == null) {
            a(27);
        }
        if (u10.O0()) {
            return true;
        }
        if (N.b(u10) && l(N.a(u10).W0())) {
            return true;
        }
        if (C0888j0.c(u10)) {
            return false;
        }
        if (m(u10)) {
            return j(u10);
        }
        if (u10 instanceof AbstractC0877e) {
            Vc.n0 n0VarA = ((AbstractC0877e) u10).W0().a();
            return n0VarA == null || j(n0VarA.t());
        }
        y0 y0VarN0 = u10.N0();
        if (y0VarN0 instanceof T) {
            Iterator<U> it = y0VarN0.r().iterator();
            while (it.hasNext()) {
                if (l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(U u10) {
        if (u10 == null) {
            a(60);
        }
        return i(u10) != null || (u10.N0() instanceof Nd.r);
    }

    public static U n(U u10) {
        if (u10 == null) {
            a(2);
        }
        return p(u10, false);
    }

    public static U o(U u10) {
        if (u10 == null) {
            a(1);
        }
        return p(u10, true);
    }

    public static U p(U u10, boolean z10) {
        if (u10 == null) {
            a(3);
        }
        P0 p0R0 = u10.Q0().R0(z10);
        if (p0R0 == null) {
            a(4);
        }
        return p0R0;
    }

    public static U q(U u10, boolean z10) {
        if (u10 == null) {
            a(8);
        }
        if (z10) {
            return o(u10);
        }
        if (u10 == null) {
            a(9);
        }
        return u10;
    }

    public static AbstractC0880f0 r(AbstractC0880f0 abstractC0880f0, boolean z10) {
        if (abstractC0880f0 == null) {
            a(5);
        }
        if (!z10) {
            if (abstractC0880f0 == null) {
                a(7);
            }
            return abstractC0880f0;
        }
        AbstractC0880f0 abstractC0880f0R0 = abstractC0880f0.R0(true);
        if (abstractC0880f0R0 == null) {
            a(6);
        }
        return abstractC0880f0R0;
    }

    public static E0 s(Vc.n0 n0Var) {
        if (n0Var == null) {
            a(45);
        }
        return new C0894m0(n0Var);
    }

    public static E0 t(Vc.n0 n0Var, I i10) {
        if (n0Var == null) {
            a(46);
        }
        return i10.b() == L0.SUPERTYPE ? new G0(C0896n0.b(n0Var)) : new C0894m0(n0Var);
    }

    public static AbstractC0880f0 u(y0 y0Var, Fd.k kVar, Function1<Nd.g, AbstractC0880f0> function1) {
        if (y0Var == null) {
            a(12);
        }
        if (kVar == null) {
            a(13);
        }
        if (function1 == null) {
            a(14);
        }
        AbstractC0880f0 abstractC0880f0N = X.n(u0.f6192u.j(), y0Var, g(y0Var.getParameters()), false, kVar, function1);
        if (abstractC0880f0N == null) {
            a(15);
        }
        return abstractC0880f0N;
    }

    public static AbstractC0880f0 v(InterfaceC1169h interfaceC1169h, Fd.k kVar, Function1<Nd.g, AbstractC0880f0> function1) {
        if (!Od.l.m(interfaceC1169h)) {
            return u(interfaceC1169h.l(), kVar, function1);
        }
        Od.i iVarD = Od.l.d(Od.k.f6780W, interfaceC1169h.toString());
        if (iVarD == null) {
            a(11);
        }
        return iVarD;
    }

    public static boolean w(U u10) {
        if (u10 == null) {
            a(0);
        }
        return u10 == f6086c || u10 == f6087d;
    }
}
