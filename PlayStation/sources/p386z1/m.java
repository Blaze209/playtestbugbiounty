package p386z1;

import Z0.C1276u;
import p037c1.C1774a;
import p085f1.InterfaceC2176g;
import p085f1.o;

/* JADX INFO: compiled from: MediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f50455j;

    public m(InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, int i10, Object obj, long j10, long j11, long j12) {
        super(interfaceC2176g, oVar, 1, c1276u, i10, obj, j10, j11);
        C1774a.f(c1276u);
        this.f50455j = j12;
    }

    public long g() {
        long j10 = this.f50455j;
        if (j10 != -1) {
            return 1 + j10;
        }
        return -1L;
    }

    public abstract boolean h();
}
