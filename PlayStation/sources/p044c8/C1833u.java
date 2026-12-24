package p044c8;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: c8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1833u extends Q implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Comparator f22738q;

    C1833u(Comparator comparator) {
        comparator.getClass();
        this.f22738q = comparator;
    }

    @Override // p044c8.Q, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f22738q.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1833u) {
            return this.f22738q.equals(((C1833u) obj).f22738q);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22738q.hashCode();
    }

    public final String toString() {
        return this.f22738q.toString();
    }
}
