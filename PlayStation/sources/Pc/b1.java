package Pc;

import kotlin.jvm.internal.AbstractC2919c;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.InterfaceC2924h;

/* JADX INFO: compiled from: ReflectionFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b1 extends kotlin.jvm.internal.E {
    private static AbstractC1016d0 j(AbstractC2919c abstractC2919c) {
        Mc.f owner = abstractC2919c.getOwner();
        return owner instanceof AbstractC1016d0 ? (AbstractC1016d0) owner : C1029k.f7372w;
    }

    @Override // kotlin.jvm.internal.E
    public Mc.g a(C2925i c2925i) {
        return new C1026i0(j(c2925i), c2925i.getName(), c2925i.getSignature(), c2925i.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public Mc.d b(Class cls) {
        return C1023h.k(cls);
    }

    @Override // kotlin.jvm.internal.E
    public Mc.f c(Class cls, String str) {
        return C1023h.l(cls);
    }

    @Override // kotlin.jvm.internal.E
    public Mc.i d(kotlin.jvm.internal.o oVar) {
        return new C1030k0(j(oVar), oVar.getName(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public Mc.j e(kotlin.jvm.internal.q qVar) {
        return new C1034m0(j(qVar), qVar.getName(), qVar.getSignature(), qVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public Mc.m f(kotlin.jvm.internal.u uVar) {
        return new B0(j(uVar), uVar.getName(), uVar.getSignature(), uVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public Mc.n g(kotlin.jvm.internal.w wVar) {
        return new E0(j(wVar), wVar.getName(), wVar.getSignature(), wVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public String h(InterfaceC2924h interfaceC2924h) {
        C1026i0 c1026i0C;
        Mc.g gVarA = Oc.d.a(interfaceC2924h);
        return (gVarA == null || (c1026i0C = j1.c(gVarA)) == null) ? super.h(interfaceC2924h) : e1.f7342a.h(c1026i0C.Y());
    }

    @Override // kotlin.jvm.internal.E
    public String i(kotlin.jvm.internal.n nVar) {
        return h(nVar);
    }
}
