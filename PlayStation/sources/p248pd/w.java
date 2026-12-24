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
public final class w extends i implements r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final w f43821y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static s<w> f43822z = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43823u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<v> f43824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f43825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43826x;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<w> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public w d(e eVar, g gVar) {
            return new w(eVar, gVar);
        }
    }

    static {
        w wVar = new w(true);
        f43821y = wVar;
        wVar.z();
    }

    public static b A() {
        return b.v();
    }

    public static b B(w wVar) {
        return A().n(wVar);
    }

    public static w w() {
        return f43821y;
    }

    private void z() {
        this.f43824v = Collections.emptyList();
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
        int i10 = this.f43826x;
        if (i10 != -1) {
            return i10;
        }
        int iS = 0;
        for (int i11 = 0; i11 < this.f43824v.size(); i11++) {
            iS += f.s(1, this.f43824v.get(i11));
        }
        int size = iS + this.f43823u.size();
        this.f43826x = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        for (int i10 = 0; i10 < this.f43824v.size(); i10++) {
            fVar.d0(1, this.f43824v.get(i10));
        }
        fVar.i0(this.f43823u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43825w;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f43825w = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<w> i() {
        return f43822z;
    }

    public int x() {
        return this.f43824v.size();
    }

    public List<v> y() {
        return this.f43824v;
    }

    private w(i.b bVar) {
        super(bVar);
        this.f43825w = (byte) -1;
        this.f43826x = -1;
        this.f43823u = bVar.m();
    }

    private w(boolean z10) {
        this.f43825w = (byte) -1;
        this.f43826x = -1;
        this.f43823u = d.f48265q;
    }

    private w(e eVar, g gVar) {
        this.f43825w = (byte) -1;
        this.f43826x = -1;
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
                                if (!z11) {
                                    this.f43824v = new ArrayList();
                                    z11 = true;
                                }
                                this.f43824v.add((v) eVar.u(v.f43791F, gVar));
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
                    this.f43824v = Collections.unmodifiableList(this.f43824v);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43823u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43824v = Collections.unmodifiableList(this.f43824v);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43823u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<w, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43827u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<v> f43828v = Collections.emptyList();

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43827u & 1) != 1) {
                this.f43828v = new ArrayList(this.f43828v);
                this.f43827u |= 1;
            }
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public w b() {
            w wVarS = s();
            if (wVarS.h()) {
                return wVarS;
            }
            throw p353wd.a.AbstractC0571a.k(wVarS);
        }

        public w s() {
            w wVar = new w(this);
            if ((this.f43827u & 1) == 1) {
                this.f43828v = Collections.unmodifiableList(this.f43828v);
                this.f43827u &= -2;
            }
            wVar.f43824v = this.f43828v;
            return wVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b n(w wVar) {
            if (wVar == w.w()) {
                return this;
            }
            if (!wVar.f43824v.isEmpty()) {
                if (this.f43828v.isEmpty()) {
                    this.f43828v = wVar.f43824v;
                    this.f43827u &= -2;
                } else {
                    w();
                    this.f43828v.addAll(wVar.f43824v);
                }
            }
            o(m().c(wVar.f43823u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            w wVar = null;
            try {
                try {
                    w wVarD = w.f43822z.d(eVar, gVar);
                    if (wVarD != null) {
                        n(wVarD);
                    }
                    return this;
                } catch (k e10) {
                    w wVar2 = (w) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        wVar = wVar2;
                        if (wVar != null) {
                            n(wVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (wVar != null) {
                    n(wVar);
                }
                throw th;
            }
        }

        private void x() {
        }
    }
}
