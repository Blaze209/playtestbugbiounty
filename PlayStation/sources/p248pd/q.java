package p248pd;

import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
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
public final class q extends i.d<q> implements r {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final q f43654N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static s<q> f43655O = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private q f43656A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43657B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f43658C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43659D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f43660E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f43661F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private q f43662G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f43663H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private q f43664I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f43665J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f43666K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private byte f43667L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f43668M;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43670w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<b> f43671x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f43672y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43673z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<q> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public q d(e eVar, g gVar) {
            return new q(eVar, gVar);
        }
    }

    static {
        q qVar = new q(true);
        f43654N = qVar;
        qVar.y0();
    }

    public static c A0(q qVar) {
        return z0().n(qVar);
    }

    public static q Z() {
        return f43654N;
    }

    private void y0() {
        this.f43671x = Collections.emptyList();
        this.f43672y = false;
        this.f43673z = 0;
        this.f43656A = Z();
        this.f43657B = 0;
        this.f43658C = 0;
        this.f43659D = 0;
        this.f43660E = 0;
        this.f43661F = 0;
        this.f43662G = Z();
        this.f43663H = 0;
        this.f43664I = Z();
        this.f43665J = 0;
        this.f43666K = 0;
    }

    public static c z0() {
        return c.z();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public c f() {
        return z0();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public c d() {
        return A0(this);
    }

    public q T() {
        return this.f43664I;
    }

    public int U() {
        return this.f43665J;
    }

    public b V(int i10) {
        return this.f43671x.get(i10);
    }

    public int W() {
        return this.f43671x.size();
    }

    public List<b> X() {
        return this.f43671x;
    }

    public int Y() {
        return this.f43658C;
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public q a() {
        return f43654N;
    }

    public int b0() {
        return this.f43666K;
    }

    public int c0() {
        return this.f43673z;
    }

    public q d0() {
        return this.f43656A;
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43668M;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43670w & 4096) == 4096 ? f.o(1, this.f43666K) : 0;
        for (int i11 = 0; i11 < this.f43671x.size(); i11++) {
            iO += f.s(2, this.f43671x.get(i11));
        }
        if ((this.f43670w & 1) == 1) {
            iO += f.a(3, this.f43672y);
        }
        if ((this.f43670w & 2) == 2) {
            iO += f.o(4, this.f43673z);
        }
        if ((this.f43670w & 4) == 4) {
            iO += f.s(5, this.f43656A);
        }
        if ((this.f43670w & 16) == 16) {
            iO += f.o(6, this.f43658C);
        }
        if ((this.f43670w & 32) == 32) {
            iO += f.o(7, this.f43659D);
        }
        if ((this.f43670w & 8) == 8) {
            iO += f.o(8, this.f43657B);
        }
        if ((this.f43670w & 64) == 64) {
            iO += f.o(9, this.f43660E);
        }
        if ((this.f43670w & 256) == 256) {
            iO += f.s(10, this.f43662G);
        }
        if ((this.f43670w & 512) == 512) {
            iO += f.o(11, this.f43663H);
        }
        if ((this.f43670w & 128) == 128) {
            iO += f.o(12, this.f43661F);
        }
        if ((this.f43670w & 1024) == 1024) {
            iO += f.s(13, this.f43664I);
        }
        if ((this.f43670w & 2048) == 2048) {
            iO += f.o(14, this.f43665J);
        }
        int iV = iO + v() + this.f43669v.size();
        this.f43668M = iV;
        return iV;
    }

    public int e0() {
        return this.f43657B;
    }

    public boolean f0() {
        return this.f43672y;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43670w & 4096) == 4096) {
            fVar.a0(1, this.f43666K);
        }
        for (int i10 = 0; i10 < this.f43671x.size(); i10++) {
            fVar.d0(2, this.f43671x.get(i10));
        }
        if ((this.f43670w & 1) == 1) {
            fVar.L(3, this.f43672y);
        }
        if ((this.f43670w & 2) == 2) {
            fVar.a0(4, this.f43673z);
        }
        if ((this.f43670w & 4) == 4) {
            fVar.d0(5, this.f43656A);
        }
        if ((this.f43670w & 16) == 16) {
            fVar.a0(6, this.f43658C);
        }
        if ((this.f43670w & 32) == 32) {
            fVar.a0(7, this.f43659D);
        }
        if ((this.f43670w & 8) == 8) {
            fVar.a0(8, this.f43657B);
        }
        if ((this.f43670w & 64) == 64) {
            fVar.a0(9, this.f43660E);
        }
        if ((this.f43670w & 256) == 256) {
            fVar.d0(10, this.f43662G);
        }
        if ((this.f43670w & 512) == 512) {
            fVar.a0(11, this.f43663H);
        }
        if ((this.f43670w & 128) == 128) {
            fVar.a0(12, this.f43661F);
        }
        if ((this.f43670w & 1024) == 1024) {
            fVar.d0(13, this.f43664I);
        }
        if ((this.f43670w & 2048) == 2048) {
            fVar.a0(14, this.f43665J);
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43669v);
    }

    public q g0() {
        return this.f43662G;
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43667L;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < W(); i10++) {
            if (!V(i10).h()) {
                this.f43667L = (byte) 0;
                return false;
            }
        }
        if (q0() && !d0().h()) {
            this.f43667L = (byte) 0;
            return false;
        }
        if (t0() && !g0().h()) {
            this.f43667L = (byte) 0;
            return false;
        }
        if (l0() && !T().h()) {
            this.f43667L = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43667L = (byte) 1;
            return true;
        }
        this.f43667L = (byte) 0;
        return false;
    }

    public int h0() {
        return this.f43663H;
    }

    @Override // p353wd.i, p353wd.q
    public s<q> i() {
        return f43655O;
    }

    public int i0() {
        return this.f43661F;
    }

    public int j0() {
        return this.f43659D;
    }

    public int k0() {
        return this.f43660E;
    }

    public boolean l0() {
        return (this.f43670w & 1024) == 1024;
    }

    public boolean m0() {
        return (this.f43670w & 2048) == 2048;
    }

    public boolean n0() {
        return (this.f43670w & 16) == 16;
    }

    public boolean o0() {
        return (this.f43670w & 4096) == 4096;
    }

    public boolean p0() {
        return (this.f43670w & 2) == 2;
    }

    public boolean q0() {
        return (this.f43670w & 4) == 4;
    }

    public boolean r0() {
        return (this.f43670w & 8) == 8;
    }

    public boolean s0() {
        return (this.f43670w & 1) == 1;
    }

    public boolean t0() {
        return (this.f43670w & 256) == 256;
    }

    public boolean u0() {
        return (this.f43670w & 512) == 512;
    }

    public boolean v0() {
        return (this.f43670w & 128) == 128;
    }

    public boolean w0() {
        return (this.f43670w & 32) == 32;
    }

    public boolean x0() {
        return (this.f43670w & 64) == 64;
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i implements r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final b f43674B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static s<b> f43675C = new a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f43676A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final d f43677u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43678v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private c f43679w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private q f43680x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43681y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private byte f43682z;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a extends p353wd.b<b> {
            a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b d(e eVar, g gVar) {
                return new b(eVar, gVar);
            }
        }

        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum c implements j.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);


            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private static j.b<c> f43691y = new a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f43693q;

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
                this.f43693q = i11;
            }

            public static c b(int i10) {
                if (i10 == 0) {
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // wd.j.a
            public final int a() {
                return this.f43693q;
            }
        }

        static {
            b bVar = new b(true);
            f43674B = bVar;
            bVar.F();
        }

        private void F() {
            this.f43679w = c.INV;
            this.f43680x = q.Z();
            this.f43681y = 0;
        }

        public static C0493b G() {
            return C0493b.v();
        }

        public static C0493b H(b bVar) {
            return G().n(bVar);
        }

        public static b y() {
            return f43674B;
        }

        public q A() {
            return this.f43680x;
        }

        public int B() {
            return this.f43681y;
        }

        public boolean C() {
            return (this.f43678v & 1) == 1;
        }

        public boolean D() {
            return (this.f43678v & 2) == 2;
        }

        public boolean E() {
            return (this.f43678v & 4) == 4;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public C0493b f() {
            return G();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public C0493b d() {
            return H(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f43676A;
            if (i10 != -1) {
                return i10;
            }
            int iH = (this.f43678v & 1) == 1 ? f.h(1, this.f43679w.a()) : 0;
            if ((this.f43678v & 2) == 2) {
                iH += f.s(2, this.f43680x);
            }
            if ((this.f43678v & 4) == 4) {
                iH += f.o(3, this.f43681y);
            }
            int size = iH + this.f43677u.size();
            this.f43676A = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f43678v & 1) == 1) {
                fVar.S(1, this.f43679w.a());
            }
            if ((this.f43678v & 2) == 2) {
                fVar.d0(2, this.f43680x);
            }
            if ((this.f43678v & 4) == 4) {
                fVar.a0(3, this.f43681y);
            }
            fVar.i0(this.f43677u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f43682z;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!D() || A().h()) {
                this.f43682z = (byte) 1;
                return true;
            }
            this.f43682z = (byte) 0;
            return false;
        }

        @Override // p353wd.i, p353wd.q
        public s<b> i() {
            return f43675C;
        }

        public c z() {
            return this.f43679w;
        }

        private b(i.b bVar) {
            super(bVar);
            this.f43682z = (byte) -1;
            this.f43676A = -1;
            this.f43677u = bVar.m();
        }

        private b(boolean z10) {
            this.f43682z = (byte) -1;
            this.f43676A = -1;
            this.f43677u = d.f48265q;
        }

        private b(e eVar, g gVar) {
            this.f43682z = (byte) -1;
            this.f43676A = -1;
            F();
            d.b bVarW = d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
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
                                        this.f43678v |= 1;
                                        this.f43679w = cVarB;
                                    }
                                } else if (iK == 18) {
                                    c cVarD = (this.f43678v & 2) == 2 ? this.f43680x.d() : null;
                                    q qVar = (q) eVar.u(q.f43655O, gVar);
                                    this.f43680x = qVar;
                                    if (cVarD != null) {
                                        cVarD.n(qVar);
                                        this.f43680x = cVarD.x();
                                    }
                                    this.f43678v |= 2;
                                } else if (iK != 24) {
                                    if (!q(eVar, fVarJ, gVar, iK)) {
                                    }
                                } else {
                                    this.f43678v |= 4;
                                    this.f43681y = eVar.s();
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
                        this.f43677u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f43677u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: renamed from: pd.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C0493b extends i.b<b, C0493b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f43683u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private c f43684v = c.INV;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private q f43685w = q.Z();

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private int f43686x;

            private C0493b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0493b v() {
                return new C0493b();
            }

            public C0493b B(c cVar) {
                cVar.getClass();
                this.f43683u |= 1;
                this.f43684v = cVar;
                return this;
            }

            public C0493b C(int i10) {
                this.f43683u |= 4;
                this.f43686x = i10;
                return this;
            }

            @Override // wd.q.a
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public b b() {
                b bVarS = s();
                if (bVarS.h()) {
                    return bVarS;
                }
                throw p353wd.a.AbstractC0571a.k(bVarS);
            }

            public b s() {
                b bVar = new b(this);
                int i10 = this.f43683u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f43679w = this.f43684v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f43680x = this.f43685w;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f43681y = this.f43686x;
                bVar.f43678v = i11;
                return bVar;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0493b l() {
                return v().n(s());
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public C0493b n(b bVar) {
                if (bVar == b.y()) {
                    return this;
                }
                if (bVar.C()) {
                    B(bVar.z());
                }
                if (bVar.D()) {
                    z(bVar.A());
                }
                if (bVar.E()) {
                    C(bVar.B());
                }
                o(m().c(bVar.f43677u));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public C0493b t(e eVar, g gVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarD = b.f43675C.d(eVar, gVar);
                        if (bVarD != null) {
                            n(bVarD);
                        }
                        return this;
                    } catch (k e10) {
                        b bVar2 = (b) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                n(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        n(bVar);
                    }
                    throw th;
                }
            }

            public C0493b z(q qVar) {
                if ((this.f43683u & 2) != 2 || this.f43685w == q.Z()) {
                    this.f43685w = qVar;
                } else {
                    this.f43685w = q.A0(this.f43685w).n(qVar).x();
                }
                this.f43683u |= 2;
                return this;
            }

            private void w() {
            }
        }
    }

    private q(i.c<q, ?> cVar) {
        super(cVar);
        this.f43667L = (byte) -1;
        this.f43668M = -1;
        this.f43669v = cVar.m();
    }

    private q(boolean z10) {
        this.f43667L = (byte) -1;
        this.f43668M = -1;
        this.f43669v = d.f48265q;
    }

    private q(e eVar, g gVar) {
        c cVarD;
        this.f43667L = (byte) -1;
        this.f43668M = -1;
        y0();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        switch (iK) {
                            case 0:
                                break;
                            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                                this.f43670w |= 4096;
                                this.f43666K = eVar.s();
                                continue;
                            case 18:
                                if (!z11) {
                                    this.f43671x = new ArrayList();
                                    z11 = true;
                                }
                                this.f43671x.add((b) eVar.u(b.f43675C, gVar));
                                continue;
                            case 24:
                                this.f43670w |= 1;
                                this.f43672y = eVar.k();
                                continue;
                            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                this.f43670w |= 2;
                                this.f43673z = eVar.s();
                                continue;
                            case 42:
                                cVarD = (this.f43670w & 4) == 4 ? this.f43656A.d() : null;
                                q qVar = (q) eVar.u(f43655O, gVar);
                                this.f43656A = qVar;
                                if (cVarD != null) {
                                    cVarD.n(qVar);
                                    this.f43656A = cVarD.x();
                                }
                                this.f43670w |= 4;
                                continue;
                            case 48:
                                this.f43670w |= 16;
                                this.f43658C = eVar.s();
                                continue;
                            case 56:
                                this.f43670w |= 32;
                                this.f43659D = eVar.s();
                                continue;
                            case 64:
                                this.f43670w |= 8;
                                this.f43657B = eVar.s();
                                continue;
                            case 72:
                                this.f43670w |= 64;
                                this.f43660E = eVar.s();
                                continue;
                            case 82:
                                cVarD = (this.f43670w & 256) == 256 ? this.f43662G.d() : null;
                                q qVar2 = (q) eVar.u(f43655O, gVar);
                                this.f43662G = qVar2;
                                if (cVarD != null) {
                                    cVarD.n(qVar2);
                                    this.f43662G = cVarD.x();
                                }
                                this.f43670w |= 256;
                                continue;
                            case 88:
                                this.f43670w |= 512;
                                this.f43663H = eVar.s();
                                continue;
                            case 96:
                                this.f43670w |= 128;
                                this.f43661F = eVar.s();
                                continue;
                            case 106:
                                cVarD = (this.f43670w & 1024) == 1024 ? this.f43664I.d() : null;
                                q qVar3 = (q) eVar.u(f43655O, gVar);
                                this.f43664I = qVar3;
                                if (cVarD != null) {
                                    cVarD.n(qVar3);
                                    this.f43664I = cVarD.x();
                                }
                                this.f43670w |= 1024;
                                continue;
                            case 112:
                                this.f43670w |= 2048;
                                this.f43665J = eVar.s();
                                continue;
                            default:
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f43671x = Collections.unmodifiableList(this.f43671x);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43669v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43671x = Collections.unmodifiableList(this.f43671x);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43669v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends i.c<q, c> implements r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f43695B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private int f43696C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private int f43697D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f43698E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private int f43699F;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private int f43701H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f43703J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private int f43704K;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43705w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f43707y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43708z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List<b> f43706x = Collections.emptyList();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private q f43694A = q.Z();

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private q f43700G = q.Z();

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private q f43702I = q.Z();

        private c() {
            C();
        }

        private void B() {
            if ((this.f43705w & 1) != 1) {
                this.f43706x = new ArrayList(this.f43706x);
                this.f43705w |= 1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c z() {
            return new c();
        }

        public c E(q qVar) {
            if ((this.f43705w & 2048) != 2048 || this.f43702I == q.Z()) {
                this.f43702I = qVar;
            } else {
                this.f43702I = q.A0(this.f43702I).n(qVar).x();
            }
            this.f43705w |= 2048;
            return this;
        }

        public c F(q qVar) {
            if ((this.f43705w & 8) != 8 || this.f43694A == q.Z()) {
                this.f43694A = qVar;
            } else {
                this.f43694A = q.A0(this.f43694A).n(qVar).x();
            }
            this.f43705w |= 8;
            return this;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public c n(q qVar) {
            if (qVar == q.Z()) {
                return this;
            }
            if (!qVar.f43671x.isEmpty()) {
                if (this.f43706x.isEmpty()) {
                    this.f43706x = qVar.f43671x;
                    this.f43705w &= -2;
                } else {
                    B();
                    this.f43706x.addAll(qVar.f43671x);
                }
            }
            if (qVar.s0()) {
                O(qVar.f0());
            }
            if (qVar.p0()) {
                M(qVar.c0());
            }
            if (qVar.q0()) {
                F(qVar.d0());
            }
            if (qVar.r0()) {
                N(qVar.e0());
            }
            if (qVar.n0()) {
                K(qVar.Y());
            }
            if (qVar.w0()) {
                R(qVar.j0());
            }
            if (qVar.x0()) {
                S(qVar.k0());
            }
            if (qVar.v0()) {
                Q(qVar.i0());
            }
            if (qVar.t0()) {
                I(qVar.g0());
            }
            if (qVar.u0()) {
                P(qVar.h0());
            }
            if (qVar.l0()) {
                E(qVar.T());
            }
            if (qVar.m0()) {
                J(qVar.U());
            }
            if (qVar.o0()) {
                L(qVar.b0());
            }
            u(qVar);
            o(m().c(qVar.f43669v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public c t(e eVar, g gVar) throws Throwable {
            q qVar = null;
            try {
                try {
                    q qVarD = q.f43655O.d(eVar, gVar);
                    if (qVarD != null) {
                        n(qVarD);
                    }
                    return this;
                } catch (k e10) {
                    q qVar2 = (q) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        qVar = qVar2;
                        if (qVar != null) {
                            n(qVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (qVar != null) {
                    n(qVar);
                }
                throw th;
            }
        }

        public c I(q qVar) {
            if ((this.f43705w & 512) != 512 || this.f43700G == q.Z()) {
                this.f43700G = qVar;
            } else {
                this.f43700G = q.A0(this.f43700G).n(qVar).x();
            }
            this.f43705w |= 512;
            return this;
        }

        public c J(int i10) {
            this.f43705w |= 4096;
            this.f43703J = i10;
            return this;
        }

        public c K(int i10) {
            this.f43705w |= 32;
            this.f43696C = i10;
            return this;
        }

        public c L(int i10) {
            this.f43705w |= 8192;
            this.f43704K = i10;
            return this;
        }

        public c M(int i10) {
            this.f43705w |= 4;
            this.f43708z = i10;
            return this;
        }

        public c N(int i10) {
            this.f43705w |= 16;
            this.f43695B = i10;
            return this;
        }

        public c O(boolean z10) {
            this.f43705w |= 2;
            this.f43707y = z10;
            return this;
        }

        public c P(int i10) {
            this.f43705w |= 1024;
            this.f43701H = i10;
            return this;
        }

        public c Q(int i10) {
            this.f43705w |= 256;
            this.f43699F = i10;
            return this;
        }

        public c R(int i10) {
            this.f43705w |= 64;
            this.f43697D = i10;
            return this;
        }

        public c S(int i10) {
            this.f43705w |= 128;
            this.f43698E = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public q b() {
            q qVarX = x();
            if (qVarX.h()) {
                return qVarX;
            }
            throw p353wd.a.AbstractC0571a.k(qVarX);
        }

        public q x() {
            q qVar = new q(this);
            int i10 = this.f43705w;
            if ((i10 & 1) == 1) {
                this.f43706x = Collections.unmodifiableList(this.f43706x);
                this.f43705w &= -2;
            }
            qVar.f43671x = this.f43706x;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            qVar.f43672y = this.f43707y;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            qVar.f43673z = this.f43708z;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            qVar.f43656A = this.f43694A;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            qVar.f43657B = this.f43695B;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            qVar.f43658C = this.f43696C;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            qVar.f43659D = this.f43697D;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            qVar.f43660E = this.f43698E;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            qVar.f43661F = this.f43699F;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            qVar.f43662G = this.f43700G;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            qVar.f43663H = this.f43701H;
            if ((i10 & 2048) == 2048) {
                i11 |= 1024;
            }
            qVar.f43664I = this.f43702I;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            qVar.f43665J = this.f43703J;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            qVar.f43666K = this.f43704K;
            qVar.f43670w = i11;
            return qVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public c l() {
            return z().n(x());
        }

        private void C() {
        }
    }
}
