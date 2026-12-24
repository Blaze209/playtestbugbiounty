package p143id;

import Fd.d;
import Ld.h;
import Ld.j;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p081ed.InterfaceC2156u;
import p128hd.k;
import p188ld.D;
import p188ld.g;
import p188ld.u;
import p218nd.v;
import p218nd.w;
import p218nd.x;
import p277rc.C3181o;
import p277rc.Q;
import p308td.e;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: LazyJavaPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends b0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final u f37128n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final D f37129o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j<Set<String>> f37130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h<a, InterfaceC1166e> f37131q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f37132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f37133b;

        public a(f name, g gVar) {
            l.g(name, "name");
            this.f37132a = name;
            this.f37133b = gVar;
        }

        public final g a() {
            return this.f37133b;
        }

        public final f b() {
            return this.f37132a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && l.c(this.f37132a, ((a) obj).f37132a);
        }

        public int hashCode() {
            return this.f37132a.hashCode();
        }
    }

    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    private static abstract class b {

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final InterfaceC1166e f37134a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1166e descriptor) {
                super(null);
                l.g(descriptor, "descriptor");
                this.f37134a = descriptor;
            }

            public final InterfaceC1166e a() {
                return this.f37134a;
            }
        }

        /* JADX INFO: renamed from: id.G$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class C0420b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0420b f37135a = new C0420b();

            private C0420b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f37136a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(k c10, u jPackage, D ownerDescriptor) {
        super(c10);
        l.g(c10, "c");
        l.g(jPackage, "jPackage");
        l.g(ownerDescriptor, "ownerDescriptor");
        this.f37128n = jPackage;
        this.f37129o = ownerDescriptor;
        this.f37130p = c10.e().d(new E(c10, this));
        this.f37131q = c10.e().i(new F(this, c10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e i0(G g10, k kVar, a request) {
        l.g(request, "request");
        p323ud.b bVar = new p323ud.b(g10.R().d(), request.b());
        v.a aVarC = request.a() != null ? kVar.a().j().c(request.a(), g10.m0()) : kVar.a().j().a(bVar, g10.m0());
        x xVarA = aVarC != null ? aVarC.a() : null;
        p323ud.b bVarF = xVarA != null ? xVarA.f() : null;
        if (bVarF != null && (bVarF.j() || bVarF.i())) {
            return null;
        }
        b bVarP0 = g10.p0(xVarA);
        if (bVarP0 instanceof b.a) {
            return ((b.a) bVarP0).a();
        }
        if (bVarP0 instanceof b.c) {
            return null;
        }
        if (!(bVarP0 instanceof b.C0420b)) {
            throw new p262qc.l();
        }
        g gVarA = request.a();
        if (gVarA == null) {
            InterfaceC2156u interfaceC2156uD = kVar.a().d();
            v.a.C0464a c0464a = aVarC instanceof v.a.C0464a ? (v.a.C0464a) aVarC : null;
            gVarA = interfaceC2156uD.b(new InterfaceC2156u.a(bVar, c0464a != null ? c0464a.b() : null, null, 4, null));
        }
        g gVar = gVarA;
        if ((gVar != null ? gVar.J() : null) != D.BINARY) {
            c cVarD = gVar != null ? gVar.d() : null;
            if (cVarD == null || cVarD.d() || !l.c(cVarD.e(), g10.R().d())) {
                return null;
            }
            C2830n c2830n = new C2830n(kVar, g10.R(), gVar, null, 8, null);
            kVar.a().e().a(c2830n);
            return c2830n;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + gVar + "\nClassId: " + bVar + "\nfindKotlinClass(JavaClass) = " + w.a(kVar.a().j(), gVar, g10.m0()) + "\nfindKotlinClass(ClassId) = " + w.b(kVar.a().j(), bVar, g10.m0()) + '\n');
    }

    private final InterfaceC1166e j0(f fVar, g gVar) {
        if (!p323ud.h.f47561a.a(fVar)) {
            return null;
        }
        Set<String> setInvoke = this.f37130p.invoke();
        if (gVar != null || setInvoke == null || setInvoke.contains(fVar.d())) {
            return this.f37131q.invoke(new a(fVar, gVar));
        }
        return null;
    }

    private final e m0() {
        return Wd.c.a(L().a().b().f().g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o0(k kVar, G g10) {
        return kVar.a().d().c(g10.R().d());
    }

    private final b p0(x xVar) {
        if (xVar == null) {
            return b.C0420b.f37135a;
        }
        if (xVar.a().c() != p233od.a.EnumC0474a.CLASS) {
            return b.c.f37136a;
        }
        InterfaceC1166e interfaceC1166eN = L().a().b().n(xVar);
        return interfaceC1166eN != null ? new b.a(interfaceC1166eN) : b.C0420b.f37135a;
    }

    @Override // p143id.U
    protected void B(Collection<h0> result, f name) {
        l.g(result, "result");
        l.g(name, "name");
    }

    @Override // p143id.U
    protected Set<f> D(d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        return Q.d();
    }

    @Override // p143id.U, Fd.l, Fd.k
    public Collection<a0> c(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        return C3181o.l();
    }

    @Override // p143id.U, Fd.l, Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super f, Boolean> nameFilter) {
        l.g(kindFilter, "kindFilter");
        l.g(nameFilter, "nameFilter");
        d.a aVar = d.f2559c;
        if (!kindFilter.a(aVar.e() | aVar.c())) {
            return C3181o.l();
        }
        Collection<InterfaceC1174m> collectionInvoke = K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC1174m interfaceC1174m = (InterfaceC1174m) obj;
            if (interfaceC1174m instanceof InterfaceC1166e) {
                f name = ((InterfaceC1166e) interfaceC1174m).getName();
                l.f(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final InterfaceC1166e k0(g javaClass) {
        l.g(javaClass, "javaClass");
        return j0(javaClass.getName(), javaClass);
    }

    @Override // Fd.l, Fd.n
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e g(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        return j0(name, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public D R() {
        return this.f37129o;
    }

    @Override // p143id.U
    protected Set<f> v(d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        if (!kindFilter.a(d.f2559c.e())) {
            return Q.d();
        }
        Set<String> setInvoke = this.f37130p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(f.j((String) it.next()));
            }
            return hashSet;
        }
        u uVar = this.f37128n;
        if (function1 == null) {
            function1 = Wd.j.k();
        }
        Collection<g> collectionP = uVar.p(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (g gVar : collectionP) {
            f name = gVar.J() == D.SOURCE ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p143id.U
    protected Set<f> x(d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        return Q.d();
    }

    @Override // p143id.U
    protected InterfaceC2819c z() {
        return InterfaceC2819c.a.f37190a;
    }
}
