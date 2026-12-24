package p248pd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.d;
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
public final class h extends i implements r {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final h f43474F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static s<h> f43475G = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f43476A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<h> f43477B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<h> f43478C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private byte f43479D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f43480E;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43481u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43482v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43483w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43484x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f43485y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f43486z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<h> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public h d(e eVar, g gVar) {
            return new h(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements j.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<c> f43498x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43500q;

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
            this.f43500q = i11;
        }

        public static c b(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43500q;
        }
    }

    static {
        h hVar = new h(true);
        f43474F = hVar;
        hVar.T();
    }

    public static h H() {
        return f43474F;
    }

    private void T() {
        this.f43483w = 0;
        this.f43484x = 0;
        this.f43485y = c.TRUE;
        this.f43486z = q.Z();
        this.f43476A = 0;
        this.f43477B = Collections.emptyList();
        this.f43478C = Collections.emptyList();
    }

    public static b U() {
        return b.v();
    }

    public static b V(h hVar) {
        return U().n(hVar);
    }

    public h E(int i10) {
        return this.f43477B.get(i10);
    }

    public int F() {
        return this.f43477B.size();
    }

    public c G() {
        return this.f43485y;
    }

    public int I() {
        return this.f43483w;
    }

    public q J() {
        return this.f43486z;
    }

    public int K() {
        return this.f43476A;
    }

    public h L(int i10) {
        return this.f43478C.get(i10);
    }

    public int M() {
        return this.f43478C.size();
    }

    public int N() {
        return this.f43484x;
    }

    public boolean O() {
        return (this.f43482v & 4) == 4;
    }

    public boolean P() {
        return (this.f43482v & 1) == 1;
    }

    public boolean Q() {
        return (this.f43482v & 8) == 8;
    }

    public boolean R() {
        return (this.f43482v & 16) == 16;
    }

    public boolean S() {
        return (this.f43482v & 2) == 2;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b f() {
        return U();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b d() {
        return V(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43480E;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43482v & 1) == 1 ? f.o(1, this.f43483w) : 0;
        if ((this.f43482v & 2) == 2) {
            iO += f.o(2, this.f43484x);
        }
        if ((this.f43482v & 4) == 4) {
            iO += f.h(3, this.f43485y.a());
        }
        if ((this.f43482v & 8) == 8) {
            iO += f.s(4, this.f43486z);
        }
        if ((this.f43482v & 16) == 16) {
            iO += f.o(5, this.f43476A);
        }
        for (int i11 = 0; i11 < this.f43477B.size(); i11++) {
            iO += f.s(6, this.f43477B.get(i11));
        }
        for (int i12 = 0; i12 < this.f43478C.size(); i12++) {
            iO += f.s(7, this.f43478C.get(i12));
        }
        int size = iO + this.f43481u.size();
        this.f43480E = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        if ((this.f43482v & 1) == 1) {
            fVar.a0(1, this.f43483w);
        }
        if ((this.f43482v & 2) == 2) {
            fVar.a0(2, this.f43484x);
        }
        if ((this.f43482v & 4) == 4) {
            fVar.S(3, this.f43485y.a());
        }
        if ((this.f43482v & 8) == 8) {
            fVar.d0(4, this.f43486z);
        }
        if ((this.f43482v & 16) == 16) {
            fVar.a0(5, this.f43476A);
        }
        for (int i10 = 0; i10 < this.f43477B.size(); i10++) {
            fVar.d0(6, this.f43477B.get(i10));
        }
        for (int i11 = 0; i11 < this.f43478C.size(); i11++) {
            fVar.d0(7, this.f43478C.get(i11));
        }
        fVar.i0(this.f43481u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43479D;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (Q() && !J().h()) {
            this.f43479D = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < F(); i10++) {
            if (!E(i10).h()) {
                this.f43479D = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < M(); i11++) {
            if (!L(i11).h()) {
                this.f43479D = (byte) 0;
                return false;
            }
        }
        this.f43479D = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<h> i() {
        return f43475G;
    }

    private h(i.b bVar) {
        super(bVar);
        this.f43479D = (byte) -1;
        this.f43480E = -1;
        this.f43481u = bVar.m();
    }

    private h(boolean z10) {
        this.f43479D = (byte) -1;
        this.f43480E = -1;
        this.f43481u = d.f48265q;
    }

    private h(e eVar, g gVar) {
        this.f43479D = (byte) -1;
        this.f43480E = -1;
        T();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f43482v |= 1;
                            this.f43483w = eVar.s();
                        } else if (iK == 16) {
                            this.f43482v |= 2;
                            this.f43484x = eVar.s();
                        } else if (iK == 24) {
                            int iN = eVar.n();
                            c cVarB = c.b(iN);
                            if (cVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN);
                            } else {
                                this.f43482v |= 4;
                                this.f43485y = cVarB;
                            }
                        } else if (iK == 34) {
                            q.c cVarD = (this.f43482v & 8) == 8 ? this.f43486z.d() : null;
                            q qVar = (q) eVar.u(q.f43655O, gVar);
                            this.f43486z = qVar;
                            if (cVarD != null) {
                                cVarD.n(qVar);
                                this.f43486z = cVarD.x();
                            }
                            this.f43482v |= 8;
                        } else if (iK == 40) {
                            this.f43482v |= 16;
                            this.f43476A = eVar.s();
                        } else if (iK == 50) {
                            if ((i10 & 32) != 32) {
                                this.f43477B = new ArrayList();
                                i10 |= 32;
                            }
                            this.f43477B.add((h) eVar.u(f43475G, gVar));
                        } else if (iK != 58) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            if ((i10 & 64) != 64) {
                                this.f43478C = new ArrayList();
                                i10 |= 64;
                            }
                            this.f43478C.add((h) eVar.u(f43475G, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f43477B = Collections.unmodifiableList(this.f43477B);
                    }
                    if ((i10 & 64) == 64) {
                        this.f43478C = Collections.unmodifiableList(this.f43478C);
                    }
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43481u = bVarW.t();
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
        if ((i10 & 32) == 32) {
            this.f43477B = Collections.unmodifiableList(this.f43477B);
        }
        if ((i10 & 64) == 64) {
            this.f43478C = Collections.unmodifiableList(this.f43478C);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43481u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<h, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43489u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43490v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43491w;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43494z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f43492x = c.TRUE;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private q f43493y = q.Z();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private List<h> f43487A = Collections.emptyList();

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private List<h> f43488B = Collections.emptyList();

        private b() {
            y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43489u & 32) != 32) {
                this.f43487A = new ArrayList(this.f43487A);
                this.f43489u |= 32;
            }
        }

        private void x() {
            if ((this.f43489u & 64) != 64) {
                this.f43488B = new ArrayList(this.f43488B);
                this.f43489u |= 64;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            h hVar = null;
            try {
                try {
                    h hVarD = h.f43475G.d(eVar, gVar);
                    if (hVarD != null) {
                        n(hVarD);
                    }
                    return this;
                } catch (k e10) {
                    h hVar2 = (h) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        hVar = hVar2;
                        if (hVar != null) {
                            n(hVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (hVar != null) {
                    n(hVar);
                }
                throw th;
            }
        }

        public b C(q qVar) {
            if ((this.f43489u & 8) != 8 || this.f43493y == q.Z()) {
                this.f43493y = qVar;
            } else {
                this.f43493y = q.A0(this.f43493y).n(qVar).x();
            }
            this.f43489u |= 8;
            return this;
        }

        public b E(c cVar) {
            cVar.getClass();
            this.f43489u |= 4;
            this.f43492x = cVar;
            return this;
        }

        public b F(int i10) {
            this.f43489u |= 1;
            this.f43490v = i10;
            return this;
        }

        public b G(int i10) {
            this.f43489u |= 16;
            this.f43494z = i10;
            return this;
        }

        public b H(int i10) {
            this.f43489u |= 2;
            this.f43491w = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public h b() {
            h hVarS = s();
            if (hVarS.h()) {
                return hVarS;
            }
            throw p353wd.a.AbstractC0571a.k(hVarS);
        }

        public h s() {
            h hVar = new h(this);
            int i10 = this.f43489u;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            hVar.f43483w = this.f43490v;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            hVar.f43484x = this.f43491w;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            hVar.f43485y = this.f43492x;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            hVar.f43486z = this.f43493y;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            hVar.f43476A = this.f43494z;
            if ((this.f43489u & 32) == 32) {
                this.f43487A = Collections.unmodifiableList(this.f43487A);
                this.f43489u &= -33;
            }
            hVar.f43477B = this.f43487A;
            if ((this.f43489u & 64) == 64) {
                this.f43488B = Collections.unmodifiableList(this.f43488B);
                this.f43489u &= -65;
            }
            hVar.f43478C = this.f43488B;
            hVar.f43482v = i11;
            return hVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b n(h hVar) {
            if (hVar == h.H()) {
                return this;
            }
            if (hVar.P()) {
                F(hVar.I());
            }
            if (hVar.S()) {
                H(hVar.N());
            }
            if (hVar.O()) {
                E(hVar.G());
            }
            if (hVar.Q()) {
                C(hVar.J());
            }
            if (hVar.R()) {
                G(hVar.K());
            }
            if (!hVar.f43477B.isEmpty()) {
                if (this.f43487A.isEmpty()) {
                    this.f43487A = hVar.f43477B;
                    this.f43489u &= -33;
                } else {
                    w();
                    this.f43487A.addAll(hVar.f43477B);
                }
            }
            if (!hVar.f43478C.isEmpty()) {
                if (this.f43488B.isEmpty()) {
                    this.f43488B = hVar.f43478C;
                    this.f43489u &= -65;
                } else {
                    x();
                    this.f43488B.addAll(hVar.f43478C);
                }
            }
            o(m().c(hVar.f43481u));
            return this;
        }

        private void y() {
        }
    }
}
