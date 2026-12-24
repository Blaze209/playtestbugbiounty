package Ad;

import Md.AbstractC0880f0;
import Md.U;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends g<p262qc.n<? extends p323ud.b, ? extends p323ud.f>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p323ud.b f558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p323ud.f f559c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p323ud.b enumClassId, p323ud.f enumEntryName) {
        super(p262qc.t.a(enumClassId, enumEntryName));
        kotlin.jvm.internal.l.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.l.g(enumEntryName, "enumEntryName");
        this.f558b = enumClassId;
        this.f559c = enumEntryName;
    }

    @Override // Ad.g
    public U a(I module) {
        AbstractC0880f0 abstractC0880f0T;
        kotlin.jvm.internal.l.g(module, "module");
        InterfaceC1166e interfaceC1166eB = C1185y.b(module, this.f558b);
        if (interfaceC1166eB != null) {
            if (!p383yd.i.A(interfaceC1166eB)) {
                interfaceC1166eB = null;
            }
            if (interfaceC1166eB != null && (abstractC0880f0T = interfaceC1166eB.t()) != null) {
                return abstractC0880f0T;
            }
        }
        return Od.l.d(Od.k.f6771R0, this.f558b.toString(), this.f559c.toString());
    }

    public final p323ud.f c() {
        return this.f559c;
    }

    @Override // Ad.g
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f558b.h());
        sb2.append('.');
        sb2.append(this.f559c);
        return sb2.toString();
    }
}
