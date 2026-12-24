package G1;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f2727c = new K(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2729b;

    public K(long j10, long j11) {
        this.f2728a = j10;
        this.f2729b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || K.class != obj.getClass()) {
            return false;
        }
        K k10 = (K) obj;
        return this.f2728a == k10.f2728a && this.f2729b == k10.f2729b;
    }

    public int hashCode() {
        return (((int) this.f2728a) * 31) + ((int) this.f2729b);
    }

    public String toString() {
        return "[timeUs=" + this.f2728a + ", position=" + this.f2729b + "]";
    }
}
