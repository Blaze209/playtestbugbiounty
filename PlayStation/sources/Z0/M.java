package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f11940d = new M(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11941e = p037c1.S.L0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f11942f = p037c1.S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11945c;

    public M(float f10) {
        this(f10, 1.0f);
    }

    public static M a(Bundle bundle) {
        return new M(bundle.getFloat(f11941e, 1.0f), bundle.getFloat(f11942f, 1.0f));
    }

    public long b(long j10) {
        return j10 * ((long) this.f11945c);
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f11941e, this.f11943a);
        bundle.putFloat(f11942f, this.f11944b);
        return bundle;
    }

    public M d(float f10) {
        return new M(f10, this.f11944b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M.class != obj.getClass()) {
            return false;
        }
        M m10 = (M) obj;
        return this.f11943a == m10.f11943a && this.f11944b == m10.f11944b;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f11943a)) * 31) + Float.floatToRawIntBits(this.f11944b);
    }

    public String toString() {
        return p037c1.S.K("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f11943a), Float.valueOf(this.f11944b));
    }

    public M(float f10, float f11) {
        C1774a.a(f10 > 0.0f);
        C1774a.a(f11 > 0.0f);
        this.f11943a = f10;
        this.f11944b = f11;
        this.f11945c = Math.round(f10 * 1000.0f);
    }
}
