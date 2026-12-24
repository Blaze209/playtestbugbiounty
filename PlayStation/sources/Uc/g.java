package Uc;

import Vc.EnumC1167f;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.i0;
import Yc.C1243k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Xc.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p323ud.f f9598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final p323ud.b f9599h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f9600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<I, InterfaceC1174m> f9601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.i f9602c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f9596e = {D.h(new kotlin.jvm.internal.x(D.b(g.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9595d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p323ud.c f9597f = Sc.p.f8283A;

    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p323ud.b a() {
            return g.f9599h;
        }

        private a() {
        }
    }

    static {
        p323ud.d dVar = Sc.p.a.f8364d;
        p323ud.f fVarI = dVar.i();
        kotlin.jvm.internal.l.f(fVarI, "shortName(...)");
        f9598g = fVarI;
        ud.b.a aVar = p323ud.b.f47541d;
        p323ud.c cVarL = dVar.l();
        kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
        f9599h = aVar.c(cVarL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(Ld.n storageManager, I moduleDescriptor, Function1<? super I, ? extends InterfaceC1174m> computeContainingDeclaration) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.g(computeContainingDeclaration, "computeContainingDeclaration");
        this.f9600a = moduleDescriptor;
        this.f9601b = computeContainingDeclaration;
        this.f9602c = storageManager.f(new e(this, storageManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sc.c d(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        List<O> listH = module.W(f9597f).H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof Sc.c) {
                arrayList.add(obj);
            }
        }
        return (Sc.c) C3181o.g0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1243k h(g gVar, Ld.n nVar) {
        C1243k c1243k = new C1243k(gVar.f9601b.invoke(gVar.f9600a), f9598g, F.ABSTRACT, EnumC1167f.INTERFACE, C3181o.e(gVar.f9600a.q().i()), i0.f10124a, false, nVar);
        c1243k.K0(new Uc.a(nVar, c1243k), Q.d(), null);
        return c1243k;
    }

    private final C1243k i() {
        return (C1243k) Ld.m.a(this.f9602c, this, f9596e[0]);
    }

    @Override // Xc.b
    public Collection<InterfaceC1166e> a(p323ud.c packageFqName) {
        kotlin.jvm.internal.l.g(packageFqName, "packageFqName");
        return kotlin.jvm.internal.l.c(packageFqName, f9597f) ? Q.c(i()) : Q.d();
    }

    @Override // Xc.b
    public InterfaceC1166e b(p323ud.b classId) {
        kotlin.jvm.internal.l.g(classId, "classId");
        if (kotlin.jvm.internal.l.c(classId, f9599h)) {
            return i();
        }
        return null;
    }

    @Override // Xc.b
    public boolean c(p323ud.c packageFqName, p323ud.f name) {
        kotlin.jvm.internal.l.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.l.g(name, "name");
        return kotlin.jvm.internal.l.c(name, f9598g) && kotlin.jvm.internal.l.c(packageFqName, f9597f);
    }

    public /* synthetic */ g(Ld.n nVar, I i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, i10, (i11 & 4) != 0 ? f.f9594q : function1);
    }
}
