package p054d2;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.r;

/* JADX INFO: compiled from: SubtitleTranscodingExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0715p f30807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f30808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f30809c;

    public s(InterfaceC0715p interfaceC0715p, r.a aVar) {
        this.f30807a = interfaceC0715p;
        this.f30808b = aVar;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        t tVar = new t(rVar, this.f30808b);
        this.f30809c = tVar;
        this.f30807a.b(tVar);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        t tVar = this.f30809c;
        if (tVar != null) {
            tVar.a();
        }
        this.f30807a.c(j10, j11);
    }

    @Override // G1.InterfaceC0715p
    public InterfaceC0715p d() {
        return this.f30807a;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        return this.f30807a.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return this.f30807a.h(interfaceC0716q);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
        this.f30807a.release();
    }
}
