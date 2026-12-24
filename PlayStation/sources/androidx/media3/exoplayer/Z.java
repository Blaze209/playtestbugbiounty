package androidx.media3.exoplayer;

import p037c1.C1774a;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1.D.b f17539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17547i;

    Z(x1.D.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        C1774a.a(!z13 || z11);
        C1774a.a(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        C1774a.a(z14);
        this.f17539a = bVar;
        this.f17540b = j10;
        this.f17541c = j11;
        this.f17542d = j12;
        this.f17543e = j13;
        this.f17544f = z10;
        this.f17545g = z11;
        this.f17546h = z12;
        this.f17547i = z13;
    }

    public Z a(long j10) {
        return j10 == this.f17541c ? this : new Z(this.f17539a, this.f17540b, j10, this.f17542d, this.f17543e, this.f17544f, this.f17545g, this.f17546h, this.f17547i);
    }

    public Z b(long j10) {
        return j10 == this.f17540b ? this : new Z(this.f17539a, j10, this.f17541c, this.f17542d, this.f17543e, this.f17544f, this.f17545g, this.f17546h, this.f17547i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z.class != obj.getClass()) {
            return false;
        }
        Z z10 = (Z) obj;
        return this.f17540b == z10.f17540b && this.f17541c == z10.f17541c && this.f17542d == z10.f17542d && this.f17543e == z10.f17543e && this.f17544f == z10.f17544f && this.f17545g == z10.f17545g && this.f17546h == z10.f17546h && this.f17547i == z10.f17547i && p037c1.S.f(this.f17539a, z10.f17539a);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f17539a.hashCode()) * 31) + ((int) this.f17540b)) * 31) + ((int) this.f17541c)) * 31) + ((int) this.f17542d)) * 31) + ((int) this.f17543e)) * 31) + (this.f17544f ? 1 : 0)) * 31) + (this.f17545g ? 1 : 0)) * 31) + (this.f17546h ? 1 : 0)) * 31) + (this.f17547i ? 1 : 0);
    }
}
