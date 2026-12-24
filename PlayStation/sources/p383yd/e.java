package p383yd;

import Md.y0;
import Vc.InterfaceC1162a;

/* JADX INFO: loaded from: classes3.dex */
class e implements Nd.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1162a f50071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1162a f50072c;

    public e(boolean z10, InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        this.f50070a = z10;
        this.f50071b = interfaceC1162a;
        this.f50072c = interfaceC1162a2;
    }

    @Override // Nd.e.a
    public boolean a(y0 y0Var, y0 y0Var2) {
        return g.h(this.f50070a, this.f50071b, this.f50072c, y0Var, y0Var2);
    }
}
