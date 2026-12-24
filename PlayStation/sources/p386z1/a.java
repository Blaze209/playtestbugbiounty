package p386z1;

import Z0.C1276u;
import p037c1.C1774a;
import p085f1.InterfaceC2176g;
import p085f1.o;

/* JADX INFO: compiled from: BaseMediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f50375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f50376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f50377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f50378n;

    public a(InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, int i10, Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(interfaceC2176g, oVar, c1276u, i10, obj, j10, j11, j14);
        this.f50375k = j12;
        this.f50376l = j13;
    }

    public final int i(int i10) {
        return ((int[]) C1774a.j(this.f50378n))[i10];
    }

    protected final c j() {
        return (c) C1774a.j(this.f50377m);
    }

    public void k(c cVar) {
        this.f50377m = cVar;
        this.f50378n = cVar.a();
    }
}
