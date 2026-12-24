package Z0;

import android.os.Bundle;

/* JADX INFO: compiled from: VideoSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f12243e = new l0(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12244f = p037c1.S.L0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f12245g = p037c1.S.L0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f12246h = p037c1.S.L0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12247i = p037c1.S.L0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f12251d;

    public l0(int i10, int i11) {
        this(i10, i11, 0, 1.0f);
    }

    public static l0 a(Bundle bundle) {
        return new l0(bundle.getInt(f12244f, 0), bundle.getInt(f12245g, 0), bundle.getInt(f12246h, 0), bundle.getFloat(f12247i, 1.0f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f12244f, this.f12248a);
        bundle.putInt(f12245g, this.f12249b);
        bundle.putInt(f12246h, this.f12250c);
        bundle.putFloat(f12247i, this.f12251d);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f12248a == l0Var.f12248a && this.f12249b == l0Var.f12249b && this.f12250c == l0Var.f12250c && this.f12251d == l0Var.f12251d;
    }

    public int hashCode() {
        return ((((((217 + this.f12248a) * 31) + this.f12249b) * 31) + this.f12250c) * 31) + Float.floatToRawIntBits(this.f12251d);
    }

    public l0(int i10, int i11, int i12, float f10) {
        this.f12248a = i10;
        this.f12249b = i11;
        this.f12250c = i12;
        this.f12251d = f10;
    }
}
