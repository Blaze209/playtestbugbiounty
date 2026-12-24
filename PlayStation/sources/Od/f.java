package Od;

import Md.J0;
import Md.U;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.InterfaceC1183w;
import Vc.Z;
import Vc.a0;
import Vc.b0;
import Vc.c0;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Yc.K;
import java.util.Collection;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: ErrorPropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final /* synthetic */ K f6710q;

    public f() {
        l lVar = l.f6824a;
        K kO0 = K.O0(lVar.h(), Wc.h.f10353d.b(), F.OPEN, C1180t.f10136e, true, p323ud.f.m(b.ERROR_PROPERTY.d()), InterfaceC1163b.a.DECLARATION, i0.f10124a, false, false, false, false, false, false);
        kO0.b1(lVar.k(), C3181o.l(), null, null, C3181o.l());
        this.f6710q = kO0;
    }

    @Override // Vc.E
    public boolean E0() {
        return this.f6710q.E0();
    }

    @Override // Vc.InterfaceC1162a
    public boolean F() {
        return this.f6710q.F();
    }

    @Override // Vc.InterfaceC1162a
    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a) {
        return (V) this.f6710q.H0(interfaceC0146a);
    }

    @Override // Vc.E
    public boolean J() {
        return this.f6710q.J();
    }

    @Override // Vc.w0
    public boolean L() {
        return this.f6710q.L();
    }

    @Override // Vc.v0
    public Ad.g<?> T() {
        return this.f6710q.T();
    }

    @Override // Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public a0 K0() {
        a0 a0VarK0 = this.f6710q.K0();
        kotlin.jvm.internal.l.f(a0VarK0, "getOriginal(...)");
        return a0VarK0;
    }

    @Override // Vc.InterfaceC1175n, Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        InterfaceC1174m interfaceC1174mB = this.f6710q.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        return interfaceC1174mB;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return (R) this.f6710q.b0(interfaceC1176o, d10);
    }

    @Override // Vc.k0
    public a0 c(J0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        return this.f6710q.c(substitutor);
    }

    @Override // Vc.InterfaceC1162a
    public d0 c0() {
        return this.f6710q.c0();
    }

    @Override // Vc.a0, Vc.InterfaceC1163b, Vc.InterfaceC1162a
    public Collection<? extends a0> e() {
        Collection<? extends a0> collectionE = this.f6710q.e();
        kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
        return collectionE;
    }

    @Override // Vc.a0
    public b0 f() {
        return this.f6710q.f();
    }

    @Override // Vc.a0
    public c0 g() {
        return this.f6710q.g();
    }

    @Override // Vc.v0
    public boolean g0() {
        return this.f6710q.g0();
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        Wc.h annotations = this.f6710q.getAnnotations();
        kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // Vc.K
    public p323ud.f getName() {
        p323ud.f name = this.f6710q.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        return name;
    }

    @Override // Vc.InterfaceC1162a
    public U getReturnType() {
        return this.f6710q.getReturnType();
    }

    @Override // Vc.t0
    public U getType() {
        U type = this.f6710q.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return type;
    }

    @Override // Vc.InterfaceC1162a
    public List<n0> getTypeParameters() {
        List<n0> typeParameters = this.f6710q.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u visibility = this.f6710q.getVisibility();
        kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        List<u0> listH = this.f6710q.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        return listH;
    }

    @Override // Vc.InterfaceC1163b
    public InterfaceC1163b.a i() {
        InterfaceC1163b.a aVarI = this.f6710q.i();
        kotlin.jvm.internal.l.f(aVarI, "getKind(...)");
        return aVarI;
    }

    @Override // Vc.E
    public boolean isExternal() {
        return this.f6710q.isExternal();
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 i0VarJ = this.f6710q.j();
        kotlin.jvm.internal.l.f(i0VarJ, "getSource(...)");
        return i0VarJ;
    }

    @Override // Vc.InterfaceC1162a
    public d0 j0() {
        return this.f6710q.j0();
    }

    @Override // Vc.a0
    public InterfaceC1183w k0() {
        return this.f6710q.k0();
    }

    @Override // Vc.E
    public F m() {
        F fM = this.f6710q.m();
        kotlin.jvm.internal.l.f(fM, "getModality(...)");
        return fM;
    }

    @Override // Vc.a0
    public InterfaceC1183w n0() {
        return this.f6710q.n0();
    }

    @Override // Vc.InterfaceC1162a
    public List<d0> o0() {
        List<d0> listO0 = this.f6710q.o0();
        kotlin.jvm.internal.l.f(listO0, "getContextReceiverParameters(...)");
        return listO0;
    }

    @Override // Vc.v0
    public boolean p0() {
        return this.f6710q.p0();
    }

    @Override // Vc.InterfaceC1163b
    public InterfaceC1163b u0(InterfaceC1174m interfaceC1174m, F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        a0 a0VarN0 = this.f6710q.u0(interfaceC1174m, f10, abstractC1181u, aVar, z10);
        kotlin.jvm.internal.l.f(a0VarN0, "copy(...)");
        return a0VarN0;
    }

    @Override // Vc.a0
    public List<Z> w() {
        List<Z> listW = this.f6710q.w();
        kotlin.jvm.internal.l.f(listW, "getAccessors(...)");
        return listW;
    }

    @Override // Vc.InterfaceC1163b
    public void x0(Collection<? extends InterfaceC1163b> overriddenDescriptors) {
        kotlin.jvm.internal.l.g(overriddenDescriptors, "overriddenDescriptors");
        this.f6710q.x0(overriddenDescriptors);
    }

    @Override // Vc.v0
    public boolean y() {
        return this.f6710q.y();
    }
}
