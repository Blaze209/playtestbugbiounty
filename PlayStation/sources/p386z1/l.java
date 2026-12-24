package p386z1;

import G1.C0708i;
import Z0.C1276u;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;

/* JADX INFO: compiled from: InitializationChunk.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f50451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f.b f50452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f50453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f50454m;

    public l(InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, int i10, Object obj, f fVar) {
        super(interfaceC2176g, oVar, 2, c1276u, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f50451j = fVar;
    }

    @Override // C1.l.e
    public void b() {
        if (this.f50453l == 0) {
            this.f50451j.c(this.f50452k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            o oVarE = this.f50405b.e(this.f50453l);
            F f10 = this.f50412i;
            C0708i c0708i = new C0708i(f10, oVarE.f32414g, f10.a(oVarE));
            while (!this.f50454m && this.f50451j.a(c0708i)) {
                try {
                } catch (Throwable th) {
                    this.f50453l = c0708i.getPosition() - this.f50405b.f32414g;
                    throw th;
                }
            }
            this.f50453l = c0708i.getPosition() - this.f50405b.f32414g;
            n.a(this.f50412i);
        } catch (Throwable th2) {
            n.a(this.f50412i);
            throw th2;
        }
    }

    @Override // C1.l.e
    public void c() {
        this.f50454m = true;
    }

    public void g(f.b bVar) {
        this.f50452k = bVar;
    }
}
