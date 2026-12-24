package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: PercentageRating.java */
/* JADX INFO: loaded from: classes.dex */
public final class K extends Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f11929c = p037c1.S.L0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11930b;

    public K() {
        this.f11930b = -1.0f;
    }

    public static K d(Bundle bundle) {
        C1774a.a(bundle.getInt(Q.f11972a, -1) == 1);
        float f10 = bundle.getFloat(f11929c, -1.0f);
        return f10 == -1.0f ? new K() : new K(f10);
    }

    @Override // Z0.Q
    public boolean b() {
        return this.f11930b != -1.0f;
    }

    @Override // Z0.Q
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Q.f11972a, 1);
        bundle.putFloat(f11929c, this.f11930b);
        return bundle;
    }

    public float e() {
        return this.f11930b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof K) && this.f11930b == ((K) obj).f11930b;
    }

    public int hashCode() {
        return S8.j.b(Float.valueOf(this.f11930b));
    }

    public K(float f10) {
        C1774a.b(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f11930b = f10;
    }
}
