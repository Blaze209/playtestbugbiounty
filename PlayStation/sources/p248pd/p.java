package p248pd;

import java.io.IOException;
import p353wd.d;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.k;
import p353wd.n;
import p353wd.o;
import p353wd.r;
import p353wd.s;
import p353wd.t;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends i implements r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final p f43646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static s<p> f43647z = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private o f43649v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f43650w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43651x;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<p> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public p d(e eVar, g gVar) {
            return new p(eVar, gVar);
        }
    }

    static {
        p pVar = new p(true);
        f43646y = pVar;
        pVar.z();
    }

    public static b A() {
        return b.v();
    }

    public static b B(p pVar) {
        return A().n(pVar);
    }

    public static p w() {
        return f43646y;
    }

    private void z() {
        this.f43649v = n.f48330u;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b f() {
        return A();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b d() {
        return B(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43651x;
        if (i10 != -1) {
            return i10;
        }
        int iE = 0;
        for (int i11 = 0; i11 < this.f43649v.size(); i11++) {
            iE += f.e(this.f43649v.i(i11));
        }
        int size = iE + y().size() + this.f43648u.size();
        this.f43651x = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        for (int i10 = 0; i10 < this.f43649v.size(); i10++) {
            fVar.O(1, this.f43649v.i(i10));
        }
        fVar.i0(this.f43648u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43650w;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f43650w = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<p> i() {
        return f43647z;
    }

    public String x(int i10) {
        return this.f43649v.get(i10);
    }

    public t y() {
        return this.f43649v;
    }

    private p(i.b bVar) {
        super(bVar);
        this.f43650w = (byte) -1;
        this.f43651x = -1;
        this.f43648u = bVar.m();
    }

    private p(boolean z10) {
        this.f43650w = (byte) -1;
        this.f43651x = -1;
        this.f43648u = d.f48265q;
    }

    private p(e eVar, g gVar) {
        this.f43650w = (byte) -1;
        this.f43651x = -1;
        z();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK != 10) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                d dVarL = eVar.l();
                                if (!z11) {
                                    this.f43649v = new n();
                                    z11 = true;
                                }
                                this.f43649v.h(dVarL);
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
                if (z11) {
                    this.f43649v = this.f43649v.l();
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43648u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43649v = this.f43649v.l();
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43648u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<p, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43652u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private o f43653v = n.f48330u;

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43652u & 1) != 1) {
                this.f43653v = new n(this.f43653v);
                this.f43652u |= 1;
            }
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public p b() {
            p pVarS = s();
            if (pVarS.h()) {
                return pVarS;
            }
            throw p353wd.a.AbstractC0571a.k(pVarS);
        }

        public p s() {
            p pVar = new p(this);
            if ((this.f43652u & 1) == 1) {
                this.f43653v = this.f43653v.l();
                this.f43652u &= -2;
            }
            pVar.f43649v = this.f43653v;
            return pVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b n(p pVar) {
            if (pVar == p.w()) {
                return this;
            }
            if (!pVar.f43649v.isEmpty()) {
                if (this.f43653v.isEmpty()) {
                    this.f43653v = pVar.f43649v;
                    this.f43652u &= -2;
                } else {
                    w();
                    this.f43653v.addAll(pVar.f43649v);
                }
            }
            o(m().c(pVar.f43648u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            p pVar = null;
            try {
                try {
                    p pVarD = p.f43647z.d(eVar, gVar);
                    if (pVarD != null) {
                        n(pVarD);
                    }
                    return this;
                } catch (k e10) {
                    p pVar2 = (p) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        pVar = pVar2;
                        if (pVar != null) {
                            n(pVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (pVar != null) {
                    n(pVar);
                }
                throw th;
            }
        }

        private void x() {
        }
    }
}
