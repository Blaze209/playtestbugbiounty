package Md;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TypeSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class J0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J0 f6066b = g(H0.f6061b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H0 f6067a;

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    static class a implements Function1<p323ud.c, Boolean> {
        a() {
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(p323ud.c cVar) {
            if (cVar == null) {
                a(0);
            }
            return Boolean.valueOf(!cVar.equals(Sc.p.a.f8348Q));
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6068a;

        static {
            int[] iArr = new int[d.values().length];
            f6068a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6068a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6068a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected J0(H0 h10) {
        if (h10 == null) {
            a(7);
        }
        this.f6067a = h10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "substitutionContext";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "context";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i10) {
            case 1:
            case 2:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            default:
                objArr[2] = "create";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "<init>";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    private static void b(int i10, E0 e10, H0 h10) {
        if (i10 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + o(e10) + "; substitution: " + o(h10));
    }

    public static Q0 c(Q0 q10, E0 e10) {
        if (q10 == null) {
            a(35);
        }
        if (e10 == null) {
            a(36);
        }
        if (!e10.b()) {
            return d(q10, e10.a());
        }
        Q0 q11 = Q0.OUT_VARIANCE;
        if (q11 == null) {
            a(37);
        }
        return q11;
    }

    public static Q0 d(Q0 q10, Q0 q11) {
        if (q10 == null) {
            a(38);
        }
        if (q11 == null) {
            a(39);
        }
        Q0 q12 = Q0.INVARIANT;
        if (q10 == q12) {
            if (q11 == null) {
                a(40);
            }
            return q11;
        }
        if (q11 == q12) {
            if (q10 == null) {
                a(41);
            }
            return q10;
        }
        if (q10 == q11) {
            if (q11 == null) {
                a(42);
            }
            return q11;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + q10 + "' and projection kind '" + q11 + "' cannot be combined");
    }

    private static d e(Q0 q10, Q0 q11) {
        Q0 q12 = Q0.IN_VARIANCE;
        if (q10 == q12 && q11 == Q0.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (q10 == Q0.OUT_VARIANCE && q11 == q12) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    public static J0 f(U u10) {
        if (u10 == null) {
            a(6);
        }
        return g(z0.i(u10.N0(), u10.L0()));
    }

    public static J0 g(H0 h10) {
        if (h10 == null) {
            a(0);
        }
        return new J0(h10);
    }

    public static J0 h(H0 h10, H0 h11) {
        if (h10 == null) {
            a(3);
        }
        if (h11 == null) {
            a(4);
        }
        return g(E.i(h10, h11));
    }

    private static Wc.h i(Wc.h hVar) {
        if (hVar == null) {
            a(33);
        }
        return !hVar.j(Sc.p.a.f8348Q) ? hVar : new Wc.p(hVar, new a());
    }

    private static E0 l(U u10, E0 e10, Vc.n0 n0Var, E0 e11) {
        if (u10 == null) {
            a(26);
        }
        if (e10 == null) {
            a(27);
        }
        if (e11 == null) {
            a(28);
        }
        if (!u10.getAnnotations().j(Sc.p.a.f8348Q)) {
            if (e10 == null) {
                a(29);
            }
            return e10;
        }
        y0 y0VarN0 = e10.getType().N0();
        if (!(y0VarN0 instanceof Nd.n)) {
            return e10;
        }
        E0 e0B = ((Nd.n) y0VarN0).b();
        Q0 q0A = e0B.a();
        d dVarE = e(e11.a(), q0A);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarE == dVar) {
            return new G0(e0B.getType());
        }
        return (n0Var != null && e(n0Var.p(), q0A) == dVar) ? new G0(e0B.getType()) : e10;
    }

    private static String o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (Wd.d.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    private E0 r(E0 e10, int i10) {
        U type = e10.getType();
        Q0 q0A = e10.a();
        if (type.N0().t() instanceof Vc.n0) {
            return e10;
        }
        AbstractC0880f0 abstractC0880f0B = C0888j0.b(type);
        U uP = abstractC0880f0B != null ? m().p(abstractC0880f0B, Q0.INVARIANT) : null;
        U uB = I0.b(type, s(type.N0().getParameters(), type.L0(), i10), this.f6067a.d(type.getAnnotations()));
        if ((uB instanceof AbstractC0880f0) && (uP instanceof AbstractC0880f0)) {
            uB = C0888j0.j((AbstractC0880f0) uB, (AbstractC0880f0) uP);
        }
        return new G0(q0A, uB);
    }

    private List<E0> s(List<Vc.n0> list, List<E0> list2, int i10) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z10 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            Vc.n0 n0Var = list.get(i11);
            E0 e10 = list2.get(i11);
            E0 e0U = u(e10, n0Var, i10 + 1);
            int i12 = b.f6068a[e(n0Var.p(), e0U.a()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                e0U = M0.s(n0Var);
            } else if (i12 == 3) {
                Q0 q0P = n0Var.p();
                Q0 q10 = Q0.INVARIANT;
                if (q0P != q10 && !e0U.b()) {
                    e0U = new G0(q10, e0U.getType());
                }
            }
            if (e0U != e10) {
                z10 = true;
            }
            arrayList.add(e0U);
        }
        return !z10 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private E0 u(E0 e10, Vc.n0 n0Var, int i10) throws c {
        if (e10 == null) {
            a(18);
        }
        b(i10, e10, this.f6067a);
        if (e10.b()) {
            return e10;
        }
        U type = e10.getType();
        if (type instanceof N0) {
            N0 n10 = (N0) type;
            P0 p0F0 = n10.F0();
            U uG = n10.G();
            E0 e0U = u(new G0(e10.a(), p0F0), n0Var, i10 + 1);
            return e0U.b() ? e0U : new G0(e0U.a(), O0.d(e0U.getType().Q0(), p(uG, e10.a())));
        }
        if (!G.a(type) && !(type.Q0() instanceof InterfaceC0878e0)) {
            E0 e0E = this.f6067a.e(type);
            E0 e0L = e0E != null ? l(type, e0E, n0Var, e10) : null;
            Q0 q0A = e10.a();
            if (e0L == null && N.b(type) && !w0.b(type)) {
                K kA = N.a(type);
                int i11 = i10 + 1;
                E0 e0U2 = u(new G0(q0A, kA.V0()), n0Var, i11);
                E0 e0U3 = u(new G0(q0A, kA.W0()), n0Var, i11);
                return (e0U2.getType() == kA.V0() && e0U3.getType() == kA.W0()) ? e10 : new G0(e0U2.a(), X.e(I0.a(e0U2.getType()), I0.a(e0U3.getType())));
            }
            if (!Sc.j.n0(type) && !Y.a(type)) {
                if (e0L != null) {
                    d dVarE = e(q0A, e0L.a());
                    if (!p398zd.e.f(type)) {
                        int i12 = b.f6068a[dVarE.ordinal()];
                        if (i12 == 1) {
                            throw new c("Out-projection in in-position");
                        }
                        if (i12 == 2) {
                            return new G0(Q0.OUT_VARIANCE, type.N0().q().I());
                        }
                    }
                    InterfaceC0909x interfaceC0909xA = w0.a(type);
                    if (e0L.b()) {
                        return e0L;
                    }
                    U uY = interfaceC0909xA != null ? interfaceC0909xA.Y(e0L.getType()) : M0.q(e0L.getType(), type.O0());
                    if (!type.getAnnotations().isEmpty()) {
                        uY = Rd.d.C(uY, new Wc.o(uY.getAnnotations(), i(this.f6067a.d(type.getAnnotations()))));
                    }
                    if (dVarE == d.NO_CONFLICT) {
                        q0A = d(q0A, e0L.a());
                    }
                    return new G0(q0A, uY);
                }
                e10 = r(e10, i10);
                if (e10 == null) {
                    a(25);
                }
            }
        }
        return e10;
    }

    public H0 j() {
        H0 h10 = this.f6067a;
        if (h10 == null) {
            a(8);
        }
        return h10;
    }

    public boolean k() {
        return this.f6067a.f();
    }

    public J0 m() {
        H0 h10 = this.f6067a;
        return ((h10 instanceof O) && h10.b()) ? new J0(new O(((O) this.f6067a).j(), ((O) this.f6067a).i(), false)) : this;
    }

    public U n(U u10, Q0 q10) {
        if (u10 == null) {
            a(9);
        }
        if (q10 == null) {
            a(10);
        }
        if (k()) {
            if (u10 == null) {
                a(11);
            }
            return u10;
        }
        try {
            U type = u(new G0(q10, u10), null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (c e10) {
            Od.i iVarD = Od.l.d(Od.k.f6780W, e10.getMessage());
            if (iVarD == null) {
                a(13);
            }
            return iVarD;
        }
    }

    public U p(U u10, Q0 q10) {
        if (u10 == null) {
            a(14);
        }
        if (q10 == null) {
            a(15);
        }
        E0 e0Q = q(new G0(q10, j().g(u10, q10)));
        if (e0Q == null) {
            return null;
        }
        return e0Q.getType();
    }

    public E0 q(E0 e10) {
        if (e10 == null) {
            a(16);
        }
        E0 e0T = t(e10);
        return (this.f6067a.a() || this.f6067a.b()) ? Sd.c.d(e0T, this.f6067a.b()) : e0T;
    }

    public E0 t(E0 e10) {
        if (e10 == null) {
            a(17);
        }
        if (k()) {
            return e10;
        }
        try {
            return u(e10, null, 0);
        } catch (c unused) {
            return null;
        }
    }
}
