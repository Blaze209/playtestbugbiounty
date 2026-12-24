package K1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.L;
import G1.r;

/* JADX INFO: compiled from: BmpExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f4520a = new L(16973, 2, "image/bmp");

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f4520a.b(rVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f4520a.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f4520a.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return this.f4520a.h(interfaceC0716q);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
