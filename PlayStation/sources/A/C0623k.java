package A;

import java.util.List;

/* JADX INFO: renamed from: A.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class C0623k extends Z0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0616g0 f259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<AbstractC0616g0> f260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p354x.C f264f;

    /* JADX INFO: renamed from: A.k$b */
    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    static final class b extends Z0.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC0616g0 f265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<AbstractC0616g0> f266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f269e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p354x.C f270f;

        b() {
        }

        @Override // A.Z0.f.a
        public Z0.f a() {
            String str = "";
            if (this.f265a == null) {
                str = " surface";
            }
            if (this.f266b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f268d == null) {
                str = str + " mirrorMode";
            }
            if (this.f269e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f270f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new C0623k(this.f265a, this.f266b, this.f267c, this.f268d.intValue(), this.f269e.intValue(), this.f270f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // A.Z0.f.a
        public Z0.f.a b(p354x.C c10) {
            if (c10 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f270f = c10;
            return this;
        }

        @Override // A.Z0.f.a
        public Z0.f.a c(int i10) {
            this.f268d = Integer.valueOf(i10);
            return this;
        }

        @Override // A.Z0.f.a
        public Z0.f.a d(String str) {
            this.f267c = str;
            return this;
        }

        @Override // A.Z0.f.a
        public Z0.f.a e(List<AbstractC0616g0> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f266b = list;
            return this;
        }

        @Override // A.Z0.f.a
        public Z0.f.a f(int i10) {
            this.f269e = Integer.valueOf(i10);
            return this;
        }

        public Z0.f.a g(AbstractC0616g0 abstractC0616g0) {
            if (abstractC0616g0 == null) {
                throw new NullPointerException("Null surface");
            }
            this.f265a = abstractC0616g0;
            return this;
        }
    }

    @Override // A.Z0.f
    public p354x.C b() {
        return this.f264f;
    }

    @Override // A.Z0.f
    public int c() {
        return this.f262d;
    }

    @Override // A.Z0.f
    public String d() {
        return this.f261c;
    }

    @Override // A.Z0.f
    public List<AbstractC0616g0> e() {
        return this.f260b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Z0.f)) {
            return false;
        }
        Z0.f fVar = (Z0.f) obj;
        return this.f259a.equals(fVar.f()) && this.f260b.equals(fVar.e()) && ((str = this.f261c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f262d == fVar.c() && this.f263e == fVar.g() && this.f264f.equals(fVar.b());
    }

    @Override // A.Z0.f
    public AbstractC0616g0 f() {
        return this.f259a;
    }

    @Override // A.Z0.f
    public int g() {
        return this.f263e;
    }

    public int hashCode() {
        int iHashCode = (((this.f259a.hashCode() ^ 1000003) * 1000003) ^ this.f260b.hashCode()) * 1000003;
        String str = this.f261c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f262d) * 1000003) ^ this.f263e) * 1000003) ^ this.f264f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f259a + ", sharedSurfaces=" + this.f260b + ", physicalCameraId=" + this.f261c + ", mirrorMode=" + this.f262d + ", surfaceGroupId=" + this.f263e + ", dynamicRange=" + this.f264f + "}";
    }

    private C0623k(AbstractC0616g0 abstractC0616g0, List<AbstractC0616g0> list, String str, int i10, int i11, p354x.C c10) {
        this.f259a = abstractC0616g0;
        this.f260b = list;
        this.f261c = str;
        this.f262d = i10;
        this.f263e = i11;
        this.f264f = c10;
    }
}
