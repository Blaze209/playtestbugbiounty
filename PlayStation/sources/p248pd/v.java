package p248pd;

import java.io.IOException;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.j;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends i implements r {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final v f43790E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static s<v> f43791F = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f43792A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private d f43793B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private byte f43794C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43795D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p353wd.d f43796u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43797v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43798w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43799x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f43800y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43801z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<v> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public v d(e eVar, g gVar) {
            return new v(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements j.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<c> f43812x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43814q;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements j.b<c> {
            a() {
            }

            @Override // wd.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(int i10) {
                return c.b(i10);
            }
        }

        c(int i10, int i11) {
            this.f43814q = i11;
        }

        public static c b(int i10) {
            if (i10 == 0) {
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43814q;
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements j.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<d> f43818x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43820q;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements j.b<d> {
            a() {
            }

            @Override // wd.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int i10) {
                return d.b(i10);
            }
        }

        d(int i10, int i11) {
            this.f43820q = i11;
        }

        public static d b(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43820q;
        }
    }

    static {
        v vVar = new v(true);
        f43790E = vVar;
        vVar.O();
    }

    public static v B() {
        return f43790E;
    }

    private void O() {
        this.f43798w = 0;
        this.f43799x = 0;
        this.f43800y = c.ERROR;
        this.f43801z = 0;
        this.f43792A = 0;
        this.f43793B = d.LANGUAGE_VERSION;
    }

    public static b P() {
        return b.v();
    }

    public static b Q(v vVar) {
        return P().n(vVar);
    }

    public int C() {
        return this.f43801z;
    }

    public c D() {
        return this.f43800y;
    }

    public int E() {
        return this.f43792A;
    }

    public int F() {
        return this.f43798w;
    }

    public int G() {
        return this.f43799x;
    }

    public d H() {
        return this.f43793B;
    }

    public boolean I() {
        return (this.f43797v & 8) == 8;
    }

    public boolean J() {
        return (this.f43797v & 4) == 4;
    }

    public boolean K() {
        return (this.f43797v & 16) == 16;
    }

    public boolean L() {
        return (this.f43797v & 1) == 1;
    }

    public boolean M() {
        return (this.f43797v & 2) == 2;
    }

    public boolean N() {
        return (this.f43797v & 32) == 32;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b f() {
        return P();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b d() {
        return Q(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43795D;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43797v & 1) == 1 ? f.o(1, this.f43798w) : 0;
        if ((this.f43797v & 2) == 2) {
            iO += f.o(2, this.f43799x);
        }
        if ((this.f43797v & 4) == 4) {
            iO += f.h(3, this.f43800y.a());
        }
        if ((this.f43797v & 8) == 8) {
            iO += f.o(4, this.f43801z);
        }
        if ((this.f43797v & 16) == 16) {
            iO += f.o(5, this.f43792A);
        }
        if ((this.f43797v & 32) == 32) {
            iO += f.h(6, this.f43793B.a());
        }
        int size = iO + this.f43796u.size();
        this.f43795D = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        if ((this.f43797v & 1) == 1) {
            fVar.a0(1, this.f43798w);
        }
        if ((this.f43797v & 2) == 2) {
            fVar.a0(2, this.f43799x);
        }
        if ((this.f43797v & 4) == 4) {
            fVar.S(3, this.f43800y.a());
        }
        if ((this.f43797v & 8) == 8) {
            fVar.a0(4, this.f43801z);
        }
        if ((this.f43797v & 16) == 16) {
            fVar.a0(5, this.f43792A);
        }
        if ((this.f43797v & 32) == 32) {
            fVar.S(6, this.f43793B.a());
        }
        fVar.i0(this.f43796u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43794C;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f43794C = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<v> i() {
        return f43791F;
    }

    private v(i.b bVar) {
        super(bVar);
        this.f43794C = (byte) -1;
        this.f43795D = -1;
        this.f43796u = bVar.m();
    }

    private v(boolean z10) {
        this.f43794C = (byte) -1;
        this.f43795D = -1;
        this.f43796u = p353wd.d.f48265q;
    }

    private v(e eVar, g gVar) {
        this.f43794C = (byte) -1;
        this.f43795D = -1;
        O();
        wd.d.b bVarW = p353wd.d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f43797v |= 1;
                            this.f43798w = eVar.s();
                        } else if (iK == 16) {
                            this.f43797v |= 2;
                            this.f43799x = eVar.s();
                        } else if (iK == 24) {
                            int iN = eVar.n();
                            c cVarB = c.b(iN);
                            if (cVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN);
                            } else {
                                this.f43797v |= 4;
                                this.f43800y = cVarB;
                            }
                        } else if (iK == 32) {
                            this.f43797v |= 8;
                            this.f43801z = eVar.s();
                        } else if (iK == 40) {
                            this.f43797v |= 16;
                            this.f43792A = eVar.s();
                        } else if (iK != 48) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            int iN2 = eVar.n();
                            d dVarB = d.b(iN2);
                            if (dVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN2);
                            } else {
                                this.f43797v |= 32;
                                this.f43793B = dVarB;
                            }
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43796u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43796u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<v, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43803u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43804v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43805w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43807y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43808z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f43806x = c.ERROR;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private d f43802A = d.LANGUAGE_VERSION;

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        public b B(c cVar) {
            cVar.getClass();
            this.f43803u |= 4;
            this.f43806x = cVar;
            return this;
        }

        public b C(int i10) {
            this.f43803u |= 16;
            this.f43808z = i10;
            return this;
        }

        public b E(int i10) {
            this.f43803u |= 1;
            this.f43804v = i10;
            return this;
        }

        public b F(int i10) {
            this.f43803u |= 2;
            this.f43805w = i10;
            return this;
        }

        public b G(d dVar) {
            dVar.getClass();
            this.f43803u |= 32;
            this.f43802A = dVar;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public v b() {
            v vVarS = s();
            if (vVarS.h()) {
                return vVarS;
            }
            throw p353wd.a.AbstractC0571a.k(vVarS);
        }

        public v s() {
            v vVar = new v(this);
            int i10 = this.f43803u;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            vVar.f43798w = this.f43804v;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            vVar.f43799x = this.f43805w;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            vVar.f43800y = this.f43806x;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            vVar.f43801z = this.f43807y;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            vVar.f43792A = this.f43808z;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            vVar.f43793B = this.f43802A;
            vVar.f43797v = i11;
            return vVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b n(v vVar) {
            if (vVar == v.B()) {
                return this;
            }
            if (vVar.L()) {
                E(vVar.F());
            }
            if (vVar.M()) {
                F(vVar.G());
            }
            if (vVar.J()) {
                B(vVar.D());
            }
            if (vVar.I()) {
                z(vVar.C());
            }
            if (vVar.K()) {
                C(vVar.E());
            }
            if (vVar.N()) {
                G(vVar.H());
            }
            o(m().c(vVar.f43796u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            v vVar = null;
            try {
                try {
                    v vVarD = v.f43791F.d(eVar, gVar);
                    if (vVarD != null) {
                        n(vVarD);
                    }
                    return this;
                } catch (k e10) {
                    v vVar2 = (v) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        vVar = vVar2;
                        if (vVar != null) {
                            n(vVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (vVar != null) {
                    n(vVar);
                }
                throw th;
            }
        }

        public b z(int i10) {
            this.f43803u |= 8;
            this.f43807y = i10;
            return this;
        }

        private void w() {
        }
    }
}
