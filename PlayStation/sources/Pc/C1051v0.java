package Pc;

import Vc.InterfaceC1173l;
import Vc.InterfaceC1186z;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.C2925i;
import p033bd.C1771f;
import p277rc.C3181o;

/* JADX INFO: renamed from: Pc.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KPackageImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001/B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\f\u0012\b\u0012\u00060!R\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"LPc/v0;", "LPc/d0;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lud/f;", "name", "", "LVc/a0;", "K", "(Lud/f;)Ljava/util/Collection;", "LVc/z;", "G", "", "index", "H", "(I)LVc/a0;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "w", "Ljava/lang/Class;", "e", "()Ljava/lang/Class;", "Lkotlin/Lazy;", "LPc/v0$a;", "x", "Lkotlin/Lazy;", "data", "J", "methodOwner", "LVc/l;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "LFd/k;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1051v0 extends AbstractC1016d0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Class<?> jClass;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Lazy<a> data;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Pc.v0$a */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR%\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LPc/v0$a;", "LPc/d0$b;", "LPc/d0;", "<init>", "(LPc/v0;)V", "Lad/f;", "d", "LPc/a1$a;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass", "LFd/k;", "e", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "Ljava/lang/Class;", "f", "Lkotlin/Lazy;", "k", "()Ljava/lang/Class;", "multifileFacade", "Lqc/s;", "Ltd/f;", "Lpd/l;", "Ltd/e;", "g", "j", "()Lqc/s;", "metadata", "", "LPc/A;", "h", "getMembers", "()Ljava/util/Collection;", "members", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class a extends AbstractC1016d0.b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f7421j = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "members", "getMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final a1.a kotlinClass;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final a1.a scope;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Lazy multifileFacade;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final Lazy metadata;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final a1.a members;

        public a() {
            super();
            this.kotlinClass = a1.b(new C1042q0(C1051v0.this));
            this.scope = a1.b(new C1043r0(this));
            p262qc.k kVar = p262qc.k.PUBLICATION;
            this.multifileFacade = p262qc.h.b(kVar, new C1045s0(this, C1051v0.this));
            this.metadata = p262qc.h.b(kVar, new C1047t0(this));
            this.members = a1.b(new C1049u0(C1051v0.this, this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final p016ad.f i() {
            return (p016ad.f) this.kotlinClass.b(this, f7421j[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p016ad.f m(C1051v0 c1051v0) {
            return p016ad.f.f13401c.a(c1051v0.e());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection n(C1051v0 c1051v0, a aVar) {
            return c1051v0.I(aVar.l(), AbstractC1016d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p262qc.s o(a aVar) {
            p233od.a aVarA;
            p016ad.f fVarI = aVar.i();
            if (fVarI == null || (aVarA = fVarI.a()) == null) {
                return null;
            }
            String[] strArrA = aVarA.a();
            String[] strArrG = aVarA.g();
            if (strArrA == null || strArrG == null) {
                return null;
            }
            p262qc.n<p308td.f, p248pd.l> nVarM = p308td.i.m(strArrA, strArrG);
            return new p262qc.s(nVarM.a(), nVarM.b(), aVarA.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Class p(a aVar, C1051v0 c1051v0) {
            p233od.a aVarA;
            p016ad.f fVarI = aVar.i();
            String strE = (fVarI == null || (aVarA = fVarI.a()) == null) ? null : aVarA.e();
            if (strE == null || strE.length() <= 0) {
                return null;
            }
            return c1051v0.e().getClassLoader().loadClass(Zd.l.A(strE, '/', '.', false, 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Fd.k q(a aVar) {
            p016ad.f fVarI = aVar.i();
            return fVarI != null ? aVar.b().c().a(fVarI) : Fd.k.b.f2600b;
        }

        public final p262qc.s<p308td.f, p248pd.l, p308td.e> j() {
            return (p262qc.s) this.metadata.getValue();
        }

        public final Class<?> k() {
            return (Class) this.multifileFacade.getValue();
        }

        public final Fd.k l() {
            T tB = this.scope.b(this, f7421j[1]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Fd.k) tB;
        }
    }

    /* JADX INFO: renamed from: Pc.v0$b */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends C2925i implements Fc.o<Id.K, p248pd.n, Vc.a0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f7428q = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(Id.K.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Vc.a0 invoke(Id.K p10, p248pd.n p11) {
            kotlin.jvm.internal.l.g(p10, "p0");
            kotlin.jvm.internal.l.g(p11, "p1");
            return p10.u(p11);
        }
    }

    public C1051v0(Class<?> jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.jClass = jClass;
        this.data = p262qc.h.b(p262qc.k.PUBLICATION, new C1040p0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a R(C1051v0 c1051v0) {
        return c1051v0.new a();
    }

    private final Fd.k S() {
        return this.data.getValue().l();
    }

    @Override // Pc.AbstractC1016d0
    public Collection<InterfaceC1173l> F() {
        return C3181o.l();
    }

    @Override // Pc.AbstractC1016d0
    public Collection<InterfaceC1186z> G(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return S().a(name, p065dd.d.FROM_REFLECTION);
    }

    @Override // Pc.AbstractC1016d0
    public Vc.a0 H(int index) {
        p262qc.s<p308td.f, p248pd.l, p308td.e> sVarJ = this.data.getValue().j();
        if (sVarJ == null) {
            return null;
        }
        p308td.f fVarA = sVarJ.a();
        p248pd.l lVarB = sVarJ.b();
        p308td.e eVarC = sVarJ.c();
        wd.i.f<p248pd.l, List<p248pd.n>> packageLocalVariable = p293sd.a.f46297n;
        kotlin.jvm.internal.l.f(packageLocalVariable, "packageLocalVariable");
        p248pd.n nVar = (p248pd.n) p278rd.e.b(lVarB, packageLocalVariable, index);
        if (nVar == null) {
            return null;
        }
        Class<?> clsE = e();
        p248pd.t tVarX = lVarB.X();
        kotlin.jvm.internal.l.f(tVarX, "getTypeTable(...)");
        return (Vc.a0) j1.h(clsE, nVar, fVarA, new p278rd.g(tVarX), eVarC, b.f7428q);
    }

    @Override // Pc.AbstractC1016d0
    protected Class<?> J() {
        Class<?> clsK = this.data.getValue().k();
        return clsK == null ? e() : clsK;
    }

    @Override // Pc.AbstractC1016d0
    public Collection<Vc.a0> K(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return S().c(name, p065dd.d.FROM_REFLECTION);
    }

    @Override // kotlin.jvm.internal.InterfaceC2920d
    public Class<?> e() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof C1051v0) && kotlin.jvm.internal.l.c(e(), ((C1051v0) other).e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return "file class " + C1771f.e(e()).a();
    }
}
