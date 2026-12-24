package T8;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class S {
    static <T> T[] a(Object[] objArr, int i10, int i11, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i10, i11, tArr.getClass());
    }

    static <T> T[] b(T[] tArr, int i10) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    static <K, V> Map<K, V> c(int i10) {
        return C1082m.x(i10);
    }

    static <K, V> Map<K, V> d() {
        return C1082m.s();
    }
}
