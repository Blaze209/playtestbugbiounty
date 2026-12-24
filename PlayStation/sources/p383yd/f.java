package p383yd;

import Fc.o;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1174m;

/* JADX INFO: loaded from: classes3.dex */
class f implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1162a f50073q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC1162a f50074u;

    public f(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        this.f50073q = interfaceC1162a;
        this.f50074u = interfaceC1162a2;
    }

    @Override // Fc.o
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(g.i(this.f50073q, this.f50074u, (InterfaceC1174m) obj, (InterfaceC1174m) obj2));
    }
}
