package Kd;

import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.i0;
import Yc.C1241i;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Kd.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0803c extends C1241i implements InterfaceC0802b {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final p248pd.d f5127Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final p278rd.c f5128Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final p278rd.g f5129a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final p278rd.h f5130b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final InterfaceC0818s f5131c0;

    public /* synthetic */ C0803c(InterfaceC1166e interfaceC1166e, InterfaceC1173l interfaceC1173l, Wc.h hVar, boolean z10, InterfaceC1163b.a aVar, p248pd.d dVar, p278rd.c cVar, p278rd.g gVar, p278rd.h hVar2, InterfaceC0818s interfaceC0818s, i0 i0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1166e, interfaceC1173l, hVar, z10, aVar, dVar, cVar, gVar, hVar2, interfaceC0818s, (i10 & 1024) != 0 ? null : i0Var);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean M() {
        return false;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.g P() {
        return this.f5129a0;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.c V() {
        return this.f5128Z;
    }

    @Override // Kd.InterfaceC0819t
    public InterfaceC0818s Z() {
        return this.f5131c0;
    }

    @Override // Yc.AbstractC1250s, Vc.E
    public boolean isExternal() {
        return false;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean isInline() {
        return false;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean isSuspend() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.C1241i
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C0803c o1(InterfaceC1174m newOwner, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a kind, p323ud.f fVar, Wc.h annotations, i0 source) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(source, "source");
        C0803c c0803c = new C0803c((InterfaceC1166e) newOwner, (InterfaceC1173l) interfaceC1186z, annotations, this.f11506X, kind, D(), V(), P(), u1(), Z(), source);
        c0803c.Y0(Q0());
        return c0803c;
    }

    @Override // Kd.InterfaceC0819t
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public p248pd.d D() {
        return this.f5127Y;
    }

    public p278rd.h u1() {
        return this.f5130b0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0803c(InterfaceC1166e containingDeclaration, InterfaceC1173l interfaceC1173l, Wc.h annotations, boolean z10, InterfaceC1163b.a kind, p248pd.d proto, p278rd.c nameResolver, p278rd.g typeTable, p278rd.h versionRequirementTable, InterfaceC0818s interfaceC0818s, i0 i0Var) {
        super(containingDeclaration, interfaceC1173l, annotations, z10, kind, i0Var == null ? i0.f10124a : i0Var);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        this.f5127Y = proto;
        this.f5128Z = nameResolver;
        this.f5129a0 = typeTable;
        this.f5130b0 = versionRequirementTable;
        this.f5131c0 = interfaceC0818s;
    }
}
