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
import p353wd.j;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends i implements r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final o f43619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static s<o> f43620z = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<c> f43622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f43623w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43624x;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<o> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public o d(e eVar, g gVar) {
            return new o(eVar, gVar);
        }
    }

    static {
        o oVar = new o(true);
        f43619y = oVar;
        oVar.z();
    }

    public static b A() {
        return b.v();
    }

    public static b B(o oVar) {
        return A().n(oVar);
    }

    public static o w() {
        return f43619y;
    }

    private void z() {
        this.f43622v = Collections.emptyList();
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
        int i10 = this.f43624x;
        if (i10 != -1) {
            return i10;
        }
        int iS = 0;
        for (int i11 = 0; i11 < this.f43622v.size(); i11++) {
            iS += f.s(1, this.f43622v.get(i11));
        }
        int size = iS + this.f43621u.size();
        this.f43624x = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        for (int i10 = 0; i10 < this.f43622v.size(); i10++) {
            fVar.d0(1, this.f43622v.get(i10));
        }
        fVar.i0(this.f43621u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43623w;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < y(); i10++) {
            if (!x(i10).h()) {
                this.f43623w = (byte) 0;
                return false;
            }
        }
        this.f43623w = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<o> i() {
        return f43620z;
    }

    public c x(int i10) {
        return this.f43622v.get(i10);
    }

    public int y() {
        return this.f43622v.size();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends i implements r {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final c f43627B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static s<c> f43628C = new a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f43629A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final d f43630u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43631v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43632w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43633x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private EnumC0492c f43634y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private byte f43635z;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a extends p353wd.b<c> {
            a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c d(e eVar, g gVar) {
                return new c(eVar, gVar);
            }
        }

        /* JADX INFO: renamed from: pd.o$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum EnumC0492c implements j.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);


            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private static j.b<EnumC0492c> f43643x = new a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f43645q;

            /* JADX INFO: renamed from: pd.o$c$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            static class a implements j.b<EnumC0492c> {
                a() {
                }

                @Override // wd.j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC0492c a(int i10) {
                    return EnumC0492c.b(i10);
                }
            }

            EnumC0492c(int i10, int i11) {
                this.f43645q = i11;
            }

            public static EnumC0492c b(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // wd.j.a
            public final int a() {
                return this.f43645q;
            }
        }

        static {
            c cVar = new c(true);
            f43627B = cVar;
            cVar.F();
        }

        private void F() {
            this.f43632w = -1;
            this.f43633x = 0;
            this.f43634y = EnumC0492c.PACKAGE;
        }

        public static b G() {
            return b.v();
        }

        public static b H(c cVar) {
            return G().n(cVar);
        }

        public static c y() {
            return f43627B;
        }

        public int A() {
            return this.f43632w;
        }

        public int B() {
            return this.f43633x;
        }

        public boolean C() {
            return (this.f43631v & 4) == 4;
        }

        public boolean D() {
            return (this.f43631v & 1) == 1;
        }

        public boolean E() {
            return (this.f43631v & 2) == 2;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b f() {
            return G();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b d() {
            return H(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f43629A;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f43631v & 1) == 1 ? f.o(1, this.f43632w) : 0;
            if ((this.f43631v & 2) == 2) {
                iO += f.o(2, this.f43633x);
            }
            if ((this.f43631v & 4) == 4) {
                iO += f.h(3, this.f43634y.a());
            }
            int size = iO + this.f43630u.size();
            this.f43629A = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f43631v & 1) == 1) {
                fVar.a0(1, this.f43632w);
            }
            if ((this.f43631v & 2) == 2) {
                fVar.a0(2, this.f43633x);
            }
            if ((this.f43631v & 4) == 4) {
                fVar.S(3, this.f43634y.a());
            }
            fVar.i0(this.f43630u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f43635z;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (E()) {
                this.f43635z = (byte) 1;
                return true;
            }
            this.f43635z = (byte) 0;
            return false;
        }

        @Override // p353wd.i, p353wd.q
        public s<c> i() {
            return f43628C;
        }

        public EnumC0492c z() {
            return this.f43634y;
        }

        private c(i.b bVar) {
            super(bVar);
            this.f43635z = (byte) -1;
            this.f43629A = -1;
            this.f43630u = bVar.m();
        }

        private c(boolean z10) {
            this.f43635z = (byte) -1;
            this.f43629A = -1;
            this.f43630u = d.f48265q;
        }

        private c(e eVar, g gVar) {
            this.f43635z = (byte) -1;
            this.f43629A = -1;
            F();
            d.b bVarW = d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iK = eVar.K();
                            if (iK != 0) {
                                if (iK == 8) {
                                    this.f43631v |= 1;
                                    this.f43632w = eVar.s();
                                } else if (iK == 16) {
                                    this.f43631v |= 2;
                                    this.f43633x = eVar.s();
                                } else if (iK != 24) {
                                    if (!q(eVar, fVarJ, gVar, iK)) {
                                    }
                                } else {
                                    int iN = eVar.n();
                                    EnumC0492c enumC0492cB = EnumC0492c.b(iN);
                                    if (enumC0492cB == null) {
                                        fVarJ.o0(iK);
                                        fVarJ.o0(iN);
                                    } else {
                                        this.f43631v |= 4;
                                        this.f43634y = enumC0492cB;
                                    }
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
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43630u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f43630u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class b extends i.b<c, b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f43636u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private int f43638w;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f43637v = -1;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private EnumC0492c f43639x = EnumC0492c.PACKAGE;

            private b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b v() {
                return new b();
            }

            public b B(int i10) {
                this.f43636u |= 1;
                this.f43637v = i10;
                return this;
            }

            public b C(int i10) {
                this.f43636u |= 2;
                this.f43638w = i10;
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
                int i10 = this.f43636u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f43632w = this.f43637v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f43633x = this.f43638w;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f43634y = this.f43639x;
                cVar.f43631v = i11;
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
                if (cVar == c.y()) {
                    return this;
                }
                if (cVar.D()) {
                    B(cVar.A());
                }
                if (cVar.E()) {
                    C(cVar.B());
                }
                if (cVar.C()) {
                    z(cVar.z());
                }
                o(m().c(cVar.f43630u));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public b t(e eVar, g gVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarD = c.f43628C.d(eVar, gVar);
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

            public b z(EnumC0492c enumC0492c) {
                enumC0492c.getClass();
                this.f43636u |= 4;
                this.f43639x = enumC0492c;
                return this;
            }

            private void w() {
            }
        }
    }

    private o(i.b bVar) {
        super(bVar);
        this.f43623w = (byte) -1;
        this.f43624x = -1;
        this.f43621u = bVar.m();
    }

    private o(boolean z10) {
        this.f43623w = (byte) -1;
        this.f43624x = -1;
        this.f43621u = d.f48265q;
    }

    private o(e eVar, g gVar) {
        this.f43623w = (byte) -1;
        this.f43624x = -1;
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
                                    this.f43622v = new ArrayList();
                                    z11 = true;
                                }
                                this.f43622v.add((c) eVar.u(c.f43628C, gVar));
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
                    this.f43622v = Collections.unmodifiableList(this.f43622v);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43621u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if (z11) {
            this.f43622v = Collections.unmodifiableList(this.f43622v);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43621u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.b<o, b> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43625u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<c> f43626v = Collections.emptyList();

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f43625u & 1) != 1) {
                this.f43626v = new ArrayList(this.f43626v);
                this.f43625u |= 1;
            }
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public o b() {
            o oVarS = s();
            if (oVarS.h()) {
                return oVarS;
            }
            throw p353wd.a.AbstractC0571a.k(oVarS);
        }

        public o s() {
            o oVar = new o(this);
            if ((this.f43625u & 1) == 1) {
                this.f43626v = Collections.unmodifiableList(this.f43626v);
                this.f43625u &= -2;
            }
            oVar.f43622v = this.f43626v;
            return oVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b n(o oVar) {
            if (oVar == o.w()) {
                return this;
            }
            if (!oVar.f43622v.isEmpty()) {
                if (this.f43626v.isEmpty()) {
                    this.f43626v = oVar.f43622v;
                    this.f43625u &= -2;
                } else {
                    w();
                    this.f43626v.addAll(oVar.f43622v);
                }
            }
            o(m().c(oVar.f43621u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            o oVar = null;
            try {
                try {
                    o oVarD = o.f43620z.d(eVar, gVar);
                    if (oVarD != null) {
                        n(oVarD);
                    }
                    return this;
                } catch (k e10) {
                    o oVar2 = (o) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        oVar = oVar2;
                        if (oVar != null) {
                            n(oVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (oVar != null) {
                    n(oVar);
                }
                throw th;
            }
        }

        private void x() {
        }
    }
}
