package O1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.L;
import G1.r;
import com.reactnativecommunity.clipboard.ClipboardModule;

/* JADX INFO: compiled from: JpegExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0715p f6423a;

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f6423a = new L(65496, 2, ClipboardModule.MIMETYPE_JPEG);
        } else {
            this.f6423a = new b();
        }
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f6423a.b(rVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f6423a.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f6423a.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return this.f6423a.h(interfaceC0716q);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
        this.f6423a.release();
    }
}
