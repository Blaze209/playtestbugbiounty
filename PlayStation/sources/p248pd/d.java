package p248pd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends i.d<d> implements r {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final d f43417C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static s<d> f43418D = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private byte f43419A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43420B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p353wd.d f43421v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43422w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43423x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<u> f43424y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<Integer> f43425z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<d> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public d d(e eVar, g gVar) {
            return new d(eVar, gVar);
        }
    }

    static {
        d dVar = new d(true);
        f43417C = dVar;
        dVar.R();
    }

    public static d J() {
        return f43417C;
    }

    private void R() {
        this.f43423x = 6;
        this.f43424y = Collections.emptyList();
        this.f43425z = Collections.emptyList();
    }

    public static b S() {
        return b.z();
    }

    public static b T(d dVar) {
        return S().n(dVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public d a() {
        return f43417C;
    }

    public int L() {
        return this.f43423x;
    }

    public u M(int i10) {
        return this.f43424y.get(i10);
    }

    public int N() {
        return this.f43424y.size();
    }

    public List<u> O() {
        return this.f43424y;
    }

    public List<Integer> P() {
        return this.f43425z;
    }

    public boolean Q() {
        return (this.f43422w & 1) == 1;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public b f() {
        return S();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b d() {
        return T(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43420B;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43422w & 1) == 1 ? f.o(1, this.f43423x) : 0;
        for (int i11 = 0; i11 < this.f43424y.size(); i11++) {
            iO += f.s(2, this.f43424y.get(i11));
        }
        int iP = 0;
        for (int i12 = 0; i12 < this.f43425z.size(); i12++) {
            iP += f.p(this.f43425z.get(i12).intValue());
        }
        int size = iO + iP + (P().size() * 2) + v() + this.f43421v.size();
        this.f43420B = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43422w & 1) == 1) {
            fVar.a0(1, this.f43423x);
        }
        for (int i10 = 0; i10 < this.f43424y.size(); i10++) {
            fVar.d0(2, this.f43424y.get(i10));
        }
        for (int i11 = 0; i11 < this.f43425z.size(); i11++) {
            fVar.a0(31, this.f43425z.get(i11).intValue());
        }
        aVarA.a(19000, fVar);
        fVar.i0(this.f43421v);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43419A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < N(); i10++) {
            if (!M(i10).h()) {
                this.f43419A = (byte) 0;
                return false;
            }
        }
        if (u()) {
            this.f43419A = (byte) 1;
            return true;
        }
        this.f43419A = (byte) 0;
        return false;
    }

    @Override // p353wd.i, p353wd.q
    public s<d> i() {
        return f43418D;
    }

    private d(i.c<d, ?> cVar) {
        super(cVar);
        this.f43419A = (byte) -1;
        this.f43420B = -1;
        this.f43421v = cVar.m();
    }

    private d(boolean z10) {
        this.f43419A = (byte) -1;
        this.f43420B = -1;
        this.f43421v = p353wd.d.f48265q;
    }

    private d(e eVar, g gVar) {
        this.f43419A = (byte) -1;
        this.f43420B = -1;
        R();
        wd.d.b bVarW = p353wd.d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f43422w |= 1;
                                this.f43423x = eVar.s();
                            } else if (iK == 18) {
                                if ((i10 & 2) != 2) {
                                    this.f43424y = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f43424y.add((u) eVar.u(u.f43772G, gVar));
                            } else if (iK == 248) {
                                if ((i10 & 4) != 4) {
                                    this.f43425z = new ArrayList();
                                    i10 |= 4;
                                }
                                this.f43425z.add(Integer.valueOf(eVar.s()));
                            } else if (iK != 250) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                int iJ = eVar.j(eVar.A());
                                if ((i10 & 4) != 4 && eVar.e() > 0) {
                                    this.f43425z = new ArrayList();
                                    i10 |= 4;
                                }
                                while (eVar.e() > 0) {
                                    this.f43425z.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(iJ);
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
                if ((i10 & 2) == 2) {
                    this.f43424y = Collections.unmodifiableList(this.f43424y);
                }
                if ((i10 & 4) == 4) {
                    this.f43425z = Collections.unmodifiableList(this.f43425z);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43421v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if ((i10 & 2) == 2) {
            this.f43424y = Collections.unmodifiableList(this.f43424y);
        }
        if ((i10 & 4) == 4) {
            this.f43425z = Collections.unmodifiableList(this.f43425z);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43421v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<d, b> implements r {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43426w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43427x = 6;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<u> f43428y = Collections.emptyList();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List<Integer> f43429z = Collections.emptyList();

        private b() {
            E();
        }

        private void B() {
            if ((this.f43426w & 2) != 2) {
                this.f43428y = new ArrayList(this.f43428y);
                this.f43426w |= 2;
            }
        }

        private void C() {
            if ((this.f43426w & 4) != 4) {
                this.f43429z = new ArrayList(this.f43429z);
                this.f43426w |= 4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b n(d dVar) {
            if (dVar == d.J()) {
                return this;
            }
            if (dVar.Q()) {
                H(dVar.L());
            }
            if (!dVar.f43424y.isEmpty()) {
                if (this.f43428y.isEmpty()) {
                    this.f43428y = dVar.f43424y;
                    this.f43426w &= -3;
                } else {
                    B();
                    this.f43428y.addAll(dVar.f43424y);
                }
            }
            if (!dVar.f43425z.isEmpty()) {
                if (this.f43429z.isEmpty()) {
                    this.f43429z = dVar.f43425z;
                    this.f43426w &= -5;
                } else {
                    C();
                    this.f43429z.addAll(dVar.f43425z);
                }
            }
            u(dVar);
            o(m().c(dVar.f43421v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            d dVar = null;
            try {
                try {
                    d dVarD = d.f43418D.d(eVar, gVar);
                    if (dVarD != null) {
                        n(dVarD);
                    }
                    return this;
                } catch (k e10) {
                    d dVar2 = (d) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        dVar = dVar2;
                        if (dVar != null) {
                            n(dVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (dVar != null) {
                    n(dVar);
                }
                throw th;
            }
        }

        public b H(int i10) {
            this.f43426w |= 1;
            this.f43427x = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public d b() {
            d dVarX = x();
            if (dVarX.h()) {
                return dVarX;
            }
            throw p353wd.a.AbstractC0571a.k(dVarX);
        }

        public d x() {
            d dVar = new d(this);
            int i10 = (this.f43426w & 1) != 1 ? 0 : 1;
            dVar.f43423x = this.f43427x;
            if ((this.f43426w & 2) == 2) {
                this.f43428y = Collections.unmodifiableList(this.f43428y);
                this.f43426w &= -3;
            }
            dVar.f43424y = this.f43428y;
            if ((this.f43426w & 4) == 4) {
                this.f43429z = Collections.unmodifiableList(this.f43429z);
                this.f43426w &= -5;
            }
            dVar.f43425z = this.f43429z;
            dVar.f43422w = i10;
            return dVar;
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
