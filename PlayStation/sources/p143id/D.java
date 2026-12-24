package p143id;

import Dd.d;
import Ld.i;
import Ld.m;
import Mc.l;
import Vc.InterfaceC1166e;
import Vc.i0;
import Wc.h;
import Yc.H;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.x;
import p128hd.k;
import p188ld.g;
import p188ld.u;
import p218nd.w;
import p218nd.y;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p308td.e;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends H {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f37114H = {kotlin.jvm.internal.D.h(new x(kotlin.jvm.internal.D.b(D.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), kotlin.jvm.internal.D.h(new x(kotlin.jvm.internal.D.b(D.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final k f37115A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final e f37116B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final i f37117C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final C2822f f37118D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final i<List<c>> f37119E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final h f37120F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final i f37121G;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final u f37122z;

    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37123a;

        static {
            int[] iArr = new int[p233od.a.EnumC0474a.values().length];
            try {
                iArr[p233od.a.EnumC0474a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p233od.a.EnumC0474a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37123a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(k outerContext, u jPackage) {
        super(outerContext.d(), jPackage.d());
        kotlin.jvm.internal.l.g(outerContext, "outerContext");
        kotlin.jvm.internal.l.g(jPackage, "jPackage");
        this.f37122z = jPackage;
        k kVarF = p128hd.c.f(outerContext, this, null, 0, 6, null);
        this.f37115A = kVarF;
        this.f37116B = Wd.c.a(outerContext.a().b().f().g());
        this.f37117C = kVarF.e().f(new A(this));
        this.f37118D = new C2822f(kVarF, jPackage, this);
        this.f37119E = kVarF.e().g(new B(this), C3181o.l());
        this.f37120F = kVarF.a().i().b() ? h.f10353d.b() : p128hd.h.a(kVarF, jPackage);
        this.f37121G = kVarF.e().f(new C(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map M0(D d10) {
        p218nd.D dO = d10.f37115A.a().o();
        String strB = d10.d().b();
        kotlin.jvm.internal.l.f(strB, "asString(...)");
        List<String> listA = dO.a(strB);
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            b.a aVar = b.f47541d;
            c cVarE = d.d(str).e();
            kotlin.jvm.internal.l.f(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            p218nd.x xVarB = w.b(d10.f37115A.a().j(), aVar.c(cVarE), d10.f37116B);
            n nVarA = xVarB != null ? t.a(str, xVarB) : null;
            if (nVarA != null) {
                arrayList.add(nVarA);
            }
        }
        return I.s(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap R0(D d10) {
        HashMap map = new HashMap();
        for (Map.Entry<String, p218nd.x> entry : d10.O0().entrySet()) {
            String key = entry.getKey();
            p218nd.x value = entry.getValue();
            d dVarD = d.d(key);
            kotlin.jvm.internal.l.f(dVarD, "byInternalName(...)");
            p233od.a aVarA = value.a();
            int i10 = a.f37123a[aVarA.c().ordinal()];
            if (i10 == 1) {
                String strE = aVarA.e();
                if (strE != null) {
                    map.put(dVarD, d.d(strE));
                }
            } else if (i10 == 2) {
                map.put(dVarD, dVarD);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List S0(D d10) {
        Collection<u> collectionA = d10.f37122z.A();
        ArrayList arrayList = new ArrayList(C3181o.w(collectionA, 10));
        Iterator<T> it = collectionA.iterator();
        while (it.hasNext()) {
            arrayList.add(((u) it.next()).d());
        }
        return arrayList;
    }

    public final InterfaceC1166e N0(g jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        return this.f37118D.i().k0(jClass);
    }

    public final Map<String, p218nd.x> O0() {
        return (Map) m.a(this.f37117C, this, f37114H[0]);
    }

    @Override // Vc.O
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public C2822f r() {
        return this.f37118D;
    }

    public final List<c> Q0() {
        return this.f37119E.invoke();
    }

    @Override // Wc.b, Wc.a
    public h getAnnotations() {
        return this.f37120F;
    }

    @Override // Yc.H, Yc.AbstractC1246n, Vc.InterfaceC1177p
    public i0 j() {
        return new y(this);
    }

    @Override // Yc.H, Yc.AbstractC1245m
    public String toString() {
        return "Lazy Java package fragment: " + d() + " of module " + this.f37115A.a().m();
    }
}
