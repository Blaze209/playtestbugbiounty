package U;

import android.util.Range;

/* JADX INFO: renamed from: U.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_VideoSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class C1120n extends K0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f9264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Range<Integer> f9265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Range<Integer> f9266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9267g;

    /* JADX INFO: renamed from: U.n$b */
    /* JADX INFO: compiled from: AutoValue_VideoSpec.java */
    static final class b extends K0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private A f9268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Range<Integer> f9269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Range<Integer> f9270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f9271d;

        @Override // U.K0.a
        public K0 a() {
            String str = "";
            if (this.f9268a == null) {
                str = " qualitySelector";
            }
            if (this.f9269b == null) {
                str = str + " frameRate";
            }
            if (this.f9270c == null) {
                str = str + " bitrate";
            }
            if (this.f9271d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new C1120n(this.f9268a, this.f9269b, this.f9270c, this.f9271d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // U.K0.a
        K0.a b(int i10) {
            this.f9271d = Integer.valueOf(i10);
            return this;
        }

        @Override // U.K0.a
        public K0.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f9270c = range;
            return this;
        }

        @Override // U.K0.a
        public K0.a d(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null frameRate");
            }
            this.f9269b = range;
            return this;
        }

        @Override // U.K0.a
        public K0.a e(A a10) {
            if (a10 == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.f9268a = a10;
            return this;
        }

        b() {
        }

        private b(K0 k10) {
            this.f9268a = k10.e();
            this.f9269b = k10.d();
            this.f9270c = k10.c();
            this.f9271d = Integer.valueOf(k10.b());
        }
    }

    @Override // U.K0
    int b() {
        return this.f9267g;
    }

    @Override // U.K0
    public Range<Integer> c() {
        return this.f9266f;
    }

    @Override // U.K0
    public Range<Integer> d() {
        return this.f9265e;
    }

    @Override // U.K0
    public A e() {
        return this.f9264d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k10 = (K0) obj;
        return this.f9264d.equals(k10.e()) && this.f9265e.equals(k10.d()) && this.f9266f.equals(k10.c()) && this.f9267g == k10.b();
    }

    @Override // U.K0
    public K0.a f() {
        return new b(this);
    }

    public int hashCode() {
        return ((((((this.f9264d.hashCode() ^ 1000003) * 1000003) ^ this.f9265e.hashCode()) * 1000003) ^ this.f9266f.hashCode()) * 1000003) ^ this.f9267g;
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f9264d + ", frameRate=" + this.f9265e + ", bitrate=" + this.f9266f + ", aspectRatio=" + this.f9267g + "}";
    }

    private C1120n(A a10, Range<Integer> range, Range<Integer> range2, int i10) {
        this.f9264d = a10;
        this.f9265e = range;
        this.f9266f = range2;
        this.f9267g = i10;
    }
}
