package Nd;

import Md.E0;
import Md.P0;
import Md.U;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p398zd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E0 f6361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Fc.a<? extends List<? extends P0>> f6362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f6363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n0 f6364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f6365e;

    public n(E0 projection, Fc.a<? extends List<? extends P0>> aVar, n nVar, n0 n0Var) {
        kotlin.jvm.internal.l.g(projection, "projection");
        this.f6361a = projection;
        this.f6362b = aVar;
        this.f6363c = nVar;
        this.f6364d = n0Var;
        this.f6365e = p262qc.h.b(p262qc.k.PUBLICATION, new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(n nVar) {
        Fc.a<? extends List<? extends P0>> aVar = nVar.f6362b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    private final List<P0> j() {
        return (List) this.f6365e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(n nVar, g gVar) {
        List<P0> listR = nVar.r();
        ArrayList arrayList = new ArrayList(C3181o.w(listR, 10));
        Iterator<T> it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(((P0) it.next()).X0(gVar));
        }
        return arrayList;
    }

    @Override // p398zd.b
    public E0 b() {
        return this.f6361a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.l.c(n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        n nVar = (n) obj;
        n nVar2 = this.f6363c;
        if (nVar2 == null) {
            nVar2 = this;
        }
        n nVar3 = nVar.f6363c;
        if (nVar3 != null) {
            obj = nVar3;
        }
        return nVar2 == obj;
    }

    @Override // Md.y0
    public List<n0> getParameters() {
        return C3181o.l();
    }

    public int hashCode() {
        n nVar = this.f6363c;
        return nVar != null ? nVar.hashCode() : super.hashCode();
    }

    @Override // Md.y0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<P0> r() {
        List<P0> listJ = j();
        return listJ == null ? C3181o.l() : listJ;
    }

    public final void k(List<? extends P0> supertypes) {
        kotlin.jvm.internal.l.g(supertypes, "supertypes");
        this.f6362b = new l(supertypes);
    }

    @Override // Md.y0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public n s(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        E0 e0S = b().s(kotlinTypeRefiner);
        kotlin.jvm.internal.l.f(e0S, "refine(...)");
        m mVar = this.f6362b != null ? new m(this, kotlinTypeRefiner) : null;
        n nVar = this.f6363c;
        if (nVar == null) {
            nVar = this;
        }
        return new n(e0S, mVar, nVar, this.f6364d);
    }

    @Override // Md.y0
    public Sc.j q() {
        U type = b().getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return Rd.d.n(type);
    }

    @Override // Md.y0
    public InterfaceC1169h t() {
        return null;
    }

    public String toString() {
        return "CapturedType(" + b() + ')';
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }

    public /* synthetic */ n(E0 e10, Fc.a aVar, n nVar, n0 n0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : n0Var);
    }

    public /* synthetic */ n(E0 e10, List list, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, list, (i10 & 4) != 0 ? null : nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(E0 projection, List<? extends P0> supertypes, n nVar) {
        this(projection, new k(supertypes), nVar, null, 8, null);
        kotlin.jvm.internal.l.g(projection, "projection");
        kotlin.jvm.internal.l.g(supertypes, "supertypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(List list) {
        return list;
    }
}
