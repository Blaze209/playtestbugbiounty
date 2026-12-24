package p025b5;

import O5.l;
import java.io.Closeable;
import p105g5.H;
import p345w5.a;
import p345w5.e;
import p345w5.i;
import p345w5.j;
import p345w5.n;

/* JADX INFO: compiled from: ImagePerfStateManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<l> implements Closeable, H {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final S4.b f21903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final j f21904w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final i f21905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private i f21906y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f21907z;

    public b(S4.b bVar, j jVar, i iVar) {
        this(bVar, jVar, iVar, true);
    }

    private void b0(j jVar, long j10) {
        jVar.R(false);
        jVar.L(j10);
        m0(jVar, n.INVISIBLE);
    }

    private void j0(j jVar, e eVar) {
        jVar.H(eVar);
        this.f21905x.a(jVar, eVar);
        i iVar = this.f21906y;
        if (iVar != null) {
            iVar.a(jVar, eVar);
        }
    }

    private void m0(j jVar, n nVar) {
        this.f21905x.b(jVar, nVar);
        i iVar = this.f21906y;
        if (iVar != null) {
            iVar.b(jVar, nVar);
        }
    }

    @Override // p345w5.a, p345w5.b
    public void A(String str, Throwable th, w5.b.a aVar) {
        long jNow = this.f21903v.now();
        j jVar = this.f21904w;
        jVar.F(aVar);
        jVar.z(jNow);
        jVar.B(str);
        jVar.E(th);
        j0(jVar, e.ERROR);
        b0(jVar, jNow);
    }

    @Override // p345w5.a, p345w5.b
    public void I(String str, w5.b.a aVar) {
        long jNow = this.f21903v.now();
        j jVar = this.f21904w;
        jVar.F(aVar);
        jVar.B(str);
        j0(jVar, e.RELEASED);
        if (this.f21907z) {
            b0(jVar, jNow);
        }
    }

    @Override // p345w5.a, p345w5.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void D(String str, l lVar, w5.b.a aVar) {
        long jNow = this.f21903v.now();
        j jVar = this.f21904w;
        jVar.F(aVar);
        jVar.A(jNow);
        jVar.J(jNow);
        jVar.B(str);
        jVar.G(lVar);
        j0(jVar, e.SUCCESS);
    }

    @Override // p345w5.a, p345w5.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void b(String str, l lVar) {
        long jNow = this.f21903v.now();
        j jVar = this.f21904w;
        jVar.C(jNow);
        jVar.B(str);
        jVar.G(lVar);
        j0(jVar, e.INTERMEDIATE_AVAILABLE);
    }

    @Override // p105g5.H
    public void c(boolean z10) {
        if (z10) {
            e0(this.f21904w, this.f21903v.now());
        } else {
            b0(this.f21904w, this.f21903v.now());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        i0();
    }

    public void e0(j jVar, long j10) {
        jVar.R(true);
        jVar.Q(j10);
        m0(jVar, n.VISIBLE);
    }

    public void i0() {
        this.f21904w.w();
    }

    @Override // p345w5.a, p345w5.b
    public void p(String str, Object obj, w5.b.a aVar) {
        long jNow = this.f21903v.now();
        j jVar = this.f21904w;
        jVar.x();
        jVar.D(jNow);
        jVar.B(str);
        jVar.y(obj);
        jVar.F(aVar);
        j0(jVar, e.REQUESTED);
        if (this.f21907z) {
            e0(jVar, jNow);
        }
    }

    public b(S4.b bVar, j jVar, i iVar, boolean z10) {
        this.f21906y = null;
        this.f21903v = bVar;
        this.f21904w = jVar;
        this.f21905x = iVar;
        this.f21907z = z10;
    }

    @Override // p105g5.H
    public void onDraw() {
    }
}
