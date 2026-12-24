package B;

import A.I;
import p354x.InterfaceC3250o;
import p354x.s0;

/* JADX INFO: compiled from: PreviewCapabilitiesImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f637a;

    a(I i10) {
        this.f637a = i10.x();
    }

    public static s0 b(InterfaceC3250o interfaceC3250o) {
        return new a((I) interfaceC3250o);
    }

    @Override // p354x.s0
    public boolean a() {
        return this.f637a;
    }
}
