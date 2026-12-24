package p248pd;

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
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends i.d<m> implements r {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final m f43568D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static s<m> f43569E = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<c> f43570A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private byte f43571B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f43572C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43573v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43574w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p f43575x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private o f43576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private l f43577z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<m> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public m d(e eVar, g gVar) {
            return new m(eVar, gVar);
        }
    }

    static {
        m mVar = new m(true);
        f43568D = mVar;
        mVar.U();
    }

    public static m M() {
        return f43568D;
    }

    private void U() {
        this.f43575x = p.w();
        this.f43576y = o.w();
        this.f43577z = l.M();
        this.f43570A = Collections.emptyList();
    }

    public static b V() {
        return b.z();
    }

    public static b W(m mVar) {
        return V().n(mVar);
    }

    public static m Y(InputStream inputStream, g gVar) {
        return f43569E.b(inputStream, gVar);
    }

    public c J(int i10) {
        return this.f43570A.get(i10);
    }

    public int K() {
        return this.f43570A.size();
    }

    public List<c> L() {
        return this.f43570A;
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public m a() {
        return f43568D;
    }

    public l O() {
        return this.f43577z;
    }

    public o P() {
        return this.f43576y;
    }

    public p Q() {
        return this.f43575x;
    }

    public boolean R() {
        return (this.f43574w & 4) == 4;
    }

    public boolean S() {
        return (this.f43574w & 2) == 2;
    }

    public boolean T() {
        return (this.f43574w & 1) == 1;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b f() {
        return V();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public b d() {
        return W(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43572C;
        if (i10 != -1) {
            return i10;
        }
        int iS = (this.f43574w & 1) == 1 ? f.s(1, this.f43575x) : 0;
        if ((this.f43574w & 2) == 2) {
            iS += f.s(2, this.f43576y);
        }
        if ((this.f43574w & 4) == 4) {
            iS += f.s(3, this.f43577z);
        }
        for (int i11 = 0; i11 < this.f43570A.size(); i11++) {
            iS += f.s(4, this.f43570A.get(i11));
        }
        int iV = iS + v() + this.f43573v.size();
        this.f43572C = iV;
        return iV;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43574w & 1) == 1) {
            fVar.d0(1, this.f43575x);
        }
        if ((this.f43574w & 2) == 2) {
            fVar.d0(2, this.f43576y);
        }
        if ((this.f43574w & 4) == 4) {
            fVar.d0(3, this.f43577z);
        }
        for (int i10 = 0; i10 < this.f43570A.size(); i10++) {
            fVar.d0(4, this.f43570A.get(i10));
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43573v);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43571B;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (S() && !P().h()) {
            this.f43571B = (byte) 0;
            return false;
        }
        if (R() && !O().h()) {
            this.f43571B = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < K(); i10++) {
            if (!J(i10).h()) {
                this.f43571B = (byte) 0;
                return false;
            }
        }
        if (u()) {
            this.f43571B = (byte) 1;
            return true;
        }
        this.f43571B = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<m> i() {
        return f43569E;
    }

    private m(i.c<m, ?> cVar) {
        super(cVar);
        this.f43571B = (byte) -1;
        this.f43572C = -1;
        this.f43573v = cVar.m();
    }

    private m(boolean z10) {
        this.f43571B = (byte) -1;
        this.f43572C = -1;
        this.f43573v = d.f48265q;
    }

    private m(e eVar, g gVar) {
        this.f43571B = (byte) -1;
        this.f43572C = -1;
        U();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                p.b bVarD = (this.f43574w & 1) == 1 ? this.f43575x.d() : null;
                                p pVar = (p) eVar.u(p.f43647z, gVar);
                                this.f43575x = pVar;
                                if (bVarD != null) {
                                    bVarD.n(pVar);
                                    this.f43575x = bVarD.s();
                                }
                                this.f43574w |= 1;
                            } else if (iK == 18) {
                                o.b bVarD2 = (this.f43574w & 2) == 2 ? this.f43576y.d() : null;
                                o oVar = (o) eVar.u(o.f43620z, gVar);
                                this.f43576y = oVar;
                                if (bVarD2 != null) {
                                    bVarD2.n(oVar);
                                    this.f43576y = bVarD2.s();
                                }
                                this.f43574w |= 2;
                            } else if (iK == 26) {
                                l.b bVarD3 = (this.f43574w & 4) == 4 ? this.f43577z.d() : null;
                                l lVar = (l) eVar.u(l.f43552F, gVar);
                                this.f43577z = lVar;
                                if (bVarD3 != null) {
                                    bVarD3.n(lVar);
                                    this.f43577z = bVarD3.x();
                                }
                                this.f43574w |= 4;
                            } else if (iK != 34) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                int i10 = (c10 == true ? 1 : 0) & '\b';
                                c10 = c10;
                                if (i10 != 8) {
                                    this.f43570A = new ArrayList();
                                    c10 = '\b';
                                }
                                this.f43570A.add((c) eVar.u(c.f43347e0, gVar));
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
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f43570A = Collections.unmodifiableList(this.f43570A);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43573v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f43570A = Collections.unmodifiableList(this.f43570A);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43573v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<m, b> implements r {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43579w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private p f43580x = p.w();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private o f43581y = o.w();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private l f43582z = l.M();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private List<c> f43578A = Collections.emptyList();

        private b() {
            C();
        }

        private void B() {
            if ((this.f43579w & 8) != 8) {
                this.f43578A = new ArrayList(this.f43578A);
                this.f43579w |= 8;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b n(m mVar) {
            if (mVar == m.M()) {
                return this;
            }
            if (mVar.T()) {
                I(mVar.Q());
            }
            if (mVar.S()) {
                H(mVar.P());
            }
            if (mVar.R()) {
                G(mVar.O());
            }
            if (!mVar.f43570A.isEmpty()) {
                if (this.f43578A.isEmpty()) {
                    this.f43578A = mVar.f43570A;
                    this.f43579w &= -9;
                } else {
                    B();
                    this.f43578A.addAll(mVar.f43570A);
                }
            }
            u(mVar);
            o(m().c(mVar.f43573v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            m mVar = null;
            try {
                try {
                    m mVarD = m.f43569E.d(eVar, gVar);
                    if (mVarD != null) {
                        n(mVarD);
                    }
                    return this;
                } catch (k e10) {
                    m mVar2 = (m) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        mVar = mVar2;
                        if (mVar != null) {
                            n(mVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (mVar != null) {
                    n(mVar);
                }
                throw th;
            }
        }

        public b G(l lVar) {
            if ((this.f43579w & 4) != 4 || this.f43582z == l.M()) {
                this.f43582z = lVar;
            } else {
                this.f43582z = l.d0(this.f43582z).n(lVar).x();
            }
            this.f43579w |= 4;
            return this;
        }

        public b H(o oVar) {
            if ((this.f43579w & 2) != 2 || this.f43581y == o.w()) {
                this.f43581y = oVar;
            } else {
                this.f43581y = o.B(this.f43581y).n(oVar).s();
            }
            this.f43579w |= 2;
            return this;
        }

        public b I(p pVar) {
            if ((this.f43579w & 1) != 1 || this.f43580x == p.w()) {
                this.f43580x = pVar;
            } else {
                this.f43580x = p.B(this.f43580x).n(pVar).s();
            }
            this.f43579w |= 1;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public m b() {
            m mVarX = x();
            if (mVarX.h()) {
                return mVarX;
            }
            throw p353wd.a.AbstractC0571a.k(mVarX);
        }

        public m x() {
            m mVar = new m(this);
            int i10 = this.f43579w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            mVar.f43575x = this.f43580x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            mVar.f43576y = this.f43581y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            mVar.f43577z = this.f43582z;
            if ((this.f43579w & 8) == 8) {
                this.f43578A = Collections.unmodifiableList(this.f43578A);
                this.f43579w &= -9;
            }
            mVar.f43570A = this.f43578A;
            mVar.f43574w = i11;
            return mVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void C() {
        }
    }
}
