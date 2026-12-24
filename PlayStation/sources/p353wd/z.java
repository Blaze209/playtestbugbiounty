package p353wd;

/* JADX INFO: compiled from: WireFormat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f48380a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f48381b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f48382c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f48383d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'x' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: WireFormat.java */
    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final b f48384A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final b f48385B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final b f48386C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final b f48387D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final b f48388E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final b f48389F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final b f48390G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final b f48391H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final b f48392I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final b f48393J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final b f48394K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final b f48395L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final b f48396M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private static final /* synthetic */ b[] f48397N;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final b f48398v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final b f48399w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final b f48400x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f48401y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f48402z;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f48403q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f48404u;

        /* JADX INFO: compiled from: WireFormat.java */
        static enum a extends b {
            a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // wd.z.b
            public boolean e() {
                return false;
            }
        }

        /* JADX INFO: renamed from: wd.z$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WireFormat.java */
        static enum C0574b extends b {
            C0574b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // wd.z.b
            public boolean e() {
                return false;
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        static enum c extends b {
            c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // wd.z.b
            public boolean e() {
                return false;
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        static enum d extends b {
            d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // wd.z.b
            public boolean e() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f48398v = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f48399w = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f48400x = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f48401y = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f48402z = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f48384A = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f48385B = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f48386C = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f48387D = aVar;
            c cVar3 = c.MESSAGE;
            C0574b c0574b = new C0574b("GROUP", 9, cVar3, 3);
            f48388E = c0574b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f48389F = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f48390G = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f48391H = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f48392I = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f48393J = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f48394K = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f48395L = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f48396M = bVar14;
            f48397N = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0574b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f48397N.clone();
        }

        public c b() {
            return this.f48403q;
        }

        public int d() {
            return this.f48404u;
        }

        public boolean e() {
            return true;
        }

        private b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f48403q = cVar;
            this.f48404u = i11;
        }
    }

    /* JADX INFO: compiled from: WireFormat.java */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(d.f48265q),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f48415q;

        c(Object obj) {
            this.f48415q = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
