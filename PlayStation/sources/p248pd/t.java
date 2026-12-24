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
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends i implements r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final t f43760A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static s<t> f43761B = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<q> f43764w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43765x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f43766y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43767z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<t> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public t d(e eVar, g gVar) {
            return new t(eVar, gVar);
        }
    }

    static {
        t tVar = new t(true);
        f43760A = tVar;
        tVar.E();
    }

    private void E() {
        this.f43764w = Collections.emptyList();
        this.f43765x = -1;
    }

    public static b F() {
        return b.v();
    }

    public static b G(t tVar) {
        return F().n(tVar);
    }

    public static t y() {
        return f43760A;
    }

    public q A(int i10) {
        return this.f43764w.get(i10);
    }

    public int B() {
        return this.f43764w.size();
    }

    public List<q> C() {
        return this.f43764w;
    }

    public boolean D() {
        return (this.f43763v & 1) == 1;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b f() {
        return F();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public b d() {
        return G(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43767z;
        if (i10 != -1) {
            return i10;
        }
        int iO = 0;
        for (int i11 = 0; i11 < this.f43764w.size(); i11++) {
            iO += f.s(1, this.f43764w.get(i11));
        }
        if ((this.f43763v & 1) == 1) {
            iO += f.o(2, this.f43765x);
        }
        int size = iO + this.f43762u.size();
        this.f43767z = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        for (int i10 = 0; i10 < this.f43764w.size(); i10++) {
            fVar.d0(1, this.f43764w.get(i10));
        }
        if ((this.f43763v & 1) == 1) {
            fVar.a0(2, this.f43765x);
        }
        fVar.i0(this.f43762u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43766y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < B(); i10++) {
            if (!A(i10).h()) {
                this.f43766y = (byte) 0;
                return false;
            }
        }
        this.f43766y = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<t> i() {
        return f43761B;
    }

    public int z() {
        return this.f43765x;
    }

    private t(i.b bVar) {
        super(bVar);
        this.f43766y = (byte) -1;
        this.f43767z = -1;
        this.f43762u = bVar.m();
    }

    private t(boolean z10) {
        this.f43766y = (byte) -1;
        this.f43767z = -1;
        this.f43762u = d.f48265q;
    }

    private t(e eVar, g gVar) {
        this.f43766y = (byte) -1;
        this.f43767z = -1;
        E();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 10) {
                            if (!z11) {
                                this.f43764w = new ArrayList();
                                z11 = true;
                            }
                            this.f43764w.add((q) eVar.u(q.f43655O, gVar));
                        } else if (iK != 16) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            this.f43763v |= 1;
                            this.f43765x = eVar.s();
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f43764w = Collections.unmodifiableList(this.f43764w);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43762u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43764w = Collections.unmodifiableList(this.f43764w);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43762u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<t, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43768u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<q> f43769v = Collections.emptyList();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43770w = -1;

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43768u & 1) != 1) {
                this.f43769v = new ArrayList(this.f43769v);
                this.f43768u |= 1;
            }
        }

        public b B(int i10) {
            this.f43768u |= 2;
            this.f43770w = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public t b() {
            t tVarS = s();
            if (tVarS.h()) {
                return tVarS;
            }
            throw p353wd.a.AbstractC0571a.k(tVarS);
        }

        public t s() {
            t tVar = new t(this);
            int i10 = this.f43768u;
            if ((i10 & 1) == 1) {
                this.f43769v = Collections.unmodifiableList(this.f43769v);
                this.f43768u &= -2;
            }
            tVar.f43764w = this.f43769v;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            tVar.f43765x = this.f43770w;
            tVar.f43763v = i11;
            return tVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b n(t tVar) {
            if (tVar == t.y()) {
                return this;
            }
            if (!tVar.f43764w.isEmpty()) {
                if (this.f43769v.isEmpty()) {
                    this.f43769v = tVar.f43764w;
                    this.f43768u &= -2;
                } else {
                    w();
                    this.f43769v.addAll(tVar.f43764w);
                }
            }
            if (tVar.D()) {
                B(tVar.z());
            }
            o(m().c(tVar.f43762u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            t tVar = null;
            try {
                try {
                    t tVarD = t.f43761B.d(eVar, gVar);
                    if (tVarD != null) {
                        n(tVarD);
                    }
                    return this;
                } catch (k e10) {
                    t tVar2 = (t) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        tVar = tVar2;
                        if (tVar != null) {
                            n(tVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (tVar != null) {
                    n(tVar);
                }
                throw th;
            }
        }

        private void x() {
        }
    }
}
