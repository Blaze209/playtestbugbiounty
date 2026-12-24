package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14711a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14712b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14713c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14714d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14715e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14716f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14717g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14718h = false;

    Z() {
    }

    public int a() {
        return this.f14717g ? this.f14711a : this.f14712b;
    }

    public int b() {
        return this.f14711a;
    }

    public int c() {
        return this.f14712b;
    }

    public int d() {
        return this.f14717g ? this.f14712b : this.f14711a;
    }

    public void e(int i10, int i11) {
        this.f14718h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f14715e = i10;
            this.f14711a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f14716f = i11;
            this.f14712b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f14717g) {
            return;
        }
        this.f14717g = z10;
        if (!this.f14718h) {
            this.f14711a = this.f14715e;
            this.f14712b = this.f14716f;
            return;
        }
        if (z10) {
            int i10 = this.f14714d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f14715e;
            }
            this.f14711a = i10;
            int i11 = this.f14713c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f14716f;
            }
            this.f14712b = i11;
            return;
        }
        int i12 = this.f14713c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f14715e;
        }
        this.f14711a = i12;
        int i13 = this.f14714d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f14716f;
        }
        this.f14712b = i13;
    }

    public void g(int i10, int i11) {
        this.f14713c = i10;
        this.f14714d = i11;
        this.f14718h = true;
        if (this.f14717g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f14711a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f14712b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f14711a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f14712b = i11;
        }
    }
}
