package Pc;

import kotlin.Lazy;

/* JADX INFO: loaded from: classes3.dex */
class T0 implements Fc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U0 f7272q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f7273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f7274v;

    public T0(U0 u10, int i10, Lazy lazy) {
        this.f7272q = u10;
        this.f7273u = i10;
        this.f7274v = lazy;
    }

    @Override // Fc.a
    public Object invoke() {
        return U0.t(this.f7272q, this.f7273u, this.f7274v);
    }
}
