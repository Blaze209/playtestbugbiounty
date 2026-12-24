package Yc;

import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.i0;

/* JADX INFO: compiled from: PackageFragmentDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class H extends AbstractC1246n implements Vc.O {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p323ud.c f11395x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f11396y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Vc.I module, p323ud.c fqName) {
        super(module, Wc.h.f10353d.b(), fqName.h(), i0.f10124a);
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f11395x = fqName;
        this.f11396y = "package " + fqName + " of " + module;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> visitor, D d10) {
        kotlin.jvm.internal.l.g(visitor, "visitor");
        return visitor.l(this, d10);
    }

    @Override // Vc.O
    public final p323ud.c d() {
        return this.f11395x;
    }

    @Override // Yc.AbstractC1246n, Vc.InterfaceC1177p
    public i0 j() {
        i0 NO_SOURCE = i0.f10124a;
        kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // Yc.AbstractC1245m
    public String toString() {
        return this.f11396y;
    }

    @Override // Yc.AbstractC1246n, Vc.InterfaceC1174m
    public Vc.I b() {
        InterfaceC1174m interfaceC1174mB = super.b();
        kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (Vc.I) interfaceC1174mB;
    }
}
