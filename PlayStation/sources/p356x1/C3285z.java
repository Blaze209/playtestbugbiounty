package p356x1;

import B1.z;
import C1.b;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import p037c1.C1774a;
import p037c1.S;
import p146j1.w;

/* JADX INFO: renamed from: x1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3285z implements C, C.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f49183A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f49184B = -9223372036854775807L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final D.b f49185q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f49186u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f49187v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private D f49188w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C f49189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C.a f49190y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f49191z;

    /* JADX INFO: renamed from: x1.z$a */
    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(D.b bVar);

        void b(D.b bVar, IOException iOException);
    }

    public C3285z(D.b bVar, b bVar2, long j10) {
        this.f49185q = bVar;
        this.f49187v = bVar2;
        this.f49186u = j10;
    }

    private long q(long j10) {
        long j11 = this.f49184B;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    public void a(D.b bVar) {
        long jQ = q(this.f49186u);
        C cB = ((D) C1774a.f(this.f49188w)).b(bVar, this.f49187v, jQ);
        this.f49189x = cB;
        if (this.f49190y != null) {
            cB.m(this, jQ);
        }
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        return ((C) S.l(this.f49189x)).b(j10, wVar);
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        C c10 = this.f49189x;
        return c10 != null && c10.c(x10);
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return ((C) S.l(this.f49189x)).d();
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return ((C) S.l(this.f49189x)).f();
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        ((C) S.l(this.f49189x)).h(j10);
    }

    @Override // x1.C.a
    public void i(C c10) {
        ((C.a) S.l(this.f49190y)).i(this);
        a aVar = this.f49191z;
        if (aVar != null) {
            aVar.a(this.f49185q);
        }
    }

    @Override // p356x1.C
    public void k() throws IOException {
        try {
            C c10 = this.f49189x;
            if (c10 != null) {
                c10.k();
            } else {
                D d10 = this.f49188w;
                if (d10 != null) {
                    d10.m();
                }
            }
        } catch (IOException e10) {
            a aVar = this.f49191z;
            if (aVar == null) {
                throw e10;
            }
            if (this.f49183A) {
                return;
            }
            this.f49183A = true;
            aVar.b(this.f49185q, e10);
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        C c10 = this.f49189x;
        return c10 != null && c10.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f49190y = aVar;
        C c10 = this.f49189x;
        if (c10 != null) {
            c10.m(this, q(this.f49186u));
        }
    }

    @Override // p356x1.C
    public long n(long j10) {
        return ((C) S.l(this.f49189x)).n(j10);
    }

    public long o() {
        return this.f49184B;
    }

    public long p() {
        return this.f49186u;
    }

    @Override // p356x1.C
    public long r() {
        return ((C) S.l(this.f49189x)).r();
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f49184B;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f49186u) ? j10 : j11;
        this.f49184B = -9223372036854775807L;
        return ((C) S.l(this.f49189x)).s(zVarArr, zArr, b0VarArr, zArr2, j12);
    }

    @Override // p356x1.C
    public m0 t() {
        return ((C) S.l(this.f49189x)).t();
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        ((C) S.l(this.f49189x)).u(j10, z10);
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) S.l(this.f49190y)).g(this);
    }

    public void w(long j10) {
        this.f49184B = j10;
    }

    public void x() {
        if (this.f49189x != null) {
            ((D) C1774a.f(this.f49188w)).e(this.f49189x);
        }
    }

    public void y(D d10) {
        C1774a.h(this.f49188w == null);
        this.f49188w = d10;
    }
}
