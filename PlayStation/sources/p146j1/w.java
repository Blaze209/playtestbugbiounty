package p146j1;

import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f37516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f37517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f37518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f37519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f37520g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37522b;

    static {
        w wVar = new w(0L, 0L);
        f37516c = wVar;
        f37517d = new w(Long.MAX_VALUE, Long.MAX_VALUE);
        f37518e = new w(Long.MAX_VALUE, 0L);
        f37519f = new w(0L, Long.MAX_VALUE);
        f37520g = wVar;
    }

    public w(long j10, long j11) {
        C1774a.a(j10 >= 0);
        C1774a.a(j11 >= 0);
        this.f37521a = j10;
        this.f37522b = j11;
    }

    public long a(long j10, long j11, long j12) {
        long j13 = this.f37521a;
        if (j13 == 0 && this.f37522b == 0) {
            return j10;
        }
        long jF1 = S.F1(j10, j13, Long.MIN_VALUE);
        long jE = S.e(j10, this.f37522b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jF1 <= j11 && j11 <= jE;
        if (jF1 <= j12 && j12 <= jE) {
            z10 = true;
        }
        if (z11 && z10) {
            return Math.abs(j11 - j10) <= Math.abs(j12 - j10) ? j11 : j12;
        }
        if (z11) {
            return j11;
        }
        return z10 ? j12 : jF1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f37521a == wVar.f37521a && this.f37522b == wVar.f37522b;
    }

    public int hashCode() {
        return (((int) this.f37521a) * 31) + ((int) this.f37522b);
    }
}
