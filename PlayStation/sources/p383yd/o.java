package p383yd;

import Md.C0883h;
import Md.N;
import Md.U;
import Md.Y;
import Md.x0;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1178q;
import Vc.InterfaceC1186z;
import Vc.Z;
import Vc.a0;
import Vc.d0;
import Vc.n0;
import Vc.u0;
import Wd.l;
import Yc.AbstractC1250s;
import Yc.J;
import Yc.K;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p262qc.n;
import p277rc.C3181o;

/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<j> f50088e = C3181o.P0(ServiceLoader.load(j.class, j.class.getClassLoader()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f50089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Nd.e.a f50090g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Nd.g f50091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Nd.f f50092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Nd.e.a f50093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Fc.o<U, U, Boolean> f50094d;

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class a implements Nd.e.a {
        a() {
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Nd.e.a
        public boolean a(y0 y0Var, y0 y0Var2) {
            if (y0Var == null) {
                b(0);
            }
            if (y0Var2 == null) {
                b(1);
            }
            return y0Var.equals(y0Var2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: compiled from: OverridingUtil.java */
    static class b<D> implements Fc.o<D, D, n<InterfaceC1162a, InterfaceC1162a>> {
        b() {
        }

        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Lqc/n<LVc/a;LVc/a;>; */
        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n invoke(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
            return new n(interfaceC1162a, interfaceC1162a2);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class c implements Function1<InterfaceC1163b, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1174m f50095q;

        c(InterfaceC1174m interfaceC1174m) {
            this.f50095q = interfaceC1174m;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC1163b interfaceC1163b) {
            return Boolean.valueOf(interfaceC1163b.b() == this.f50095q);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class e implements Function1<InterfaceC1163b, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1166e f50096q;

        e(InterfaceC1166e interfaceC1166e) {
            this.f50096q = interfaceC1166e;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC1163b interfaceC1163b) {
            boolean z10 = false;
            if (!C1180t.g(interfaceC1163b.getVisibility()) && C1180t.h(interfaceC1163b, this.f50096q, false)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class g implements Function1<InterfaceC1163b, E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ n f50097q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ InterfaceC1163b f50098u;

        g(n nVar, InterfaceC1163b interfaceC1163b) {
            this.f50097q = nVar;
            this.f50098u = interfaceC1163b;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public E invoke(InterfaceC1163b interfaceC1163b) {
            this.f50097q.b(this.f50098u, interfaceC1163b);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f50100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f50101c;

        static {
            int[] iArr = new int[F.values().length];
            f50101c = iArr;
            try {
                iArr[F.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50101c[F.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50101c[F.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50101c[F.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f50100b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50100b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50100b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[j.b.values().length];
            f50099a = iArr3;
            try {
                iArr3[j.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f50099a[j.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f50099a[j.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final i f50102c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f50103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f50104b;

        /* JADX INFO: compiled from: OverridingUtil.java */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                a(3);
            }
            if (str == null) {
                a(4);
            }
            this.f50103a = aVar;
            this.f50104b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    objArr[1] = "getResult";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        public static i b(String str) {
            if (str == null) {
                a(2);
            }
            return new i(a.CONFLICT, str);
        }

        public static i d(String str) {
            if (str == null) {
                a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        public static i e() {
            i iVar = f50102c;
            if (iVar == null) {
                a(0);
            }
            return iVar;
        }

        public a c() {
            a aVar = this.f50103a;
            if (aVar == null) {
                a(5);
            }
            return aVar;
        }

        public String toString() {
            return this.f50103a + ": " + this.f50104b;
        }
    }

    static {
        a aVar = new a();
        f50090g = aVar;
        f50089f = new o(aVar, Nd.g.a.f6348a, Nd.f.a.f6347a, null);
    }

    private o(Nd.e.a aVar, Nd.g gVar, Nd.f fVar, Fc.o<U, U, Boolean> oVar) {
        if (aVar == null) {
            a(5);
        }
        if (gVar == null) {
            a(6);
        }
        if (fVar == null) {
            a(7);
        }
        this.f50093c = aVar;
        this.f50091a = gVar;
        this.f50092b = fVar;
        this.f50094d = oVar;
    }

    private static boolean A(Z z10, Z z11) {
        if (z10 == null || z11 == null) {
            return true;
        }
        return H(z10, z11);
    }

    public static boolean B(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        if (interfaceC1162a == null) {
            a(65);
        }
        if (interfaceC1162a2 == null) {
            a(66);
        }
        U returnType = interfaceC1162a.getReturnType();
        U returnType2 = interfaceC1162a2.getReturnType();
        if (!H(interfaceC1162a, interfaceC1162a2)) {
            return false;
        }
        x0 x0VarL = f50089f.l(interfaceC1162a.getTypeParameters(), interfaceC1162a2.getTypeParameters());
        if (interfaceC1162a instanceof InterfaceC1186z) {
            return G(interfaceC1162a, returnType, interfaceC1162a2, returnType2, x0VarL);
        }
        if (!(interfaceC1162a instanceof a0)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1162a.getClass());
        }
        a0 a0Var = (a0) interfaceC1162a;
        a0 a0Var2 = (a0) interfaceC1162a2;
        if (!A(a0Var.g(), a0Var2.g())) {
            return false;
        }
        if (a0Var.g0() && a0Var2.g0()) {
            return C0883h.f6149a.m(x0VarL, returnType.Q0(), returnType2.Q0());
        }
        return (a0Var.g0() || !a0Var2.g0()) && G(interfaceC1162a, returnType, interfaceC1162a2, returnType2, x0VarL);
    }

    private static boolean C(InterfaceC1162a interfaceC1162a, Collection<InterfaceC1162a> collection) {
        if (interfaceC1162a == null) {
            a(69);
        }
        if (collection == null) {
            a(70);
        }
        Iterator<InterfaceC1162a> it = collection.iterator();
        while (it.hasNext()) {
            if (!B(interfaceC1162a, it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(InterfaceC1162a interfaceC1162a, U u10, InterfaceC1162a interfaceC1162a2, U u11, x0 x0Var) {
        if (interfaceC1162a == null) {
            a(71);
        }
        if (u10 == null) {
            a(72);
        }
        if (interfaceC1162a2 == null) {
            a(73);
        }
        if (u11 == null) {
            a(74);
        }
        if (x0Var == null) {
            a(75);
        }
        return C0883h.f6149a.t(x0Var, u10.Q0(), u11.Q0());
    }

    private static boolean H(InterfaceC1178q interfaceC1178q, InterfaceC1178q interfaceC1178q2) {
        if (interfaceC1178q == null) {
            a(67);
        }
        if (interfaceC1178q2 == null) {
            a(68);
        }
        Integer numD = C1180t.d(interfaceC1178q.getVisibility(), interfaceC1178q2.getVisibility());
        return numD == null || numD.intValue() >= 0;
    }

    public static boolean I(Vc.E e10, Vc.E e11, boolean z10) {
        if (e10 == null) {
            a(55);
        }
        if (e11 == null) {
            a(56);
        }
        return !C1180t.g(e11.getVisibility()) && C1180t.h(e11, e10, z10);
    }

    public static <D extends InterfaceC1162a> boolean J(D d10, D d11, boolean z10, boolean z11) {
        if (d10 == null) {
            a(13);
        }
        if (d11 == null) {
            a(14);
        }
        if (!d10.equals(d11) && p383yd.g.f50075a.k(d10.K0(), d11.K0(), z10, z11)) {
            return true;
        }
        InterfaceC1162a interfaceC1162aA = d11.K0();
        Iterator it = p383yd.i.d(d10).iterator();
        while (it.hasNext()) {
            if (p383yd.g.f50075a.k(interfaceC1162aA, (InterfaceC1162a) it.next(), z10, z11)) {
                return true;
            }
        }
        return false;
    }

    public static void K(InterfaceC1163b interfaceC1163b, Function1<InterfaceC1163b, E> function1) {
        AbstractC1181u abstractC1181u;
        if (interfaceC1163b == null) {
            a(105);
        }
        for (InterfaceC1163b interfaceC1163b2 : interfaceC1163b.e()) {
            if (interfaceC1163b2.getVisibility() == C1180t.f10138g) {
                K(interfaceC1163b2, function1);
            }
        }
        if (interfaceC1163b.getVisibility() != C1180t.f10138g) {
            return;
        }
        AbstractC1181u abstractC1181uH = h(interfaceC1163b);
        if (abstractC1181uH == null) {
            if (function1 != null) {
                function1.invoke(interfaceC1163b);
            }
            abstractC1181u = C1180t.f10136e;
        } else {
            abstractC1181u = abstractC1181uH;
        }
        if (interfaceC1163b instanceof K) {
            ((K) interfaceC1163b).c1(abstractC1181u);
            Iterator<Z> it = ((a0) interfaceC1163b).w().iterator();
            while (it.hasNext()) {
                K(it.next(), abstractC1181uH == null ? null : function1);
            }
            return;
        }
        if (interfaceC1163b instanceof AbstractC1250s) {
            ((AbstractC1250s) interfaceC1163b).j1(abstractC1181u);
            return;
        }
        J j10 = (J) interfaceC1163b;
        j10.O0(abstractC1181u);
        if (abstractC1181u != j10.B0().getVisibility()) {
            j10.M0(false);
        }
    }

    public static <H> H L(Collection<H> collection, Function1<H, InterfaceC1162a> function1) {
        H h10;
        if (collection == null) {
            a(76);
        }
        if (function1 == null) {
            a(77);
        }
        if (collection.size() == 1) {
            H h11 = (H) C3181o.f0(collection);
            if (h11 == null) {
                a(78);
            }
            return h11;
        }
        ArrayList arrayList = new ArrayList(2);
        List listU0 = C3181o.u0(collection, function1);
        H h12 = (H) C3181o.f0(collection);
        InterfaceC1162a interfaceC1162aInvoke = function1.invoke(h12);
        for (H h13 : collection) {
            InterfaceC1162a interfaceC1162aInvoke2 = function1.invoke(h13);
            if (C(interfaceC1162aInvoke2, listU0)) {
                arrayList.add(h13);
            }
            if (B(interfaceC1162aInvoke2, interfaceC1162aInvoke) && !B(interfaceC1162aInvoke, interfaceC1162aInvoke2)) {
                h12 = h13;
            }
        }
        if (arrayList.isEmpty()) {
            if (h12 == null) {
                a(79);
            }
            return h12;
        }
        if (arrayList.size() == 1) {
            H h14 = (H) C3181o.f0(arrayList);
            if (h14 == null) {
                a(80);
            }
            return h14;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                h10 = null;
                break;
            }
            h10 = (H) it.next();
        } while (N.b(function1.invoke(h10).getReturnType()));
        if (h10 != null) {
            return h10;
        }
        H h15 = (H) C3181o.f0(arrayList);
        if (h15 == null) {
            a(82);
        }
        return h15;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case SessionFilenameInfo.uuidLength /* 36 */:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case SessionFilenameInfo.uuidLength /* 36 */:
                        case 37:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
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
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "axioms";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "transformFirst";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case SessionFilenameInfo.uuidLength /* 36 */:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "<init>";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "filterOverrides";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case SessionFilenameInfo.uuidLength /* 36 */:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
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

    private static boolean b(Collection<InterfaceC1163b> collection) {
        if (collection == null) {
            a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return C3181o.V(collection, new c(collection.iterator().next().b()));
    }

    private static boolean c(n0 n0Var, n0 n0Var2, x0 x0Var) {
        if (n0Var == null) {
            a(47);
        }
        if (n0Var2 == null) {
            a(48);
        }
        if (x0Var == null) {
            a(49);
        }
        List<U> upperBounds = n0Var.getUpperBounds();
        ArrayList arrayList = new ArrayList(n0Var2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (U u10 : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (d(u10, (U) listIterator.next(), x0Var)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    private static boolean d(U u10, U u11, x0 x0Var) {
        if (u10 == null) {
            a(44);
        }
        if (u11 == null) {
            a(45);
        }
        if (x0Var == null) {
            a(46);
        }
        if (Y.a(u10) && Y.a(u11)) {
            return true;
        }
        return C0883h.f6149a.m(x0Var, u10.Q0(), u11.Q0());
    }

    private static i e(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        if ((interfaceC1162a.j0() == null) != (interfaceC1162a2.j0() == null)) {
            return i.d("Receiver presence mismatch");
        }
        if (interfaceC1162a.h().size() != interfaceC1162a2.h().size()) {
            return i.d("Value parameter number mismatch");
        }
        return null;
    }

    private static void f(InterfaceC1163b interfaceC1163b, Set<InterfaceC1163b> set) {
        if (interfaceC1163b == null) {
            a(17);
        }
        if (set == null) {
            a(18);
        }
        if (interfaceC1163b.i().b()) {
            set.add(interfaceC1163b);
            return;
        }
        if (interfaceC1163b.e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1163b);
        }
        Iterator<? extends InterfaceC1163b> it = interfaceC1163b.e().iterator();
        while (it.hasNext()) {
            f(it.next(), set);
        }
    }

    private static List<U> g(InterfaceC1162a interfaceC1162a) {
        d0 d0VarJ0 = interfaceC1162a.j0();
        ArrayList arrayList = new ArrayList();
        if (d0VarJ0 != null) {
            arrayList.add(d0VarJ0.getType());
        }
        Iterator<u0> it = interfaceC1162a.h().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    private static AbstractC1181u h(InterfaceC1163b interfaceC1163b) {
        if (interfaceC1163b == null) {
            a(106);
        }
        Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
        AbstractC1181u abstractC1181uU = u(collectionE);
        if (abstractC1181uU == null) {
            return null;
        }
        if (interfaceC1163b.i() != InterfaceC1163b.a.FAKE_OVERRIDE) {
            return abstractC1181uU.f();
        }
        for (InterfaceC1163b interfaceC1163b2 : collectionE) {
            if (interfaceC1163b2.m() != F.ABSTRACT && !interfaceC1163b2.getVisibility().equals(abstractC1181uU)) {
                return null;
            }
        }
        return abstractC1181uU;
    }

    public static o i(Nd.g gVar, Nd.e.a aVar) {
        if (gVar == null) {
            a(3);
        }
        if (aVar == null) {
            a(4);
        }
        return new o(aVar, gVar, Nd.f.a.f6347a, null);
    }

    private static void j(Collection<InterfaceC1163b> collection, InterfaceC1166e interfaceC1166e, n nVar) {
        if (collection == null) {
            a(83);
        }
        if (interfaceC1166e == null) {
            a(84);
        }
        if (nVar == null) {
            a(85);
        }
        Collection<InterfaceC1163b> collectionT = t(interfaceC1166e, collection);
        boolean zIsEmpty = collectionT.isEmpty();
        if (!zIsEmpty) {
            collection = collectionT;
        }
        InterfaceC1163b interfaceC1163bU0 = ((InterfaceC1163b) L(collection, new d())).u0(interfaceC1166e, n(collection, interfaceC1166e), zIsEmpty ? C1180t.f10139h : C1180t.f10138g, InterfaceC1163b.a.FAKE_OVERRIDE, false);
        nVar.d(interfaceC1163bU0, collection);
        nVar.a(interfaceC1163bU0);
    }

    private static void k(InterfaceC1166e interfaceC1166e, Collection<InterfaceC1163b> collection, n nVar) {
        if (interfaceC1166e == null) {
            a(62);
        }
        if (collection == null) {
            a(63);
        }
        if (nVar == null) {
            a(64);
        }
        if (b(collection)) {
            Iterator<InterfaceC1163b> it = collection.iterator();
            while (it.hasNext()) {
                j(Collections.singleton(it.next()), interfaceC1166e, nVar);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                j(p(x.a(linkedList), linkedList, nVar), interfaceC1166e, nVar);
            }
        }
    }

    private x0 l(List<n0> list, List<n0> list2) {
        if (list == null) {
            a(40);
        }
        if (list2 == null) {
            a(41);
        }
        if (list.isEmpty()) {
            x0 x0VarL0 = new p(null, this.f50093c, this.f50091a, this.f50092b, this.f50094d).L0(true, true);
            if (x0VarL0 == null) {
                a(42);
            }
            return x0VarL0;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).l(), list2.get(i10).l());
        }
        x0 x0VarL1 = new p(map, this.f50093c, this.f50091a, this.f50092b, this.f50094d).L0(true, true);
        if (x0VarL1 == null) {
            a(43);
        }
        return x0VarL1;
    }

    public static o m(Nd.g gVar) {
        if (gVar == null) {
            a(0);
        }
        return new o(f50090g, gVar, Nd.f.a.f6347a, null);
    }

    private static F n(Collection<InterfaceC1163b> collection, InterfaceC1166e interfaceC1166e) {
        if (collection == null) {
            a(86);
        }
        if (interfaceC1166e == null) {
            a(87);
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (InterfaceC1163b interfaceC1163b : collection) {
            int i10 = h.f50101c[interfaceC1163b.m().ordinal()];
            if (i10 == 1) {
                F f10 = F.FINAL;
                if (f10 == null) {
                    a(88);
                }
                return f10;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC1163b);
            }
            if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        if (interfaceC1166e.J() && interfaceC1166e.m() != F.ABSTRACT && interfaceC1166e.m() != F.SEALED) {
            z10 = true;
        }
        if (z11 && !z12) {
            F f11 = F.OPEN;
            if (f11 == null) {
                a(89);
            }
            return f11;
        }
        if (!z11 && z12) {
            F fM = z10 ? interfaceC1166e.m() : F.ABSTRACT;
            if (fM == null) {
                a(90);
            }
            return fM;
        }
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC1163b> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(z(it.next()));
        }
        return y(r(hashSet), z10, interfaceC1166e.m());
    }

    private Collection<InterfaceC1163b> o(InterfaceC1163b interfaceC1163b, Collection<? extends InterfaceC1163b> collection, InterfaceC1166e interfaceC1166e, n nVar) {
        if (interfaceC1163b == null) {
            a(57);
        }
        if (collection == null) {
            a(58);
        }
        if (interfaceC1166e == null) {
            a(59);
        }
        if (nVar == null) {
            a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        l lVarC = l.c();
        for (InterfaceC1163b interfaceC1163b2 : collection) {
            i.a aVarC = D(interfaceC1163b2, interfaceC1163b, interfaceC1166e).c();
            boolean zI = I(interfaceC1163b, interfaceC1163b2, false);
            int i10 = h.f50100b[aVarC.ordinal()];
            if (i10 == 1) {
                if (zI) {
                    lVarC.add(interfaceC1163b2);
                }
                arrayList.add(interfaceC1163b2);
            } else if (i10 == 2) {
                if (zI) {
                    nVar.c(interfaceC1163b2, interfaceC1163b);
                }
                arrayList.add(interfaceC1163b2);
            }
        }
        nVar.d(interfaceC1163b, lVarC);
        return arrayList;
    }

    private static Collection<InterfaceC1163b> p(InterfaceC1163b interfaceC1163b, Queue<InterfaceC1163b> queue, n nVar) {
        if (interfaceC1163b == null) {
            a(102);
        }
        if (queue == null) {
            a(103);
        }
        if (nVar == null) {
            a(104);
        }
        return q(interfaceC1163b, queue, new f(), new g(nVar, interfaceC1163b));
    }

    public static <H> Collection<H> q(H h10, Collection<H> collection, Function1<H, InterfaceC1162a> function1, Function1<H, E> function2) {
        if (h10 == null) {
            a(97);
        }
        if (collection == null) {
            a(98);
        }
        if (function1 == null) {
            a(99);
        }
        if (function2 == null) {
            a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h10);
        InterfaceC1162a interfaceC1162aInvoke = function1.invoke(h10);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            InterfaceC1162a interfaceC1162aInvoke2 = function1.invoke(next);
            if (h10 == next) {
                it.remove();
            } else {
                i.a aVarX = x(interfaceC1162aInvoke, interfaceC1162aInvoke2);
                if (aVarX == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarX == i.a.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static <D extends InterfaceC1162a> Set<D> r(Set<D> set) {
        if (set == null) {
            a(8);
        }
        return s(set, !set.isEmpty() && Cd.e.y(Cd.e.s(set.iterator().next())), null, new b());
    }

    public static <D> Set<D> s(Set<D> set, boolean z10, Fc.a<?> aVar, Fc.o<? super D, ? super D, n<InterfaceC1162a, InterfaceC1162a>> oVar) {
        if (set == null) {
            a(9);
        }
        if (oVar == null) {
            a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (aVar != null) {
                aVar.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                n<InterfaceC1162a, InterfaceC1162a> nVarInvoke = oVar.invoke(obj, (Object) it.next());
                InterfaceC1162a interfaceC1162aA = nVarInvoke.a();
                InterfaceC1162a interfaceC1162aB = nVarInvoke.b();
                if (!J(interfaceC1162aA, interfaceC1162aB, z10, true)) {
                    if (J(interfaceC1162aB, interfaceC1162aA, z10, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    public static Collection<InterfaceC1163b> t(InterfaceC1166e interfaceC1166e, Collection<InterfaceC1163b> collection) {
        if (interfaceC1166e == null) {
            a(94);
        }
        if (collection == null) {
            a(95);
        }
        List listC0 = C3181o.c0(collection, new e(interfaceC1166e));
        if (listC0 == null) {
            a(96);
        }
        return listC0;
    }

    public static AbstractC1181u u(Collection<? extends InterfaceC1163b> collection) {
        AbstractC1181u abstractC1181u;
        if (collection == null) {
            a(107);
        }
        if (collection.isEmpty()) {
            return C1180t.f10143l;
        }
        Iterator<? extends InterfaceC1163b> it = collection.iterator();
        loop0: while (true) {
            abstractC1181u = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                AbstractC1181u visibility = it.next().getVisibility();
                if (abstractC1181u != null) {
                    Integer numD = C1180t.d(visibility, abstractC1181u);
                    if (numD == null) {
                        break;
                    }
                    if (numD.intValue() > 0) {
                    }
                }
                abstractC1181u = visibility;
            }
        }
        if (abstractC1181u == null) {
            return null;
        }
        Iterator<? extends InterfaceC1163b> it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numD2 = C1180t.d(abstractC1181u, it2.next().getVisibility());
            if (numD2 == null || numD2.intValue() < 0) {
                return null;
            }
        }
        return abstractC1181u;
    }

    public static i w(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        boolean z10;
        if (interfaceC1162a == null) {
            a(38);
        }
        if (interfaceC1162a2 == null) {
            a(39);
        }
        boolean z11 = interfaceC1162a instanceof InterfaceC1186z;
        if ((z11 && !(interfaceC1162a2 instanceof InterfaceC1186z)) || (((z10 = interfaceC1162a instanceof a0)) && !(interfaceC1162a2 instanceof a0))) {
            return i.d("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1162a);
        }
        if (!interfaceC1162a.getName().equals(interfaceC1162a2.getName())) {
            return i.d("Name mismatch");
        }
        i iVarE = e(interfaceC1162a, interfaceC1162a2);
        if (iVarE != null) {
            return iVarE;
        }
        return null;
    }

    public static i.a x(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        o oVar = f50089f;
        i.a aVarC = oVar.D(interfaceC1162a2, interfaceC1162a, null).c();
        i.a aVarC2 = oVar.D(interfaceC1162a, interfaceC1162a2, null).c();
        i.a aVar = i.a.OVERRIDABLE;
        if (aVarC == aVar && aVarC2 == aVar) {
            return aVar;
        }
        i.a aVar2 = i.a.CONFLICT;
        return (aVarC == aVar2 || aVarC2 == aVar2) ? aVar2 : i.a.INCOMPATIBLE;
    }

    private static F y(Collection<InterfaceC1163b> collection, boolean z10, F f10) {
        if (collection == null) {
            a(91);
        }
        if (f10 == null) {
            a(92);
        }
        F f11 = F.ABSTRACT;
        for (InterfaceC1163b interfaceC1163b : collection) {
            F fM = (z10 && interfaceC1163b.m() == F.ABSTRACT) ? f10 : interfaceC1163b.m();
            if (fM.compareTo(f11) < 0) {
                f11 = fM;
            }
        }
        if (f11 == null) {
            a(93);
        }
        return f11;
    }

    public static Set<InterfaceC1163b> z(InterfaceC1163b interfaceC1163b) {
        if (interfaceC1163b == null) {
            a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f(interfaceC1163b, linkedHashSet);
        return linkedHashSet;
    }

    public i D(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, InterfaceC1166e interfaceC1166e) {
        if (interfaceC1162a == null) {
            a(19);
        }
        if (interfaceC1162a2 == null) {
            a(20);
        }
        i iVarE = E(interfaceC1162a, interfaceC1162a2, interfaceC1166e, false);
        if (iVarE == null) {
            a(21);
        }
        return iVarE;
    }

    public i E(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, InterfaceC1166e interfaceC1166e, boolean z10) {
        if (interfaceC1162a == null) {
            a(22);
        }
        if (interfaceC1162a2 == null) {
            a(23);
        }
        i iVarF = F(interfaceC1162a, interfaceC1162a2, z10);
        boolean z11 = iVarF.c() == i.a.OVERRIDABLE;
        for (j jVar : f50088e) {
            if (jVar.b() != j.a.CONFLICTS_ONLY && (!z11 || jVar.b() != j.a.SUCCESS_ONLY)) {
                int i10 = h.f50099a[jVar.a(interfaceC1162a, interfaceC1162a2, interfaceC1166e).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    i iVarD = i.d("External condition");
                    if (iVarD == null) {
                        a(24);
                    }
                    return iVarD;
                }
            }
        }
        if (!z11) {
            return iVarF;
        }
        for (j jVar2 : f50088e) {
            if (jVar2.b() == j.a.CONFLICTS_ONLY) {
                int i11 = h.f50099a[jVar2.a(interfaceC1162a, interfaceC1162a2, interfaceC1166e).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + jVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    i iVarD2 = i.d("External condition");
                    if (iVarD2 == null) {
                        a(26);
                    }
                    return iVarD2;
                }
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(27);
        }
        return iVarE;
    }

    public i F(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, boolean z10) {
        if (interfaceC1162a == null) {
            a(28);
        }
        if (interfaceC1162a2 == null) {
            a(29);
        }
        i iVarW = w(interfaceC1162a, interfaceC1162a2);
        if (iVarW != null) {
            return iVarW;
        }
        List<U> listG = g(interfaceC1162a);
        List<U> listG2 = g(interfaceC1162a2);
        List<n0> typeParameters = interfaceC1162a.getTypeParameters();
        List<n0> typeParameters2 = interfaceC1162a2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < listG.size()) {
                if (!Nd.e.f6346a.d(listG.get(i10), listG2.get(i10))) {
                    i iVarD = i.d("Type parameter number mismatch");
                    if (iVarD == null) {
                        a(31);
                    }
                    return iVarD;
                }
                i10++;
            }
            i iVarB = i.b("Type parameter number mismatch");
            if (iVarB == null) {
                a(32);
            }
            return iVarB;
        }
        x0 x0VarL = l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!c(typeParameters.get(i11), typeParameters2.get(i11), x0VarL)) {
                i iVarD2 = i.d("Type parameter bounds mismatch");
                if (iVarD2 == null) {
                    a(33);
                }
                return iVarD2;
            }
        }
        while (i10 < listG.size()) {
            if (!d(listG.get(i10), listG2.get(i10), x0VarL)) {
                i iVarD3 = i.d("Value parameter type mismatch");
                if (iVarD3 == null) {
                    a(34);
                }
                return iVarD3;
            }
            i10++;
        }
        if ((interfaceC1162a instanceof InterfaceC1186z) && (interfaceC1162a2 instanceof InterfaceC1186z) && ((InterfaceC1186z) interfaceC1162a).isSuspend() != ((InterfaceC1186z) interfaceC1162a2).isSuspend()) {
            i iVarB2 = i.b("Incompatible suspendability");
            if (iVarB2 == null) {
                a(35);
            }
            return iVarB2;
        }
        if (z10) {
            U returnType = interfaceC1162a.getReturnType();
            U returnType2 = interfaceC1162a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!Y.a(returnType2) || !Y.a(returnType)) && !C0883h.f6149a.t(x0VarL, returnType2.Q0(), returnType.Q0()))) {
                i iVarB3 = i.b("Return type mismatch");
                if (iVarB3 == null) {
                    a(36);
                }
                return iVarB3;
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(37);
        }
        return iVarE;
    }

    public void v(p323ud.f fVar, Collection<? extends InterfaceC1163b> collection, Collection<? extends InterfaceC1163b> collection2, InterfaceC1166e interfaceC1166e, n nVar) {
        if (fVar == null) {
            a(50);
        }
        if (collection == null) {
            a(51);
        }
        if (collection2 == null) {
            a(52);
        }
        if (interfaceC1166e == null) {
            a(53);
        }
        if (nVar == null) {
            a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends InterfaceC1163b> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(o(it.next(), collection, interfaceC1166e, nVar));
        }
        k(interfaceC1166e, linkedHashSet, nVar);
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class d implements Function1<InterfaceC1163b, InterfaceC1162a> {
        d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1163b invoke(InterfaceC1163b interfaceC1163b) {
            return interfaceC1163b;
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class f implements Function1<InterfaceC1163b, InterfaceC1162a> {
        f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1162a invoke(InterfaceC1163b interfaceC1163b) {
            return interfaceC1163b;
        }
    }
}
