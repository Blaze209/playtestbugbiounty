package p248pd;

import java.io.IOException;
import p353wd.d;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends i.d<u> implements r {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final u f43771F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static s<u> f43772G = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f43773A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private q f43774B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f43775C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private byte f43776D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f43777E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43778v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43779w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43780x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43781y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f43782z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<u> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public u d(e eVar, g gVar) {
            return new u(eVar, gVar);
        }
    }

    static {
        u uVar = new u(true);
        f43771F = uVar;
        uVar.Y();
    }

    public static u K() {
        return f43771F;
    }

    private void Y() {
        this.f43780x = 0;
        this.f43781y = 0;
        this.f43782z = q.Z();
        this.f43773A = 0;
        this.f43774B = q.Z();
        this.f43775C = 0;
    }

    public static b Z() {
        return b.z();
    }

    public static b a0(u uVar) {
        return Z().n(uVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public u a() {
        return f43771F;
    }

    public int M() {
        return this.f43780x;
    }

    public int N() {
        return this.f43781y;
    }

    public q O() {
        return this.f43782z;
    }

    public int P() {
        return this.f43773A;
    }

    public q Q() {
        return this.f43774B;
    }

    public int R() {
        return this.f43775C;
    }

    public boolean S() {
        return (this.f43779w & 1) == 1;
    }

    public boolean T() {
        return (this.f43779w & 2) == 2;
    }

    public boolean U() {
        return (this.f43779w & 4) == 4;
    }

    public boolean V() {
        return (this.f43779w & 8) == 8;
    }

    public boolean W() {
        return (this.f43779w & 16) == 16;
    }

    public boolean X() {
        return (this.f43779w & 32) == 32;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return Z();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return a0(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43777E;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43779w & 1) == 1 ? f.o(1, this.f43780x) : 0;
        if ((this.f43779w & 2) == 2) {
            iO += f.o(2, this.f43781y);
        }
        if ((this.f43779w & 4) == 4) {
            iO += f.s(3, this.f43782z);
        }
        if ((this.f43779w & 16) == 16) {
            iO += f.s(4, this.f43774B);
        }
        if ((this.f43779w & 8) == 8) {
            iO += f.o(5, this.f43773A);
        }
        if ((this.f43779w & 32) == 32) {
            iO += f.o(6, this.f43775C);
        }
        int iV = iO + v() + this.f43778v.size();
        this.f43777E = iV;
        return iV;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43779w & 1) == 1) {
            fVar.a0(1, this.f43780x);
        }
        if ((this.f43779w & 2) == 2) {
            fVar.a0(2, this.f43781y);
        }
        if ((this.f43779w & 4) == 4) {
            fVar.d0(3, this.f43782z);
        }
        if ((this.f43779w & 16) == 16) {
            fVar.d0(4, this.f43774B);
        }
        if ((this.f43779w & 8) == 8) {
            fVar.a0(5, this.f43773A);
        }
        if ((this.f43779w & 32) == 32) {
            fVar.a0(6, this.f43775C);
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43778v);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43776D;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!T()) {
            this.f43776D = (byte) 0;
            return false;
        }
        if (U() && !O().h()) {
            this.f43776D = (byte) 0;
            return false;
        }
        if (W() && !Q().h()) {
            this.f43776D = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43776D = (byte) 1;
            return true;
        }
        this.f43776D = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<u> i() {
        return f43772G;
    }

    private u(i.c<u, ?> cVar) {
        super(cVar);
        this.f43776D = (byte) -1;
        this.f43777E = -1;
        this.f43778v = cVar.m();
    }

    private u(boolean z10) {
        this.f43776D = (byte) -1;
        this.f43777E = -1;
        this.f43778v = d.f48265q;
    }

    private u(e eVar, g gVar) {
        q.c cVarD;
        this.f43776D = (byte) -1;
        this.f43777E = -1;
        Y();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f43779w |= 1;
                            this.f43780x = eVar.s();
                        } else if (iK != 16) {
                            if (iK == 26) {
                                cVarD = (this.f43779w & 4) == 4 ? this.f43782z.d() : null;
                                q qVar = (q) eVar.u(q.f43655O, gVar);
                                this.f43782z = qVar;
                                if (cVarD != null) {
                                    cVarD.n(qVar);
                                    this.f43782z = cVarD.x();
                                }
                                this.f43779w |= 4;
                            } else if (iK == 34) {
                                cVarD = (this.f43779w & 16) == 16 ? this.f43774B.d() : null;
                                q qVar2 = (q) eVar.u(q.f43655O, gVar);
                                this.f43774B = qVar2;
                                if (cVarD != null) {
                                    cVarD.n(qVar2);
                                    this.f43774B = cVarD.x();
                                }
                                this.f43779w |= 16;
                            } else if (iK == 40) {
                                this.f43779w |= 8;
                                this.f43773A = eVar.s();
                            } else if (iK != 48) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                this.f43779w |= 32;
                                this.f43775C = eVar.s();
                            }
                        } else {
                            this.f43779w |= 2;
                            this.f43781y = eVar.s();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43778v = bVarW.t();
                    }
                    n();
                    throw th;
                }
            } catch (k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new k(e11.getMessage()).i(this);
            }
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43778v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<u, b> implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f43783A;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private int f43785C;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43786w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43787x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43788y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private q f43789z = q.Z();

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private q f43784B = q.Z();

        private b() {
            B();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b n(u uVar) {
            if (uVar == u.K()) {
                return this;
            }
            if (uVar.S()) {
                H(uVar.M());
            }
            if (uVar.T()) {
                I(uVar.N());
            }
            if (uVar.U()) {
                F(uVar.O());
            }
            if (uVar.V()) {
                J(uVar.P());
            }
            if (uVar.W()) {
                G(uVar.Q());
            }
            if (uVar.X()) {
                K(uVar.R());
            }
            u(uVar);
            o(m().c(uVar.f43778v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            u uVar = null;
            try {
                try {
                    u uVarD = u.f43772G.d(eVar, gVar);
                    if (uVarD != null) {
                        n(uVarD);
                    }
                    return this;
                } catch (k e10) {
                    u uVar2 = (u) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        uVar = uVar2;
                        if (uVar != null) {
                            n(uVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (uVar != null) {
                    n(uVar);
                }
                throw th;
            }
        }

        public b F(q qVar) {
            if ((this.f43786w & 4) != 4 || this.f43789z == q.Z()) {
                this.f43789z = qVar;
            } else {
                this.f43789z = q.A0(this.f43789z).n(qVar).x();
            }
            this.f43786w |= 4;
            return this;
        }

        public b G(q qVar) {
            if ((this.f43786w & 16) != 16 || this.f43784B == q.Z()) {
                this.f43784B = qVar;
            } else {
                this.f43784B = q.A0(this.f43784B).n(qVar).x();
            }
            this.f43786w |= 16;
            return this;
        }

        public b H(int i10) {
            this.f43786w |= 1;
            this.f43787x = i10;
            return this;
        }

        public b I(int i10) {
            this.f43786w |= 2;
            this.f43788y = i10;
            return this;
        }

        public b J(int i10) {
            this.f43786w |= 8;
            this.f43783A = i10;
            return this;
        }

        public b K(int i10) {
            this.f43786w |= 32;
            this.f43785C = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public u b() {
            u uVarX = x();
            if (uVarX.h()) {
                return uVarX;
            }
            throw p353wd.a.AbstractC0571a.k(uVarX);
        }

        public u x() {
            u uVar = new u(this);
            int i10 = this.f43786w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            uVar.f43780x = this.f43787x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            uVar.f43781y = this.f43788y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            uVar.f43782z = this.f43789z;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            uVar.f43773A = this.f43783A;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            uVar.f43774B = this.f43784B;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            uVar.f43775C = this.f43785C;
            uVar.f43779w = i11;
            return uVar;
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
