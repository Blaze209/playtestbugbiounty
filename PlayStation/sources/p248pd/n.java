package p248pd;

import app.notifee.core.event.NotificationEvent;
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
public final class n extends i.d<n> implements r {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final n f43583O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static s<n> f43584P = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private q f43585A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43586B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<s> f43587C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private q f43588D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f43589E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List<q> f43590F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List<Integer> f43591G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f43592H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private u f43593I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f43594J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f43595K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private List<Integer> f43596L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private byte f43597M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f43598N;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43602y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43603z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<n> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public n d(e eVar, g gVar) {
            return new n(eVar, gVar);
        }
    }

    static {
        n nVar = new n(true);
        f43583O = nVar;
        nVar.A0();
    }

    private void A0() {
        this.f43601x = 518;
        this.f43602y = 2054;
        this.f43603z = 0;
        this.f43585A = q.Z();
        this.f43586B = 0;
        this.f43587C = Collections.emptyList();
        this.f43588D = q.Z();
        this.f43589E = 0;
        this.f43590F = Collections.emptyList();
        this.f43591G = Collections.emptyList();
        this.f43593I = u.K();
        this.f43594J = 0;
        this.f43595K = 0;
        this.f43596L = Collections.emptyList();
    }

    public static b B0() {
        return b.z();
    }

    public static b C0(n nVar) {
        return B0().n(nVar);
    }

    public static n a0() {
        return f43583O;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return B0();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return C0(this);
    }

    public q W(int i10) {
        return this.f43590F.get(i10);
    }

    public int X() {
        return this.f43590F.size();
    }

    public List<Integer> Y() {
        return this.f43591G;
    }

    public List<q> Z() {
        return this.f43590F;
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public n a() {
        return f43583O;
    }

    public int c0() {
        return this.f43601x;
    }

    public int d0() {
        return this.f43594J;
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43598N;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43600w & 2) == 2 ? f.o(1, this.f43602y) : 0;
        if ((this.f43600w & 4) == 4) {
            iO += f.o(2, this.f43603z);
        }
        if ((this.f43600w & 8) == 8) {
            iO += f.s(3, this.f43585A);
        }
        for (int i11 = 0; i11 < this.f43587C.size(); i11++) {
            iO += f.s(4, this.f43587C.get(i11));
        }
        if ((this.f43600w & 32) == 32) {
            iO += f.s(5, this.f43588D);
        }
        if ((this.f43600w & 128) == 128) {
            iO += f.s(6, this.f43593I);
        }
        if ((this.f43600w & 256) == 256) {
            iO += f.o(7, this.f43594J);
        }
        if ((this.f43600w & 512) == 512) {
            iO += f.o(8, this.f43595K);
        }
        if ((this.f43600w & 16) == 16) {
            iO += f.o(9, this.f43586B);
        }
        if ((this.f43600w & 64) == 64) {
            iO += f.o(10, this.f43589E);
        }
        if ((this.f43600w & 1) == 1) {
            iO += f.o(11, this.f43601x);
        }
        for (int i12 = 0; i12 < this.f43590F.size(); i12++) {
            iO += f.s(12, this.f43590F.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f43591G.size(); i13++) {
            iP += f.p(this.f43591G.get(i13).intValue());
        }
        int iP2 = iO + iP;
        if (!Y().isEmpty()) {
            iP2 = iP2 + 1 + f.p(iP);
        }
        this.f43592H = iP;
        int iP3 = 0;
        for (int i14 = 0; i14 < this.f43596L.size(); i14++) {
            iP3 += f.p(this.f43596L.get(i14).intValue());
        }
        int size = iP2 + iP3 + (p0().size() * 2) + v() + this.f43599v.size();
        this.f43598N = size;
        return size;
    }

    public int e0() {
        return this.f43603z;
    }

    public int f0() {
        return this.f43602y;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43600w & 2) == 2) {
            fVar.a0(1, this.f43602y);
        }
        if ((this.f43600w & 4) == 4) {
            fVar.a0(2, this.f43603z);
        }
        if ((this.f43600w & 8) == 8) {
            fVar.d0(3, this.f43585A);
        }
        for (int i10 = 0; i10 < this.f43587C.size(); i10++) {
            fVar.d0(4, this.f43587C.get(i10));
        }
        if ((this.f43600w & 32) == 32) {
            fVar.d0(5, this.f43588D);
        }
        if ((this.f43600w & 128) == 128) {
            fVar.d0(6, this.f43593I);
        }
        if ((this.f43600w & 256) == 256) {
            fVar.a0(7, this.f43594J);
        }
        if ((this.f43600w & 512) == 512) {
            fVar.a0(8, this.f43595K);
        }
        if ((this.f43600w & 16) == 16) {
            fVar.a0(9, this.f43586B);
        }
        if ((this.f43600w & 64) == 64) {
            fVar.a0(10, this.f43589E);
        }
        if ((this.f43600w & 1) == 1) {
            fVar.a0(11, this.f43601x);
        }
        for (int i11 = 0; i11 < this.f43590F.size(); i11++) {
            fVar.d0(12, this.f43590F.get(i11));
        }
        if (Y().size() > 0) {
            fVar.o0(106);
            fVar.o0(this.f43592H);
        }
        for (int i12 = 0; i12 < this.f43591G.size(); i12++) {
            fVar.b0(this.f43591G.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f43596L.size(); i13++) {
            fVar.a0(31, this.f43596L.get(i13).intValue());
        }
        aVarA.a(19000, fVar);
        fVar.i0(this.f43599v);
    }

    public q g0() {
        return this.f43588D;
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43597M;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!s0()) {
            this.f43597M = (byte) 0;
            return false;
        }
        if (w0() && !i0().h()) {
            this.f43597M = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < n0(); i10++) {
            if (!m0(i10).h()) {
                this.f43597M = (byte) 0;
                return false;
            }
        }
        if (u0() && !g0().h()) {
            this.f43597M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < X(); i11++) {
            if (!W(i11).h()) {
                this.f43597M = (byte) 0;
                return false;
            }
        }
        if (z0() && !l0().h()) {
            this.f43597M = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43597M = (byte) 1;
            return true;
        }
        this.f43597M = (byte) 0;
        return false;
    }

    public int h0() {
        return this.f43589E;
    }

    @Override // p353wd.i, p353wd.q
    public s<n> i() {
        return f43584P;
    }

    public q i0() {
        return this.f43585A;
    }

    public int j0() {
        return this.f43586B;
    }

    public int k0() {
        return this.f43595K;
    }

    public u l0() {
        return this.f43593I;
    }

    public s m0(int i10) {
        return this.f43587C.get(i10);
    }

    public int n0() {
        return this.f43587C.size();
    }

    public List<s> o0() {
        return this.f43587C;
    }

    public List<Integer> p0() {
        return this.f43596L;
    }

    public boolean q0() {
        return (this.f43600w & 1) == 1;
    }

    public boolean r0() {
        return (this.f43600w & 256) == 256;
    }

    public boolean s0() {
        return (this.f43600w & 4) == 4;
    }

    public boolean t0() {
        return (this.f43600w & 2) == 2;
    }

    public boolean u0() {
        return (this.f43600w & 32) == 32;
    }

    public boolean v0() {
        return (this.f43600w & 64) == 64;
    }

    public boolean w0() {
        return (this.f43600w & 8) == 8;
    }

    public boolean x0() {
        return (this.f43600w & 16) == 16;
    }

    public boolean y0() {
        return (this.f43600w & 512) == 512;
    }

    public boolean z0() {
        return (this.f43600w & 128) == 128;
    }

    private n(i.c<n, ?> cVar) {
        super(cVar);
        this.f43592H = -1;
        this.f43597M = (byte) -1;
        this.f43598N = -1;
        this.f43599v = cVar.m();
    }

    private n(boolean z10) {
        this.f43592H = -1;
        this.f43597M = (byte) -1;
        this.f43598N = -1;
        this.f43599v = d.f48265q;
    }

    private n(e eVar, g gVar) {
        this.f43592H = -1;
        this.f43597M = (byte) -1;
        this.f43598N = -1;
        A0();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        switch (iK) {
                            case 0:
                                break;
                            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                                this.f43600w |= 2;
                                this.f43602y = eVar.s();
                                continue;
                            case 16:
                                this.f43600w |= 4;
                                this.f43603z = eVar.s();
                                continue;
                            case 26:
                                q.c cVarC0 = (this.f43600w & 8) == 8 ? this.f43585A.d() : null;
                                q qVar = (q) eVar.u(q.f43655O, gVar);
                                this.f43585A = qVar;
                                if (cVarC0 != null) {
                                    cVarC0.n(qVar);
                                    this.f43585A = cVarC0.x();
                                }
                                this.f43600w |= 8;
                                continue;
                            case 34:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f43587C = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f43587C.add((s) eVar.u(s.f43735H, gVar));
                                continue;
                            case 42:
                                q.c cVarC1 = (this.f43600w & 32) == 32 ? this.f43588D.d() : null;
                                q qVar2 = (q) eVar.u(q.f43655O, gVar);
                                this.f43588D = qVar2;
                                if (cVarC1 != null) {
                                    cVarC1.n(qVar2);
                                    this.f43588D = cVarC1.x();
                                }
                                this.f43600w |= 32;
                                continue;
                            case 50:
                                u.b bVarC0 = (this.f43600w & 128) == 128 ? this.f43593I.d() : null;
                                u uVar = (u) eVar.u(u.f43772G, gVar);
                                this.f43593I = uVar;
                                if (bVarC0 != null) {
                                    bVarC0.n(uVar);
                                    this.f43593I = bVarC0.x();
                                }
                                this.f43600w |= 128;
                                continue;
                            case 56:
                                this.f43600w |= 256;
                                this.f43594J = eVar.s();
                                continue;
                            case 64:
                                this.f43600w |= 512;
                                this.f43595K = eVar.s();
                                continue;
                            case 72:
                                this.f43600w |= 16;
                                this.f43586B = eVar.s();
                                continue;
                            case 80:
                                this.f43600w |= 64;
                                this.f43589E = eVar.s();
                                continue;
                            case 88:
                                this.f43600w |= 1;
                                this.f43601x = eVar.s();
                                continue;
                            case 98:
                                int i12 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i12 != 256) {
                                    this.f43590F = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f43590F.add((q) eVar.u(q.f43655O, gVar));
                                continue;
                            case 104:
                                int i13 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i13 != 512) {
                                    this.f43591G = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f43591G.add(Integer.valueOf(eVar.s()));
                                continue;
                            case 106:
                                int iJ = eVar.j(eVar.A());
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512 && eVar.e() > 0) {
                                    i10 = i10;
                                    this.f43591G = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                i10 = i10;
                                while (eVar.e() > 0) {
                                    this.f43591G.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(iJ);
                                continue;
                            case 248:
                                int i15 = (i10 == true ? 1 : 0) & 8192;
                                i10 = i10;
                                if (i15 != 8192) {
                                    this.f43596L = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 8192;
                                }
                                this.f43596L.add(Integer.valueOf(eVar.s()));
                                continue;
                            case 250:
                                int iJ2 = eVar.j(eVar.A());
                                int i16 = (i10 == true ? 1 : 0) & 8192;
                                i10 = i10;
                                if (i16 != 8192 && eVar.e() > 0) {
                                    i10 = i10;
                                    this.f43596L = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 8192;
                                }
                                i10 = i10;
                                while (eVar.e() > 0) {
                                    this.f43596L.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(iJ2);
                                continue;
                            default:
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        throw new k(e10.getMessage()).i(this);
                    }
                } catch (k e11) {
                    throw e11.i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f43587C = Collections.unmodifiableList(this.f43587C);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f43590F = Collections.unmodifiableList(this.f43590F);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f43591G = Collections.unmodifiableList(this.f43591G);
                }
                if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                    this.f43596L = Collections.unmodifiableList(this.f43596L);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43599v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f43587C = Collections.unmodifiableList(this.f43587C);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f43590F = Collections.unmodifiableList(this.f43590F);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f43591G = Collections.unmodifiableList(this.f43591G);
        }
        if (((i10 == true ? 1 : 0) & 8192) == 8192) {
            this.f43596L = Collections.unmodifiableList(this.f43596L);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43599v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<n, b> implements r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f43605B;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f43608E;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private int f43612I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f43613J;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43615w;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43618z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43616x = 518;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43617y = 2054;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private q f43604A = q.Z();

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List<s> f43606C = Collections.emptyList();

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private q f43607D = q.Z();

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private List<q> f43609F = Collections.emptyList();

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private List<Integer> f43610G = Collections.emptyList();

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private u f43611H = u.K();

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private List<Integer> f43614K = Collections.emptyList();

        private b() {
            G();
        }

        private void B() {
            if ((this.f43615w & 512) != 512) {
                this.f43610G = new ArrayList(this.f43610G);
                this.f43615w |= 512;
            }
        }

        private void C() {
            if ((this.f43615w & 256) != 256) {
                this.f43609F = new ArrayList(this.f43609F);
                this.f43615w |= 256;
            }
        }

        private void E() {
            if ((this.f43615w & 32) != 32) {
                this.f43606C = new ArrayList(this.f43606C);
                this.f43615w |= 32;
            }
        }

        private void F() {
            if ((this.f43615w & 8192) != 8192) {
                this.f43614K = new ArrayList(this.f43614K);
                this.f43615w |= 8192;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b n(n nVar) {
            if (nVar == n.a0()) {
                return this;
            }
            if (nVar.q0()) {
                M(nVar.c0());
            }
            if (nVar.t0()) {
                P(nVar.f0());
            }
            if (nVar.s0()) {
                O(nVar.e0());
            }
            if (nVar.w0()) {
                K(nVar.i0());
            }
            if (nVar.x0()) {
                R(nVar.j0());
            }
            if (!nVar.f43587C.isEmpty()) {
                if (this.f43606C.isEmpty()) {
                    this.f43606C = nVar.f43587C;
                    this.f43615w &= -33;
                } else {
                    E();
                    this.f43606C.addAll(nVar.f43587C);
                }
            }
            if (nVar.u0()) {
                J(nVar.g0());
            }
            if (nVar.v0()) {
                Q(nVar.h0());
            }
            if (!nVar.f43590F.isEmpty()) {
                if (this.f43609F.isEmpty()) {
                    this.f43609F = nVar.f43590F;
                    this.f43615w &= -257;
                } else {
                    C();
                    this.f43609F.addAll(nVar.f43590F);
                }
            }
            if (!nVar.f43591G.isEmpty()) {
                if (this.f43610G.isEmpty()) {
                    this.f43610G = nVar.f43591G;
                    this.f43615w &= -513;
                } else {
                    B();
                    this.f43610G.addAll(nVar.f43591G);
                }
            }
            if (nVar.z0()) {
                L(nVar.l0());
            }
            if (nVar.r0()) {
                N(nVar.d0());
            }
            if (nVar.y0()) {
                S(nVar.k0());
            }
            if (!nVar.f43596L.isEmpty()) {
                if (this.f43614K.isEmpty()) {
                    this.f43614K = nVar.f43596L;
                    this.f43615w &= -8193;
                } else {
                    F();
                    this.f43614K.addAll(nVar.f43596L);
                }
            }
            u(nVar);
            o(m().c(nVar.f43599v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            n nVar = null;
            try {
                try {
                    n nVarD = n.f43584P.d(eVar, gVar);
                    if (nVarD != null) {
                        n(nVarD);
                    }
                    return this;
                } catch (k e10) {
                    n nVar2 = (n) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        nVar = nVar2;
                        if (nVar != null) {
                            n(nVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (nVar != null) {
                    n(nVar);
                }
                throw th;
            }
        }

        public b J(q qVar) {
            if ((this.f43615w & 64) != 64 || this.f43607D == q.Z()) {
                this.f43607D = qVar;
            } else {
                this.f43607D = q.A0(this.f43607D).n(qVar).x();
            }
            this.f43615w |= 64;
            return this;
        }

        public b K(q qVar) {
            if ((this.f43615w & 8) != 8 || this.f43604A == q.Z()) {
                this.f43604A = qVar;
            } else {
                this.f43604A = q.A0(this.f43604A).n(qVar).x();
            }
            this.f43615w |= 8;
            return this;
        }

        public b L(u uVar) {
            if ((this.f43615w & 1024) != 1024 || this.f43611H == u.K()) {
                this.f43611H = uVar;
            } else {
                this.f43611H = u.a0(this.f43611H).n(uVar).x();
            }
            this.f43615w |= 1024;
            return this;
        }

        public b M(int i10) {
            this.f43615w |= 1;
            this.f43616x = i10;
            return this;
        }

        public b N(int i10) {
            this.f43615w |= 2048;
            this.f43612I = i10;
            return this;
        }

        public b O(int i10) {
            this.f43615w |= 4;
            this.f43618z = i10;
            return this;
        }

        public b P(int i10) {
            this.f43615w |= 2;
            this.f43617y = i10;
            return this;
        }

        public b Q(int i10) {
            this.f43615w |= 128;
            this.f43608E = i10;
            return this;
        }

        public b R(int i10) {
            this.f43615w |= 16;
            this.f43605B = i10;
            return this;
        }

        public b S(int i10) {
            this.f43615w |= 4096;
            this.f43613J = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public n b() {
            n nVarX = x();
            if (nVarX.h()) {
                return nVarX;
            }
            throw p353wd.a.AbstractC0571a.k(nVarX);
        }

        public n x() {
            n nVar = new n(this);
            int i10 = this.f43615w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            nVar.f43601x = this.f43616x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            nVar.f43602y = this.f43617y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            nVar.f43603z = this.f43618z;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            nVar.f43585A = this.f43604A;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            nVar.f43586B = this.f43605B;
            if ((this.f43615w & 32) == 32) {
                this.f43606C = Collections.unmodifiableList(this.f43606C);
                this.f43615w &= -33;
            }
            nVar.f43587C = this.f43606C;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            nVar.f43588D = this.f43607D;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            nVar.f43589E = this.f43608E;
            if ((this.f43615w & 256) == 256) {
                this.f43609F = Collections.unmodifiableList(this.f43609F);
                this.f43615w &= -257;
            }
            nVar.f43590F = this.f43609F;
            if ((this.f43615w & 512) == 512) {
                this.f43610G = Collections.unmodifiableList(this.f43610G);
                this.f43615w &= -513;
            }
            nVar.f43591G = this.f43610G;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            nVar.f43593I = this.f43611H;
            if ((i10 & 2048) == 2048) {
                i11 |= 256;
            }
            nVar.f43594J = this.f43612I;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            nVar.f43595K = this.f43613J;
            if ((this.f43615w & 8192) == 8192) {
                this.f43614K = Collections.unmodifiableList(this.f43614K);
                this.f43615w &= -8193;
            }
            nVar.f43596L = this.f43614K;
            nVar.f43600w = i11;
            return nVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void G() {
        }
    }
}
