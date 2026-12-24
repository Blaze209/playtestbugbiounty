package Sc;

import Md.C0894m0;
import Md.U;
import Md.X;
import Md.u0;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.N;
import Vc.n0;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.x;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f8275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f8276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f8277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f8278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f8279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f8280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f8281j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f8271l = {D.h(new x(D.b(o.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), D.h(new x(D.b(o.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f8270k = new b(null);

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8282a;

        public a(int i10) {
            this.f8282a = i10;
        }

        public final InterfaceC1166e a(o types, Mc.l<?> property) {
            kotlin.jvm.internal.l.g(types, "types");
            kotlin.jvm.internal.l.g(property, "property");
            return types.c(Ud.a.a(property.getName()), this.f8282a);
        }
    }

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U a(I module) {
            kotlin.jvm.internal.l.g(module, "module");
            InterfaceC1166e interfaceC1166eB = C1185y.b(module, p.a.f8403w0);
            if (interfaceC1166eB == null) {
                return null;
            }
            u0 u0VarJ = u0.f6192u.j();
            List<n0> parameters = interfaceC1166eB.l().getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            Object objD0 = C3181o.D0(parameters);
            kotlin.jvm.internal.l.f(objD0, "single(...)");
            return X.h(u0VarJ, interfaceC1166eB, C3181o.e(new C0894m0((n0) objD0)));
        }

        private b() {
        }
    }

    public o(I module, N notFoundClasses) {
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        this.f8272a = notFoundClasses;
        this.f8273b = p262qc.h.b(p262qc.k.PUBLICATION, new n(module));
        this.f8274c = new a(1);
        this.f8275d = new a(1);
        this.f8276e = new a(1);
        this.f8277f = new a(2);
        this.f8278g = new a(3);
        this.f8279h = new a(1);
        this.f8280i = new a(2);
        this.f8281j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1166e c(String str, int i10) {
        p323ud.f fVarJ = p323ud.f.j(str);
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        InterfaceC1169h interfaceC1169hG = e().g(fVarJ, p065dd.d.FROM_REFLECTION);
        InterfaceC1166e interfaceC1166e = interfaceC1169hG instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG : null;
        return interfaceC1166e == null ? this.f8272a.d(new p323ud.b(p.f8314x, fVarJ), C3181o.e(Integer.valueOf(i10))) : interfaceC1166e;
    }

    private final Fd.k e() {
        return (Fd.k) this.f8273b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fd.k f(I i10) {
        return i10.W(p.f8314x).r();
    }

    public final InterfaceC1166e d() {
        return this.f8274c.a(this, f8271l[0]);
    }
}
