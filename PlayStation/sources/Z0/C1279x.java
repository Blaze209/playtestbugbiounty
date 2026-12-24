package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HeartRating.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1279x extends Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12399d = p037c1.S.L0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12400e = p037c1.S.L0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12402c;

    public C1279x() {
        this.f12401b = false;
        this.f12402c = false;
    }

    public static C1279x d(Bundle bundle) {
        C1774a.a(bundle.getInt(Q.f11972a, -1) == 0);
        return bundle.getBoolean(f12399d, false) ? new C1279x(bundle.getBoolean(f12400e, false)) : new C1279x();
    }

    @Override // Z0.Q
    public boolean b() {
        return this.f12401b;
    }

    @Override // Z0.Q
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Q.f11972a, 0);
        bundle.putBoolean(f12399d, this.f12401b);
        bundle.putBoolean(f12400e, this.f12402c);
        return bundle;
    }

    public boolean e() {
        return this.f12402c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1279x)) {
            return false;
        }
        C1279x c1279x = (C1279x) obj;
        return this.f12402c == c1279x.f12402c && this.f12401b == c1279x.f12401b;
    }

    public int hashCode() {
        return S8.j.b(Boolean.valueOf(this.f12401b), Boolean.valueOf(this.f12402c));
    }

    public C1279x(boolean z10) {
        this.f12401b = true;
        this.f12402c = z10;
    }
}
