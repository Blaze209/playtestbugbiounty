package p218nd;

import Id.EnumC0752d;
import Id.InterfaceC0756h;
import Id.N;
import Vc.i0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p218nd.AbstractC3034e.a;
import p248pd.i;
import p248pd.n;
import p248pd.s;
import p248pd.u;
import p277rc.C3181o;
import p278rd.g;
import p308td.e;
import p323ud.f;
import p353wd.q;

/* JADX INFO: renamed from: nd.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3034e<A, S extends a<? extends A>> implements InterfaceC0756h<A> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f40956b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f40957a;

    /* JADX INFO: renamed from: nd.e$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class a<A> {
        public abstract Map<A, List<A>> a();
    }

    /* JADX INFO: renamed from: nd.e$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(N container, boolean z10, boolean z11, Boolean bool, boolean z12, v kotlinClassFinder, e jvmMetadataVersion) {
            N.a aVarH;
            l.g(container, "container");
            l.g(kotlinClassFinder, "kotlinClassFinder");
            l.g(jvmMetadataVersion, "jvmMetadataVersion");
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof N.a) {
                    N.a aVar = (N.a) container;
                    if (aVar.g() == p248pd.c.EnumC0491c.INTERFACE) {
                        p323ud.b bVarE = aVar.e();
                        f fVarJ = f.j("DefaultImpls");
                        l.f(fVarJ, "identifier(...)");
                        return w.b(kotlinClassFinder, bVarE.d(fVarJ), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof N.b)) {
                    i0 i0VarC = container.c();
                    r rVar = i0VarC instanceof r ? (r) i0VarC : null;
                    Dd.d dVarF = rVar != null ? rVar.f() : null;
                    if (dVarF != null) {
                        ud.b.a aVar2 = p323ud.b.f47541d;
                        String strF = dVarF.f();
                        l.f(strF, "getInternalName(...)");
                        return w.b(kotlinClassFinder, aVar2.c(new p323ud.c(Zd.l.A(strF, '/', '.', false, 4, null))), jvmMetadataVersion);
                    }
                }
            }
            if (z11 && (container instanceof N.a)) {
                N.a aVar3 = (N.a) container;
                if (aVar3.g() == p248pd.c.EnumC0491c.COMPANION_OBJECT && (aVarH = aVar3.h()) != null && (aVarH.g() == p248pd.c.EnumC0491c.CLASS || aVarH.g() == p248pd.c.EnumC0491c.ENUM_CLASS || (z12 && (aVarH.g() == p248pd.c.EnumC0491c.INTERFACE || aVarH.g() == p248pd.c.EnumC0491c.ANNOTATION_CLASS)))) {
                    i0 i0VarC2 = aVarH.c();
                    z zVar = i0VarC2 instanceof z ? (z) i0VarC2 : null;
                    if (zVar != null) {
                        return zVar.d();
                    }
                    return null;
                }
            }
            if (!(container instanceof N.b) || !(container.c() instanceof r)) {
                return null;
            }
            i0 i0VarC3 = container.c();
            l.e(i0VarC3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            r rVar2 = (r) i0VarC3;
            x xVarG = rVar2.g();
            return xVarG == null ? w.b(kotlinClassFinder, rVar2.d(), jvmMetadataVersion) : xVarG;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: nd.e$c */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    private enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f40962x = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: nd.e$d */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40963a;

        static {
            int[] iArr = new int[EnumC0752d.values().length];
            try {
                iArr[EnumC0752d.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0752d.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0752d.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40963a = iArr;
        }
    }

    public AbstractC3034e(v kotlinClassFinder) {
        l.g(kotlinClassFinder, "kotlinClassFinder");
        this.f40957a = kotlinClassFinder;
    }

    private final x A(N.a aVar) {
        i0 i0VarC = aVar.c();
        z zVar = i0VarC instanceof z ? (z) i0VarC : null;
        if (zVar != null) {
            return zVar.d();
        }
        return null;
    }

    private final int m(N n10, q qVar) {
        if (qVar instanceof i) {
            if (!p278rd.f.g((i) qVar)) {
                return 0;
            }
        } else if (qVar instanceof n) {
            if (!p278rd.f.h((n) qVar)) {
                return 0;
            }
        } else {
            if (!(qVar instanceof p248pd.d)) {
                throw new UnsupportedOperationException("Unsupported message: " + qVar.getClass());
            }
            l.e(n10, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            N.a aVar = (N.a) n10;
            if (aVar.g() == p248pd.c.EnumC0491c.ENUM_CLASS) {
                return 2;
            }
            if (!aVar.i()) {
                return 0;
            }
        }
        return 1;
    }

    private final List<A> n(N n10, A a10, boolean z10, boolean z11, Boolean bool, boolean z12) {
        x xVarP = p(n10, f40956b.a(n10, z10, z11, bool, z12, this.f40957a, u()));
        if (xVarP == null) {
            return C3181o.l();
        }
        List<A> list = q(xVarP).a().get(a10);
        return list == null ? C3181o.l() : list;
    }

    static /* synthetic */ List o(AbstractC3034e abstractC3034e, N n10, A a10, boolean z10, boolean z11, Boolean bool, boolean z12, int i10, Object obj) {
        if (obj == null) {
            return abstractC3034e.n(n10, a10, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? false : z12);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    public static /* synthetic */ A t(AbstractC3034e abstractC3034e, q qVar, p278rd.c cVar, g gVar, EnumC0752d enumC0752d, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return abstractC3034e.s(qVar, cVar, gVar, enumC0752d, z10);
    }

    private final List<A> z(N n10, n nVar, c cVar) {
        Boolean boolD = p278rd.b.f45811B.d(nVar.c0());
        l.f(boolD, "get(...)");
        boolD.booleanValue();
        boolean zF = p308td.i.f(nVar);
        if (cVar == c.PROPERTY) {
            A aB = C3035f.b(nVar, n10.b(), n10.d(), false, true, false, 40, null);
            return aB == null ? C3181o.l() : o(this, n10, aB, true, false, boolD, zF, 8, null);
        }
        A aB2 = C3035f.b(nVar, n10.b(), n10.d(), true, false, false, 48, null);
        if (aB2 == null) {
            return C3181o.l();
        }
        return Zd.l.M(aB2.a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? C3181o.l() : n(n10, aB2, true, true, boolD, zF);
    }

    @Override // Id.InterfaceC0756h
    public List<A> a(s proto, p278rd.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        Object objW = proto.w(p293sd.a.f46291h);
        l.f(objW, "getExtension(...)");
        Iterable<p248pd.b> iterable = (Iterable) objW;
        ArrayList arrayList = new ArrayList(C3181o.w(iterable, 10));
        for (p248pd.b bVar : iterable) {
            l.d(bVar);
            arrayList.add(i(bVar, nameResolver));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> b(N container, n proto) {
        l.g(container, "container");
        l.g(proto, "proto");
        return z(container, proto, c.BACKING_FIELD);
    }

    @Override // Id.InterfaceC0756h
    public List<A> c(N container, n proto) {
        l.g(container, "container");
        l.g(proto, "proto");
        return z(container, proto, c.DELEGATE_FIELD);
    }

    @Override // Id.InterfaceC0756h
    public List<A> e(N container, q proto, EnumC0752d kind) {
        l.g(container, "container");
        l.g(proto, "proto");
        l.g(kind, "kind");
        if (kind == EnumC0752d.PROPERTY) {
            return z(container, (n) proto, c.PROPERTY);
        }
        A aT = t(this, proto, container.b(), container.d(), kind, false, 16, null);
        return aT == null ? C3181o.l() : o(this, container, aT, false, false, null, false, 60, null);
    }

    @Override // Id.InterfaceC0756h
    public List<A> f(N container, q callableProto, EnumC0752d kind, int i10, u proto) {
        l.g(container, "container");
        l.g(callableProto, "callableProto");
        l.g(kind, "kind");
        l.g(proto, "proto");
        A aT = t(this, callableProto, container.b(), container.d(), kind, false, 16, null);
        if (aT == null) {
            return C3181o.l();
        }
        return o(this, container, A.f40916b.e(aT, i10 + m(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // Id.InterfaceC0756h
    public List<A> g(p248pd.q proto, p278rd.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        Object objW = proto.w(p293sd.a.f46289f);
        l.f(objW, "getExtension(...)");
        Iterable<p248pd.b> iterable = (Iterable) objW;
        ArrayList arrayList = new ArrayList(C3181o.w(iterable, 10));
        for (p248pd.b bVar : iterable) {
            l.d(bVar);
            arrayList.add(i(bVar, nameResolver));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> h(N container, q proto, EnumC0752d kind) {
        l.g(container, "container");
        l.g(proto, "proto");
        l.g(kind, "kind");
        A aT = t(this, proto, container.b(), container.d(), kind, false, 16, null);
        return aT != null ? o(this, container, A.f40916b.e(aT, 0), false, false, null, false, 60, null) : C3181o.l();
    }

    @Override // Id.InterfaceC0756h
    public abstract A i(p248pd.b bVar, p278rd.c cVar);

    @Override // Id.InterfaceC0756h
    public List<A> k(N.a container) {
        l.g(container, "container");
        x xVarA = A(container);
        if (xVarA != null) {
            ArrayList arrayList = new ArrayList(1);
            xVarA.d(new C0460e(this, arrayList), r(xVarA));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.a()).toString());
    }

    @Override // Id.InterfaceC0756h
    public List<A> l(N container, p248pd.g proto) {
        l.g(container, "container");
        l.g(proto, "proto");
        return o(this, container, A.f40916b.a(container.b().getString(proto.H()), p308td.b.b(((N.a) container).e().b())), false, false, null, false, 60, null);
    }

    protected final x p(N container, x xVar) {
        l.g(container, "container");
        if (xVar != null) {
            return xVar;
        }
        if (container instanceof N.a) {
            return A((N.a) container);
        }
        return null;
    }

    protected abstract S q(x xVar);

    protected byte[] r(x kotlinClass) {
        l.g(kotlinClass, "kotlinClass");
        return null;
    }

    protected final A s(q proto, p278rd.c nameResolver, g typeTable, EnumC0752d kind, boolean z10) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        l.g(kind, "kind");
        if (proto instanceof p248pd.d) {
            A.a aVar = A.f40916b;
            td.d.b bVarB = p308td.i.f46878a.b((p248pd.d) proto, nameResolver, typeTable);
            if (bVarB == null) {
                return null;
            }
            return aVar.b(bVarB);
        }
        if (proto instanceof i) {
            A.a aVar2 = A.f40916b;
            td.d.b bVarE = p308td.i.f46878a.e((i) proto, nameResolver, typeTable);
            if (bVarE == null) {
                return null;
            }
            return aVar2.b(bVarE);
        }
        if (!(proto instanceof n)) {
            return null;
        }
        wd.i.f<n, sd.a.d> propertySignature = p293sd.a.f46287d;
        l.f(propertySignature, "propertySignature");
        sd.a.d dVar = (sd.a.d) p278rd.e.a((wd.i.d) proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        int i10 = d.f40963a[kind.ordinal()];
        if (i10 == 1) {
            if (!dVar.I()) {
                return null;
            }
            A.a aVar3 = A.f40916b;
            sd.a.c cVarD = dVar.D();
            l.f(cVarD, "getGetter(...)");
            return aVar3.c(nameResolver, cVarD);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            return C3035f.a((n) proto, nameResolver, typeTable, true, true, z10);
        }
        if (!dVar.J()) {
            return null;
        }
        A.a aVar4 = A.f40916b;
        sd.a.c cVarE = dVar.E();
        l.f(cVarE, "getSetter(...)");
        return aVar4.c(nameResolver, cVarE);
    }

    public abstract e u();

    protected final v v() {
        return this.f40957a;
    }

    protected final boolean w(p323ud.b classId) {
        x xVarB;
        l.g(classId, "classId");
        return classId.e() != null && l.c(classId.h().d(), "Container") && (xVarB = w.b(this.f40957a, classId, u())) != null && Rc.a.f7849a.c(xVarB);
    }

    protected abstract x.a x(p323ud.b bVar, i0 i0Var, List<A> list);

    protected final x.a y(p323ud.b annotationClassId, i0 source, List<A> result) {
        l.g(annotationClassId, "annotationClassId");
        l.g(source, "source");
        l.g(result, "result");
        if (Rc.a.f7849a.b().contains(annotationClassId)) {
            return null;
        }
        return x(annotationClassId, source, result);
    }

    /* JADX INFO: renamed from: nd.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class C0460e implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3034e<A, S> f40964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<A> f40965b;

        C0460e(AbstractC3034e<A, S> abstractC3034e, ArrayList<A> arrayList) {
            this.f40964a = abstractC3034e;
            this.f40965b = arrayList;
        }

        @Override // nd.x.c
        public x.a c(p323ud.b classId, i0 source) {
            l.g(classId, "classId");
            l.g(source, "source");
            return this.f40964a.y(classId, source, this.f40965b);
        }

        @Override // nd.x.c
        public void a() {
        }
    }
}
