package p038c2;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.L;
import G1.r;
import com.reactnativecommunity.clipboard.ClipboardModule;

/* JADX INFO: compiled from: PngExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f22543a = new L(35152, 2, ClipboardModule.MIMETYPE_PNG);

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f22543a.b(rVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f22543a.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f22543a.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return this.f22543a.h(interfaceC0716q);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
