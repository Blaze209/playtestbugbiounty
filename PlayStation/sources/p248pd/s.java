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

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends i.d<s> implements r {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final s f43734G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static p353wd.s<s> f43735H = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private c f43736A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<q> f43737B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<Integer> f43738C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43739D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private byte f43740E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f43741F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43742v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43743w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43744x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43745y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f43746z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<s> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public s d(e eVar, g gVar) {
            return new s(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements j.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static j.b<c> f43757x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43759q;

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
            this.f43759q = i11;
        }

        public static c b(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43759q;
        }
    }

    static {
        s sVar = new s(true);
        f43734G = sVar;
        sVar.a0();
    }

    public static s M() {
        return f43734G;
    }

    private void a0() {
        this.f43744x = 0;
        this.f43745y = 0;
        this.f43746z = false;
        this.f43736A = c.INV;
        this.f43737B = Collections.emptyList();
        this.f43738C = Collections.emptyList();
    }

    public static b b0() {
        return b.z();
    }

    public static b c0(s sVar) {
        return b0().n(sVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public s a() {
        return f43734G;
    }

    public int O() {
        return this.f43744x;
    }

    public int P() {
        return this.f43745y;
    }

    public boolean Q() {
        return this.f43746z;
    }

    public q R(int i10) {
        return this.f43737B.get(i10);
    }

    public int S() {
        return this.f43737B.size();
    }

    public List<Integer> T() {
        return this.f43738C;
    }

    public List<q> U() {
        return this.f43737B;
    }

    public c V() {
        return this.f43736A;
    }

    public boolean W() {
        return (this.f43743w & 1) == 1;
    }

    public boolean X() {
        return (this.f43743w & 2) == 2;
    }

    public boolean Y() {
        return (this.f43743w & 4) == 4;
    }

    public boolean Z() {
        return (this.f43743w & 8) == 8;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return b0();
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43741F;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43743w & 1) == 1 ? f.o(1, this.f43744x) : 0;
        if ((this.f43743w & 2) == 2) {
            iO += f.o(2, this.f43745y);
        }
        if ((this.f43743w & 4) == 4) {
            iO += f.a(3, this.f43746z);
        }
        if ((this.f43743w & 8) == 8) {
            iO += f.h(4, this.f43736A.a());
        }
        for (int i11 = 0; i11 < this.f43737B.size(); i11++) {
            iO += f.s(5, this.f43737B.get(i11));
        }
        int iP = 0;
        for (int i12 = 0; i12 < this.f43738C.size(); i12++) {
            iP += f.p(this.f43738C.get(i12).intValue());
        }
        int iP2 = iO + iP;
        if (!T().isEmpty()) {
            iP2 = iP2 + 1 + f.p(iP);
        }
        this.f43739D = iP;
        int iV = iP2 + v() + this.f43742v.size();
        this.f43741F = iV;
        return iV;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return c0(this);
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43743w & 1) == 1) {
            fVar.a0(1, this.f43744x);
        }
        if ((this.f43743w & 2) == 2) {
            fVar.a0(2, this.f43745y);
        }
        if ((this.f43743w & 4) == 4) {
            fVar.L(3, this.f43746z);
        }
        if ((this.f43743w & 8) == 8) {
            fVar.S(4, this.f43736A.a());
        }
        for (int i10 = 0; i10 < this.f43737B.size(); i10++) {
            fVar.d0(5, this.f43737B.get(i10));
        }
        if (T().size() > 0) {
            fVar.o0(50);
            fVar.o0(this.f43739D);
        }
        for (int i11 = 0; i11 < this.f43738C.size(); i11++) {
            fVar.b0(this.f43738C.get(i11).intValue());
        }
        aVarA.a(1000, fVar);
        fVar.i0(this.f43742v);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43740E;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!W()) {
            this.f43740E = (byte) 0;
            return false;
        }
        if (!X()) {
            this.f43740E = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < S(); i10++) {
            if (!R(i10).h()) {
                this.f43740E = (byte) 0;
                return false;
            }
        }
        if (u()) {
            this.f43740E = (byte) 1;
            return true;
        }
        this.f43740E = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public p353wd.s<s> i() {
        return f43735H;
    }

    private s(i.c<s, ?> cVar) {
        super(cVar);
        this.f43739D = -1;
        this.f43740E = (byte) -1;
        this.f43741F = -1;
        this.f43742v = cVar.m();
    }

    private s(boolean z10) {
        this.f43739D = -1;
        this.f43740E = (byte) -1;
        this.f43741F = -1;
        this.f43742v = d.f48265q;
    }

    private s(e eVar, g gVar) {
        this.f43739D = -1;
        this.f43740E = (byte) -1;
        this.f43741F = -1;
        a0();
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
                            this.f43743w |= 1;
                            this.f43744x = eVar.s();
                        } else if (iK == 16) {
                            this.f43743w |= 2;
                            this.f43745y = eVar.s();
                        } else if (iK == 24) {
                            this.f43743w |= 4;
                            this.f43746z = eVar.k();
                        } else if (iK == 32) {
                            int iN = eVar.n();
                            c cVarB = c.b(iN);
                            if (cVarB == null) {
                                fVarJ.o0(iK);
                                fVarJ.o0(iN);
                            } else {
                                this.f43743w |= 8;
                                this.f43736A = cVarB;
                            }
                        } else if (iK == 42) {
                            if ((i10 & 16) != 16) {
                                this.f43737B = new ArrayList();
                                i10 |= 16;
                            }
                            this.f43737B.add((q) eVar.u(q.f43655O, gVar));
                        } else if (iK == 48) {
                            if ((i10 & 32) != 32) {
                                this.f43738C = new ArrayList();
                                i10 |= 32;
                            }
                            this.f43738C.add(Integer.valueOf(eVar.s()));
                        } else if (iK != 50) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            int iJ = eVar.j(eVar.A());
                            if ((i10 & 32) != 32 && eVar.e() > 0) {
                                this.f43738C = new ArrayList();
                                i10 |= 32;
                            }
                            while (eVar.e() > 0) {
                                this.f43738C.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if ((i10 & 16) == 16) {
                    this.f43737B = Collections.unmodifiableList(this.f43737B);
                }
                if ((i10 & 32) == 32) {
                    this.f43738C = Collections.unmodifiableList(this.f43738C);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43742v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if ((i10 & 16) == 16) {
            this.f43737B = Collections.unmodifiableList(this.f43737B);
        }
        if ((i10 & 32) == 32) {
            this.f43738C = Collections.unmodifiableList(this.f43738C);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43742v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<s, b> implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private c f43747A = c.INV;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private List<q> f43748B = Collections.emptyList();

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List<Integer> f43749C = Collections.emptyList();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43750w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43751x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43752y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f43753z;

        private b() {
            E();
        }

        private void B() {
            if ((this.f43750w & 32) != 32) {
                this.f43749C = new ArrayList(this.f43749C);
                this.f43750w |= 32;
            }
        }

        private void C() {
            if ((this.f43750w & 16) != 16) {
                this.f43748B = new ArrayList(this.f43748B);
                this.f43750w |= 16;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b n(s sVar) {
            if (sVar == s.M()) {
                return this;
            }
            if (sVar.W()) {
                H(sVar.O());
            }
            if (sVar.X()) {
                I(sVar.P());
            }
            if (sVar.Y()) {
                J(sVar.Q());
            }
            if (sVar.Z()) {
                K(sVar.V());
            }
            if (!sVar.f43737B.isEmpty()) {
                if (this.f43748B.isEmpty()) {
                    this.f43748B = sVar.f43737B;
                    this.f43750w &= -17;
                } else {
                    C();
                    this.f43748B.addAll(sVar.f43737B);
                }
            }
            if (!sVar.f43738C.isEmpty()) {
                if (this.f43749C.isEmpty()) {
                    this.f43749C = sVar.f43738C;
                    this.f43750w &= -33;
                } else {
                    B();
                    this.f43749C.addAll(sVar.f43738C);
                }
            }
            u(sVar);
            o(m().c(sVar.f43742v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            s sVar = null;
            try {
                try {
                    s sVarD = s.f43735H.d(eVar, gVar);
                    if (sVarD != null) {
                        n(sVarD);
                    }
                    return this;
                } catch (k e10) {
                    s sVar2 = (s) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        sVar = sVar2;
                        if (sVar != null) {
                            n(sVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (sVar != null) {
                    n(sVar);
                }
                throw th;
            }
        }

        public b H(int i10) {
            this.f43750w |= 1;
            this.f43751x = i10;
            return this;
        }

        public b I(int i10) {
            this.f43750w |= 2;
            this.f43752y = i10;
            return this;
        }

        public b J(boolean z10) {
            this.f43750w |= 4;
            this.f43753z = z10;
            return this;
        }

        public b K(c cVar) {
            cVar.getClass();
            this.f43750w |= 8;
            this.f43747A = cVar;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public s b() {
            s sVarX = x();
            if (sVarX.h()) {
                return sVarX;
            }
            throw p353wd.a.AbstractC0571a.k(sVarX);
        }

        public s x() {
            s sVar = new s(this);
            int i10 = this.f43750w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            sVar.f43744x = this.f43751x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            sVar.f43745y = this.f43752y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            sVar.f43746z = this.f43753z;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            sVar.f43736A = this.f43747A;
            if ((this.f43750w & 16) == 16) {
                this.f43748B = Collections.unmodifiableList(this.f43748B);
                this.f43750w &= -17;
            }
            sVar.f43737B = this.f43748B;
            if ((this.f43750w & 32) == 32) {
                this.f43749C = Collections.unmodifiableList(this.f43749C);
                this.f43750w &= -33;
            }
            sVar.f43738C = this.f43749C;
            sVar.f43743w = i11;
            return sVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void E() {
        }
    }
}
