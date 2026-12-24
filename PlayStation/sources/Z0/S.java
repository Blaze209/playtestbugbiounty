package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: StarRating.java */
/* JADX INFO: loaded from: classes.dex */
public final class S extends Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f11973d = p037c1.S.L0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11974e = p037c1.S.L0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11976c;

    public S(int i10) {
        C1774a.b(i10 > 0, "maxStars must be a positive integer");
        this.f11975b = i10;
        this.f11976c = -1.0f;
    }

    public static S d(Bundle bundle) {
        C1774a.a(bundle.getInt(Q.f11972a, -1) == 2);
        int i10 = bundle.getInt(f11973d, 5);
        float f10 = bundle.getFloat(f11974e, -1.0f);
        return f10 == -1.0f ? new S(i10) : new S(i10, f10);
    }

    @Override // Z0.Q
    public boolean b() {
        return this.f11976c != -1.0f;
    }

    @Override // Z0.Q
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Q.f11972a, 2);
        bundle.putInt(f11973d, this.f11975b);
        bundle.putFloat(f11974e, this.f11976c);
        return bundle;
    }

    public int e() {
        return this.f11975b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return this.f11975b == s10.f11975b && this.f11976c == s10.f11976c;
    }

    public float f() {
        return this.f11976c;
    }

    public int hashCode() {
        return S8.j.b(Integer.valueOf(this.f11975b), Float.valueOf(this.f11976c));
    }

    public S(int i10, float f10) {
        boolean z10 = false;
        C1774a.b(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        C1774a.b(z10, "starRating is out of range [0, maxStars]");
        this.f11975b = i10;
        this.f11976c = f10;
    }
}
