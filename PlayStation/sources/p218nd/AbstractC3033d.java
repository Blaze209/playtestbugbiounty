package p218nd;

import Fc.o;
import Id.EnumC0752d;
import Id.InterfaceC0753e;
import Id.N;
import Ld.g;
import Ld.n;
import Md.U;
import Sc.t;
import Vc.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p278rd.b;
import p308td.i;
import p323ud.f;

/* JADX INFO: renamed from: nd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3033d<A, C> extends AbstractC3034e<A, C3036g<? extends A, ? extends C>> implements InterfaceC0753e<A, C> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g<x, C3036g<A, C>> f40946c;

    /* JADX INFO: renamed from: nd.d$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class a implements x.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3033d<A, C> f40947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap<A, List<A>> f40948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f40949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ HashMap<A, C> f40950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HashMap<A, C> f40951e;

        /* JADX INFO: renamed from: nd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public final class C0459a extends b implements x.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f40952d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0459a(a aVar, A signature) {
                super(aVar, signature);
                l.g(signature, "signature");
                this.f40952d = aVar;
            }

            @Override // nd.x.e
            public x.a b(int i10, p323ud.b classId, i0 source) {
                l.g(classId, "classId");
                l.g(source, "source");
                A aE = A.f40916b.e(d(), i10);
                List<A> arrayList = this.f40952d.f40948b.get(aE);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f40952d.f40948b.put(aE, arrayList);
                }
                return this.f40952d.f40947a.y(classId, source, arrayList);
            }
        }

        /* JADX INFO: renamed from: nd.d$a$b */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public class b implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final A f40953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ArrayList<A> f40954b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f40955c;

            public b(a aVar, A signature) {
                l.g(signature, "signature");
                this.f40955c = aVar;
                this.f40953a = signature;
                this.f40954b = new ArrayList<>();
            }

            @Override // nd.x.c
            public void a() {
                if (this.f40954b.isEmpty()) {
                    return;
                }
                this.f40955c.f40948b.put(this.f40953a, this.f40954b);
            }

            @Override // nd.x.c
            public x.a c(p323ud.b classId, i0 source) {
                l.g(classId, "classId");
                l.g(source, "source");
                return this.f40955c.f40947a.y(classId, source, this.f40954b);
            }

            protected final A d() {
                return this.f40953a;
            }
        }

        a(AbstractC3033d<A, C> abstractC3033d, HashMap<A, List<A>> map, x xVar, HashMap<A, C> map2, HashMap<A, C> map3) {
            this.f40947a = abstractC3033d;
            this.f40948b = map;
            this.f40949c = xVar;
            this.f40950d = map2;
            this.f40951e = map3;
        }

        @Override // nd.x.d
        public x.e a(f name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            A.a aVar = A.f40916b;
            String strD = name.d();
            l.f(strD, "asString(...)");
            return new C0459a(this, aVar.d(strD, desc));
        }

        @Override // nd.x.d
        public x.c b(f name, String desc, Object obj) {
            C cI;
            l.g(name, "name");
            l.g(desc, "desc");
            A.a aVar = A.f40916b;
            String strD = name.d();
            l.f(strD, "asString(...)");
            A a10 = aVar.a(strD, desc);
            if (obj != null && (cI = this.f40947a.I(desc, obj)) != null) {
                this.f40951e.put(a10, cI);
            }
            return new b(this, a10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3033d(n storageManager, v kotlinClassFinder) {
        super(kotlinClassFinder);
        l.g(storageManager, "storageManager");
        l.g(kotlinClassFinder, "kotlinClassFinder");
        this.f40946c = storageManager.h(new C3030a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G(C3036g loadConstantFromProperty, A it) {
        l.g(loadConstantFromProperty, "$this$loadConstantFromProperty");
        l.g(it, "it");
        return loadConstantFromProperty.b().get(it);
    }

    private final C3036g<A, C> H(x xVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        xVar.c(new a(this, map, xVar, map3, map2), r(xVar));
        return new C3036g<>(map, map2, map3);
    }

    private final C J(N n10, p248pd.n nVar, EnumC0752d enumC0752d, U u10, o<? super C3036g<? extends A, ? extends C>, ? super A, ? extends C> oVar) {
        C cInvoke;
        x xVarP = p(n10, AbstractC3034e.f40956b.a(n10, true, true, b.f45811B.d(nVar.c0()), i.f(nVar), v(), u()));
        if (xVarP == null) {
            return null;
        }
        A aS = s(nVar, n10.b(), n10.d(), enumC0752d, xVarP.a().d().d(n.f40998b.a()));
        if (aS == null || (cInvoke = oVar.invoke(this.f40946c.invoke(xVarP), aS)) == null) {
            return null;
        }
        return t.d(u10) ? M(cInvoke) : cInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K(C3036g loadConstantFromProperty, A it) {
        l.g(loadConstantFromProperty, "$this$loadConstantFromProperty");
        l.g(it, "it");
        return loadConstantFromProperty.c().get(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3036g L(AbstractC3033d abstractC3033d, x kotlinClass) {
        l.g(kotlinClass, "kotlinClass");
        return abstractC3033d.H(kotlinClass);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p218nd.AbstractC3034e
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C3036g<A, C> q(x binaryClass) {
        l.g(binaryClass, "binaryClass");
        return this.f40946c.invoke(binaryClass);
    }

    protected final boolean F(p323ud.b annotationClassId, Map<f, ? extends Ad.g<?>> arguments) {
        l.g(annotationClassId, "annotationClassId");
        l.g(arguments, "arguments");
        if (!l.c(annotationClassId, Rc.a.f7849a.a())) {
            return false;
        }
        Ad.g<?> gVar = arguments.get(f.j("value"));
        Ad.t tVar = gVar instanceof Ad.t ? (Ad.t) gVar : null;
        if (tVar == null) {
            return false;
        }
        Ad.t.b bVarB = tVar.b();
        Ad.t.b.C0007b c0007b = bVarB instanceof Ad.t.b.C0007b ? (Ad.t.b.C0007b) bVarB : null;
        if (c0007b == null) {
            return false;
        }
        return w(c0007b.b());
    }

    protected abstract C I(String str, Object obj);

    protected abstract C M(C c10);

    @Override // Id.InterfaceC0753e
    public C d(N container, p248pd.n proto, U expectedType) {
        l.g(container, "container");
        l.g(proto, "proto");
        l.g(expectedType, "expectedType");
        return J(container, proto, EnumC0752d.PROPERTY_GETTER, expectedType, C3031b.f40944q);
    }

    @Override // Id.InterfaceC0753e
    public C j(N container, p248pd.n proto, U expectedType) {
        l.g(container, "container");
        l.g(proto, "proto");
        l.g(expectedType, "expectedType");
        return J(container, proto, EnumC0752d.PROPERTY, expectedType, C3032c.f40945q);
    }
}
