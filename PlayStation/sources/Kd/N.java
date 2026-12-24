package Kd;

import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.i0;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N extends Yc.K implements InterfaceC0802b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final p248pd.n f5102V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final p278rd.c f5103W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final p278rd.g f5104X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final p278rd.h f5105Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final InterfaceC0818s f5106Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC1174m containingDeclaration, a0 a0Var, Wc.h annotations, Vc.F modality, AbstractC1181u visibility, boolean z10, p323ud.f name, InterfaceC1163b.a kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, p248pd.n proto, p278rd.c nameResolver, p278rd.g typeTable, p278rd.h versionRequirementTable, InterfaceC0818s interfaceC0818s) {
        super(containingDeclaration, a0Var, annotations, modality, visibility, z10, name, kind, i0.f10124a, z11, z12, z15, false, z13, z14);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(modality, "modality");
        kotlin.jvm.internal.l.g(visibility, "visibility");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        this.f5102V = proto;
        this.f5103W = nameResolver;
        this.f5104X = typeTable;
        this.f5105Y = versionRequirementTable;
        this.f5106Z = interfaceC0818s;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.g P() {
        return this.f5104X;
    }

    @Override // Yc.K
    protected Yc.K P0(InterfaceC1174m newOwner, Vc.F newModality, AbstractC1181u newVisibility, a0 a0Var, InterfaceC1163b.a kind, p323ud.f newName, i0 source) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(newModality, "newModality");
        kotlin.jvm.internal.l.g(newVisibility, "newVisibility");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(newName, "newName");
        kotlin.jvm.internal.l.g(source, "source");
        return new N(newOwner, a0Var, getAnnotations(), newModality, newVisibility, g0(), newName, kind, p0(), y(), isExternal(), L(), J(), D(), V(), P(), g1(), Z());
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.c V() {
        return this.f5103W;
    }

    @Override // Kd.InterfaceC0819t
    public InterfaceC0818s Z() {
        return this.f5106Z;
    }

    @Override // Kd.InterfaceC0819t
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public p248pd.n D() {
        return this.f5102V;
    }

    public p278rd.h g1() {
        return this.f5105Y;
    }

    @Override // Yc.K, Vc.E
    public boolean isExternal() {
        Boolean boolD = p278rd.b.f45814E.d(D().c0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }
}
