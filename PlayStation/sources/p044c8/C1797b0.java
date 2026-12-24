package p044c8;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: renamed from: c8.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1797b0 {
    public static boolean a(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = O.f22641q;
            }
        } else {
            if (!(iterable instanceof Z)) {
                return false;
            }
            comparator2 = ((Z) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
