package Vc;

import Md.AbstractC0880f0;
import Md.Q0;
import java.util.List;

/* JADX INFO: renamed from: Vc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C1164c implements n0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n0 f10103q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC1174m f10104u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f10105v;

    public C1164c(n0 originalDescriptor, InterfaceC1174m declarationDescriptor, int i10) {
        kotlin.jvm.internal.l.g(originalDescriptor, "originalDescriptor");
        kotlin.jvm.internal.l.g(declarationDescriptor, "declarationDescriptor");
        this.f10103q = originalDescriptor;
        this.f10104u = declarationDescriptor;
        this.f10105v = i10;
    }

    @Override // Vc.n0
    public boolean E() {
        return this.f10103q.E();
    }

    @Override // Vc.InterfaceC1175n, Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        return this.f10104u;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return (R) this.f10103q.b0(interfaceC1176o, d10);
    }

    @Override // Vc.n0
    public Ld.n e0() {
        Ld.n nVarE0 = this.f10103q.e0();
        kotlin.jvm.internal.l.f(nVarE0, "getStorageManager(...)");
        return nVarE0;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        return this.f10103q.getAnnotations();
    }

    @Override // Vc.n0
    public int getIndex() {
        return this.f10105v + this.f10103q.getIndex();
    }

    @Override // Vc.K
    public p323ud.f getName() {
        p323ud.f name = this.f10103q.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        return name;
    }

    @Override // Vc.n0
    public List<Md.U> getUpperBounds() {
        List<Md.U> upperBounds = this.f10103q.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 i0VarJ = this.f10103q.j();
        kotlin.jvm.internal.l.f(i0VarJ, "getSource(...)");
        return i0VarJ;
    }

    @Override // Vc.n0, Vc.InterfaceC1169h
    public Md.y0 l() {
        Md.y0 y0VarL = this.f10103q.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        return y0VarL;
    }

    @Override // Vc.n0
    public boolean l0() {
        return true;
    }

    @Override // Vc.n0
    public Q0 p() {
        Q0 q0P = this.f10103q.p();
        kotlin.jvm.internal.l.f(q0P, "getVariance(...)");
        return q0P;
    }

    @Override // Vc.InterfaceC1169h
    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0T = this.f10103q.t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        return abstractC0880f0T;
    }

    public String toString() {
        return this.f10103q + "[inner-copy]";
    }

    @Override // Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public n0 K0() {
        n0 n0VarA = this.f10103q.K0();
        kotlin.jvm.internal.l.f(n0VarA, "getOriginal(...)");
        return n0VarA;
    }
}
