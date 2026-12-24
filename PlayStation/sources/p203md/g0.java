package p203md;

import Md.M0;
import Md.O0;
import Md.U;
import Nd.u;
import Qd.i;
import Qd.n;
import Qd.q;
import Sc.j;
import Vc.InterfaceC1166e;
import Vc.u0;
import Wc.a;
import Wc.c;
import Wc.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p081ed.C2140d;
import p081ed.E;
import p081ed.EnumC2139c;
import p081ed.w;
import p113gd.g;
import p128hd.k;
import p143id.C2826j;
import p143id.c0;
import p277rc.C3181o;
import p323ud.d;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
final class g0 extends AbstractC2989d<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f40361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f40363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EnumC2139c f40364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f40365e;

    public /* synthetic */ g0(a aVar, boolean z10, k kVar, EnumC2139c enumC2139c, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, z10, kVar, enumC2139c, (i10 & 16) != 0 ? false : z11);
    }

    @Override // p203md.AbstractC2989d
    public boolean B(i iVar) {
        l.g(iVar, "<this>");
        return j.d0((U) iVar);
    }

    @Override // p203md.AbstractC2989d
    public boolean C() {
        return this.f40362b;
    }

    @Override // p203md.AbstractC2989d
    public boolean D(i iVar, i other) {
        l.g(iVar, "<this>");
        l.g(other, "other");
        return this.f40363c.a().k().d((U) iVar, (U) other);
    }

    @Override // p203md.AbstractC2989d
    public boolean E(n nVar) {
        l.g(nVar, "<this>");
        return nVar instanceof c0;
    }

    @Override // p203md.AbstractC2989d
    public boolean F(i iVar) {
        l.g(iVar, "<this>");
        return ((U) iVar).Q0() instanceof C2995j;
    }

    @Override // p203md.AbstractC2989d
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean l(c cVar, i iVar) {
        l.g(cVar, "<this>");
        return ((cVar instanceof g) && ((g) cVar).g()) || ((cVar instanceof C2826j) && !u() && (((C2826j) cVar).m() || q() == EnumC2139c.TYPE_PARAMETER_BOUNDS)) || (iVar != null && j.q0((U) iVar) && m().p(cVar) && !this.f40363c.a().q().c());
    }

    @Override // p203md.AbstractC2989d
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C2140d m() {
        return this.f40363c.a().a();
    }

    @Override // p203md.AbstractC2989d
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public U v(i iVar) {
        l.g(iVar, "<this>");
        return O0.a((U) iVar);
    }

    @Override // p203md.AbstractC2989d
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public q A() {
        return u.f6374a;
    }

    @Override // p203md.AbstractC2989d
    public Iterable<c> n(i iVar) {
        l.g(iVar, "<this>");
        return ((U) iVar).getAnnotations();
    }

    @Override // p203md.AbstractC2989d
    public Iterable<c> p() {
        h annotations;
        a aVar = this.f40361a;
        return (aVar == null || (annotations = aVar.getAnnotations()) == null) ? C3181o.l() : annotations;
    }

    @Override // p203md.AbstractC2989d
    public EnumC2139c q() {
        return this.f40364d;
    }

    @Override // p203md.AbstractC2989d
    public E r() {
        return this.f40363c.b();
    }

    @Override // p203md.AbstractC2989d
    public boolean s() {
        a aVar = this.f40361a;
        return (aVar instanceof u0) && ((u0) aVar).i0() != null;
    }

    @Override // p203md.AbstractC2989d
    protected C2997l t(C2997l c2997l, w wVar) {
        C2997l c2997lB;
        if (c2997l != null && (c2997lB = C2997l.b(c2997l, EnumC2996k.NOT_NULL, false, 2, null)) != null) {
            return c2997lB;
        }
        if (wVar != null) {
            return wVar.d();
        }
        return null;
    }

    @Override // p203md.AbstractC2989d
    public boolean u() {
        return this.f40363c.a().q().d();
    }

    @Override // p203md.AbstractC2989d
    public d x(i iVar) {
        l.g(iVar, "<this>");
        InterfaceC1166e interfaceC1166eF = M0.f((U) iVar);
        if (interfaceC1166eF != null) {
            return p383yd.i.m(interfaceC1166eF);
        }
        return null;
    }

    @Override // p203md.AbstractC2989d
    public boolean z() {
        return this.f40365e;
    }

    public g0(a aVar, boolean z10, k containerContext, EnumC2139c containerApplicabilityType, boolean z11) {
        l.g(containerContext, "containerContext");
        l.g(containerApplicabilityType, "containerApplicabilityType");
        this.f40361a = aVar;
        this.f40362b = z10;
        this.f40363c = containerContext;
        this.f40364d = containerApplicabilityType;
        this.f40365e = z11;
    }
}
