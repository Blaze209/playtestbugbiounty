package p044c8;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class W extends Q implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Q f22665q;

    W(Q q10) {
        this.f22665q = q10;
    }

    @Override // p044c8.Q
    public final Q a() {
        return this.f22665q;
    }

    @Override // p044c8.Q, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f22665q.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W) {
            return this.f22665q.equals(((W) obj).f22665q);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f22665q.hashCode();
    }

    public final String toString() {
        return this.f22665q.toString().concat(".reverse()");
    }
}
