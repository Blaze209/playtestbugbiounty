package U;

import android.util.Range;

/* JADX INFO: renamed from: U.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AudioSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class C1100c extends AbstractC1096a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f9194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f9197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9198h;

    /* JADX INFO: renamed from: U.c$b */
    /* JADX INFO: compiled from: AutoValue_AudioSpec.java */
    static final class b extends AbstractC1096a.AbstractC0130a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Range<Integer> f9199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Range<Integer> f9202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f9203e;

        b() {
        }

        @Override // U.AbstractC1096a.AbstractC0130a
        public AbstractC1096a a() {
            String str = "";
            if (this.f9199a == null) {
                str = " bitrate";
            }
            if (this.f9200b == null) {
                str = str + " sourceFormat";
            }
            if (this.f9201c == null) {
                str = str + " source";
            }
            if (this.f9202d == null) {
                str = str + " sampleRate";
            }
            if (this.f9203e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new C1100c(this.f9199a, this.f9200b.intValue(), this.f9201c.intValue(), this.f9202d, this.f9203e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // U.AbstractC1096a.AbstractC0130a
        public AbstractC1096a.AbstractC0130a b(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f9199a = range;
            return this;
        }

        @Override // U.AbstractC1096a.AbstractC0130a
        public AbstractC1096a.AbstractC0130a c(int i10) {
            this.f9203e = Integer.valueOf(i10);
            return this;
        }

        @Override // U.AbstractC1096a.AbstractC0130a
        public AbstractC1096a.AbstractC0130a d(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.f9202d = range;
            return this;
        }

        @Override // U.AbstractC1096a.AbstractC0130a
        public AbstractC1096a.AbstractC0130a e(int i10) {
            this.f9201c = Integer.valueOf(i10);
            return this;
        }

        public AbstractC1096a.AbstractC0130a f(int i10) {
            this.f9200b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // U.AbstractC1096a
    public Range<Integer> b() {
        return this.f9194d;
    }

    @Override // U.AbstractC1096a
    public int c() {
        return this.f9198h;
    }

    @Override // U.AbstractC1096a
    public Range<Integer> d() {
        return this.f9197g;
    }

    @Override // U.AbstractC1096a
    public int e() {
        return this.f9196f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1096a)) {
            return false;
        }
        AbstractC1096a abstractC1096a = (AbstractC1096a) obj;
        return this.f9194d.equals(abstractC1096a.b()) && this.f9195e == abstractC1096a.f() && this.f9196f == abstractC1096a.e() && this.f9197g.equals(abstractC1096a.d()) && this.f9198h == abstractC1096a.c();
    }

    @Override // U.AbstractC1096a
    public int f() {
        return this.f9195e;
    }

    public int hashCode() {
        return ((((((((this.f9194d.hashCode() ^ 1000003) * 1000003) ^ this.f9195e) * 1000003) ^ this.f9196f) * 1000003) ^ this.f9197g.hashCode()) * 1000003) ^ this.f9198h;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f9194d + ", sourceFormat=" + this.f9195e + ", source=" + this.f9196f + ", sampleRate=" + this.f9197g + ", channelCount=" + this.f9198h + "}";
    }

    private C1100c(Range<Integer> range, int i10, int i11, Range<Integer> range2, int i12) {
        this.f9194d = range;
        this.f9195e = i10;
        this.f9196f = i11;
        this.f9197g = range2;
        this.f9198h = i12;
    }
}
