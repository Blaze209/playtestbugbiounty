package p222o2;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.L;
import G1.r;
import com.reactnativecommunity.clipboard.ClipboardModule;
import p037c1.C;

/* JADX INFO: compiled from: WebpExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f41641a = new C(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f41642b = new L(-1, -1, ClipboardModule.MIMETYPE_WEBP);

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f41642b.b(rVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f41642b.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f41642b.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        this.f41641a.Q(4);
        interfaceC0716q.n(this.f41641a.e(), 0, 4);
        if (this.f41641a.J() != 1380533830) {
            return false;
        }
        interfaceC0716q.f(4);
        this.f41641a.Q(4);
        interfaceC0716q.n(this.f41641a.e(), 0, 4);
        return this.f41641a.J() == 1464156752;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
