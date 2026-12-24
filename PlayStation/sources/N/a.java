package N;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6227d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f6231d;

        b() {
        }

        @Override // N.e.a
        public e a() {
            String str = "";
            if (this.f6228a == null) {
                str = " glVersion";
            }
            if (this.f6229b == null) {
                str = str + " eglVersion";
            }
            if (this.f6230c == null) {
                str = str + " glExtensions";
            }
            if (this.f6231d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f6228a, this.f6229b, this.f6230c, this.f6231d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N.e.a
        public e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f6231d = str;
            return this;
        }

        @Override // N.e.a
        public e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f6229b = str;
            return this;
        }

        @Override // N.e.a
        public e.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f6230c = str;
            return this;
        }

        @Override // N.e.a
        public e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f6228a = str;
            return this;
        }
    }

    @Override // N.e
    public String b() {
        return this.f6227d;
    }

    @Override // N.e
    public String c() {
        return this.f6225b;
    }

    @Override // N.e
    public String d() {
        return this.f6226c;
    }

    @Override // N.e
    public String e() {
        return this.f6224a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f6224a.equals(eVar.e()) && this.f6225b.equals(eVar.c()) && this.f6226c.equals(eVar.d()) && this.f6227d.equals(eVar.b());
    }

    public int hashCode() {
        return ((((((this.f6224a.hashCode() ^ 1000003) * 1000003) ^ this.f6225b.hashCode()) * 1000003) ^ this.f6226c.hashCode()) * 1000003) ^ this.f6227d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f6224a + ", eglVersion=" + this.f6225b + ", glExtensions=" + this.f6226c + ", eglExtensions=" + this.f6227d + "}";
    }

    private a(String str, String str2, String str3, String str4) {
        this.f6224a = str;
        this.f6225b = str2;
        this.f6226c = str3;
        this.f6227d = str4;
    }
}
