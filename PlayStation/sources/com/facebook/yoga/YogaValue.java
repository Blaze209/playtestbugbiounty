package com.facebook.yoga;

/* JADX INFO: loaded from: classes2.dex */
public class YogaValue {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final YogaValue f26202c = new YogaValue(Float.NaN, w.UNDEFINED);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final YogaValue f26203d = new YogaValue(0.0f, w.POINT);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final YogaValue f26204e = new YogaValue(Float.NaN, w.AUTO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f26206b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26207a;

        static {
            int[] iArr = new int[w.values().length];
            f26207a = iArr;
            try {
                iArr[w.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26207a[w.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26207a[w.PERCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26207a[w.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public YogaValue(float f10, w wVar) {
        this.f26205a = f10;
        this.f26206b = wVar;
    }

    public static YogaValue a(String str) {
        if (str == null) {
            return null;
        }
        if ("undefined".equals(str)) {
            return f26202c;
        }
        if ("auto".equals(str)) {
            return f26204e;
        }
        return str.endsWith("%") ? new YogaValue(Float.parseFloat(str.substring(0, str.length() - 1)), w.PERCENT) : new YogaValue(Float.parseFloat(str), w.POINT);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof YogaValue)) {
            return false;
        }
        YogaValue yogaValue = (YogaValue) obj;
        w wVar = this.f26206b;
        if (wVar == yogaValue.f26206b) {
            return wVar == w.UNDEFINED || wVar == w.AUTO || Float.compare(this.f26205a, yogaValue.f26205a) == 0;
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f26205a) + this.f26206b.e();
    }

    public String toString() {
        int i10 = a.f26207a[this.f26206b.ordinal()];
        if (i10 == 1) {
            return "undefined";
        }
        if (i10 == 2) {
            return Float.toString(this.f26205a);
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return this.f26205a + "%";
    }

    YogaValue(float f10, int i10) {
        this(f10, w.d(i10));
    }
}
