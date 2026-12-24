package p293sd;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p248pd.l;
import p248pd.n;
import p248pd.q;
import p248pd.s;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.j;
import p353wd.k;
import p353wd.r;
import p353wd.z;

/* JADX INFO: compiled from: JvmProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i.f<p248pd.d, c> f46284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i.f<p248pd.i, c> f46285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i.f<p248pd.i, Integer> f46286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i.f<n, d> f46287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i.f<n, Integer> f46288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i.f<q, List<p248pd.b>> f46289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i.f<q, Boolean> f46290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i.f<s, List<p248pd.b>> f46291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i.f<p248pd.c, Integer> f46292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i.f<p248pd.c, List<n>> f46293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i.f<p248pd.c, Integer> f46294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i.f<p248pd.c, Integer> f46295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i.f<l, Integer> f46296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i.f<l, List<n>> f46297n;

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class e extends i implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final e f46337A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static p353wd.s<e> f46338B = new C0528a();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p353wd.d f46339u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<c> f46340v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List<Integer> f46341w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f46342x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private byte f46343y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f46344z;

        /* JADX INFO: renamed from: sd.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C0528a extends p353wd.b<e> {
            C0528a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public e d(p353wd.e eVar, g gVar) {
                return new e(eVar, gVar);
            }
        }

        static {
            e eVar = new e(true);
            f46337A = eVar;
            eVar.B();
        }

        private void B() {
            this.f46340v = Collections.emptyList();
            this.f46341w = Collections.emptyList();
        }

        public static b C() {
            return b.v();
        }

        public static b D(e eVar) {
            return C().n(eVar);
        }

        public static e F(InputStream inputStream, g gVar) {
            return f46338B.a(inputStream, gVar);
        }

        public static e y() {
            return f46337A;
        }

        public List<c> A() {
            return this.f46340v;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b f() {
            return C();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b d() {
            return D(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f46344z;
            if (i10 != -1) {
                return i10;
            }
            int iS = 0;
            for (int i11 = 0; i11 < this.f46340v.size(); i11++) {
                iS += f.s(1, this.f46340v.get(i11));
            }
            int iP = 0;
            for (int i12 = 0; i12 < this.f46341w.size(); i12++) {
                iP += f.p(this.f46341w.get(i12).intValue());
            }
            int iP2 = iS + iP;
            if (!z().isEmpty()) {
                iP2 = iP2 + 1 + f.p(iP);
            }
            this.f46342x = iP;
            int size = iP2 + this.f46339u.size();
            this.f46344z = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            for (int i10 = 0; i10 < this.f46340v.size(); i10++) {
                fVar.d0(1, this.f46340v.get(i10));
            }
            if (z().size() > 0) {
                fVar.o0(42);
                fVar.o0(this.f46342x);
            }
            for (int i11 = 0; i11 < this.f46341w.size(); i11++) {
                fVar.b0(this.f46341w.get(i11).intValue());
            }
            fVar.i0(this.f46339u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f46343y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f46343y = (byte) 1;
            return true;
        }

        @Override // p353wd.i, p353wd.q
        public p353wd.s<e> i() {
            return f46338B;
        }

        public List<Integer> z() {
            return this.f46341w;
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class c extends i implements r {

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private static final c f46348G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public static p353wd.s<c> f46349H = new C0529a();

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            private List<Integer> f46350A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private int f46351B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private List<Integer> f46352C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private int f46353D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private byte f46354E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private int f46355F;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final p353wd.d f46356u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f46357v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private int f46358w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private int f46359x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private Object f46360y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private EnumC0530c f46361z;

            /* JADX INFO: renamed from: sd.a$e$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            static class C0529a extends p353wd.b<c> {
                C0529a() {
                }

                @Override // p353wd.s
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c d(p353wd.e eVar, g gVar) {
                    return new c(eVar, gVar);
                }
            }

            /* JADX INFO: renamed from: sd.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public enum EnumC0530c implements j.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private static j.b<EnumC0530c> f46372x = new C0531a();

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private final int f46374q;

                /* JADX INFO: renamed from: sd.a$e$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: JvmProtoBuf.java */
                static class C0531a implements j.b<EnumC0530c> {
                    C0531a() {
                    }

                    @Override // wd.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0530c a(int i10) {
                        return EnumC0530c.b(i10);
                    }
                }

                EnumC0530c(int i10, int i11) {
                    this.f46374q = i11;
                }

                public static EnumC0530c b(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // wd.j.a
                public final int a() {
                    return this.f46374q;
                }
            }

            static {
                c cVar = new c(true);
                f46348G = cVar;
                cVar.S();
            }

            public static c E() {
                return f46348G;
            }

            private void S() {
                this.f46358w = 1;
                this.f46359x = 0;
                this.f46360y = "";
                this.f46361z = EnumC0530c.NONE;
                this.f46350A = Collections.emptyList();
                this.f46352C = Collections.emptyList();
            }

            public static b T() {
                return b.v();
            }

            public static b U(c cVar) {
                return T().n(cVar);
            }

            public EnumC0530c F() {
                return this.f46361z;
            }

            public int G() {
                return this.f46359x;
            }

            public int H() {
                return this.f46358w;
            }

            public int I() {
                return this.f46352C.size();
            }

            public List<Integer> J() {
                return this.f46352C;
            }

            public String K() {
                Object obj = this.f46360y;
                if (obj instanceof String) {
                    return (String) obj;
                }
                p353wd.d dVar = (p353wd.d) obj;
                String strC = dVar.C();
                if (dVar.t()) {
                    this.f46360y = strC;
                }
                return strC;
            }

            public p353wd.d L() {
                Object obj = this.f46360y;
                if (!(obj instanceof String)) {
                    return (p353wd.d) obj;
                }
                p353wd.d dVarO = p353wd.d.o((String) obj);
                this.f46360y = dVarO;
                return dVarO;
            }

            public int M() {
                return this.f46350A.size();
            }

            public List<Integer> N() {
                return this.f46350A;
            }

            public boolean O() {
                return (this.f46357v & 8) == 8;
            }

            public boolean P() {
                return (this.f46357v & 2) == 2;
            }

            public boolean Q() {
                return (this.f46357v & 1) == 1;
            }

            public boolean R() {
                return (this.f46357v & 4) == 4;
            }

            @Override // p353wd.q
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b f() {
                return T();
            }

            @Override // p353wd.q
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b d() {
                return U(this);
            }

            @Override // p353wd.q
            public int e() {
                int i10 = this.f46355F;
                if (i10 != -1) {
                    return i10;
                }
                int iO = (this.f46357v & 1) == 1 ? f.o(1, this.f46358w) : 0;
                if ((this.f46357v & 2) == 2) {
                    iO += f.o(2, this.f46359x);
                }
                if ((this.f46357v & 8) == 8) {
                    iO += f.h(3, this.f46361z.a());
                }
                int iP = 0;
                for (int i11 = 0; i11 < this.f46350A.size(); i11++) {
                    iP += f.p(this.f46350A.get(i11).intValue());
                }
                int iP2 = iO + iP;
                if (!N().isEmpty()) {
                    iP2 = iP2 + 1 + f.p(iP);
                }
                this.f46351B = iP;
                int iP3 = 0;
                for (int i12 = 0; i12 < this.f46352C.size(); i12++) {
                    iP3 += f.p(this.f46352C.get(i12).intValue());
                }
                int iD = iP2 + iP3;
                if (!J().isEmpty()) {
                    iD = iD + 1 + f.p(iP3);
                }
                this.f46353D = iP3;
                if ((this.f46357v & 4) == 4) {
                    iD += f.d(6, L());
                }
                int size = iD + this.f46356u.size();
                this.f46355F = size;
                return size;
            }

            @Override // p353wd.q
            public void g(f fVar) throws IOException {
                e();
                if ((this.f46357v & 1) == 1) {
                    fVar.a0(1, this.f46358w);
                }
                if ((this.f46357v & 2) == 2) {
                    fVar.a0(2, this.f46359x);
                }
                if ((this.f46357v & 8) == 8) {
                    fVar.S(3, this.f46361z.a());
                }
                if (N().size() > 0) {
                    fVar.o0(34);
                    fVar.o0(this.f46351B);
                }
                for (int i10 = 0; i10 < this.f46350A.size(); i10++) {
                    fVar.b0(this.f46350A.get(i10).intValue());
                }
                if (J().size() > 0) {
                    fVar.o0(42);
                    fVar.o0(this.f46353D);
                }
                for (int i11 = 0; i11 < this.f46352C.size(); i11++) {
                    fVar.b0(this.f46352C.get(i11).intValue());
                }
                if ((this.f46357v & 4) == 4) {
                    fVar.O(6, L());
                }
                fVar.i0(this.f46356u);
            }

            @Override // p353wd.r
            public final boolean h() {
                byte b10 = this.f46354E;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f46354E = (byte) 1;
                return true;
            }

            @Override // p353wd.i, p353wd.q
            public p353wd.s<c> i() {
                return f46349H;
            }

            private c(i.b bVar) {
                super(bVar);
                this.f46351B = -1;
                this.f46353D = -1;
                this.f46354E = (byte) -1;
                this.f46355F = -1;
                this.f46356u = bVar.m();
            }

            private c(boolean z10) {
                this.f46351B = -1;
                this.f46353D = -1;
                this.f46354E = (byte) -1;
                this.f46355F = -1;
                this.f46356u = p353wd.d.f48265q;
            }

            private c(p353wd.e eVar, g gVar) {
                this.f46351B = -1;
                this.f46353D = -1;
                this.f46354E = (byte) -1;
                this.f46355F = -1;
                S();
                wd.d.b bVarW = p353wd.d.w();
                f fVarJ = f.J(bVarW, 1);
                boolean z10 = false;
                int i10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iK = eVar.K();
                            if (iK != 0) {
                                if (iK == 8) {
                                    this.f46357v |= 1;
                                    this.f46358w = eVar.s();
                                } else if (iK == 16) {
                                    this.f46357v |= 2;
                                    this.f46359x = eVar.s();
                                } else if (iK == 24) {
                                    int iN = eVar.n();
                                    EnumC0530c enumC0530cB = EnumC0530c.b(iN);
                                    if (enumC0530cB == null) {
                                        fVarJ.o0(iK);
                                        fVarJ.o0(iN);
                                    } else {
                                        this.f46357v |= 8;
                                        this.f46361z = enumC0530cB;
                                    }
                                } else if (iK == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f46350A = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f46350A.add(Integer.valueOf(eVar.s()));
                                } else if (iK == 34) {
                                    int iJ = eVar.j(eVar.A());
                                    if ((i10 & 16) != 16 && eVar.e() > 0) {
                                        this.f46350A = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f46350A.add(Integer.valueOf(eVar.s()));
                                    }
                                    eVar.i(iJ);
                                } else if (iK == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f46352C = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f46352C.add(Integer.valueOf(eVar.s()));
                                } else if (iK == 42) {
                                    int iJ2 = eVar.j(eVar.A());
                                    if ((i10 & 32) != 32 && eVar.e() > 0) {
                                        this.f46352C = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f46352C.add(Integer.valueOf(eVar.s()));
                                    }
                                    eVar.i(iJ2);
                                } else if (iK != 50) {
                                    if (!q(eVar, fVarJ, gVar, iK)) {
                                    }
                                } else {
                                    p353wd.d dVarL = eVar.l();
                                    this.f46357v |= 4;
                                    this.f46360y = dVarL;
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
                            this.f46350A = Collections.unmodifiableList(this.f46350A);
                        }
                        if ((i10 & 32) == 32) {
                            this.f46352C = Collections.unmodifiableList(this.f46352C);
                        }
                        try {
                            fVarJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f46356u = bVarW.t();
                        }
                        n();
                        throw th;
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f46350A = Collections.unmodifiableList(this.f46350A);
                }
                if ((i10 & 32) == 32) {
                    this.f46352C = Collections.unmodifiableList(this.f46352C);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused2) {
                } finally {
                    this.f46356u = bVarW.t();
                }
                n();
            }

            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static final class b extends i.b<c, b> implements r {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private int f46363u;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private int f46365w;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private int f46364v = 1;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private Object f46366x = "";

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                private EnumC0530c f46367y = EnumC0530c.NONE;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                private List<Integer> f46368z = Collections.emptyList();

                /* JADX INFO: renamed from: A, reason: collision with root package name */
                private List<Integer> f46362A = Collections.emptyList();

                private b() {
                    y();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static b v() {
                    return new b();
                }

                private void w() {
                    if ((this.f46363u & 32) != 32) {
                        this.f46362A = new ArrayList(this.f46362A);
                        this.f46363u |= 32;
                    }
                }

                private void x() {
                    if ((this.f46363u & 16) != 16) {
                        this.f46368z = new ArrayList(this.f46368z);
                        this.f46363u |= 16;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p353wd.a.AbstractC0571a, wd.q.a
                /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                public b t(p353wd.e eVar, g gVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarD = c.f46349H.d(eVar, gVar);
                            if (cVarD != null) {
                                n(cVarD);
                            }
                            return this;
                        } catch (k e10) {
                            c cVar2 = (c) e10.a();
                            try {
                                throw e10;
                            } catch (Throwable th) {
                                th = th;
                                cVar = cVar2;
                                if (cVar != null) {
                                    n(cVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cVar != null) {
                            n(cVar);
                        }
                        throw th;
                    }
                }

                public b C(EnumC0530c enumC0530c) {
                    enumC0530c.getClass();
                    this.f46363u |= 8;
                    this.f46367y = enumC0530c;
                    return this;
                }

                public b E(int i10) {
                    this.f46363u |= 2;
                    this.f46365w = i10;
                    return this;
                }

                public b F(int i10) {
                    this.f46363u |= 1;
                    this.f46364v = i10;
                    return this;
                }

                @Override // wd.q.a
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public c b() {
                    c cVarS = s();
                    if (cVarS.h()) {
                        return cVarS;
                    }
                    throw p353wd.a.AbstractC0571a.k(cVarS);
                }

                public c s() {
                    c cVar = new c(this);
                    int i10 = this.f46363u;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f46358w = this.f46364v;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f46359x = this.f46365w;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f46360y = this.f46366x;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f46361z = this.f46367y;
                    if ((this.f46363u & 16) == 16) {
                        this.f46368z = Collections.unmodifiableList(this.f46368z);
                        this.f46363u &= -17;
                    }
                    cVar.f46350A = this.f46368z;
                    if ((this.f46363u & 32) == 32) {
                        this.f46362A = Collections.unmodifiableList(this.f46362A);
                        this.f46363u &= -33;
                    }
                    cVar.f46352C = this.f46362A;
                    cVar.f46357v = i11;
                    return cVar;
                }

                @Override // wd.i.b
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public b l() {
                    return v().n(s());
                }

                @Override // wd.i.b
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public b n(c cVar) {
                    if (cVar == c.E()) {
                        return this;
                    }
                    if (cVar.Q()) {
                        F(cVar.H());
                    }
                    if (cVar.P()) {
                        E(cVar.G());
                    }
                    if (cVar.R()) {
                        this.f46363u |= 4;
                        this.f46366x = cVar.f46360y;
                    }
                    if (cVar.O()) {
                        C(cVar.F());
                    }
                    if (!cVar.f46350A.isEmpty()) {
                        if (this.f46368z.isEmpty()) {
                            this.f46368z = cVar.f46350A;
                            this.f46363u &= -17;
                        } else {
                            x();
                            this.f46368z.addAll(cVar.f46350A);
                        }
                    }
                    if (!cVar.f46352C.isEmpty()) {
                        if (this.f46362A.isEmpty()) {
                            this.f46362A = cVar.f46352C;
                            this.f46363u &= -33;
                        } else {
                            w();
                            this.f46362A.addAll(cVar.f46352C);
                        }
                    }
                    o(m().c(cVar.f46356u));
                    return this;
                }

                private void y() {
                }
            }
        }

        private e(i.b bVar) {
            super(bVar);
            this.f46342x = -1;
            this.f46343y = (byte) -1;
            this.f46344z = -1;
            this.f46339u = bVar.m();
        }

        private e(boolean z10) {
            this.f46342x = -1;
            this.f46343y = (byte) -1;
            this.f46344z = -1;
            this.f46339u = p353wd.d.f48265q;
        }

        private e(p353wd.e eVar, g gVar) {
            this.f46342x = -1;
            this.f46343y = (byte) -1;
            this.f46344z = -1;
            B();
            wd.d.b bVarW = p353wd.d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f46340v = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f46340v.add((c) eVar.u(c.f46349H, gVar));
                            } else if (iK == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f46341w = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f46341w.add(Integer.valueOf(eVar.s()));
                            } else if (iK != 42) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                int iJ = eVar.j(eVar.A());
                                if ((i10 & 2) != 2 && eVar.e() > 0) {
                                    this.f46341w = new ArrayList();
                                    i10 |= 2;
                                }
                                while (eVar.e() > 0) {
                                    this.f46341w.add(Integer.valueOf(eVar.s()));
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
                    if ((i10 & 1) == 1) {
                        this.f46340v = Collections.unmodifiableList(this.f46340v);
                    }
                    if ((i10 & 2) == 2) {
                        this.f46341w = Collections.unmodifiableList(this.f46341w);
                    }
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f46339u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f46340v = Collections.unmodifiableList(this.f46340v);
            }
            if ((i10 & 2) == 2) {
                this.f46341w = Collections.unmodifiableList(this.f46341w);
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f46339u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends i.b<e, b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f46345u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private List<c> f46346v = Collections.emptyList();

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private List<Integer> f46347w = Collections.emptyList();

            private b() {
                y();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b v() {
                return new b();
            }

            private void w() {
                if ((this.f46345u & 2) != 2) {
                    this.f46347w = new ArrayList(this.f46347w);
                    this.f46345u |= 2;
                }
            }

            private void x() {
                if ((this.f46345u & 1) != 1) {
                    this.f46346v = new ArrayList(this.f46346v);
                    this.f46345u |= 1;
                }
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public b t(p353wd.e eVar, g gVar) throws Throwable {
                e eVar2 = null;
                try {
                    try {
                        e eVarD = e.f46338B.d(eVar, gVar);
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
                if ((this.f46345u & 1) == 1) {
                    this.f46346v = Collections.unmodifiableList(this.f46346v);
                    this.f46345u &= -2;
                }
                eVar.f46340v = this.f46346v;
                if ((this.f46345u & 2) == 2) {
                    this.f46347w = Collections.unmodifiableList(this.f46347w);
                    this.f46345u &= -3;
                }
                eVar.f46341w = this.f46347w;
                return eVar;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b l() {
                return v().n(s());
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public b n(e eVar) {
                if (eVar == e.y()) {
                    return this;
                }
                if (!eVar.f46340v.isEmpty()) {
                    if (this.f46346v.isEmpty()) {
                        this.f46346v = eVar.f46340v;
                        this.f46345u &= -2;
                    } else {
                        x();
                        this.f46346v.addAll(eVar.f46340v);
                    }
                }
                if (!eVar.f46341w.isEmpty()) {
                    if (this.f46347w.isEmpty()) {
                        this.f46347w = eVar.f46341w;
                        this.f46345u &= -3;
                    } else {
                        w();
                        this.f46347w.addAll(eVar.f46341w);
                    }
                }
                o(m().c(eVar.f46339u));
                return this;
            }

            private void y() {
            }
        }
    }

    static {
        p248pd.d dVarJ = p248pd.d.J();
        c cVarX = c.x();
        c cVarX2 = c.x();
        z.b bVar = z.b.f48389F;
        f46284a = i.p(dVarJ, cVarX, cVarX2, null, 100, bVar, c.class);
        f46285b = i.p(p248pd.i.c0(), c.x(), c.x(), null, 100, bVar, c.class);
        p248pd.i iVarC0 = p248pd.i.c0();
        z.b bVar2 = z.b.f48402z;
        f46286c = i.p(iVarC0, 0, null, null, 101, bVar2, Integer.class);
        f46287d = i.p(n.a0(), d.A(), d.A(), null, 100, bVar, d.class);
        f46288e = i.p(n.a0(), 0, null, null, 101, bVar2, Integer.class);
        f46289f = i.o(q.Z(), p248pd.b.B(), null, 100, bVar, false, p248pd.b.class);
        f46290g = i.p(q.Z(), Boolean.FALSE, null, null, 101, z.b.f48386C, Boolean.class);
        f46291h = i.o(s.M(), p248pd.b.B(), null, 100, bVar, false, p248pd.b.class);
        f46292i = i.p(p248pd.c.A0(), 0, null, null, 101, bVar2, Integer.class);
        f46293j = i.o(p248pd.c.A0(), n.a0(), null, 102, bVar, false, n.class);
        f46294k = i.p(p248pd.c.A0(), 0, null, null, 103, bVar2, Integer.class);
        f46295l = i.p(p248pd.c.A0(), 0, null, null, 104, bVar2, Integer.class);
        f46296m = i.p(l.M(), 0, null, null, 101, bVar2, Integer.class);
        f46297n = i.o(l.M(), n.a0(), null, 102, bVar, false, n.class);
    }

    public static void a(g gVar) {
        gVar.a(f46284a);
        gVar.a(f46285b);
        gVar.a(f46286c);
        gVar.a(f46287d);
        gVar.a(f46288e);
        gVar.a(f46289f);
        gVar.a(f46290g);
        gVar.a(f46291h);
        gVar.a(f46292i);
        gVar.a(f46293j);
        gVar.a(f46294k);
        gVar.a(f46295l);
        gVar.a(f46296m);
        gVar.a(f46297n);
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class b extends i implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final b f46298A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static p353wd.s<b> f46299B = new C0524a();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p353wd.d f46300u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f46301v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f46302w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f46303x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private byte f46304y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f46305z;

        /* JADX INFO: renamed from: sd.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C0524a extends p353wd.b<b> {
            C0524a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b d(p353wd.e eVar, g gVar) {
                return new b(eVar, gVar);
            }
        }

        static {
            b bVar = new b(true);
            f46298A = bVar;
            bVar.C();
        }

        private void C() {
            this.f46302w = 0;
            this.f46303x = 0;
        }

        public static C0525b D() {
            return C0525b.v();
        }

        public static C0525b E(b bVar) {
            return D().n(bVar);
        }

        public static b x() {
            return f46298A;
        }

        public boolean A() {
            return (this.f46301v & 2) == 2;
        }

        public boolean B() {
            return (this.f46301v & 1) == 1;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public C0525b f() {
            return D();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C0525b d() {
            return E(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f46305z;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f46301v & 1) == 1 ? f.o(1, this.f46302w) : 0;
            if ((this.f46301v & 2) == 2) {
                iO += f.o(2, this.f46303x);
            }
            int size = iO + this.f46300u.size();
            this.f46305z = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f46301v & 1) == 1) {
                fVar.a0(1, this.f46302w);
            }
            if ((this.f46301v & 2) == 2) {
                fVar.a0(2, this.f46303x);
            }
            fVar.i0(this.f46300u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f46304y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f46304y = (byte) 1;
            return true;
        }

        @Override // p353wd.i, p353wd.q
        public p353wd.s<b> i() {
            return f46299B;
        }

        public int y() {
            return this.f46303x;
        }

        public int z() {
            return this.f46302w;
        }

        private b(i.b bVar) {
            super(bVar);
            this.f46304y = (byte) -1;
            this.f46305z = -1;
            this.f46300u = bVar.m();
        }

        private b(boolean z10) {
            this.f46304y = (byte) -1;
            this.f46305z = -1;
            this.f46300u = p353wd.d.f48265q;
        }

        private b(p353wd.e eVar, g gVar) {
            this.f46304y = (byte) -1;
            this.f46305z = -1;
            C();
            wd.d.b bVarW = p353wd.d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f46301v |= 1;
                                this.f46302w = eVar.s();
                            } else if (iK != 16) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                this.f46301v |= 2;
                                this.f46303x = eVar.s();
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f46300u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f46300u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: renamed from: sd.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class C0525b extends i.b<b, C0525b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f46306u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f46307v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private int f46308w;

            private C0525b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0525b v() {
                return new C0525b();
            }

            public C0525b B(int i10) {
                this.f46306u |= 1;
                this.f46307v = i10;
                return this;
            }

            @Override // wd.q.a
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public b b() {
                b bVarS = s();
                if (bVarS.h()) {
                    return bVarS;
                }
                throw p353wd.a.AbstractC0571a.k(bVarS);
            }

            public b s() {
                b bVar = new b(this);
                int i10 = this.f46306u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f46302w = this.f46307v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f46303x = this.f46308w;
                bVar.f46301v = i11;
                return bVar;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0525b l() {
                return v().n(s());
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public C0525b n(b bVar) {
                if (bVar == b.x()) {
                    return this;
                }
                if (bVar.B()) {
                    B(bVar.z());
                }
                if (bVar.A()) {
                    z(bVar.y());
                }
                o(m().c(bVar.f46300u));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public C0525b t(p353wd.e eVar, g gVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarD = b.f46299B.d(eVar, gVar);
                        if (bVarD != null) {
                            n(bVarD);
                        }
                        return this;
                    } catch (k e10) {
                        b bVar2 = (b) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                n(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        n(bVar);
                    }
                    throw th;
                }
            }

            public C0525b z(int i10) {
                this.f46306u |= 2;
                this.f46308w = i10;
                return this;
            }

            private void w() {
            }
        }
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class c extends i implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final c f46309A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static p353wd.s<c> f46310B = new C0526a();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p353wd.d f46311u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f46312v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f46313w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f46314x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private byte f46315y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f46316z;

        /* JADX INFO: renamed from: sd.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C0526a extends p353wd.b<c> {
            C0526a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c d(p353wd.e eVar, g gVar) {
                return new c(eVar, gVar);
            }
        }

        static {
            c cVar = new c(true);
            f46309A = cVar;
            cVar.C();
        }

        private void C() {
            this.f46313w = 0;
            this.f46314x = 0;
        }

        public static b D() {
            return b.v();
        }

        public static b E(c cVar) {
            return D().n(cVar);
        }

        public static c x() {
            return f46309A;
        }

        public boolean A() {
            return (this.f46312v & 2) == 2;
        }

        public boolean B() {
            return (this.f46312v & 1) == 1;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b f() {
            return D();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b d() {
            return E(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f46316z;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f46312v & 1) == 1 ? f.o(1, this.f46313w) : 0;
            if ((this.f46312v & 2) == 2) {
                iO += f.o(2, this.f46314x);
            }
            int size = iO + this.f46311u.size();
            this.f46316z = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f46312v & 1) == 1) {
                fVar.a0(1, this.f46313w);
            }
            if ((this.f46312v & 2) == 2) {
                fVar.a0(2, this.f46314x);
            }
            fVar.i0(this.f46311u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f46315y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f46315y = (byte) 1;
            return true;
        }

        @Override // p353wd.i, p353wd.q
        public p353wd.s<c> i() {
            return f46310B;
        }

        public int y() {
            return this.f46314x;
        }

        public int z() {
            return this.f46313w;
        }

        private c(i.b bVar) {
            super(bVar);
            this.f46315y = (byte) -1;
            this.f46316z = -1;
            this.f46311u = bVar.m();
        }

        private c(boolean z10) {
            this.f46315y = (byte) -1;
            this.f46316z = -1;
            this.f46311u = p353wd.d.f48265q;
        }

        private c(p353wd.e eVar, g gVar) {
            this.f46315y = (byte) -1;
            this.f46316z = -1;
            C();
            wd.d.b bVarW = p353wd.d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f46312v |= 1;
                                this.f46313w = eVar.s();
                            } else if (iK != 16) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                this.f46312v |= 2;
                                this.f46314x = eVar.s();
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f46311u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f46311u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends i.b<c, b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f46317u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f46318v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private int f46319w;

            private b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b v() {
                return new b();
            }

            public b B(int i10) {
                this.f46317u |= 1;
                this.f46318v = i10;
                return this;
            }

            @Override // wd.q.a
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public c b() {
                c cVarS = s();
                if (cVarS.h()) {
                    return cVarS;
                }
                throw p353wd.a.AbstractC0571a.k(cVarS);
            }

            public c s() {
                c cVar = new c(this);
                int i10 = this.f46317u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f46313w = this.f46318v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f46314x = this.f46319w;
                cVar.f46312v = i11;
                return cVar;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b l() {
                return v().n(s());
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public b n(c cVar) {
                if (cVar == c.x()) {
                    return this;
                }
                if (cVar.B()) {
                    B(cVar.z());
                }
                if (cVar.A()) {
                    z(cVar.y());
                }
                o(m().c(cVar.f46311u));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public b t(p353wd.e eVar, g gVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarD = c.f46310B.d(eVar, gVar);
                        if (cVarD != null) {
                            n(cVarD);
                        }
                        return this;
                    } catch (k e10) {
                        c cVar2 = (c) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar2;
                            if (cVar != null) {
                                n(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        n(cVar);
                    }
                    throw th;
                }
            }

            public b z(int i10) {
                this.f46317u |= 2;
                this.f46319w = i10;
                return this;
            }

            private void w() {
            }
        }
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class d extends i implements r {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final d f46320D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static p353wd.s<d> f46321E = new C0527a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private c f46322A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private byte f46323B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private int f46324C;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p353wd.d f46325u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f46326v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private b f46327w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f46328x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private c f46329y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private c f46330z;

        /* JADX INFO: renamed from: sd.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C0527a extends p353wd.b<d> {
            C0527a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public d d(p353wd.e eVar, g gVar) {
                return new d(eVar, gVar);
            }
        }

        static {
            d dVar = new d(true);
            f46320D = dVar;
            dVar.L();
        }

        public static d A() {
            return f46320D;
        }

        private void L() {
            this.f46327w = b.x();
            this.f46328x = c.x();
            this.f46329y = c.x();
            this.f46330z = c.x();
            this.f46322A = c.x();
        }

        public static b M() {
            return b.v();
        }

        public static b N(d dVar) {
            return M().n(dVar);
        }

        public c B() {
            return this.f46322A;
        }

        public b C() {
            return this.f46327w;
        }

        public c D() {
            return this.f46329y;
        }

        public c E() {
            return this.f46330z;
        }

        public c F() {
            return this.f46328x;
        }

        public boolean G() {
            return (this.f46326v & 16) == 16;
        }

        public boolean H() {
            return (this.f46326v & 1) == 1;
        }

        public boolean I() {
            return (this.f46326v & 4) == 4;
        }

        public boolean J() {
            return (this.f46326v & 8) == 8;
        }

        public boolean K() {
            return (this.f46326v & 2) == 2;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b f() {
            return M();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public b d() {
            return N(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f46324C;
            if (i10 != -1) {
                return i10;
            }
            int iS = (this.f46326v & 1) == 1 ? f.s(1, this.f46327w) : 0;
            if ((this.f46326v & 2) == 2) {
                iS += f.s(2, this.f46328x);
            }
            if ((this.f46326v & 4) == 4) {
                iS += f.s(3, this.f46329y);
            }
            if ((this.f46326v & 8) == 8) {
                iS += f.s(4, this.f46330z);
            }
            if ((this.f46326v & 16) == 16) {
                iS += f.s(5, this.f46322A);
            }
            int size = iS + this.f46325u.size();
            this.f46324C = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f46326v & 1) == 1) {
                fVar.d0(1, this.f46327w);
            }
            if ((this.f46326v & 2) == 2) {
                fVar.d0(2, this.f46328x);
            }
            if ((this.f46326v & 4) == 4) {
                fVar.d0(3, this.f46329y);
            }
            if ((this.f46326v & 8) == 8) {
                fVar.d0(4, this.f46330z);
            }
            if ((this.f46326v & 16) == 16) {
                fVar.d0(5, this.f46322A);
            }
            fVar.i0(this.f46325u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f46323B;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f46323B = (byte) 1;
            return true;
        }

        @Override // p353wd.i, p353wd.q
        public p353wd.s<d> i() {
            return f46321E;
        }

        private d(i.b bVar) {
            super(bVar);
            this.f46323B = (byte) -1;
            this.f46324C = -1;
            this.f46325u = bVar.m();
        }

        private d(boolean z10) {
            this.f46323B = (byte) -1;
            this.f46324C = -1;
            this.f46325u = p353wd.d.f48265q;
        }

        private d(p353wd.e eVar, g gVar) {
            this.f46323B = (byte) -1;
            this.f46324C = -1;
            L();
            wd.d.b bVarW = p353wd.d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                b.C0525b c0525bD = (this.f46326v & 1) == 1 ? this.f46327w.d() : null;
                                b bVar = (b) eVar.u(b.f46299B, gVar);
                                this.f46327w = bVar;
                                if (c0525bD != null) {
                                    c0525bD.n(bVar);
                                    this.f46327w = c0525bD.s();
                                }
                                this.f46326v |= 1;
                            } else if (iK == 18) {
                                c.b bVarD = (this.f46326v & 2) == 2 ? this.f46328x.d() : null;
                                c cVar = (c) eVar.u(c.f46310B, gVar);
                                this.f46328x = cVar;
                                if (bVarD != null) {
                                    bVarD.n(cVar);
                                    this.f46328x = bVarD.s();
                                }
                                this.f46326v |= 2;
                            } else if (iK == 26) {
                                c.b bVarD2 = (this.f46326v & 4) == 4 ? this.f46329y.d() : null;
                                c cVar2 = (c) eVar.u(c.f46310B, gVar);
                                this.f46329y = cVar2;
                                if (bVarD2 != null) {
                                    bVarD2.n(cVar2);
                                    this.f46329y = bVarD2.s();
                                }
                                this.f46326v |= 4;
                            } else if (iK == 34) {
                                c.b bVarD3 = (this.f46326v & 8) == 8 ? this.f46330z.d() : null;
                                c cVar3 = (c) eVar.u(c.f46310B, gVar);
                                this.f46330z = cVar3;
                                if (bVarD3 != null) {
                                    bVarD3.n(cVar3);
                                    this.f46330z = bVarD3.s();
                                }
                                this.f46326v |= 8;
                            } else if (iK != 42) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                c.b bVarD4 = (this.f46326v & 16) == 16 ? this.f46322A.d() : null;
                                c cVar4 = (c) eVar.u(c.f46310B, gVar);
                                this.f46322A = cVar4;
                                if (bVarD4 != null) {
                                    bVarD4.n(cVar4);
                                    this.f46322A = bVarD4.s();
                                }
                                this.f46326v |= 16;
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f46325u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f46325u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends i.b<d, b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f46331u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private b f46332v = b.x();

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private c f46333w = c.x();

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private c f46334x = c.x();

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private c f46335y = c.x();

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private c f46336z = c.x();

            private b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b v() {
                return new b();
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public b t(p353wd.e eVar, g gVar) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVarD = d.f46321E.d(eVar, gVar);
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

            public b C(c cVar) {
                if ((this.f46331u & 4) != 4 || this.f46334x == c.x()) {
                    this.f46334x = cVar;
                } else {
                    this.f46334x = c.E(this.f46334x).n(cVar).s();
                }
                this.f46331u |= 4;
                return this;
            }

            public b E(c cVar) {
                if ((this.f46331u & 8) != 8 || this.f46335y == c.x()) {
                    this.f46335y = cVar;
                } else {
                    this.f46335y = c.E(this.f46335y).n(cVar).s();
                }
                this.f46331u |= 8;
                return this;
            }

            public b F(c cVar) {
                if ((this.f46331u & 2) != 2 || this.f46333w == c.x()) {
                    this.f46333w = cVar;
                } else {
                    this.f46333w = c.E(this.f46333w).n(cVar).s();
                }
                this.f46331u |= 2;
                return this;
            }

            @Override // wd.q.a
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public d b() {
                d dVarS = s();
                if (dVarS.h()) {
                    return dVarS;
                }
                throw p353wd.a.AbstractC0571a.k(dVarS);
            }

            public d s() {
                d dVar = new d(this);
                int i10 = this.f46331u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f46327w = this.f46332v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f46328x = this.f46333w;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f46329y = this.f46334x;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f46330z = this.f46335y;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f46322A = this.f46336z;
                dVar.f46326v = i11;
                return dVar;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b l() {
                return v().n(s());
            }

            public b x(c cVar) {
                if ((this.f46331u & 16) != 16 || this.f46336z == c.x()) {
                    this.f46336z = cVar;
                } else {
                    this.f46336z = c.E(this.f46336z).n(cVar).s();
                }
                this.f46331u |= 16;
                return this;
            }

            public b y(b bVar) {
                if ((this.f46331u & 1) != 1 || this.f46332v == b.x()) {
                    this.f46332v = bVar;
                } else {
                    this.f46332v = b.E(this.f46332v).n(bVar).s();
                }
                this.f46331u |= 1;
                return this;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public b n(d dVar) {
                if (dVar == d.A()) {
                    return this;
                }
                if (dVar.H()) {
                    y(dVar.C());
                }
                if (dVar.K()) {
                    F(dVar.F());
                }
                if (dVar.I()) {
                    C(dVar.D());
                }
                if (dVar.J()) {
                    E(dVar.E());
                }
                if (dVar.G()) {
                    x(dVar.B());
                }
                o(m().c(dVar.f46325u));
                return this;
            }

            private void w() {
            }
        }
    }
}
