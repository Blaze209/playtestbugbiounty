package p054d2;

import java.util.List;
import p021b1.a;
import p037c1.C1774a;
import p131i1.g;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends g implements j {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private j f30800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f30801y;

    @Override // p054d2.j
    public int b(long j10) {
        return ((j) C1774a.f(this.f30800x)).b(j10 - this.f30801y);
    }

    @Override // p054d2.j
    public long d(int i10) {
        return ((j) C1774a.f(this.f30800x)).d(i10) + this.f30801y;
    }

    @Override // p054d2.j
    public List<a> e(long j10) {
        return ((j) C1774a.f(this.f30800x)).e(j10 - this.f30801y);
    }

    @Override // p054d2.j
    public int f() {
        return ((j) C1774a.f(this.f30800x)).f();
    }

    @Override // p131i1.g, p131i1.a
    public void j() {
        super.j();
        this.f30800x = null;
    }

    public void u(long j10, j jVar, long j11) {
        this.f36821u = j10;
        this.f30800x = jVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f30801y = j10;
    }
}
