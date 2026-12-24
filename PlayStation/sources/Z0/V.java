package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: ThumbRating.java */
/* JADX INFO: loaded from: classes.dex */
public final class V extends Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f11987d = p037c1.S.L0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11988e = p037c1.S.L0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11990c;

    public V() {
        this.f11989b = false;
        this.f11990c = false;
    }

    public static V d(Bundle bundle) {
        C1774a.a(bundle.getInt(Q.f11972a, -1) == 3);
        return bundle.getBoolean(f11987d, false) ? new V(bundle.getBoolean(f11988e, false)) : new V();
    }

    @Override // Z0.Q
    public boolean b() {
        return this.f11989b;
    }

    @Override // Z0.Q
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Q.f11972a, 3);
        bundle.putBoolean(f11987d, this.f11989b);
        bundle.putBoolean(f11988e, this.f11990c);
        return bundle;
    }

    public boolean e() {
        return this.f11990c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        return this.f11990c == v10.f11990c && this.f11989b == v10.f11989b;
    }

    public int hashCode() {
        return S8.j.b(Boolean.valueOf(this.f11989b), Boolean.valueOf(this.f11990c));
    }

    public V(boolean z10) {
        this.f11989b = true;
        this.f11990c = z10;
    }
}
