package androidx.media3.session;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionPositionInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class Z6 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Z0.N.e f19007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Z6 f19008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f19009m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f19010n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19011o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19012p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f19013q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19014r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19015s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f19016t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f19017u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f19018v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.N.e f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f19025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f19026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f19027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f19028j;

    static {
        Z0.N.e eVar = new Z0.N.e(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f19007k = eVar;
        f19008l = new Z6(eVar, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        f19009m = p037c1.S.L0(0);
        f19010n = p037c1.S.L0(1);
        f19011o = p037c1.S.L0(2);
        f19012p = p037c1.S.L0(3);
        f19013q = p037c1.S.L0(4);
        f19014r = p037c1.S.L0(5);
        f19015s = p037c1.S.L0(6);
        f19016t = p037c1.S.L0(7);
        f19017u = p037c1.S.L0(8);
        f19018v = p037c1.S.L0(9);
    }

    public Z6(Z0.N.e eVar, boolean z10, long j10, long j11, long j12, int i10, long j13, long j14, long j15, long j16) {
        C1774a.a(z10 == (eVar.f11967i != -1));
        this.f19019a = eVar;
        this.f19020b = z10;
        this.f19021c = j10;
        this.f19022d = j11;
        this.f19023e = j12;
        this.f19024f = i10;
        this.f19025g = j13;
        this.f19026h = j14;
        this.f19027i = j15;
        this.f19028j = j16;
    }

    public static Z6 b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f19009m);
        return new Z6(bundle2 == null ? f19007k : Z0.N.e.c(bundle2), bundle.getBoolean(f19010n, false), bundle.getLong(f19011o, -9223372036854775807L), bundle.getLong(f19012p, -9223372036854775807L), bundle.getLong(f19013q, 0L), bundle.getInt(f19014r, 0), bundle.getLong(f19015s, 0L), bundle.getLong(f19016t, -9223372036854775807L), bundle.getLong(f19017u, -9223372036854775807L), bundle.getLong(f19018v, 0L));
    }

    public Z6 a(boolean z10, boolean z11) {
        if (z10 && z11) {
            return this;
        }
        return new Z6(this.f19019a.b(z10, z11), z10 && this.f19020b, this.f19021c, z10 ? this.f19022d : -9223372036854775807L, z10 ? this.f19023e : 0L, z10 ? this.f19024f : 0, z10 ? this.f19025g : 0L, z10 ? this.f19026h : -9223372036854775807L, z10 ? this.f19027i : -9223372036854775807L, z10 ? this.f19028j : 0L);
    }

    public Bundle c(int i10) {
        Bundle bundle = new Bundle();
        if (i10 < 3 || !f19007k.a(this.f19019a)) {
            bundle.putBundle(f19009m, this.f19019a.d(i10));
        }
        boolean z10 = this.f19020b;
        if (z10) {
            bundle.putBoolean(f19010n, z10);
        }
        long j10 = this.f19021c;
        if (j10 != -9223372036854775807L) {
            bundle.putLong(f19011o, j10);
        }
        long j11 = this.f19022d;
        if (j11 != -9223372036854775807L) {
            bundle.putLong(f19012p, j11);
        }
        if (i10 < 3 || this.f19023e != 0) {
            bundle.putLong(f19013q, this.f19023e);
        }
        int i11 = this.f19024f;
        if (i11 != 0) {
            bundle.putInt(f19014r, i11);
        }
        long j12 = this.f19025g;
        if (j12 != 0) {
            bundle.putLong(f19015s, j12);
        }
        long j13 = this.f19026h;
        if (j13 != -9223372036854775807L) {
            bundle.putLong(f19016t, j13);
        }
        long j14 = this.f19027i;
        if (j14 != -9223372036854775807L) {
            bundle.putLong(f19017u, j14);
        }
        if (i10 < 3 || this.f19028j != 0) {
            bundle.putLong(f19018v, this.f19028j);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z6.class != obj.getClass()) {
            return false;
        }
        Z6 z10 = (Z6) obj;
        return this.f19021c == z10.f19021c && this.f19019a.equals(z10.f19019a) && this.f19020b == z10.f19020b && this.f19022d == z10.f19022d && this.f19023e == z10.f19023e && this.f19024f == z10.f19024f && this.f19025g == z10.f19025g && this.f19026h == z10.f19026h && this.f19027i == z10.f19027i && this.f19028j == z10.f19028j;
    }

    public int hashCode() {
        return S8.j.b(this.f19019a, Boolean.valueOf(this.f19020b));
    }

    public String toString() {
        return "SessionPositionInfo {PositionInfo {mediaItemIndex=" + this.f19019a.f11961c + ", periodIndex=" + this.f19019a.f11964f + ", positionMs=" + this.f19019a.f11965g + ", contentPositionMs=" + this.f19019a.f11966h + ", adGroupIndex=" + this.f19019a.f11967i + ", adIndexInAdGroup=" + this.f19019a.f11968j + "}, isPlayingAd=" + this.f19020b + ", eventTimeMs=" + this.f19021c + ", durationMs=" + this.f19022d + ", bufferedPositionMs=" + this.f19023e + ", bufferedPercentage=" + this.f19024f + ", totalBufferedDurationMs=" + this.f19025g + ", currentLiveOffsetMs=" + this.f19026h + ", contentDurationMs=" + this.f19027i + ", contentBufferedPositionMs=" + this.f19028j + "}";
    }
}
