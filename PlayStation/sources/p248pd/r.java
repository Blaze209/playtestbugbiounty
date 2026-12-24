package p248pd;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.d;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.k;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends i.d<r> implements p353wd.r {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final r f43709I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static s<r> f43710J = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private q f43711A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43712B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private q f43713C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43714D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<p248pd.b> f43715E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List<Integer> f43716F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private byte f43717G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f43718H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43719v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43720w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43721x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43722y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<s> f43723z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<r> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public r d(e eVar, g gVar) {
            return new r(eVar, gVar);
        }
    }

    static {
        r rVar = new r(true);
        f43709I = rVar;
        rVar.l0();
    }

    public static r T() {
        return f43709I;
    }

    private void l0() {
        this.f43721x = 6;
        this.f43722y = 0;
        this.f43723z = Collections.emptyList();
        this.f43711A = q.Z();
        this.f43712B = 0;
        this.f43713C = q.Z();
        this.f43714D = 0;
        this.f43715E = Collections.emptyList();
        this.f43716F = Collections.emptyList();
    }

    public static b m0() {
        return b.z();
    }

    public static b n0(r rVar) {
        return m0().n(rVar);
    }

    public static r p0(InputStream inputStream, g gVar) {
        return f43710J.a(inputStream, gVar);
    }

    public p248pd.b Q(int i10) {
        return this.f43715E.get(i10);
    }

    public int R() {
        return this.f43715E.size();
    }

    public List<p248pd.b> S() {
        return this.f43715E;
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public r a() {
        return f43709I;
    }

    public q V() {
        return this.f43713C;
    }

    public int W() {
        return this.f43714D;
    }

    public int X() {
        return this.f43721x;
    }

    public int Y() {
        return this.f43722y;
    }

    public s Z(int i10) {
        return this.f43723z.get(i10);
    }

    public int a0() {
        return this.f43723z.size();
    }

    public List<s> b0() {
        return this.f43723z;
    }

    public q c0() {
        return this.f43711A;
    }

    public int d0() {
        return this.f43712B;
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43718H;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43720w & 1) == 1 ? f.o(1, this.f43721x) : 0;
        if ((this.f43720w & 2) == 2) {
            iO += f.o(2, this.f43722y);
        }
        for (int i11 = 0; i11 < this.f43723z.size(); i11++) {
            iO += f.s(3, this.f43723z.get(i11));
        }
        if ((this.f43720w & 4) == 4) {
            iO += f.s(4, this.f43711A);
        }
        if ((this.f43720w & 8) == 8) {
            iO += f.o(5, this.f43712B);
        }
        if ((this.f43720w & 16) == 16) {
            iO += f.s(6, this.f43713C);
        }
        if ((this.f43720w & 32) == 32) {
            iO += f.o(7, this.f43714D);
        }
        for (int i12 = 0; i12 < this.f43715E.size(); i12++) {
            iO += f.s(8, this.f43715E.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f43716F.size(); i13++) {
            iP += f.p(this.f43716F.get(i13).intValue());
        }
        int size = iO + iP + (e0().size() * 2) + v() + this.f43719v.size();
        this.f43718H = size;
        return size;
    }

    public List<Integer> e0() {
        return this.f43716F;
    }

    public boolean f0() {
        return (this.f43720w & 16) == 16;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43720w & 1) == 1) {
            fVar.a0(1, this.f43721x);
        }
        if ((this.f43720w & 2) == 2) {
            fVar.a0(2, this.f43722y);
        }
        for (int i10 = 0; i10 < this.f43723z.size(); i10++) {
            fVar.d0(3, this.f43723z.get(i10));
        }
        if ((this.f43720w & 4) == 4) {
            fVar.d0(4, this.f43711A);
        }
        if ((this.f43720w & 8) == 8) {
            fVar.a0(5, this.f43712B);
        }
        if ((this.f43720w & 16) == 16) {
            fVar.d0(6, this.f43713C);
        }
        if ((this.f43720w & 32) == 32) {
            fVar.a0(7, this.f43714D);
        }
        for (int i11 = 0; i11 < this.f43715E.size(); i11++) {
            fVar.d0(8, this.f43715E.get(i11));
        }
        for (int i12 = 0; i12 < this.f43716F.size(); i12++) {
            fVar.a0(31, this.f43716F.get(i12).intValue());
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43719v);
    }

    public boolean g0() {
        return (this.f43720w & 32) == 32;
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43717G;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!i0()) {
            this.f43717G = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < a0(); i10++) {
            if (!Z(i10).h()) {
                this.f43717G = (byte) 0;
                return false;
            }
        }
        if (j0() && !c0().h()) {
            this.f43717G = (byte) 0;
            return false;
        }
        if (f0() && !V().h()) {
            this.f43717G = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < R(); i11++) {
            if (!Q(i11).h()) {
                this.f43717G = (byte) 0;
                return false;
            }
        }
        if (u()) {
            this.f43717G = (byte) 1;
            return true;
        }
        this.f43717G = (byte) 0;
        return false;
    }

    public boolean h0() {
        return (this.f43720w & 1) == 1;
    }

    @Override // p353wd.i, p353wd.q
    public s<r> i() {
        return f43710J;
    }

    public boolean i0() {
        return (this.f43720w & 2) == 2;
    }

    public boolean j0() {
        return (this.f43720w & 4) == 4;
    }

    public boolean k0() {
        return (this.f43720w & 8) == 8;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return m0();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return n0(this);
    }

    private r(i.c<r, ?> cVar) {
        super(cVar);
        this.f43717G = (byte) -1;
        this.f43718H = -1;
        this.f43719v = cVar.m();
    }

    private r(boolean z10) {
        this.f43717G = (byte) -1;
        this.f43718H = -1;
        this.f43719v = d.f48265q;
    }

    private r(e eVar, g gVar) {
        q.c cVarD;
        this.f43717G = (byte) -1;
        this.f43718H = -1;
        l0();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    switch (iK) {
                        case 0:
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            this.f43720w |= 1;
                            this.f43721x = eVar.s();
                            continue;
                        case 16:
                            this.f43720w |= 2;
                            this.f43722y = eVar.s();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f43723z = new ArrayList();
                                i10 |= 4;
                            }
                            this.f43723z.add((s) eVar.u(s.f43735H, gVar));
                            continue;
                        case 34:
                            cVarD = (this.f43720w & 4) == 4 ? this.f43711A.d() : null;
                            q qVar = (q) eVar.u(q.f43655O, gVar);
                            this.f43711A = qVar;
                            if (cVarD != null) {
                                cVarD.n(qVar);
                                this.f43711A = cVarD.x();
                            }
                            this.f43720w |= 4;
                            continue;
                        case 40:
                            this.f43720w |= 8;
                            this.f43712B = eVar.s();
                            continue;
                        case 50:
                            cVarD = (this.f43720w & 16) == 16 ? this.f43713C.d() : null;
                            q qVar2 = (q) eVar.u(q.f43655O, gVar);
                            this.f43713C = qVar2;
                            if (cVarD != null) {
                                cVarD.n(qVar2);
                                this.f43713C = cVarD.x();
                            }
                            this.f43720w |= 16;
                            continue;
                        case 56:
                            this.f43720w |= 32;
                            this.f43714D = eVar.s();
                            continue;
                        case 66:
                            if ((i10 & 128) != 128) {
                                this.f43715E = new ArrayList();
                                i10 |= 128;
                            }
                            this.f43715E.add((p248pd.b) eVar.u(p248pd.b.f43280B, gVar));
                            continue;
                        case 248:
                            if ((i10 & 256) != 256) {
                                this.f43716F = new ArrayList();
                                i10 |= 256;
                            }
                            this.f43716F.add(Integer.valueOf(eVar.s()));
                            continue;
                        case 250:
                            int iJ = eVar.j(eVar.A());
                            if ((i10 & 256) != 256 && eVar.e() > 0) {
                                this.f43716F = new ArrayList();
                                i10 |= 256;
                            }
                            while (eVar.e() > 0) {
                                this.f43716F.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                            continue;
                        default:
                            if (!q(eVar, fVarJ, gVar, iK)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 4) == 4) {
                        this.f43723z = Collections.unmodifiableList(this.f43723z);
                    }
                    if ((i10 & 128) == 128) {
                        this.f43715E = Collections.unmodifiableList(this.f43715E);
                    }
                    if ((i10 & 256) == 256) {
                        this.f43716F = Collections.unmodifiableList(this.f43716F);
                    }
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43719v = bVarW.t();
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
        if ((i10 & 4) == 4) {
            this.f43723z = Collections.unmodifiableList(this.f43723z);
        }
        if ((i10 & 128) == 128) {
            this.f43715E = Collections.unmodifiableList(this.f43715E);
        }
        if ((i10 & 256) == 256) {
            this.f43716F = Collections.unmodifiableList(this.f43716F);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43719v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<r, b> implements p353wd.r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f43725B;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private int f43727D;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43730w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43732y;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43731x = 6;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List<s> f43733z = Collections.emptyList();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private q f43724A = q.Z();

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private q f43726C = q.Z();

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private List<p248pd.b> f43728E = Collections.emptyList();

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private List<Integer> f43729F = Collections.emptyList();

        private b() {
            F();
        }

        private void B() {
            if ((this.f43730w & 128) != 128) {
                this.f43728E = new ArrayList(this.f43728E);
                this.f43730w |= 128;
            }
        }

        private void C() {
            if ((this.f43730w & 4) != 4) {
                this.f43733z = new ArrayList(this.f43733z);
                this.f43730w |= 4;
            }
        }

        private void E() {
            if ((this.f43730w & 256) != 256) {
                this.f43729F = new ArrayList(this.f43729F);
                this.f43730w |= 256;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        public b G(q qVar) {
            if ((this.f43730w & 32) != 32 || this.f43726C == q.Z()) {
                this.f43726C = qVar;
            } else {
                this.f43726C = q.A0(this.f43726C).n(qVar).x();
            }
            this.f43730w |= 32;
            return this;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b n(r rVar) {
            if (rVar == r.T()) {
                return this;
            }
            if (rVar.h0()) {
                L(rVar.X());
            }
            if (rVar.i0()) {
                M(rVar.Y());
            }
            if (!rVar.f43723z.isEmpty()) {
                if (this.f43733z.isEmpty()) {
                    this.f43733z = rVar.f43723z;
                    this.f43730w &= -5;
                } else {
                    C();
                    this.f43733z.addAll(rVar.f43723z);
                }
            }
            if (rVar.j0()) {
                J(rVar.c0());
            }
            if (rVar.k0()) {
                N(rVar.d0());
            }
            if (rVar.f0()) {
                G(rVar.V());
            }
            if (rVar.g0()) {
                K(rVar.W());
            }
            if (!rVar.f43715E.isEmpty()) {
                if (this.f43728E.isEmpty()) {
                    this.f43728E = rVar.f43715E;
                    this.f43730w &= -129;
                } else {
                    B();
                    this.f43728E.addAll(rVar.f43715E);
                }
            }
            if (!rVar.f43716F.isEmpty()) {
                if (this.f43729F.isEmpty()) {
                    this.f43729F = rVar.f43716F;
                    this.f43730w &= -257;
                } else {
                    E();
                    this.f43729F.addAll(rVar.f43716F);
                }
            }
            u(rVar);
            o(m().c(rVar.f43719v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            r rVar = null;
            try {
                try {
                    r rVarD = r.f43710J.d(eVar, gVar);
                    if (rVarD != null) {
                        n(rVarD);
                    }
                    return this;
                } catch (k e10) {
                    r rVar2 = (r) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        rVar = rVar2;
                        if (rVar != null) {
                            n(rVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (rVar != null) {
                    n(rVar);
                }
                throw th;
            }
        }

        public b J(q qVar) {
            if ((this.f43730w & 8) != 8 || this.f43724A == q.Z()) {
                this.f43724A = qVar;
            } else {
                this.f43724A = q.A0(this.f43724A).n(qVar).x();
            }
            this.f43730w |= 8;
            return this;
        }

        public b K(int i10) {
            this.f43730w |= 64;
            this.f43727D = i10;
            return this;
        }

        public b L(int i10) {
            this.f43730w |= 1;
            this.f43731x = i10;
            return this;
        }

        public b M(int i10) {
            this.f43730w |= 2;
            this.f43732y = i10;
            return this;
        }

        public b N(int i10) {
            this.f43730w |= 16;
            this.f43725B = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public r b() {
            r rVarX = x();
            if (rVarX.h()) {
                return rVarX;
            }
            throw p353wd.a.AbstractC0571a.k(rVarX);
        }

        public r x() {
            r rVar = new r(this);
            int i10 = this.f43730w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            rVar.f43721x = this.f43731x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            rVar.f43722y = this.f43732y;
            if ((this.f43730w & 4) == 4) {
                this.f43733z = Collections.unmodifiableList(this.f43733z);
                this.f43730w &= -5;
            }
            rVar.f43723z = this.f43733z;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            rVar.f43711A = this.f43724A;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            rVar.f43712B = this.f43725B;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            rVar.f43713C = this.f43726C;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            rVar.f43714D = this.f43727D;
            if ((this.f43730w & 128) == 128) {
                this.f43728E = Collections.unmodifiableList(this.f43728E);
                this.f43730w &= -129;
            }
            rVar.f43715E = this.f43728E;
            if ((this.f43730w & 256) == 256) {
                this.f43729F = Collections.unmodifiableList(this.f43729F);
                this.f43730w &= -257;
            }
            rVar.f43716F = this.f43729F;
            rVar.f43720w = i11;
            return rVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void F() {
        }
    }
}
