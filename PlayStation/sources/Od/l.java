package Od;

import Md.E0;
import Md.U;
import Md.y0;
import Vc.I;
import Vc.InterfaceC1174m;
import Vc.a0;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ErrorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f6824a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final I f6825b = e.f6704q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f6826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final U f6827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final U f6828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a0 f6829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<a0> f6830g;

    static {
        String str = String.format(b.ERROR_CLASS.d(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        kotlin.jvm.internal.l.f(str, "format(...)");
        p323ud.f fVarM = p323ud.f.m(str);
        kotlin.jvm.internal.l.f(fVarM, "special(...)");
        f6826c = new a(fVarM);
        f6827d = d(k.f6764O, new String[0]);
        f6828e = d(k.f6759L0, new String[0]);
        f fVar = new f();
        f6829f = fVar;
        f6830g = Q.c(fVar);
    }

    private l() {
    }

    public static final g a(h kind, boolean z10, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return z10 ? new m(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final g b(h kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final i d(k kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return f6824a.g(kind, C3181o.l(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean m(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m != null) {
            l lVar = f6824a;
            if (lVar.n(interfaceC1174m) || lVar.n(interfaceC1174m.b()) || interfaceC1174m == f6825b) {
                return true;
            }
        }
        return false;
    }

    private final boolean n(InterfaceC1174m interfaceC1174m) {
        return interfaceC1174m instanceof a;
    }

    public static final boolean o(U u10) {
        if (u10 == null) {
            return false;
        }
        y0 y0VarN0 = u10.N0();
        return (y0VarN0 instanceof j) && ((j) y0VarN0).c() == k.f6770R;
    }

    public final i c(k kind, y0 typeConstructor, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return f(kind, C3181o.l(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final j e(k kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return new j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final i f(k kind, List<? extends E0> arguments, y0 typeConstructor, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return new i(typeConstructor, b(h.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final i g(k kind, List<? extends E0> arguments, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return f(kind, arguments, e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final a h() {
        return f6826c;
    }

    public final I i() {
        return f6825b;
    }

    public final Set<a0> j() {
        return f6830g;
    }

    public final U k() {
        return f6828e;
    }

    public final U l() {
        return f6827d;
    }

    public final String p(U type) {
        kotlin.jvm.internal.l.g(type, "type");
        Rd.d.z(type);
        y0 y0VarN0 = type.N0();
        kotlin.jvm.internal.l.e(y0VarN0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((j) y0VarN0).d(0);
    }
}
