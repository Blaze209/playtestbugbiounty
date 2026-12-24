package p044c8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f22638q;

    M0(long j10) {
        this.f22638q = j10;
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f(this.f22638q >= 0 ? (byte) 0 : (byte) 32);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        R0 r10 = (R0) obj;
        if (b() != r10.b()) {
            return b() - r10.b();
        }
        long jAbs = Math.abs(this.f22638q);
        long jAbs2 = Math.abs(((M0) r10).f22638q);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && M0.class == obj.getClass() && this.f22638q == ((M0) obj).f22638q;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(b()), Long.valueOf(this.f22638q)});
    }

    public final long p() {
        return this.f22638q;
    }

    public final String toString() {
        return Long.toString(this.f22638q);
    }
}
