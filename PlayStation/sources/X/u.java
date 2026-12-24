package X;

/* JADX INFO: compiled from: AutoValue_AudioSettings.java */
/* JADX INFO: loaded from: classes.dex */
final class u extends AbstractC1187a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10568e;

    /* JADX INFO: compiled from: AutoValue_AudioSettings.java */
    static final class b extends AbstractC1187a.AbstractC0152a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f10569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f10570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f10571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f10572d;

        b() {
        }

        @Override // X.AbstractC1187a.AbstractC0152a
        AbstractC1187a a() {
            String str = "";
            if (this.f10569a == null) {
                str = " audioSource";
            }
            if (this.f10570b == null) {
                str = str + " sampleRate";
            }
            if (this.f10571c == null) {
                str = str + " channelCount";
            }
            if (this.f10572d == null) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return new u(this.f10569a.intValue(), this.f10570b.intValue(), this.f10571c.intValue(), this.f10572d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // X.AbstractC1187a.AbstractC0152a
        public AbstractC1187a.AbstractC0152a c(int i10) {
            this.f10572d = Integer.valueOf(i10);
            return this;
        }

        @Override // X.AbstractC1187a.AbstractC0152a
        public AbstractC1187a.AbstractC0152a d(int i10) {
            this.f10569a = Integer.valueOf(i10);
            return this;
        }

        @Override // X.AbstractC1187a.AbstractC0152a
        public AbstractC1187a.AbstractC0152a e(int i10) {
            this.f10571c = Integer.valueOf(i10);
            return this;
        }

        @Override // X.AbstractC1187a.AbstractC0152a
        public AbstractC1187a.AbstractC0152a f(int i10) {
            this.f10570b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // X.AbstractC1187a
    public int b() {
        return this.f10568e;
    }

    @Override // X.AbstractC1187a
    public int c() {
        return this.f10565b;
    }

    @Override // X.AbstractC1187a
    public int e() {
        return this.f10567d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1187a)) {
            return false;
        }
        AbstractC1187a abstractC1187a = (AbstractC1187a) obj;
        return this.f10565b == abstractC1187a.c() && this.f10566c == abstractC1187a.f() && this.f10567d == abstractC1187a.e() && this.f10568e == abstractC1187a.b();
    }

    @Override // X.AbstractC1187a
    public int f() {
        return this.f10566c;
    }

    public int hashCode() {
        return ((((((this.f10565b ^ 1000003) * 1000003) ^ this.f10566c) * 1000003) ^ this.f10567d) * 1000003) ^ this.f10568e;
    }

    public String toString() {
        return "AudioSettings{audioSource=" + this.f10565b + ", sampleRate=" + this.f10566c + ", channelCount=" + this.f10567d + ", audioFormat=" + this.f10568e + "}";
    }

    private u(int i10, int i11, int i12, int i13) {
        this.f10565b = i10;
        this.f10566c = i11;
        this.f10567d = i12;
        this.f10568e = i13;
    }
}
