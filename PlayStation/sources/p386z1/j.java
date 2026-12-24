package p386z1;

import G1.C0708i;
import G1.O;
import Z0.C1276u;
import Z0.I;
import p037c1.C;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;

/* JADX INFO: compiled from: ContainerMediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f50443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f50444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f50445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f50446r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f50447s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f50448t;

    public j(InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, int i10, Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, f fVar) {
        super(interfaceC2176g, oVar, c1276u, i10, obj, j10, j11, j12, j13, j14);
        this.f50443o = i11;
        this.f50444p = j15;
        this.f50445q = fVar;
    }

    private void m(c cVar) {
        if (I.p(this.f50407d.f12336m)) {
            C1276u c1276u = this.f50407d;
            int i10 = c1276u.f12320I;
            if ((i10 <= 1 && c1276u.f12321J <= 1) || i10 == -1 || c1276u.f12321J == -1) {
                return;
            }
            O oE = cVar.e(0, 4);
            C1276u c1276u2 = this.f50407d;
            int i11 = c1276u2.f12321J * c1276u2.f12320I;
            long j10 = (this.f50411h - this.f50410g) / ((long) i11);
            for (int i12 = 1; i12 < i11; i12++) {
                oE.b(new C(), 0);
                oE.a(((long) i12) * j10, 0, 0, 0, null);
            }
        }
    }

    @Override // C1.l.e
    public final void b() {
        c cVarJ = j();
        if (this.f50446r == 0) {
            cVarJ.b(this.f50444p);
            f fVar = this.f50445q;
            f.b bVarL = l(cVarJ);
            long j10 = this.f50375k;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f50444p;
            long j12 = this.f50376l;
            fVar.c(bVarL, j11, j12 == -9223372036854775807L ? -9223372036854775807L : j12 - this.f50444p);
        }
        try {
            o oVarE = this.f50405b.e(this.f50446r);
            F f10 = this.f50412i;
            C0708i c0708i = new C0708i(f10, oVarE.f32414g, f10.a(oVarE));
            do {
                try {
                    if (this.f50447s) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f50446r = c0708i.getPosition() - this.f50405b.f32414g;
                    throw th;
                }
            } while (this.f50445q.a(c0708i));
            m(cVarJ);
            this.f50446r = c0708i.getPosition() - this.f50405b.f32414g;
            n.a(this.f50412i);
            this.f50448t = !this.f50447s;
        } catch (Throwable th2) {
            n.a(this.f50412i);
            throw th2;
        }
    }

    @Override // C1.l.e
    public final void c() {
        this.f50447s = true;
    }

    @Override // p386z1.m
    public long g() {
        return this.f50455j + ((long) this.f50443o);
    }

    @Override // p386z1.m
    public boolean h() {
        return this.f50448t;
    }

    protected f.b l(c cVar) {
        return cVar;
    }
}
