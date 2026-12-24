package Kd;

import Md.AbstractC0880f0;
import Md.I0;
import Md.J0;
import Md.Q0;
import Md.U;
import Md.Y;
import Vc.AbstractC1181u;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.i0;
import Vc.m0;
import Vc.n0;
import Vc.r0;
import Yc.AbstractC1239g;
import java.util.List;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class P extends AbstractC1239g implements InterfaceC0819t {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p248pd.r f5112D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p278rd.c f5113E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final p278rd.g f5114F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final p278rd.h f5115G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final InterfaceC0818s f5116H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private AbstractC0880f0 f5117I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private AbstractC0880f0 f5118J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List<? extends n0> f5119K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private AbstractC0880f0 f5120L;

    /* JADX WARN: Illegal instructions before constructor call */
    public P(Ld.n storageManager, InterfaceC1174m containingDeclaration, Wc.h annotations, p323ud.f name, AbstractC1181u visibility, p248pd.r proto, p278rd.c nameResolver, p278rd.g typeTable, p278rd.h versionRequirementTable, InterfaceC0818s interfaceC0818s) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(visibility, "visibility");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        i0 NO_SOURCE = i0.f10124a;
        kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f5112D = proto;
        this.f5113E = nameResolver;
        this.f5114F = typeTable;
        this.f5115G = versionRequirementTable;
        this.f5116H = interfaceC0818s;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.g P() {
        return this.f5114F;
    }

    @Override // Yc.AbstractC1239g
    protected List<n0> R0() {
        List list = this.f5119K;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.l.u("typeConstructorParameters");
        return null;
    }

    @Override // Vc.m0
    public AbstractC0880f0 S() {
        AbstractC0880f0 abstractC0880f0 = this.f5118J;
        if (abstractC0880f0 != null) {
            return abstractC0880f0;
        }
        kotlin.jvm.internal.l.u("expandedType");
        return null;
    }

    @Override // Kd.InterfaceC0819t
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public p248pd.r D() {
        return this.f5112D;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.c V() {
        return this.f5113E;
    }

    public p278rd.h V0() {
        return this.f5115G;
    }

    public final void W0(List<? extends n0> declaredTypeParameters, AbstractC0880f0 underlyingType, AbstractC0880f0 expandedType) {
        kotlin.jvm.internal.l.g(declaredTypeParameters, "declaredTypeParameters");
        kotlin.jvm.internal.l.g(underlyingType, "underlyingType");
        kotlin.jvm.internal.l.g(expandedType, "expandedType");
        S0(declaredTypeParameters);
        this.f5117I = underlyingType;
        this.f5118J = expandedType;
        this.f5119K = r0.g(this);
        this.f5120L = M0();
    }

    @Override // Vc.k0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public m0 c(J0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        if (substitutor.k()) {
            return this;
        }
        Ld.n nVarE0 = e0();
        InterfaceC1174m interfaceC1174mB = b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        Wc.h annotations = getAnnotations();
        kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
        p323ud.f name = getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        P p10 = new P(nVarE0, interfaceC1174mB, annotations, name, getVisibility(), D(), V(), P(), V0(), Z());
        List<n0> listV = v();
        AbstractC0880f0 abstractC0880f0D0 = d0();
        Q0 q10 = Q0.INVARIANT;
        U uN = substitutor.n(abstractC0880f0D0, q10);
        kotlin.jvm.internal.l.f(uN, "safeSubstitute(...)");
        AbstractC0880f0 abstractC0880f0A = I0.a(uN);
        U uN2 = substitutor.n(S(), q10);
        kotlin.jvm.internal.l.f(uN2, "safeSubstitute(...)");
        p10.W0(listV, abstractC0880f0A, I0.a(uN2));
        return p10;
    }

    @Override // Kd.InterfaceC0819t
    public InterfaceC0818s Z() {
        return this.f5116H;
    }

    @Override // Vc.m0
    public AbstractC0880f0 d0() {
        AbstractC0880f0 abstractC0880f0 = this.f5117I;
        if (abstractC0880f0 != null) {
            return abstractC0880f0;
        }
        kotlin.jvm.internal.l.u("underlyingType");
        return null;
    }

    @Override // Vc.m0
    public InterfaceC1166e s() {
        if (Y.a(S())) {
            return null;
        }
        InterfaceC1169h interfaceC1169hT = S().N0().t();
        if (interfaceC1169hT instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hT;
        }
        return null;
    }

    @Override // Vc.InterfaceC1169h
    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0 = this.f5120L;
        if (abstractC0880f0 != null) {
            return abstractC0880f0;
        }
        kotlin.jvm.internal.l.u("defaultTypeImpl");
        return null;
    }
}
