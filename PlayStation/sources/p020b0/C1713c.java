package p020b0;

import A.j1;

/* JADX INFO: renamed from: b0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AudioEncoderConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class C1713c extends AbstractC1711a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j1 f21643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21646f;

    /* JADX INFO: renamed from: b0.c$b */
    /* JADX INFO: compiled from: AutoValue_AudioEncoderConfig.java */
    static final class b extends AbstractC1711a.AbstractC0271a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f21648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j1 f21649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f21650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f21651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f21652f;

        b() {
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        AbstractC1711a a() {
            String str = "";
            if (this.f21647a == null) {
                str = " mimeType";
            }
            if (this.f21648b == null) {
                str = str + " profile";
            }
            if (this.f21649c == null) {
                str = str + " inputTimebase";
            }
            if (this.f21650d == null) {
                str = str + " bitrate";
            }
            if (this.f21651e == null) {
                str = str + " sampleRate";
            }
            if (this.f21652f == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new C1713c(this.f21647a, this.f21648b.intValue(), this.f21649c, this.f21650d.intValue(), this.f21651e.intValue(), this.f21652f.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a c(int i10) {
            this.f21650d = Integer.valueOf(i10);
            return this;
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a d(int i10) {
            this.f21652f = Integer.valueOf(i10);
            return this;
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a e(j1 j1Var) {
            if (j1Var == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f21649c = j1Var;
            return this;
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f21647a = str;
            return this;
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a g(int i10) {
            this.f21648b = Integer.valueOf(i10);
            return this;
        }

        @Override // p020b0.AbstractC1711a.AbstractC0271a
        public AbstractC1711a.AbstractC0271a h(int i10) {
            this.f21651e = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p020b0.AbstractC1711a, p020b0.InterfaceC1724n
    public j1 b() {
        return this.f21643c;
    }

    @Override // p020b0.AbstractC1711a, p020b0.InterfaceC1724n
    public String c() {
        return this.f21641a;
    }

    @Override // p020b0.AbstractC1711a
    public int e() {
        return this.f21644d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1711a)) {
            return false;
        }
        AbstractC1711a abstractC1711a = (AbstractC1711a) obj;
        return this.f21641a.equals(abstractC1711a.c()) && this.f21642b == abstractC1711a.g() && this.f21643c.equals(abstractC1711a.b()) && this.f21644d == abstractC1711a.e() && this.f21645e == abstractC1711a.h() && this.f21646f == abstractC1711a.f();
    }

    @Override // p020b0.AbstractC1711a
    public int f() {
        return this.f21646f;
    }

    @Override // p020b0.AbstractC1711a
    public int g() {
        return this.f21642b;
    }

    @Override // p020b0.AbstractC1711a
    public int h() {
        return this.f21645e;
    }

    public int hashCode() {
        return ((((((((((this.f21641a.hashCode() ^ 1000003) * 1000003) ^ this.f21642b) * 1000003) ^ this.f21643c.hashCode()) * 1000003) ^ this.f21644d) * 1000003) ^ this.f21645e) * 1000003) ^ this.f21646f;
    }

    public String toString() {
        return "AudioEncoderConfig{mimeType=" + this.f21641a + ", profile=" + this.f21642b + ", inputTimebase=" + this.f21643c + ", bitrate=" + this.f21644d + ", sampleRate=" + this.f21645e + ", channelCount=" + this.f21646f + "}";
    }

    private C1713c(String str, int i10, j1 j1Var, int i11, int i12, int i13) {
        this.f21641a = str;
        this.f21642b = i10;
        this.f21643c = j1Var;
        this.f21644d = i11;
        this.f21645e = i12;
        this.f21646f = i13;
    }
}
