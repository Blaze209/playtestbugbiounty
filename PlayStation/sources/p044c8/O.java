package p044c8;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class O extends Q implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final O f22641q = new O();

    private O() {
    }

    @Override // p044c8.Q
    public final Q a() {
        return V.f22663q;
    }

    @Override // p044c8.Q, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
