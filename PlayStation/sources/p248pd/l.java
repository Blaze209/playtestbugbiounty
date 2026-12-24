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
public final class l extends i.d<l> implements r {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final l f43551E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static s<l> f43552F = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private t f43553A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private w f43554B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private byte f43555C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43556D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43557v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43558w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<i> f43559x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<n> f43560y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<r> f43561z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<l> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public l d(e eVar, g gVar) {
            return new l(eVar, gVar);
        }
    }

    static {
        l lVar = new l(true);
        f43551E = lVar;
        lVar.b0();
    }

    public static l M() {
        return f43551E;
    }

    private void b0() {
        this.f43559x = Collections.emptyList();
        this.f43560y = Collections.emptyList();
        this.f43561z = Collections.emptyList();
        this.f43553A = t.y();
        this.f43554B = w.w();
    }

    public static b c0() {
        return b.z();
    }

    public static b d0(l lVar) {
        return c0().n(lVar);
    }

    public static l f0(InputStream inputStream, g gVar) {
        return f43552F.b(inputStream, gVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public l a() {
        return f43551E;
    }

    public i O(int i10) {
        return this.f43559x.get(i10);
    }

    public int P() {
        return this.f43559x.size();
    }

    public List<i> Q() {
        return this.f43559x;
    }

    public n R(int i10) {
        return this.f43560y.get(i10);
    }

    public int S() {
        return this.f43560y.size();
    }

    public List<n> T() {
        return this.f43560y;
    }

    public r U(int i10) {
        return this.f43561z.get(i10);
    }

    public int V() {
        return this.f43561z.size();
    }

    public List<r> W() {
        return this.f43561z;
    }

    public t X() {
        return this.f43553A;
    }

    public w Y() {
        return this.f43554B;
    }

    public boolean Z() {
        return (this.f43558w & 1) == 1;
    }

    public boolean a0() {
        return (this.f43558w & 2) == 2;
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43556D;
        if (i10 != -1) {
            return i10;
        }
        int iS = 0;
        for (int i11 = 0; i11 < this.f43559x.size(); i11++) {
            iS += f.s(3, this.f43559x.get(i11));
        }
        for (int i12 = 0; i12 < this.f43560y.size(); i12++) {
            iS += f.s(4, this.f43560y.get(i12));
        }
        for (int i13 = 0; i13 < this.f43561z.size(); i13++) {
            iS += f.s(5, this.f43561z.get(i13));
        }
        if ((this.f43558w & 1) == 1) {
            iS += f.s(30, this.f43553A);
        }
        if ((this.f43558w & 2) == 2) {
            iS += f.s(32, this.f43554B);
        }
        int iV = iS + v() + this.f43557v.size();
        this.f43556D = iV;
        return iV;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return c0();
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        for (int i10 = 0; i10 < this.f43559x.size(); i10++) {
            fVar.d0(3, this.f43559x.get(i10));
        }
        for (int i11 = 0; i11 < this.f43560y.size(); i11++) {
            fVar.d0(4, this.f43560y.get(i11));
        }
        for (int i12 = 0; i12 < this.f43561z.size(); i12++) {
            fVar.d0(5, this.f43561z.get(i12));
        }
        if ((this.f43558w & 1) == 1) {
            fVar.d0(30, this.f43553A);
        }
        if ((this.f43558w & 2) == 2) {
            fVar.d0(32, this.f43554B);
        }
        aVarA.a(200, fVar);
        fVar.i0(this.f43557v);
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return d0(this);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43555C;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < P(); i10++) {
            if (!O(i10).h()) {
                this.f43555C = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < S(); i11++) {
            if (!R(i11).h()) {
                this.f43555C = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < V(); i12++) {
            if (!U(i12).h()) {
                this.f43555C = (byte) 0;
                return false;
            }
        }
        if (Z() && !X().h()) {
            this.f43555C = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43555C = (byte) 1;
            return true;
        }
        this.f43555C = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<l> i() {
        return f43552F;
    }

    private l(i.c<l, ?> cVar) {
        super(cVar);
        this.f43555C = (byte) -1;
        this.f43556D = -1;
        this.f43557v = cVar.m();
    }

    private l(boolean z10) {
        this.f43555C = (byte) -1;
        this.f43556D = -1;
        this.f43557v = d.f48265q;
    }

    private l(e eVar, g gVar) {
        this.f43555C = (byte) -1;
        this.f43556D = -1;
        b0();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f43559x = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f43559x.add((i) eVar.u(i.f43502P, gVar));
                        } else if (iK == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f43560y = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f43560y.add((n) eVar.u(n.f43584P, gVar));
                        } else if (iK != 42) {
                            if (iK == 242) {
                                t.b bVarI = (this.f43558w & 1) == 1 ? this.f43553A.d() : null;
                                t tVar = (t) eVar.u(t.f43761B, gVar);
                                this.f43553A = tVar;
                                if (bVarI != null) {
                                    bVarI.n(tVar);
                                    this.f43553A = bVarI.s();
                                }
                                this.f43558w |= 1;
                            } else if (iK != 258) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                w.b bVarD = (this.f43558w & 2) == 2 ? this.f43554B.d() : null;
                                w wVar = (w) eVar.u(w.f43822z, gVar);
                                this.f43554B = wVar;
                                if (bVarD != null) {
                                    bVarD.n(wVar);
                                    this.f43554B = bVarD.s();
                                }
                                this.f43558w |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f43561z = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f43561z.add((r) eVar.u(r.f43710J, gVar));
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 1) == 1) {
                    this.f43559x = Collections.unmodifiableList(this.f43559x);
                }
                if (((i10 == true ? 1 : 0) & 2) == 2) {
                    this.f43560y = Collections.unmodifiableList(this.f43560y);
                }
                if (((i10 == true ? 1 : 0) & 4) == 4) {
                    this.f43561z = Collections.unmodifiableList(this.f43561z);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43557v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f43559x = Collections.unmodifiableList(this.f43559x);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f43560y = Collections.unmodifiableList(this.f43560y);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f43561z = Collections.unmodifiableList(this.f43561z);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43557v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<l, b> implements r {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43564w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List<i> f43565x = Collections.emptyList();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<n> f43566y = Collections.emptyList();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List<r> f43567z = Collections.emptyList();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private t f43562A = t.y();

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private w f43563B = w.w();

        private b() {
            F();
        }

        private void B() {
            if ((this.f43564w & 1) != 1) {
                this.f43565x = new ArrayList(this.f43565x);
                this.f43564w |= 1;
            }
        }

        private void C() {
            if ((this.f43564w & 2) != 2) {
                this.f43566y = new ArrayList(this.f43566y);
                this.f43564w |= 2;
            }
        }

        private void E() {
            if ((this.f43564w & 4) != 4) {
                this.f43567z = new ArrayList(this.f43567z);
                this.f43564w |= 4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b n(l lVar) {
            if (lVar == l.M()) {
                return this;
            }
            if (!lVar.f43559x.isEmpty()) {
                if (this.f43565x.isEmpty()) {
                    this.f43565x = lVar.f43559x;
                    this.f43564w &= -2;
                } else {
                    B();
                    this.f43565x.addAll(lVar.f43559x);
                }
            }
            if (!lVar.f43560y.isEmpty()) {
                if (this.f43566y.isEmpty()) {
                    this.f43566y = lVar.f43560y;
                    this.f43564w &= -3;
                } else {
                    C();
                    this.f43566y.addAll(lVar.f43560y);
                }
            }
            if (!lVar.f43561z.isEmpty()) {
                if (this.f43567z.isEmpty()) {
                    this.f43567z = lVar.f43561z;
                    this.f43564w &= -5;
                } else {
                    E();
                    this.f43567z.addAll(lVar.f43561z);
                }
            }
            if (lVar.Z()) {
                I(lVar.X());
            }
            if (lVar.a0()) {
                J(lVar.Y());
            }
            u(lVar);
            o(m().c(lVar.f43557v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            l lVar = null;
            try {
                try {
                    l lVarD = l.f43552F.d(eVar, gVar);
                    if (lVarD != null) {
                        n(lVarD);
                    }
                    return this;
                } catch (k e10) {
                    l lVar2 = (l) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        lVar = lVar2;
                        if (lVar != null) {
                            n(lVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (lVar != null) {
                    n(lVar);
                }
                throw th;
            }
        }

        public b I(t tVar) {
            if ((this.f43564w & 8) != 8 || this.f43562A == t.y()) {
                this.f43562A = tVar;
            } else {
                this.f43562A = t.G(this.f43562A).n(tVar).s();
            }
            this.f43564w |= 8;
            return this;
        }

        public b J(w wVar) {
            if ((this.f43564w & 16) != 16 || this.f43563B == w.w()) {
                this.f43563B = wVar;
            } else {
                this.f43563B = w.B(this.f43563B).n(wVar).s();
            }
            this.f43564w |= 16;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public l b() {
            l lVarX = x();
            if (lVarX.h()) {
                return lVarX;
            }
            throw p353wd.a.AbstractC0571a.k(lVarX);
        }

        public l x() {
            l lVar = new l(this);
            int i10 = this.f43564w;
            if ((i10 & 1) == 1) {
                this.f43565x = Collections.unmodifiableList(this.f43565x);
                this.f43564w &= -2;
            }
            lVar.f43559x = this.f43565x;
            if ((this.f43564w & 2) == 2) {
                this.f43566y = Collections.unmodifiableList(this.f43566y);
                this.f43564w &= -3;
            }
            lVar.f43560y = this.f43566y;
            if ((this.f43564w & 4) == 4) {
                this.f43567z = Collections.unmodifiableList(this.f43567z);
                this.f43564w &= -5;
            }
            lVar.f43561z = this.f43567z;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            lVar.f43553A = this.f43562A;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            lVar.f43554B = this.f43563B;
            lVar.f43558w = i11;
            return lVar;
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
