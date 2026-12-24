package p248pd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.d;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends i implements r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final e f43430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static s<e> f43431z = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<f> f43433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f43434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43435x;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<e> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public e d(p353wd.e eVar, g gVar) {
            return new e(eVar, gVar);
        }
    }

    static {
        e eVar = new e(true);
        f43430y = eVar;
        eVar.z();
    }

    public static b A() {
        return b.v();
    }

    public static b B(e eVar) {
        return A().n(eVar);
    }

    public static e w() {
        return f43430y;
    }

    private void z() {
        this.f43433v = Collections.emptyList();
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
        int i10 = this.f43435x;
        if (i10 != -1) {
            return i10;
        }
        int iS = 0;
        for (int i11 = 0; i11 < this.f43433v.size(); i11++) {
            iS += f.s(1, this.f43433v.get(i11));
        }
        int size = iS + this.f43432u.size();
        this.f43435x = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        for (int i10 = 0; i10 < this.f43433v.size(); i10++) {
            fVar.d0(1, this.f43433v.get(i10));
        }
        fVar.i0(this.f43432u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43434w;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < y(); i10++) {
            if (!x(i10).h()) {
                this.f43434w = (byte) 0;
                return false;
            }
        }
        this.f43434w = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<e> i() {
        return f43431z;
    }

    public f x(int i10) {
        return this.f43433v.get(i10);
    }

    public int y() {
        return this.f43433v.size();
    }

    private e(i.b bVar) {
        super(bVar);
        this.f43434w = (byte) -1;
        this.f43435x = -1;
        this.f43432u = bVar.m();
    }

    private e(boolean z10) {
        this.f43434w = (byte) -1;
        this.f43435x = -1;
        this.f43432u = d.f48265q;
    }

    private e(p353wd.e eVar, g gVar) {
        this.f43434w = (byte) -1;
        this.f43435x = -1;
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
                                    this.f43433v = new ArrayList();
                                    z11 = true;
                                }
                                this.f43433v.add((f) eVar.u(f.f43439D, gVar));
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
                    this.f43433v = Collections.unmodifiableList(this.f43433v);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43432u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43433v = Collections.unmodifiableList(this.f43433v);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43432u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<e, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43436u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<f> f43437v = Collections.emptyList();

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43436u & 1) != 1) {
                this.f43437v = new ArrayList(this.f43437v);
                this.f43436u |= 1;
            }
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public e b() {
            e eVarS = s();
            if (eVarS.h()) {
                return eVarS;
            }
            throw p353wd.a.AbstractC0571a.k(eVarS);
        }

        public e s() {
            e eVar = new e(this);
            if ((this.f43436u & 1) == 1) {
                this.f43437v = Collections.unmodifiableList(this.f43437v);
                this.f43436u &= -2;
            }
            eVar.f43433v = this.f43437v;
            return eVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b n(e eVar) {
            if (eVar == e.w()) {
                return this;
            }
            if (!eVar.f43433v.isEmpty()) {
                if (this.f43437v.isEmpty()) {
                    this.f43437v = eVar.f43433v;
                    this.f43436u &= -2;
                } else {
                    w();
                    this.f43437v.addAll(eVar.f43433v);
                }
            }
            o(m().c(eVar.f43432u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b t(p353wd.e eVar, g gVar) throws Throwable {
            e eVar2 = null;
            try {
                try {
                    e eVarD = e.f43431z.d(eVar, gVar);
                    if (eVarD != null) {
                        n(eVarD);
                    }
                    return this;
                } catch (k e10) {
                    e eVar3 = (e) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        eVar2 = eVar3;
                        if (eVar2 != null) {
                            n(eVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (eVar2 != null) {
                    n(eVar2);
                }
                throw th;
            }
        }

        private void x() {
        }
    }
}
