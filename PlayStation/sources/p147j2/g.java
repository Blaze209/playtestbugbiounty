package p147j2;

import android.text.Layout;

/* JADX INFO: compiled from: TtmlStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37577e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f37583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f37584l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f37587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f37588p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f37590r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37578f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37579g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37580h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f37581i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37582j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f37585m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f37586n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f37589q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f37591s = Float.MAX_VALUE;

    private g r(g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f37575c && gVar.f37575c) {
                w(gVar.f37574b);
            }
            if (this.f37580h == -1) {
                this.f37580h = gVar.f37580h;
            }
            if (this.f37581i == -1) {
                this.f37581i = gVar.f37581i;
            }
            if (this.f37573a == null && (str = gVar.f37573a) != null) {
                this.f37573a = str;
            }
            if (this.f37578f == -1) {
                this.f37578f = gVar.f37578f;
            }
            if (this.f37579g == -1) {
                this.f37579g = gVar.f37579g;
            }
            if (this.f37586n == -1) {
                this.f37586n = gVar.f37586n;
            }
            if (this.f37587o == null && (alignment2 = gVar.f37587o) != null) {
                this.f37587o = alignment2;
            }
            if (this.f37588p == null && (alignment = gVar.f37588p) != null) {
                this.f37588p = alignment;
            }
            if (this.f37589q == -1) {
                this.f37589q = gVar.f37589q;
            }
            if (this.f37582j == -1) {
                this.f37582j = gVar.f37582j;
                this.f37583k = gVar.f37583k;
            }
            if (this.f37590r == null) {
                this.f37590r = gVar.f37590r;
            }
            if (this.f37591s == Float.MAX_VALUE) {
                this.f37591s = gVar.f37591s;
            }
            if (z10 && !this.f37577e && gVar.f37577e) {
                u(gVar.f37576d);
            }
            if (z10 && this.f37585m == -1 && (i10 = gVar.f37585m) != -1) {
                this.f37585m = i10;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f37584l = str;
        return this;
    }

    public g B(boolean z10) {
        this.f37581i = z10 ? 1 : 0;
        return this;
    }

    public g C(boolean z10) {
        this.f37578f = z10 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f37588p = alignment;
        return this;
    }

    public g E(int i10) {
        this.f37586n = i10;
        return this;
    }

    public g F(int i10) {
        this.f37585m = i10;
        return this;
    }

    public g G(float f10) {
        this.f37591s = f10;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f37587o = alignment;
        return this;
    }

    public g I(boolean z10) {
        this.f37589q = z10 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f37590r = bVar;
        return this;
    }

    public g K(boolean z10) {
        this.f37579g = z10 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f37577e) {
            return this.f37576d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f37575c) {
            return this.f37574b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f37573a;
    }

    public float e() {
        return this.f37583k;
    }

    public int f() {
        return this.f37582j;
    }

    public String g() {
        return this.f37584l;
    }

    public Layout.Alignment h() {
        return this.f37588p;
    }

    public int i() {
        return this.f37586n;
    }

    public int j() {
        return this.f37585m;
    }

    public float k() {
        return this.f37591s;
    }

    public int l() {
        int i10 = this.f37580h;
        if (i10 == -1 && this.f37581i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f37581i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f37587o;
    }

    public boolean n() {
        return this.f37589q == 1;
    }

    public b o() {
        return this.f37590r;
    }

    public boolean p() {
        return this.f37577e;
    }

    public boolean q() {
        return this.f37575c;
    }

    public boolean s() {
        return this.f37578f == 1;
    }

    public boolean t() {
        return this.f37579g == 1;
    }

    public g u(int i10) {
        this.f37576d = i10;
        this.f37577e = true;
        return this;
    }

    public g v(boolean z10) {
        this.f37580h = z10 ? 1 : 0;
        return this;
    }

    public g w(int i10) {
        this.f37574b = i10;
        this.f37575c = true;
        return this;
    }

    public g x(String str) {
        this.f37573a = str;
        return this;
    }

    public g y(float f10) {
        this.f37583k = f10;
        return this;
    }

    public g z(int i10) {
        this.f37582j = i10;
        return this;
    }
}
