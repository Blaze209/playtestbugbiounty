package p177l2;

import S8.b;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebvttCssStyle.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38997f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38999h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f39006o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38992a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38993b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f38994c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38995d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38996e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38998g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39000i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39001j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39002k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39003l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39004m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39005n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f39007p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39008q = false;

    private static int B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public c A(boolean z10) {
        this.f39002k = z10 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f39000i) {
            return this.f38999h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f39008q;
    }

    public int c() {
        if (this.f38998g) {
            return this.f38997f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f38996e;
    }

    public float e() {
        return this.f39006o;
    }

    public int f() {
        return this.f39005n;
    }

    public int g() {
        return this.f39007p;
    }

    public int h(String str, String str2, Set<String> set, String str3) {
        if (this.f38992a.isEmpty() && this.f38993b.isEmpty() && this.f38994c.isEmpty() && this.f38995d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f38992a, str, 1073741824), this.f38993b, str2, 2), this.f38995d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f38994c)) {
            return 0;
        }
        return iB + (this.f38994c.size() * 4);
    }

    public int i() {
        int i10 = this.f39003l;
        if (i10 == -1 && this.f39004m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f39004m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f39000i;
    }

    public boolean k() {
        return this.f38998g;
    }

    public boolean l() {
        return this.f39001j == 1;
    }

    public boolean m() {
        return this.f39002k == 1;
    }

    public c n(int i10) {
        this.f38999h = i10;
        this.f39000i = true;
        return this;
    }

    public c o(boolean z10) {
        this.f39003l = z10 ? 1 : 0;
        return this;
    }

    public c p(boolean z10) {
        this.f39008q = z10;
        return this;
    }

    public c q(int i10) {
        this.f38997f = i10;
        this.f38998g = true;
        return this;
    }

    public c r(String str) {
        this.f38996e = str == null ? null : b.e(str);
        return this;
    }

    public c s(float f10) {
        this.f39006o = f10;
        return this;
    }

    public c t(int i10) {
        this.f39005n = i10;
        return this;
    }

    public c u(boolean z10) {
        this.f39004m = z10 ? 1 : 0;
        return this;
    }

    public c v(int i10) {
        this.f39007p = i10;
        return this;
    }

    public void w(String[] strArr) {
        this.f38994c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f38992a = str;
    }

    public void y(String str) {
        this.f38993b = str;
    }

    public void z(String str) {
        this.f38995d = str;
    }
}
