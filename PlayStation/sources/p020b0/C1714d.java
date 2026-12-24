package p020b0;

import A.j1;
import android.util.Size;

/* JADX INFO: renamed from: b0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_VideoEncoderConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class C1714d extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j1 f21656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f21657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q0 f21659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f21660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f21662i;

    /* JADX INFO: renamed from: b0.d$b */
    /* JADX INFO: compiled from: AutoValue_VideoEncoderConfig.java */
    static final class b extends p0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f21664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j1 f21665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Size f21666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f21667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private q0 f21668f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f21669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f21670h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f21671i;

        b() {
        }

        @Override // b0.p0.a
        public p0 a() {
            String str = "";
            if (this.f21663a == null) {
                str = " mimeType";
            }
            if (this.f21664b == null) {
                str = str + " profile";
            }
            if (this.f21665c == null) {
                str = str + " inputTimebase";
            }
            if (this.f21666d == null) {
                str = str + " resolution";
            }
            if (this.f21667e == null) {
                str = str + " colorFormat";
            }
            if (this.f21668f == null) {
                str = str + " dataSpace";
            }
            if (this.f21669g == null) {
                str = str + " frameRate";
            }
            if (this.f21670h == null) {
                str = str + " IFrameInterval";
            }
            if (this.f21671i == null) {
                str = str + " bitrate";
            }
            if (str.isEmpty()) {
                return new C1714d(this.f21663a, this.f21664b.intValue(), this.f21665c, this.f21666d, this.f21667e.intValue(), this.f21668f, this.f21669g.intValue(), this.f21670h.intValue(), this.f21671i.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b0.p0.a
        public p0.a b(int i10) {
            this.f21671i = Integer.valueOf(i10);
            return this;
        }

        @Override // b0.p0.a
        public p0.a c(int i10) {
            this.f21667e = Integer.valueOf(i10);
            return this;
        }

        @Override // b0.p0.a
        public p0.a d(q0 q0Var) {
            if (q0Var == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.f21668f = q0Var;
            return this;
        }

        @Override // b0.p0.a
        public p0.a e(int i10) {
            this.f21669g = Integer.valueOf(i10);
            return this;
        }

        @Override // b0.p0.a
        public p0.a f(int i10) {
            this.f21670h = Integer.valueOf(i10);
            return this;
        }

        @Override // b0.p0.a
        public p0.a g(j1 j1Var) {
            if (j1Var == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f21665c = j1Var;
            return this;
        }

        @Override // b0.p0.a
        public p0.a h(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f21663a = str;
            return this;
        }

        @Override // b0.p0.a
        public p0.a i(int i10) {
            this.f21664b = Integer.valueOf(i10);
            return this;
        }

        @Override // b0.p0.a
        public p0.a j(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f21666d = size;
            return this;
        }
    }

    @Override // p020b0.p0, p020b0.InterfaceC1724n
    public j1 b() {
        return this.f21656c;
    }

    @Override // p020b0.p0, p020b0.InterfaceC1724n
    public String c() {
        return this.f21654a;
    }

    @Override // p020b0.p0
    public int e() {
        return this.f21662i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f21654a.equals(p0Var.c()) && this.f21655b == p0Var.j() && this.f21656c.equals(p0Var.b()) && this.f21657d.equals(p0Var.k()) && this.f21658e == p0Var.f() && this.f21659f.equals(p0Var.g()) && this.f21660g == p0Var.h() && this.f21661h == p0Var.i() && this.f21662i == p0Var.e();
    }

    @Override // p020b0.p0
    public int f() {
        return this.f21658e;
    }

    @Override // p020b0.p0
    public q0 g() {
        return this.f21659f;
    }

    @Override // p020b0.p0
    public int h() {
        return this.f21660g;
    }

    public int hashCode() {
        return ((((((((((((((((this.f21654a.hashCode() ^ 1000003) * 1000003) ^ this.f21655b) * 1000003) ^ this.f21656c.hashCode()) * 1000003) ^ this.f21657d.hashCode()) * 1000003) ^ this.f21658e) * 1000003) ^ this.f21659f.hashCode()) * 1000003) ^ this.f21660g) * 1000003) ^ this.f21661h) * 1000003) ^ this.f21662i;
    }

    @Override // p020b0.p0
    public int i() {
        return this.f21661h;
    }

    @Override // p020b0.p0
    public int j() {
        return this.f21655b;
    }

    @Override // p020b0.p0
    public Size k() {
        return this.f21657d;
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f21654a + ", profile=" + this.f21655b + ", inputTimebase=" + this.f21656c + ", resolution=" + this.f21657d + ", colorFormat=" + this.f21658e + ", dataSpace=" + this.f21659f + ", frameRate=" + this.f21660g + ", IFrameInterval=" + this.f21661h + ", bitrate=" + this.f21662i + "}";
    }

    private C1714d(String str, int i10, j1 j1Var, Size size, int i11, q0 q0Var, int i12, int i13, int i14) {
        this.f21654a = str;
        this.f21655b = i10;
        this.f21656c = j1Var;
        this.f21657d = size;
        this.f21658e = i11;
        this.f21659f = q0Var;
        this.f21660g = i12;
        this.f21661h = i13;
        this.f21662i = i14;
    }
}
