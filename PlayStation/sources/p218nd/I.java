package p218nd;

import Md.Q0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f40922k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final I f40923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final I f40924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I f40925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final I f40926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final I f40927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final I f40928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final I f40929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final I f40930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final I f40931t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f40932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f40934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f40935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f40936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I f40937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f40938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final I f40939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I f40940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f40941j;

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40942a;

        static {
            int[] iArr = new int[Q0.values().length];
            try {
                iArr[Q0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q0.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40942a = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        I i10 = null;
        boolean z14 = false;
        I i11 = null;
        I i12 = null;
        boolean z15 = false;
        I i13 = new I(z10, false, z11, z12, z13, i10, z14, i11, i12, z15, 1023, defaultConstructorMarker);
        f40923l = i13;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = false;
        I i14 = null;
        I i15 = null;
        boolean z22 = true;
        I i16 = new I(z16, z17, z18, z19, z20, null, z21, i14, i15, z22, 511, defaultConstructorMarker2);
        f40924m = i16;
        f40925n = new I(z10, true, z11, z12, z13, i10, z14, i11, i12, z15, 1021, defaultConstructorMarker);
        int i17 = 988;
        f40926o = new I(z10, false, z11, z12, z13, i13, z14, i11, i12, z15, i17, defaultConstructorMarker);
        f40927p = new I(z16, z17, z18, z19, z20, i16, z21, i14, i15, z22, 476, defaultConstructorMarker2);
        f40928q = new I(z10, true, z11, z12, z13, i13, z14, i11, i12, z15, i17, defaultConstructorMarker);
        boolean z23 = false;
        boolean z24 = true;
        f40929r = new I(z10, z23, z11, z24, z13, i13, z14, i11, i12, z15, 983, defaultConstructorMarker);
        f40930s = new I(z10, z23, z11, z24, z13, i13, z14, i11, i12, z15, 919, defaultConstructorMarker);
        f40931t = new I(z10, z23, true, false, z13, i13, z14, i11, i12, z15, 984, defaultConstructorMarker);
    }

    public I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, I i10, boolean z15, I i11, I i12, boolean z16) {
        this.f40932a = z10;
        this.f40933b = z11;
        this.f40934c = z12;
        this.f40935d = z13;
        this.f40936e = z14;
        this.f40937f = i10;
        this.f40938g = z15;
        this.f40939h = i11;
        this.f40940i = i12;
        this.f40941j = z16;
    }

    public final boolean a() {
        return this.f40938g;
    }

    public final boolean b() {
        return this.f40941j;
    }

    public final boolean c() {
        return this.f40933b;
    }

    public final boolean d() {
        return this.f40932a;
    }

    public final boolean e() {
        return this.f40934c;
    }

    public final I f(Q0 effectiveVariance, boolean z10) {
        l.g(effectiveVariance, "effectiveVariance");
        if (!z10 || !this.f40934c) {
            int i10 = b.f40942a[effectiveVariance.ordinal()];
            if (i10 == 1) {
                I i11 = this.f40939h;
                if (i11 != null) {
                    return i11;
                }
            } else if (i10 != 2) {
                I i12 = this.f40937f;
                if (i12 != null) {
                    return i12;
                }
            } else {
                I i13 = this.f40940i;
                if (i13 != null) {
                    return i13;
                }
            }
        }
        return this;
    }

    public final I g() {
        return new I(this.f40932a, true, this.f40934c, this.f40935d, this.f40936e, this.f40937f, this.f40938g, this.f40939h, this.f40940i, false, 512, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, I i10, boolean z15, I i11, I i12, boolean z16, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z17 = (i13 & 1) != 0 ? true : z10;
        boolean z18 = (i13 & 2) != 0 ? true : z11;
        boolean z19 = (i13 & 4) != 0 ? false : z12;
        boolean z20 = (i13 & 8) != 0 ? false : z13;
        boolean z21 = (i13 & 16) != 0 ? false : z14;
        I i14 = (i13 & 32) != 0 ? null : i10;
        this(z17, z18, z19, z20, z21, i14, (i13 & 64) == 0 ? z15 : true, (i13 & 128) != 0 ? i14 : i11, (i13 & 256) != 0 ? i14 : i12, (i13 & 512) == 0 ? z16 : false);
    }
}
