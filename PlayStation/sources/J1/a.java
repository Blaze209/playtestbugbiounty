package J1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.L;
import G1.r;
import p037c1.C;

/* JADX INFO: compiled from: AvifExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f4140a = new C(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f4141b = new L(-1, -1, "image/avif");

    private boolean a(InterfaceC0716q interfaceC0716q, int i10) {
        this.f4140a.Q(4);
        interfaceC0716q.n(this.f4140a.e(), 0, 4);
        return this.f4140a.J() == ((long) i10);
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f4141b.b(rVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f4141b.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f4141b.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.f(4);
        return a(interfaceC0716q, 1718909296) && a(interfaceC0716q, 1635150182);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
