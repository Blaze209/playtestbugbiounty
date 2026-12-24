package p248pd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.e;
import p353wd.g;
import p353wd.i;
import p353wd.j;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends i implements r {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final f f43438C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static s<f> f43439D = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private byte f43440A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43441B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p353wd.d f43442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f43444w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<h> f43445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private h f43446y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private d f43447z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<f> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public f d(e eVar, g gVar) {
            return new f(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements j.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<c> f43456x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43458q;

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
            this.f43458q = i11;
        }

        public static c b(int i10) {
            if (i10 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43458q;
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements j.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<d> f43462x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43464q;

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
            this.f43464q = i11;
        }

        public static d b(int i10) {
            if (i10 == 0) {
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43464q;
        }
    }

    static {
        f fVar = new f(true);
        f43438C = fVar;
        fVar.J();
    }

    public static f B() {
        return f43438C;
    }

    private void J() {
        this.f43444w = c.RETURNS_CONSTANT;
        this.f43445x = Collections.emptyList();
        this.f43446y = h.H();
        this.f43447z = d.AT_MOST_ONCE;
    }

    public static b K() {
        return b.v();
    }

    public static b L(f fVar) {
        return K().n(fVar);
    }

    public h A() {
        return this.f43446y;
    }

    public h C(int i10) {
        return this.f43445x.get(i10);
    }

    public int D() {
        return this.f43445x.size();
    }

    public c E() {
        return this.f43444w;
    }

    public d F() {
        return this.f43447z;
    }

    public boolean G() {
        return (this.f43443v & 2) == 2;
    }

    public boolean H() {
        return (this.f43443v & 1) == 1;
    }

    public boolean I() {
        return (this.f43443v & 4) == 4;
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
        int i10 = this.f43441B;
        if (i10 != -1) {
            return i10;
        }
        int iH = (this.f43443v & 1) == 1 ? p353wd.f.h(1, this.f43444w.a()) : 0;
        for (int i11 = 0; i11 < this.f43445x.size(); i11++) {
            iH += p353wd.f.s(2, this.f43445x.get(i11));
        }
        if ((this.f43443v & 2) == 2) {
            iH += p353wd.f.s(3, this.f43446y);
        }
        if ((this.f43443v & 4) == 4) {
            iH += p353wd.f.h(4, this.f43447z.a());
        }
        int size = iH + this.f43442u.size();
        this.f43441B = size;
        return size;
    }

    @Override // p353wd.q
    public void g(p353wd.f fVar) throws IOException {
        e();
        if ((this.f43443v & 1) == 1) {
            fVar.S(1, this.f43444w.a());
        }
        for (int i10 = 0; i10 < this.f43445x.size(); i10++) {
            fVar.d0(2, this.f43445x.get(i10));
        }
        if ((this.f43443v & 2) == 2) {
            fVar.d0(3, this.f43446y);
        }
        if ((this.f43443v & 4) == 4) {
            fVar.S(4, this.f43447z.a());
        }
        fVar.i0(this.f43442u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43440A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < D(); i10++) {
            if (!C(i10).h()) {
                this.f43440A = (byte) 0;
                return false;
            }
        }
        if (!G() || A().h()) {
            this.f43440A = (byte) 1;
            return true;
        }
        this.f43440A = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<f> i() {
        return f43439D;
    }

    private f(i.b bVar) {
        super(bVar);
        this.f43440A = (byte) -1;
        this.f43441B = -1;
        this.f43442u = bVar.m();
    }

    private f(boolean z10) {
        this.f43440A = (byte) -1;
        this.f43441B = -1;
        this.f43442u = p353wd.d.f48265q;
    }

    private f(e eVar, g gVar) {
        this.f43440A = (byte) -1;
        this.f43441B = -1;
        J();
        wd.d.b bVarW = p353wd.d.w();
        p353wd.f fVarJ = p353wd.f.J(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            int iN = eVar.n();
                            c cVarB = c.b(iN);
                            if (cVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN);
                            } else {
                                this.f43443v |= 1;
                                this.f43444w = cVarB;
                            }
                        } else if (iK == 18) {
                            if ((c10 & 2) != 2) {
                                this.f43445x = new ArrayList();
                                c10 = 2;
                            }
                            this.f43445x.add((h) eVar.u(h.f43475G, gVar));
                        } else if (iK == 26) {
                            h.b bVarD = (this.f43443v & 2) == 2 ? this.f43446y.d() : null;
                            h hVar = (h) eVar.u(h.f43475G, gVar);
                            this.f43446y = hVar;
                            if (bVarD != null) {
                                bVarD.n(hVar);
                                this.f43446y = bVarD.s();
                            }
                            this.f43443v |= 2;
                        } else if (iK != 32) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            int iN2 = eVar.n();
                            d dVarB = d.b(iN2);
                            if (dVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN2);
                            } else {
                                this.f43443v |= 4;
                                this.f43447z = dVarB;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f43445x = Collections.unmodifiableList(this.f43445x);
                    }
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43442u = bVarW.t();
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
        if ((c10 & 2) == 2) {
            this.f43445x = Collections.unmodifiableList(this.f43445x);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43442u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<f, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43448u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private c f43449v = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List<h> f43450w = Collections.emptyList();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private h f43451x = h.H();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private d f43452y = d.AT_MOST_ONCE;

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43448u & 2) != 2) {
                this.f43450w = new ArrayList(this.f43450w);
                this.f43448u |= 2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            f fVar = null;
            try {
                try {
                    f fVarD = f.f43439D.d(eVar, gVar);
                    if (fVarD != null) {
                        n(fVarD);
                    }
                    return this;
                } catch (k e10) {
                    f fVar2 = (f) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        fVar = fVar2;
                        if (fVar != null) {
                            n(fVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fVar != null) {
                    n(fVar);
                }
                throw th;
            }
        }

        public b C(c cVar) {
            cVar.getClass();
            this.f43448u |= 1;
            this.f43449v = cVar;
            return this;
        }

        public b E(d dVar) {
            dVar.getClass();
            this.f43448u |= 8;
            this.f43452y = dVar;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public f b() {
            f fVarS = s();
            if (fVarS.h()) {
                return fVarS;
            }
            throw p353wd.a.AbstractC0571a.k(fVarS);
        }

        public f s() {
            f fVar = new f(this);
            int i10 = this.f43448u;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            fVar.f43444w = this.f43449v;
            if ((this.f43448u & 2) == 2) {
                this.f43450w = Collections.unmodifiableList(this.f43450w);
                this.f43448u &= -3;
            }
            fVar.f43445x = this.f43450w;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            fVar.f43446y = this.f43451x;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            fVar.f43447z = this.f43452y;
            fVar.f43443v = i11;
            return fVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        public b y(h hVar) {
            if ((this.f43448u & 4) != 4 || this.f43451x == h.H()) {
                this.f43451x = hVar;
            } else {
                this.f43451x = h.V(this.f43451x).n(hVar).s();
            }
            this.f43448u |= 4;
            return this;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b n(f fVar) {
            if (fVar == f.B()) {
                return this;
            }
            if (fVar.H()) {
                C(fVar.E());
            }
            if (!fVar.f43445x.isEmpty()) {
                if (this.f43450w.isEmpty()) {
                    this.f43450w = fVar.f43445x;
                    this.f43448u &= -3;
                } else {
                    w();
                    this.f43450w.addAll(fVar.f43445x);
                }
            }
            if (fVar.G()) {
                y(fVar.A());
            }
            if (fVar.I()) {
                E(fVar.F());
            }
            o(m().c(fVar.f43442u));
            return this;
        }

        private void x() {
        }
    }
}
