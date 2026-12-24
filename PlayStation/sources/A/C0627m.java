package A;

import android.util.Range;
import android.util.Size;

/* JADX INFO: renamed from: A.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class C0627m extends e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p354x.C f278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Z f280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f281f;

    /* JADX INFO: renamed from: A.m$b */
    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    static final class b extends e1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p354x.C f283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Range<Integer> f284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Z f285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f286e;

        @Override // A.e1.a
        public e1 a() {
            String str = "";
            if (this.f282a == null) {
                str = " resolution";
            }
            if (this.f283b == null) {
                str = str + " dynamicRange";
            }
            if (this.f284c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f286e == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new C0627m(this.f282a, this.f283b, this.f284c, this.f285d, this.f286e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // A.e1.a
        public e1.a b(p354x.C c10) {
            if (c10 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f283b = c10;
            return this;
        }

        @Override // A.e1.a
        public e1.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f284c = range;
            return this;
        }

        @Override // A.e1.a
        public e1.a d(Z z10) {
            this.f285d = z10;
            return this;
        }

        @Override // A.e1.a
        public e1.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f282a = size;
            return this;
        }

        @Override // A.e1.a
        public e1.a f(boolean z10) {
            this.f286e = Boolean.valueOf(z10);
            return this;
        }

        b() {
        }

        private b(e1 e1Var) {
            this.f282a = e1Var.e();
            this.f283b = e1Var.b();
            this.f284c = e1Var.c();
            this.f285d = e1Var.d();
            this.f286e = Boolean.valueOf(e1Var.f());
        }
    }

    @Override // A.e1
    public p354x.C b() {
        return this.f278c;
    }

    @Override // A.e1
    public Range<Integer> c() {
        return this.f279d;
    }

    @Override // A.e1
    public Z d() {
        return this.f280e;
    }

    @Override // A.e1
    public Size e() {
        return this.f277b;
    }

    public boolean equals(Object obj) {
        Z z10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f277b.equals(e1Var.e()) && this.f278c.equals(e1Var.b()) && this.f279d.equals(e1Var.c()) && ((z10 = this.f280e) != null ? z10.equals(e1Var.d()) : e1Var.d() == null) && this.f281f == e1Var.f();
    }

    @Override // A.e1
    public boolean f() {
        return this.f281f;
    }

    @Override // A.e1
    public e1.a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f277b.hashCode() ^ 1000003) * 1000003) ^ this.f278c.hashCode()) * 1000003) ^ this.f279d.hashCode()) * 1000003;
        Z z10 = this.f280e;
        return ((iHashCode ^ (z10 == null ? 0 : z10.hashCode())) * 1000003) ^ (this.f281f ? 1231 : 1237);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f277b + ", dynamicRange=" + this.f278c + ", expectedFrameRateRange=" + this.f279d + ", implementationOptions=" + this.f280e + ", zslDisabled=" + this.f281f + "}";
    }

    private C0627m(Size size, p354x.C c10, Range<Integer> range, Z z10, boolean z11) {
        this.f277b = size;
        this.f278c = c10;
        this.f279d = range;
        this.f280e = z10;
        this.f281f = z11;
    }
}
