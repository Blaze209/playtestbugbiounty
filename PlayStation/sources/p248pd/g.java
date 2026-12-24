package p248pd;

import java.io.IOException;
import p353wd.d;
import p353wd.e;
import p353wd.f;
import p353wd.i;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends i.d<g> implements r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final g f43465A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static s<g> f43466B = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43467v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43468w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43469x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f43470y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43471z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<g> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public g d(e eVar, p353wd.g gVar) {
            return new g(eVar, gVar);
        }
    }

    static {
        g gVar = new g(true);
        f43465A = gVar;
        gVar.J();
    }

    public static g F() {
        return f43465A;
    }

    private void J() {
        this.f43469x = 0;
    }

    public static b K() {
        return b.z();
    }

    public static b L(g gVar) {
        return K().n(gVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public g a() {
        return f43465A;
    }

    public int H() {
        return this.f43469x;
    }

    public boolean I() {
        return (this.f43468w & 1) == 1;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b f() {
        return K();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b d() {
        return L(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43471z;
        if (i10 != -1) {
            return i10;
        }
        int iO = ((this.f43468w & 1) == 1 ? f.o(1, this.f43469x) : 0) + v() + this.f43467v.size();
        this.f43471z = iO;
        return iO;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43468w & 1) == 1) {
            fVar.a0(1, this.f43469x);
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43467v);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43470y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (u()) {
            this.f43470y = (byte) 1;
            return true;
        }
        this.f43470y = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<g> i() {
        return f43466B;
    }

    private g(i.c<g, ?> cVar) {
        super(cVar);
        this.f43470y = (byte) -1;
        this.f43471z = -1;
        this.f43467v = cVar.m();
    }

    private g(boolean z10) {
        this.f43470y = (byte) -1;
        this.f43471z = -1;
        this.f43467v = d.f48265q;
    }

    private g(e eVar, p353wd.g gVar) {
        this.f43470y = (byte) -1;
        this.f43471z = -1;
        J();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK != 8) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                this.f43468w |= 1;
                                this.f43469x = eVar.s();
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43467v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43467v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<g, b> implements r {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43472w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43473x;

        private b() {
            B();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b n(g gVar) {
            if (gVar == g.F()) {
                return this;
            }
            if (gVar.I()) {
                F(gVar.H());
            }
            u(gVar);
            o(m().c(gVar.f43467v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, p353wd.g gVar) throws Throwable {
            g gVar2 = null;
            try {
                try {
                    g gVarD = g.f43466B.d(eVar, gVar);
                    if (gVarD != null) {
                        n(gVarD);
                    }
                    return this;
                } catch (k e10) {
                    g gVar3 = (g) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        gVar2 = gVar3;
                        if (gVar2 != null) {
                            n(gVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (gVar2 != null) {
                    n(gVar2);
                }
                throw th;
            }
        }

        public b F(int i10) {
            this.f43472w |= 1;
            this.f43473x = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public g b() {
            g gVarX = x();
            if (gVarX.h()) {
                return gVarX;
            }
            throw p353wd.a.AbstractC0571a.k(gVarX);
        }

        public g x() {
            g gVar = new g(this);
            int i10 = (this.f43472w & 1) != 1 ? 0 : 1;
            gVar.f43469x = this.f43473x;
            gVar.f43468w = i10;
            return gVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void B() {
        }
    }
}
