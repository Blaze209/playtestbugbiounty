package p248pd;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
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
public final class b extends i implements r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final b f43279A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static s<b> f43280B = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f43281u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43282v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43283w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<C0487b> f43284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f43285y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43286z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<b> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b d(e eVar, g gVar) {
            return new b(eVar, gVar);
        }
    }

    /* JADX INFO: renamed from: pd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class C0487b extends i implements r {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final C0487b f43287A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static s<C0487b> f43288B = new a();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final d f43289u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43290v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43291w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f43292x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private byte f43293y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43294z;

        /* JADX INFO: renamed from: pd.b$b$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a extends p353wd.b<C0487b> {
            a() {
            }

            @Override // p353wd.s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public C0487b d(e eVar, g gVar) {
                return new C0487b(eVar, gVar);
            }
        }

        static {
            C0487b c0487b = new C0487b(true);
            f43287A = c0487b;
            c0487b.C();
        }

        private void C() {
            this.f43291w = 0;
            this.f43292x = c.N();
        }

        public static C0488b D() {
            return C0488b.v();
        }

        public static C0488b E(C0487b c0487b) {
            return D().n(c0487b);
        }

        public static C0487b x() {
            return f43287A;
        }

        public boolean A() {
            return (this.f43290v & 1) == 1;
        }

        public boolean B() {
            return (this.f43290v & 2) == 2;
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public C0488b f() {
            return D();
        }

        @Override // p353wd.q
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C0488b d() {
            return E(this);
        }

        @Override // p353wd.q
        public int e() {
            int i10 = this.f43294z;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f43290v & 1) == 1 ? f.o(1, this.f43291w) : 0;
            if ((this.f43290v & 2) == 2) {
                iO += f.s(2, this.f43292x);
            }
            int size = iO + this.f43289u.size();
            this.f43294z = size;
            return size;
        }

        @Override // p353wd.q
        public void g(f fVar) throws IOException {
            e();
            if ((this.f43290v & 1) == 1) {
                fVar.a0(1, this.f43291w);
            }
            if ((this.f43290v & 2) == 2) {
                fVar.d0(2, this.f43292x);
            }
            fVar.i0(this.f43289u);
        }

        @Override // p353wd.r
        public final boolean h() {
            byte b10 = this.f43293y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!A()) {
                this.f43293y = (byte) 0;
                return false;
            }
            if (!B()) {
                this.f43293y = (byte) 0;
                return false;
            }
            if (z().h()) {
                this.f43293y = (byte) 1;
                return true;
            }
            this.f43293y = (byte) 0;
            return false;
        }

        @Override // p353wd.i, p353wd.q
        public s<C0487b> i() {
            return f43288B;
        }

        public int y() {
            return this.f43291w;
        }

        public c z() {
            return this.f43292x;
        }

        /* JADX INFO: renamed from: pd.b$b$c */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class c extends i implements r {

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            private static final c f43298J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            public static s<c> f43299K = new a();

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            private int f43300A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private int f43301B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private int f43302C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private b f43303D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private List<c> f43304E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private int f43305F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private int f43306G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            private byte f43307H;

            /* JADX INFO: renamed from: I, reason: collision with root package name */
            private int f43308I;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final d f43309u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f43310v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private EnumC0490c f43311w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private long f43312x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private float f43313y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private double f43314z;

            /* JADX INFO: renamed from: pd.b$b$c$a */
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

            /* JADX INFO: renamed from: pd.b$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public enum EnumC0490c implements j.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);


                /* JADX INFO: renamed from: H, reason: collision with root package name */
                private static j.b<EnumC0490c> f43334H = new a();

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private final int f43342q;

                /* JADX INFO: renamed from: pd.b$b$c$c$a */
                /* JADX INFO: compiled from: ProtoBuf.java */
                static class a implements j.b<EnumC0490c> {
                    a() {
                    }

                    @Override // wd.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0490c a(int i10) {
                        return EnumC0490c.b(i10);
                    }
                }

                EnumC0490c(int i10, int i11) {
                    this.f43342q = i11;
                }

                public static EnumC0490c b(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            return FLOAT;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            return DOUBLE;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            return BOOLEAN;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            return STRING;
                        case 9:
                            return CLASS;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            return ENUM;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            return ANNOTATION;
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // wd.j.a
                public final int a() {
                    return this.f43342q;
                }
            }

            static {
                c cVar = new c(true);
                f43298J = cVar;
                cVar.f0();
            }

            public static c N() {
                return f43298J;
            }

            private void f0() {
                this.f43311w = EnumC0490c.BYTE;
                this.f43312x = 0L;
                this.f43313y = 0.0f;
                this.f43314z = 0.0d;
                this.f43300A = 0;
                this.f43301B = 0;
                this.f43302C = 0;
                this.f43303D = b.B();
                this.f43304E = Collections.emptyList();
                this.f43305F = 0;
                this.f43306G = 0;
            }

            public static C0489b g0() {
                return C0489b.v();
            }

            public static C0489b h0(c cVar) {
                return g0().n(cVar);
            }

            public b H() {
                return this.f43303D;
            }

            public int I() {
                return this.f43305F;
            }

            public c J(int i10) {
                return this.f43304E.get(i10);
            }

            public int K() {
                return this.f43304E.size();
            }

            public List<c> L() {
                return this.f43304E;
            }

            public int M() {
                return this.f43301B;
            }

            public double O() {
                return this.f43314z;
            }

            public int P() {
                return this.f43302C;
            }

            public int Q() {
                return this.f43306G;
            }

            public float R() {
                return this.f43313y;
            }

            public long S() {
                return this.f43312x;
            }

            public int T() {
                return this.f43300A;
            }

            public EnumC0490c U() {
                return this.f43311w;
            }

            public boolean V() {
                return (this.f43310v & 128) == 128;
            }

            public boolean W() {
                return (this.f43310v & 256) == 256;
            }

            public boolean X() {
                return (this.f43310v & 32) == 32;
            }

            public boolean Y() {
                return (this.f43310v & 8) == 8;
            }

            public boolean Z() {
                return (this.f43310v & 64) == 64;
            }

            public boolean a0() {
                return (this.f43310v & 512) == 512;
            }

            public boolean b0() {
                return (this.f43310v & 4) == 4;
            }

            public boolean c0() {
                return (this.f43310v & 2) == 2;
            }

            public boolean d0() {
                return (this.f43310v & 16) == 16;
            }

            @Override // p353wd.q
            public int e() {
                int i10 = this.f43308I;
                if (i10 != -1) {
                    return i10;
                }
                int iH = (this.f43310v & 1) == 1 ? f.h(1, this.f43311w.a()) : 0;
                if ((this.f43310v & 2) == 2) {
                    iH += f.A(2, this.f43312x);
                }
                if ((this.f43310v & 4) == 4) {
                    iH += f.l(3, this.f43313y);
                }
                if ((this.f43310v & 8) == 8) {
                    iH += f.f(4, this.f43314z);
                }
                if ((this.f43310v & 16) == 16) {
                    iH += f.o(5, this.f43300A);
                }
                if ((this.f43310v & 32) == 32) {
                    iH += f.o(6, this.f43301B);
                }
                if ((this.f43310v & 64) == 64) {
                    iH += f.o(7, this.f43302C);
                }
                if ((this.f43310v & 128) == 128) {
                    iH += f.s(8, this.f43303D);
                }
                for (int i11 = 0; i11 < this.f43304E.size(); i11++) {
                    iH += f.s(9, this.f43304E.get(i11));
                }
                if ((this.f43310v & 512) == 512) {
                    iH += f.o(10, this.f43306G);
                }
                if ((this.f43310v & 256) == 256) {
                    iH += f.o(11, this.f43305F);
                }
                int size = iH + this.f43309u.size();
                this.f43308I = size;
                return size;
            }

            public boolean e0() {
                return (this.f43310v & 1) == 1;
            }

            @Override // p353wd.q
            public void g(f fVar) throws IOException {
                e();
                if ((this.f43310v & 1) == 1) {
                    fVar.S(1, this.f43311w.a());
                }
                if ((this.f43310v & 2) == 2) {
                    fVar.t0(2, this.f43312x);
                }
                if ((this.f43310v & 4) == 4) {
                    fVar.W(3, this.f43313y);
                }
                if ((this.f43310v & 8) == 8) {
                    fVar.Q(4, this.f43314z);
                }
                if ((this.f43310v & 16) == 16) {
                    fVar.a0(5, this.f43300A);
                }
                if ((this.f43310v & 32) == 32) {
                    fVar.a0(6, this.f43301B);
                }
                if ((this.f43310v & 64) == 64) {
                    fVar.a0(7, this.f43302C);
                }
                if ((this.f43310v & 128) == 128) {
                    fVar.d0(8, this.f43303D);
                }
                for (int i10 = 0; i10 < this.f43304E.size(); i10++) {
                    fVar.d0(9, this.f43304E.get(i10));
                }
                if ((this.f43310v & 512) == 512) {
                    fVar.a0(10, this.f43306G);
                }
                if ((this.f43310v & 256) == 256) {
                    fVar.a0(11, this.f43305F);
                }
                fVar.i0(this.f43309u);
            }

            @Override // p353wd.r
            public final boolean h() {
                byte b10 = this.f43307H;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (V() && !H().h()) {
                    this.f43307H = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < K(); i10++) {
                    if (!J(i10).h()) {
                        this.f43307H = (byte) 0;
                        return false;
                    }
                }
                this.f43307H = (byte) 1;
                return true;
            }

            @Override // p353wd.i, p353wd.q
            public s<c> i() {
                return f43299K;
            }

            @Override // p353wd.q
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public C0489b f() {
                return g0();
            }

            @Override // p353wd.q
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public C0489b d() {
                return h0(this);
            }

            private c(i.b bVar) {
                super(bVar);
                this.f43307H = (byte) -1;
                this.f43308I = -1;
                this.f43309u = bVar.m();
            }

            private c(boolean z10) {
                this.f43307H = (byte) -1;
                this.f43308I = -1;
                this.f43309u = d.f48265q;
            }

            private c(e eVar, g gVar) {
                this.f43307H = (byte) -1;
                this.f43308I = -1;
                f0();
                d.b bVarW = d.w();
                f fVarJ = f.J(bVarW, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            try {
                                int iK = eVar.K();
                                switch (iK) {
                                    case 0:
                                        break;
                                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                                        int iN = eVar.n();
                                        EnumC0490c enumC0490cB = EnumC0490c.b(iN);
                                        if (enumC0490cB == null) {
                                            fVarJ.o0(iK);
                                            fVarJ.o0(iN);
                                        } else {
                                            this.f43310v |= 1;
                                            this.f43311w = enumC0490cB;
                                            continue;
                                        }
                                        break;
                                    case 16:
                                        this.f43310v |= 2;
                                        this.f43312x = eVar.H();
                                        continue;
                                    case 29:
                                        this.f43310v |= 4;
                                        this.f43313y = eVar.q();
                                        continue;
                                    case 33:
                                        this.f43310v |= 8;
                                        this.f43314z = eVar.m();
                                        continue;
                                    case 40:
                                        this.f43310v |= 16;
                                        this.f43300A = eVar.s();
                                        continue;
                                    case 48:
                                        this.f43310v |= 32;
                                        this.f43301B = eVar.s();
                                        continue;
                                    case 56:
                                        this.f43310v |= 64;
                                        this.f43302C = eVar.s();
                                        continue;
                                    case 66:
                                        c cVarD = (this.f43310v & 128) == 128 ? this.f43303D.d() : null;
                                        b bVar = (b) eVar.u(b.f43280B, gVar);
                                        this.f43303D = bVar;
                                        if (cVarD != null) {
                                            cVarD.n(bVar);
                                            this.f43303D = cVarD.s();
                                        }
                                        this.f43310v |= 128;
                                        continue;
                                    case 74:
                                        if ((c10 & 256) != 256) {
                                            this.f43304E = new ArrayList();
                                            c10 = 256;
                                        }
                                        this.f43304E.add((c) eVar.u(f43299K, gVar));
                                        continue;
                                    case 80:
                                        this.f43310v |= 512;
                                        this.f43306G = eVar.s();
                                        continue;
                                    case 88:
                                        this.f43310v |= 256;
                                        this.f43305F = eVar.s();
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
                            }
                        } catch (IOException e11) {
                            throw new k(e11.getMessage()).i(this);
                        }
                    } catch (Throwable th) {
                        if ((c10 & 256) == 256) {
                            this.f43304E = Collections.unmodifiableList(this.f43304E);
                        }
                        try {
                            fVarJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f43309u = bVarW.t();
                        }
                        n();
                        throw th;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.f43304E = Collections.unmodifiableList(this.f43304E);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused2) {
                } finally {
                    this.f43309u = bVarW.t();
                }
                n();
            }

            /* JADX INFO: renamed from: pd.b$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static final class C0489b extends i.b<c, C0489b> implements r {

                /* JADX INFO: renamed from: A, reason: collision with root package name */
                private int f43315A;

                /* JADX INFO: renamed from: B, reason: collision with root package name */
                private int f43316B;

                /* JADX INFO: renamed from: E, reason: collision with root package name */
                private int f43319E;

                /* JADX INFO: renamed from: F, reason: collision with root package name */
                private int f43320F;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private int f43321u;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private long f43323w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private float f43324x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                private double f43325y;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                private int f43326z;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private EnumC0490c f43322v = EnumC0490c.BYTE;

                /* JADX INFO: renamed from: C, reason: collision with root package name */
                private b f43317C = b.B();

                /* JADX INFO: renamed from: D, reason: collision with root package name */
                private List<c> f43318D = Collections.emptyList();

                private C0489b() {
                    x();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static C0489b v() {
                    return new C0489b();
                }

                private void w() {
                    if ((this.f43321u & 256) != 256) {
                        this.f43318D = new ArrayList(this.f43318D);
                        this.f43321u |= 256;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p353wd.a.AbstractC0571a, wd.q.a
                /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                public C0489b t(e eVar, g gVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarD = c.f43299K.d(eVar, gVar);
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

                public C0489b C(int i10) {
                    this.f43321u |= 512;
                    this.f43319E = i10;
                    return this;
                }

                public C0489b E(int i10) {
                    this.f43321u |= 32;
                    this.f43315A = i10;
                    return this;
                }

                public C0489b F(double d10) {
                    this.f43321u |= 8;
                    this.f43325y = d10;
                    return this;
                }

                public C0489b G(int i10) {
                    this.f43321u |= 64;
                    this.f43316B = i10;
                    return this;
                }

                public C0489b H(int i10) {
                    this.f43321u |= 1024;
                    this.f43320F = i10;
                    return this;
                }

                public C0489b I(float f10) {
                    this.f43321u |= 4;
                    this.f43324x = f10;
                    return this;
                }

                public C0489b J(long j10) {
                    this.f43321u |= 2;
                    this.f43323w = j10;
                    return this;
                }

                public C0489b K(int i10) {
                    this.f43321u |= 16;
                    this.f43326z = i10;
                    return this;
                }

                public C0489b L(EnumC0490c enumC0490c) {
                    enumC0490c.getClass();
                    this.f43321u |= 1;
                    this.f43322v = enumC0490c;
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
                    int i10 = this.f43321u;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f43311w = this.f43322v;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f43312x = this.f43323w;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f43313y = this.f43324x;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f43314z = this.f43325y;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f43300A = this.f43326z;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f43301B = this.f43315A;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f43302C = this.f43316B;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f43303D = this.f43317C;
                    if ((this.f43321u & 256) == 256) {
                        this.f43318D = Collections.unmodifiableList(this.f43318D);
                        this.f43321u &= -257;
                    }
                    cVar.f43304E = this.f43318D;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    cVar.f43305F = this.f43319E;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    cVar.f43306G = this.f43320F;
                    cVar.f43310v = i11;
                    return cVar;
                }

                @Override // wd.i.b
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public C0489b l() {
                    return v().n(s());
                }

                public C0489b y(b bVar) {
                    if ((this.f43321u & 128) != 128 || this.f43317C == b.B()) {
                        this.f43317C = bVar;
                    } else {
                        this.f43317C = b.G(this.f43317C).n(bVar).s();
                    }
                    this.f43321u |= 128;
                    return this;
                }

                @Override // wd.i.b
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public C0489b n(c cVar) {
                    if (cVar == c.N()) {
                        return this;
                    }
                    if (cVar.e0()) {
                        L(cVar.U());
                    }
                    if (cVar.c0()) {
                        J(cVar.S());
                    }
                    if (cVar.b0()) {
                        I(cVar.R());
                    }
                    if (cVar.Y()) {
                        F(cVar.O());
                    }
                    if (cVar.d0()) {
                        K(cVar.T());
                    }
                    if (cVar.X()) {
                        E(cVar.M());
                    }
                    if (cVar.Z()) {
                        G(cVar.P());
                    }
                    if (cVar.V()) {
                        y(cVar.H());
                    }
                    if (!cVar.f43304E.isEmpty()) {
                        if (this.f43318D.isEmpty()) {
                            this.f43318D = cVar.f43304E;
                            this.f43321u &= -257;
                        } else {
                            w();
                            this.f43318D.addAll(cVar.f43304E);
                        }
                    }
                    if (cVar.W()) {
                        C(cVar.I());
                    }
                    if (cVar.a0()) {
                        H(cVar.Q());
                    }
                    o(m().c(cVar.f43309u));
                    return this;
                }

                private void x() {
                }
            }
        }

        private C0487b(i.b bVar) {
            super(bVar);
            this.f43293y = (byte) -1;
            this.f43294z = -1;
            this.f43289u = bVar.m();
        }

        private C0487b(boolean z10) {
            this.f43293y = (byte) -1;
            this.f43294z = -1;
            this.f43289u = d.f48265q;
        }

        private C0487b(e eVar, g gVar) {
            this.f43293y = (byte) -1;
            this.f43294z = -1;
            C();
            d.b bVarW = d.w();
            f fVarJ = f.J(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f43290v |= 1;
                                this.f43291w = eVar.s();
                            } else if (iK != 18) {
                                if (!q(eVar, fVarJ, gVar, iK)) {
                                }
                            } else {
                                c.C0489b c0489bD = (this.f43290v & 2) == 2 ? this.f43292x.d() : null;
                                c cVar = (c) eVar.u(c.f43299K, gVar);
                                this.f43292x = cVar;
                                if (c0489bD != null) {
                                    c0489bD.n(cVar);
                                    this.f43292x = c0489bD.s();
                                }
                                this.f43290v |= 2;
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
                        this.f43289u = bVarW.t();
                    }
                    n();
                    throw th;
                }
            }
            try {
                fVarJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f43289u = bVarW.t();
            }
            n();
        }

        /* JADX INFO: renamed from: pd.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C0488b extends i.b<C0487b, C0488b> implements r {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f43295u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f43296v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private c f43297w = c.N();

            private C0488b() {
                w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0488b v() {
                return new C0488b();
            }

            public C0488b B(int i10) {
                this.f43295u |= 1;
                this.f43296v = i10;
                return this;
            }

            @Override // wd.q.a
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public C0487b b() {
                C0487b c0487bS = s();
                if (c0487bS.h()) {
                    return c0487bS;
                }
                throw p353wd.a.AbstractC0571a.k(c0487bS);
            }

            public C0487b s() {
                C0487b c0487b = new C0487b(this);
                int i10 = this.f43295u;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                c0487b.f43291w = this.f43296v;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c0487b.f43292x = this.f43297w;
                c0487b.f43290v = i11;
                return c0487b;
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0488b l() {
                return v().n(s());
            }

            @Override // wd.i.b
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public C0488b n(C0487b c0487b) {
                if (c0487b == C0487b.x()) {
                    return this;
                }
                if (c0487b.A()) {
                    B(c0487b.y());
                }
                if (c0487b.B()) {
                    z(c0487b.z());
                }
                o(m().c(c0487b.f43289u));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p353wd.a.AbstractC0571a, wd.q.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public C0488b t(e eVar, g gVar) throws Throwable {
                C0487b c0487b = null;
                try {
                    try {
                        C0487b c0487bD = C0487b.f43288B.d(eVar, gVar);
                        if (c0487bD != null) {
                            n(c0487bD);
                        }
                        return this;
                    } catch (k e10) {
                        C0487b c0487b2 = (C0487b) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            c0487b = c0487b2;
                            if (c0487b != null) {
                                n(c0487b);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (c0487b != null) {
                        n(c0487b);
                    }
                    throw th;
                }
            }

            public C0488b z(c cVar) {
                if ((this.f43295u & 2) != 2 || this.f43297w == c.N()) {
                    this.f43297w = cVar;
                } else {
                    this.f43297w = c.h0(this.f43297w).n(cVar).s();
                }
                this.f43295u |= 2;
                return this;
            }

            private void w() {
            }
        }
    }

    static {
        b bVar = new b(true);
        f43279A = bVar;
        bVar.E();
    }

    public static b B() {
        return f43279A;
    }

    private void E() {
        this.f43283w = 0;
        this.f43284x = Collections.emptyList();
    }

    public static c F() {
        return c.v();
    }

    public static c G(b bVar) {
        return F().n(bVar);
    }

    public List<C0487b> A() {
        return this.f43284x;
    }

    public int C() {
        return this.f43283w;
    }

    public boolean D() {
        return (this.f43282v & 1) == 1;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public c f() {
        return F();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public c d() {
        return G(this);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43286z;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43282v & 1) == 1 ? f.o(1, this.f43283w) : 0;
        for (int i11 = 0; i11 < this.f43284x.size(); i11++) {
            iO += f.s(2, this.f43284x.get(i11));
        }
        int size = iO + this.f43281u.size();
        this.f43286z = size;
        return size;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        if ((this.f43282v & 1) == 1) {
            fVar.a0(1, this.f43283w);
        }
        for (int i10 = 0; i10 < this.f43284x.size(); i10++) {
            fVar.d0(2, this.f43284x.get(i10));
        }
        fVar.i0(this.f43281u);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43285y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!D()) {
            this.f43285y = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < z(); i10++) {
            if (!y(i10).h()) {
                this.f43285y = (byte) 0;
                return false;
            }
        }
        this.f43285y = (byte) 1;
        return true;
    }

    @Override // p353wd.i, p353wd.q
    public s<b> i() {
        return f43280B;
    }

    public C0487b y(int i10) {
        return this.f43284x.get(i10);
    }

    public int z() {
        return this.f43284x.size();
    }

    private b(i.b bVar) {
        super(bVar);
        this.f43285y = (byte) -1;
        this.f43286z = -1;
        this.f43281u = bVar.m();
    }

    private b(boolean z10) {
        this.f43285y = (byte) -1;
        this.f43286z = -1;
        this.f43281u = d.f48265q;
    }

    private b(e eVar, g gVar) {
        this.f43285y = (byte) -1;
        this.f43286z = -1;
        E();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f43282v |= 1;
                            this.f43283w = eVar.s();
                        } else if (iK != 18) {
                            if (!q(eVar, fVarJ, gVar, iK)) {
                            }
                        } else {
                            if ((c10 & 2) != 2) {
                                this.f43284x = new ArrayList();
                                c10 = 2;
                            }
                            this.f43284x.add((C0487b) eVar.u(C0487b.f43288B, gVar));
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if ((c10 & 2) == 2) {
                    this.f43284x = Collections.unmodifiableList(this.f43284x);
                }
                try {
                    fVarJ.I();
                } catch (IOException unused) {
                } finally {
                    this.f43281u = bVarW.t();
                }
                n();
                throw th;
            }
        }
        if ((c10 & 2) == 2) {
            this.f43284x = Collections.unmodifiableList(this.f43284x);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43281u = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends i.b<b, c> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f43343u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f43344v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List<C0487b> f43345w = Collections.emptyList();

        private c() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c v() {
            return new c();
        }

        private void w() {
            if ((this.f43343u & 2) != 2) {
                this.f43345w = new ArrayList(this.f43345w);
                this.f43343u |= 2;
            }
        }

        public c B(int i10) {
            this.f43343u |= 1;
            this.f43344v = i10;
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
            int i10 = (this.f43343u & 1) != 1 ? 0 : 1;
            bVar.f43283w = this.f43344v;
            if ((this.f43343u & 2) == 2) {
                this.f43345w = Collections.unmodifiableList(this.f43345w);
                this.f43343u &= -3;
            }
            bVar.f43284x = this.f43345w;
            bVar.f43282v = i10;
            return bVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c l() {
            return v().n(s());
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public c n(b bVar) {
            if (bVar == b.B()) {
                return this;
            }
            if (bVar.D()) {
                B(bVar.C());
            }
            if (!bVar.f43284x.isEmpty()) {
                if (this.f43345w.isEmpty()) {
                    this.f43345w = bVar.f43284x;
                    this.f43343u &= -3;
                } else {
                    w();
                    this.f43345w.addAll(bVar.f43284x);
                }
            }
            o(m().c(bVar.f43281u));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public c t(e eVar, g gVar) throws Throwable {
            b bVar = null;
            try {
                try {
                    b bVarD = b.f43280B.d(eVar, gVar);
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

        private void x() {
        }
    }
}
