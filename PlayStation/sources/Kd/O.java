package Kd;

import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.h0;
import Vc.i0;
import Yc.AbstractC1250s;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O extends Yc.O implements InterfaceC0802b {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final p248pd.i f5107X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final p278rd.c f5108Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final p278rd.g f5109Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final p278rd.h f5110a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final InterfaceC0818s f5111b0;

    public /* synthetic */ O(InterfaceC1174m interfaceC1174m, h0 h0Var, Wc.h hVar, p323ud.f fVar, InterfaceC1163b.a aVar, p248pd.i iVar, p278rd.c cVar, p278rd.g gVar, p278rd.h hVar2, InterfaceC0818s interfaceC0818s, i0 i0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1174m, h0Var, hVar, fVar, aVar, iVar, cVar, gVar, hVar2, interfaceC0818s, (i10 & 1024) != 0 ? null : i0Var);
    }

    @Override // Yc.O, Yc.AbstractC1250s
    /* JADX INFO: renamed from: L0 */
    protected AbstractC1250s o1(InterfaceC1174m newOwner, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a kind, p323ud.f fVar, Wc.h annotations, i0 source) {
        p323ud.f fVar2;
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(source, "source");
        h0 h0Var = (h0) interfaceC1186z;
        if (fVar == null) {
            p323ud.f name = getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        O o10 = new O(newOwner, h0Var, annotations, fVar2, kind, D(), V(), P(), q1(), Z(), source);
        o10.Y0(Q0());
        return o10;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.g P() {
        return this.f5109Z;
    }

    @Override // Kd.InterfaceC0819t
    public p278rd.c V() {
        return this.f5108Y;
    }

    @Override // Kd.InterfaceC0819t
    public InterfaceC0818s Z() {
        return this.f5111b0;
    }

    @Override // Kd.InterfaceC0819t
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public p248pd.i D() {
        return this.f5107X;
    }

    public p278rd.h q1() {
        return this.f5110a0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(InterfaceC1174m containingDeclaration, h0 h0Var, Wc.h annotations, p323ud.f name, InterfaceC1163b.a kind, p248pd.i proto, p278rd.c nameResolver, p278rd.g typeTable, p278rd.h versionRequirementTable, InterfaceC0818s interfaceC0818s, i0 i0Var) {
        super(containingDeclaration, h0Var, annotations, name, kind, i0Var == null ? i0.f10124a : i0Var);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        this.f5107X = proto;
        this.f5108Y = nameResolver;
        this.f5109Z = typeTable;
        this.f5110a0 = versionRequirementTable;
        this.f5111b0 = interfaceC0818s;
    }
}
