package p143id;

import Ad.C0654a;
import Ad.v;
import Ld.i;
import Ld.j;
import Mc.l;
import Md.AbstractC0880f0;
import Md.L0;
import Md.Q0;
import Md.U;
import Md.Y;
import Uc.d;
import Vc.C1185y;
import Vc.InterfaceC1166e;
import Vc.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.x;
import p081ed.I;
import p113gd.g;
import p128hd.k;
import p173kd.a;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2970b;
import p188ld.InterfaceC2971c;
import p188ld.e;
import p188ld.h;
import p188ld.m;
import p188ld.o;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p323ud.b;
import p323ud.c;
import p323ud.f;

/* JADX INFO: renamed from: id.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2826j implements g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f37202i = {D.h(new x(D.b(C2826j.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), D.h(new x(D.b(C2826j.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), D.h(new x(D.b(C2826j.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f37203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2969a f37204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f37205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f37206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f37207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f37208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f37209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f37210h;

    public C2826j(k c10, InterfaceC2969a javaAnnotation, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(javaAnnotation, "javaAnnotation");
        this.f37203a = c10;
        this.f37204b = javaAnnotation;
        this.f37205c = c10.e().d(new C2823g(this));
        this.f37206d = c10.e().f(new C2824h(this));
        this.f37207e = c10.a().t().a(javaAnnotation);
        this.f37208f = c10.e().f(new C2825i(this));
        this.f37209g = javaAnnotation.g();
        this.f37210h = javaAnnotation.v() || z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(C2826j c2826j) {
        Collection<InterfaceC2970b> collectionB = c2826j.f37204b.b();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC2970b interfaceC2970b : collectionB) {
            f name = interfaceC2970b.getName();
            if (name == null) {
                name = I.f32129c;
            }
            Ad.g<?> gVarN = c2826j.n(interfaceC2970b);
            n nVarA = gVarN != null ? t.a(name, gVarN) : null;
            if (nVarA != null) {
                arrayList.add(nVarA);
            }
        }
        return p277rc.I.s(arrayList);
    }

    private final InterfaceC1166e h(c cVar) {
        return C1185y.d(this.f37203a.d(), b.f47541d.c(cVar), this.f37203a.a().b().f().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c i(C2826j c2826j) {
        b bVarF = c2826j.f37204b.f();
        if (bVarF != null) {
            return bVarF.a();
        }
        return null;
    }

    private final Ad.g<?> n(InterfaceC2970b interfaceC2970b) {
        if (interfaceC2970b instanceof o) {
            return Ad.i.f(Ad.i.f557a, ((o) interfaceC2970b).getValue(), null, 2, null);
        }
        if (interfaceC2970b instanceof m) {
            m mVar = (m) interfaceC2970b;
            return q(mVar.b(), mVar.d());
        }
        if (!(interfaceC2970b instanceof e)) {
            if (interfaceC2970b instanceof InterfaceC2971c) {
                return o(((InterfaceC2971c) interfaceC2970b).a());
            }
            if (interfaceC2970b instanceof h) {
                return r(((h) interfaceC2970b).c());
            }
            return null;
        }
        e eVar = (e) interfaceC2970b;
        f name = eVar.getName();
        if (name == null) {
            name = I.f32129c;
        }
        kotlin.jvm.internal.l.d(name);
        return p(name, eVar.e());
    }

    private final Ad.g<?> o(InterfaceC2969a interfaceC2969a) {
        return new C0654a(new C2826j(this.f37203a, interfaceC2969a, false, 4, null));
    }

    private final Ad.g<?> p(f fVar, List<? extends InterfaceC2970b> list) {
        U uL;
        if (Y.a(getType())) {
            return null;
        }
        InterfaceC1166e interfaceC1166eL = Cd.e.l(this);
        kotlin.jvm.internal.l.d(interfaceC1166eL);
        u0 u0VarB = p097fd.a.b(fVar, interfaceC1166eL);
        if (u0VarB == null || (uL = u0VarB.getType()) == null) {
            uL = this.f37203a.a().m().q().l(Q0.INVARIANT, Od.l.d(Od.k.f6783X0, new String[0]));
            kotlin.jvm.internal.l.f(uL, "getArrayType(...)");
        }
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Ad.g<?> gVarN = n((InterfaceC2970b) it.next());
            if (gVarN == null) {
                gVarN = new v();
            }
            arrayList.add(gVarN);
        }
        return Ad.i.f557a.b(arrayList, uL);
    }

    private final Ad.g<?> q(b bVar, f fVar) {
        if (bVar == null || fVar == null) {
            return null;
        }
        return new Ad.k(bVar, fVar);
    }

    private final Ad.g<?> r(p188ld.x xVar) {
        return Ad.t.f578b.a(this.f37203a.g().p(xVar, p158jd.b.b(L0.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 s(C2826j c2826j) {
        c cVarD = c2826j.d();
        if (cVarD == null) {
            return Od.l.d(Od.k.f6785Y0, c2826j.f37204b.toString());
        }
        InterfaceC1166e interfaceC1166eF = d.f(d.f9591a, cVarD, c2826j.f37203a.d().q(), null, 4, null);
        if (interfaceC1166eF == null) {
            p188ld.g gVarZ = c2826j.f37204b.z();
            interfaceC1166eF = gVarZ != null ? c2826j.f37203a.a().n().a(gVarZ) : null;
            if (interfaceC1166eF == null) {
                interfaceC1166eF = c2826j.h(cVarD);
            }
        }
        return interfaceC1166eF.t();
    }

    @Override // Wc.c
    public Map<f, Ad.g<?>> a() {
        return (Map) Ld.m.a(this.f37208f, this, f37202i[2]);
    }

    @Override // Wc.c
    public c d() {
        return (c) Ld.m.b(this.f37205c, this, f37202i[0]);
    }

    @Override // p113gd.g
    public boolean g() {
        return this.f37209g;
    }

    @Override // Wc.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a j() {
        return this.f37207e;
    }

    @Override // Wc.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 getType() {
        return (AbstractC0880f0) Ld.m.a(this.f37206d, this, f37202i[1]);
    }

    public final boolean m() {
        return this.f37210h;
    }

    public String toString() {
        return p368xd.n.Q(p368xd.n.f49717h, this, null, 2, null);
    }

    public /* synthetic */ C2826j(k kVar, InterfaceC2969a interfaceC2969a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC2969a, (i10 & 4) != 0 ? false : z10);
    }
}
