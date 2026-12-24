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
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends wd.i.d<i> implements r {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final i f43501O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static s<i> f43502P = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private q f43503A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f43504B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<s> f43505C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private q f43506D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f43507E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List<q> f43508F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List<Integer> f43509G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f43510H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private List<u> f43511I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private t f43512J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List<Integer> f43513K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private e f43514L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private byte f43515M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f43516N;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43517v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43518w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43519x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43520y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43521z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<i> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public i d(e eVar, g gVar) {
            return new i(eVar, gVar);
        }
    }

    static {
        i iVar = new i(true);
        f43501O = iVar;
        iVar.C0();
    }

    private void C0() {
        this.f43519x = 6;
        this.f43520y = 6;
        this.f43521z = 0;
        this.f43503A = q.Z();
        this.f43504B = 0;
        this.f43505C = Collections.emptyList();
        this.f43506D = q.Z();
        this.f43507E = 0;
        this.f43508F = Collections.emptyList();
        this.f43509G = Collections.emptyList();
        this.f43511I = Collections.emptyList();
        this.f43512J = t.y();
        this.f43513K = Collections.emptyList();
        this.f43514L = e.w();
    }

    public static b D0() {
        return b.z();
    }

    public static b E0(i iVar) {
        return D0().n(iVar);
    }

    public static i G0(InputStream inputStream, g gVar) {
        return f43502P.b(inputStream, gVar);
    }

    public static i c0() {
        return f43501O;
    }

    public boolean A0() {
        return (this.f43518w & 16) == 16;
    }

    public boolean B0() {
        return (this.f43518w & 128) == 128;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return D0();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public b d() {
        return E0(this);
    }

    public q X(int i10) {
        return this.f43508F.get(i10);
    }

    public int Y() {
        return this.f43508F.size();
    }

    public List<Integer> Z() {
        return this.f43509G;
    }

    public List<q> a0() {
        return this.f43508F;
    }

    public e b0() {
        return this.f43514L;
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public i a() {
        return f43501O;
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43516N;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43518w & 2) == 2 ? f.o(1, this.f43520y) : 0;
        if ((this.f43518w & 4) == 4) {
            iO += f.o(2, this.f43521z);
        }
        if ((this.f43518w & 8) == 8) {
            iO += f.s(3, this.f43503A);
        }
        for (int i11 = 0; i11 < this.f43505C.size(); i11++) {
            iO += f.s(4, this.f43505C.get(i11));
        }
        if ((this.f43518w & 32) == 32) {
            iO += f.s(5, this.f43506D);
        }
        for (int i12 = 0; i12 < this.f43511I.size(); i12++) {
            iO += f.s(6, this.f43511I.get(i12));
        }
        if ((this.f43518w & 16) == 16) {
            iO += f.o(7, this.f43504B);
        }
        if ((this.f43518w & 64) == 64) {
            iO += f.o(8, this.f43507E);
        }
        if ((this.f43518w & 1) == 1) {
            iO += f.o(9, this.f43519x);
        }
        for (int i13 = 0; i13 < this.f43508F.size(); i13++) {
            iO += f.s(10, this.f43508F.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.f43509G.size(); i14++) {
            iP += f.p(this.f43509G.get(i14).intValue());
        }
        int iS = iO + iP;
        if (!Z().isEmpty()) {
            iS = iS + 1 + f.p(iP);
        }
        this.f43510H = iP;
        if ((this.f43518w & 128) == 128) {
            iS += f.s(30, this.f43512J);
        }
        int iP2 = 0;
        for (int i15 = 0; i15 < this.f43513K.size(); i15++) {
            iP2 += f.p(this.f43513K.get(i15).intValue());
        }
        int size = iS + iP2 + (s0().size() * 2);
        if ((this.f43518w & 256) == 256) {
            size += f.s(32, this.f43514L);
        }
        int iV = size + v() + this.f43517v.size();
        this.f43516N = iV;
        return iV;
    }

    public int e0() {
        return this.f43519x;
    }

    public int f0() {
        return this.f43521z;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        wd.i.d<MessageType>.a aVarA = A();
        if ((this.f43518w & 2) == 2) {
            fVar.a0(1, this.f43520y);
        }
        if ((this.f43518w & 4) == 4) {
            fVar.a0(2, this.f43521z);
        }
        if ((this.f43518w & 8) == 8) {
            fVar.d0(3, this.f43503A);
        }
        for (int i10 = 0; i10 < this.f43505C.size(); i10++) {
            fVar.d0(4, this.f43505C.get(i10));
        }
        if ((this.f43518w & 32) == 32) {
            fVar.d0(5, this.f43506D);
        }
        for (int i11 = 0; i11 < this.f43511I.size(); i11++) {
            fVar.d0(6, this.f43511I.get(i11));
        }
        if ((this.f43518w & 16) == 16) {
            fVar.a0(7, this.f43504B);
        }
        if ((this.f43518w & 64) == 64) {
            fVar.a0(8, this.f43507E);
        }
        if ((this.f43518w & 1) == 1) {
            fVar.a0(9, this.f43519x);
        }
        for (int i12 = 0; i12 < this.f43508F.size(); i12++) {
            fVar.d0(10, this.f43508F.get(i12));
        }
        if (Z().size() > 0) {
            fVar.o0(90);
            fVar.o0(this.f43510H);
        }
        for (int i13 = 0; i13 < this.f43509G.size(); i13++) {
            fVar.b0(this.f43509G.get(i13).intValue());
        }
        if ((this.f43518w & 128) == 128) {
            fVar.d0(30, this.f43512J);
        }
        for (int i14 = 0; i14 < this.f43513K.size(); i14++) {
            fVar.a0(31, this.f43513K.get(i14).intValue());
        }
        if ((this.f43518w & 256) == 256) {
            fVar.d0(32, this.f43514L);
        }
        aVarA.a(19000, fVar);
        fVar.i0(this.f43517v);
    }

    public int g0() {
        return this.f43520y;
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43515M;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!v0()) {
            this.f43515M = (byte) 0;
            return false;
        }
        if (z0() && !j0().h()) {
            this.f43515M = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m0(); i10++) {
            if (!l0(i10).h()) {
                this.f43515M = (byte) 0;
                return false;
            }
        }
        if (x0() && !h0().h()) {
            this.f43515M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < Y(); i11++) {
            if (!X(i11).h()) {
                this.f43515M = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < q0(); i12++) {
            if (!p0(i12).h()) {
                this.f43515M = (byte) 0;
                return false;
            }
        }
        if (B0() && !o0().h()) {
            this.f43515M = (byte) 0;
            return false;
        }
        if (t0() && !b0().h()) {
            this.f43515M = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43515M = (byte) 1;
            return true;
        }
        this.f43515M = (byte) 0;
        return false;
    }

    public q h0() {
        return this.f43506D;
    }

    @Override // p353wd.i, p353wd.q
    public s<i> i() {
        return f43502P;
    }

    public int i0() {
        return this.f43507E;
    }

    public q j0() {
        return this.f43503A;
    }

    public int k0() {
        return this.f43504B;
    }

    public s l0(int i10) {
        return this.f43505C.get(i10);
    }

    public int m0() {
        return this.f43505C.size();
    }

    public List<s> n0() {
        return this.f43505C;
    }

    public t o0() {
        return this.f43512J;
    }

    public u p0(int i10) {
        return this.f43511I.get(i10);
    }

    public int q0() {
        return this.f43511I.size();
    }

    public List<u> r0() {
        return this.f43511I;
    }

    public List<Integer> s0() {
        return this.f43513K;
    }

    public boolean t0() {
        return (this.f43518w & 256) == 256;
    }

    public boolean u0() {
        return (this.f43518w & 1) == 1;
    }

    public boolean v0() {
        return (this.f43518w & 4) == 4;
    }

    public boolean w0() {
        return (this.f43518w & 2) == 2;
    }

    public boolean x0() {
        return (this.f43518w & 32) == 32;
    }

    public boolean y0() {
        return (this.f43518w & 64) == 64;
    }

    public boolean z0() {
        return (this.f43518w & 8) == 8;
    }

    private i(wd.i.c<i, ?> cVar) {
        super(cVar);
        this.f43510H = -1;
        this.f43515M = (byte) -1;
        this.f43516N = -1;
        this.f43517v = cVar.m();
    }

    private i(boolean z10) {
        this.f43510H = -1;
        this.f43515M = (byte) -1;
        this.f43516N = -1;
        this.f43517v = d.f48265q;
    }

    private i(e eVar, g gVar) {
        this.f43510H = -1;
        this.f43515M = (byte) -1;
        this.f43516N = -1;
        C0();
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
                            this.f43518w |= 2;
                            this.f43520y = eVar.s();
                            continue;
                        case 16:
                            this.f43518w |= 4;
                            this.f43521z = eVar.s();
                            continue;
                        case 26:
                            q.c cVarC0 = (this.f43518w & 8) == 8 ? this.f43503A.d() : null;
                            q qVar = (q) eVar.u(q.f43655O, gVar);
                            this.f43503A = qVar;
                            if (cVarC0 != null) {
                                cVarC0.n(qVar);
                                this.f43503A = cVarC0.x();
                            }
                            this.f43518w |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f43505C = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f43505C.add((s) eVar.u(s.f43735H, gVar));
                            continue;
                        case 42:
                            q.c cVarC1 = (this.f43518w & 32) == 32 ? this.f43506D.d() : null;
                            q qVar2 = (q) eVar.u(q.f43655O, gVar);
                            this.f43506D = qVar2;
                            if (cVarC1 != null) {
                                cVarC1.n(qVar2);
                                this.f43506D = cVarC1.x();
                            }
                            this.f43518w |= 32;
                            continue;
                        case 50:
                            int i12 = (i10 == true ? 1 : 0) & 1024;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f43511I = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1024;
                            }
                            this.f43511I.add((u) eVar.u(u.f43772G, gVar));
                            continue;
                        case 56:
                            this.f43518w |= 16;
                            this.f43504B = eVar.s();
                            continue;
                        case 64:
                            this.f43518w |= 64;
                            this.f43507E = eVar.s();
                            continue;
                        case 72:
                            this.f43518w |= 1;
                            this.f43519x = eVar.s();
                            continue;
                        case 82:
                            int i13 = (i10 == true ? 1 : 0) & 256;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f43508F = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 256;
                            }
                            this.f43508F.add((q) eVar.u(q.f43655O, gVar));
                            continue;
                        case 88:
                            int i14 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f43509G = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            this.f43509G.add(Integer.valueOf(eVar.s()));
                            continue;
                        case 90:
                            int iJ = eVar.j(eVar.A());
                            int i15 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i15 != 512 && eVar.e() > 0) {
                                i10 = i10;
                                this.f43509G = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            i10 = i10;
                            while (eVar.e() > 0) {
                                this.f43509G.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                            continue;
                        case 242:
                            t.b bVarI = (this.f43518w & 128) == 128 ? this.f43512J.d() : null;
                            t tVar = (t) eVar.u(t.f43761B, gVar);
                            this.f43512J = tVar;
                            if (bVarI != null) {
                                bVarI.n(tVar);
                                this.f43512J = bVarI.s();
                            }
                            this.f43518w |= 128;
                            continue;
                        case 248:
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f43513K = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f43513K.add(Integer.valueOf(eVar.s()));
                            continue;
                        case 250:
                            int iJ2 = eVar.j(eVar.A());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096 && eVar.e() > 0) {
                                i10 = i10;
                                this.f43513K = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            i10 = i10;
                            while (eVar.e() > 0) {
                                this.f43513K.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ2);
                            continue;
                        case 258:
                            e.b bVarD = (this.f43518w & 256) == 256 ? this.f43514L.d() : null;
                            e eVar2 = (e) eVar.u(e.f43431z, gVar);
                            this.f43514L = eVar2;
                            if (bVarD != null) {
                                bVarD.n(eVar2);
                                this.f43514L = bVarD.s();
                            }
                            this.f43518w |= 256;
                            continue;
                        default:
                            if (!q(eVar, fVarJ, gVar, iK)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f43505C = Collections.unmodifiableList(this.f43505C);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f43511I = Collections.unmodifiableList(this.f43511I);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f43508F = Collections.unmodifiableList(this.f43508F);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f43509G = Collections.unmodifiableList(this.f43509G);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f43513K = Collections.unmodifiableList(this.f43513K);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43517v = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f43505C = Collections.unmodifiableList(this.f43505C);
        }
        if (((i10 == true ? 1 : 0) & 1024) == 1024) {
            this.f43511I = Collections.unmodifiableList(this.f43511I);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f43508F = Collections.unmodifiableList(this.f43508F);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f43509G = Collections.unmodifiableList(this.f43509G);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f43513K = Collections.unmodifiableList(this.f43513K);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43517v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends wd.i.c<i, b> implements r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f43523B;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f43526E;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43533w;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43536z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43534x = 6;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43535y = 6;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private q f43522A = q.Z();

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List<s> f43524C = Collections.emptyList();

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private q f43525D = q.Z();

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private List<q> f43527F = Collections.emptyList();

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private List<Integer> f43528G = Collections.emptyList();

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private List<u> f43529H = Collections.emptyList();

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private t f43530I = t.y();

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private List<Integer> f43531J = Collections.emptyList();

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private e f43532K = e.w();

        private b() {
            H();
        }

        private void B() {
            if ((this.f43533w & 512) != 512) {
                this.f43528G = new ArrayList(this.f43528G);
                this.f43533w |= 512;
            }
        }

        private void C() {
            if ((this.f43533w & 256) != 256) {
                this.f43527F = new ArrayList(this.f43527F);
                this.f43533w |= 256;
            }
        }

        private void E() {
            if ((this.f43533w & 32) != 32) {
                this.f43524C = new ArrayList(this.f43524C);
                this.f43533w |= 32;
            }
        }

        private void F() {
            if ((this.f43533w & 1024) != 1024) {
                this.f43529H = new ArrayList(this.f43529H);
                this.f43533w |= 1024;
            }
        }

        private void G() {
            if ((this.f43533w & 4096) != 4096) {
                this.f43531J = new ArrayList(this.f43531J);
                this.f43533w |= 4096;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        public b I(e eVar) {
            if ((this.f43533w & 8192) != 8192 || this.f43532K == e.w()) {
                this.f43532K = eVar;
            } else {
                this.f43532K = e.B(this.f43532K).n(eVar).s();
            }
            this.f43533w |= 8192;
            return this;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b n(i iVar) {
            if (iVar == i.c0()) {
                return this;
            }
            if (iVar.u0()) {
                O(iVar.e0());
            }
            if (iVar.w0()) {
                Q(iVar.g0());
            }
            if (iVar.v0()) {
                P(iVar.f0());
            }
            if (iVar.z0()) {
                M(iVar.j0());
            }
            if (iVar.A0()) {
                S(iVar.k0());
            }
            if (!iVar.f43505C.isEmpty()) {
                if (this.f43524C.isEmpty()) {
                    this.f43524C = iVar.f43505C;
                    this.f43533w &= -33;
                } else {
                    E();
                    this.f43524C.addAll(iVar.f43505C);
                }
            }
            if (iVar.x0()) {
                L(iVar.h0());
            }
            if (iVar.y0()) {
                R(iVar.i0());
            }
            if (!iVar.f43508F.isEmpty()) {
                if (this.f43527F.isEmpty()) {
                    this.f43527F = iVar.f43508F;
                    this.f43533w &= -257;
                } else {
                    C();
                    this.f43527F.addAll(iVar.f43508F);
                }
            }
            if (!iVar.f43509G.isEmpty()) {
                if (this.f43528G.isEmpty()) {
                    this.f43528G = iVar.f43509G;
                    this.f43533w &= -513;
                } else {
                    B();
                    this.f43528G.addAll(iVar.f43509G);
                }
            }
            if (!iVar.f43511I.isEmpty()) {
                if (this.f43529H.isEmpty()) {
                    this.f43529H = iVar.f43511I;
                    this.f43533w &= -1025;
                } else {
                    F();
                    this.f43529H.addAll(iVar.f43511I);
                }
            }
            if (iVar.B0()) {
                N(iVar.o0());
            }
            if (!iVar.f43513K.isEmpty()) {
                if (this.f43531J.isEmpty()) {
                    this.f43531J = iVar.f43513K;
                    this.f43533w &= -4097;
                } else {
                    G();
                    this.f43531J.addAll(iVar.f43513K);
                }
            }
            if (iVar.t0()) {
                I(iVar.b0());
            }
            u(iVar);
            o(m().c(iVar.f43517v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            i iVar = null;
            try {
                try {
                    i iVarD = i.f43502P.d(eVar, gVar);
                    if (iVarD != null) {
                        n(iVarD);
                    }
                    return this;
                } catch (k e10) {
                    i iVar2 = (i) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        iVar = iVar2;
                        if (iVar != null) {
                            n(iVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (iVar != null) {
                    n(iVar);
                }
                throw th;
            }
        }

        public b L(q qVar) {
            if ((this.f43533w & 64) != 64 || this.f43525D == q.Z()) {
                this.f43525D = qVar;
            } else {
                this.f43525D = q.A0(this.f43525D).n(qVar).x();
            }
            this.f43533w |= 64;
            return this;
        }

        public b M(q qVar) {
            if ((this.f43533w & 8) != 8 || this.f43522A == q.Z()) {
                this.f43522A = qVar;
            } else {
                this.f43522A = q.A0(this.f43522A).n(qVar).x();
            }
            this.f43533w |= 8;
            return this;
        }

        public b N(t tVar) {
            if ((this.f43533w & 2048) != 2048 || this.f43530I == t.y()) {
                this.f43530I = tVar;
            } else {
                this.f43530I = t.G(this.f43530I).n(tVar).s();
            }
            this.f43533w |= 2048;
            return this;
        }

        public b O(int i10) {
            this.f43533w |= 1;
            this.f43534x = i10;
            return this;
        }

        public b P(int i10) {
            this.f43533w |= 4;
            this.f43536z = i10;
            return this;
        }

        public b Q(int i10) {
            this.f43533w |= 2;
            this.f43535y = i10;
            return this;
        }

        public b R(int i10) {
            this.f43533w |= 128;
            this.f43526E = i10;
            return this;
        }

        public b S(int i10) {
            this.f43533w |= 16;
            this.f43523B = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public i b() {
            i iVarX = x();
            if (iVarX.h()) {
                return iVarX;
            }
            throw p353wd.a.AbstractC0571a.k(iVarX);
        }

        public i x() {
            i iVar = new i(this);
            int i10 = this.f43533w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            iVar.f43519x = this.f43534x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            iVar.f43520y = this.f43535y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            iVar.f43521z = this.f43536z;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            iVar.f43503A = this.f43522A;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            iVar.f43504B = this.f43523B;
            if ((this.f43533w & 32) == 32) {
                this.f43524C = Collections.unmodifiableList(this.f43524C);
                this.f43533w &= -33;
            }
            iVar.f43505C = this.f43524C;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            iVar.f43506D = this.f43525D;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            iVar.f43507E = this.f43526E;
            if ((this.f43533w & 256) == 256) {
                this.f43527F = Collections.unmodifiableList(this.f43527F);
                this.f43533w &= -257;
            }
            iVar.f43508F = this.f43527F;
            if ((this.f43533w & 512) == 512) {
                this.f43528G = Collections.unmodifiableList(this.f43528G);
                this.f43533w &= -513;
            }
            iVar.f43509G = this.f43528G;
            if ((this.f43533w & 1024) == 1024) {
                this.f43529H = Collections.unmodifiableList(this.f43529H);
                this.f43533w &= -1025;
            }
            iVar.f43511I = this.f43529H;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            iVar.f43512J = this.f43530I;
            if ((this.f43533w & 4096) == 4096) {
                this.f43531J = Collections.unmodifiableList(this.f43531J);
                this.f43533w &= -4097;
            }
            iVar.f43513K = this.f43531J;
            if ((i10 & 8192) == 8192) {
                i11 |= 256;
            }
            iVar.f43514L = this.f43532K;
            iVar.f43518w = i11;
            return iVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void H() {
        }
    }
}
