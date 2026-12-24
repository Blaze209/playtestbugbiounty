package p044c8;

import java.util.Comparator;

/* JADX INFO: renamed from: c8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1823o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f22730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Comparator f22731b;

    static {
        Comparator comparator;
        String strConcat = C1823o0.class.getName().concat("$UnsafeComparator");
        f22730a = strConcat;
        try {
            Object[] enumConstants = Class.forName(strConcat).getEnumConstants();
            enumConstants.getClass();
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = EnumC1821n0.INSTANCE;
        }
        f22731b = comparator;
    }

    C1823o0() {
    }
}
