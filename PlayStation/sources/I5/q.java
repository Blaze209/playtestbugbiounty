package I5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultEncodedMemoryCacheParamsSupplier.java */
/* JADX INFO: loaded from: classes2.dex */
public class q implements L4.n<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f3759a = TimeUnit.MINUTES.toMillis(5);

    private int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 1048576;
        }
        return iMin < 33554432 ? 2097152 : 4194304;
    }

    @Override // L4.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public y get() {
        int iB = b();
        return new y(iB, Integer.MAX_VALUE, iB, Integer.MAX_VALUE, iB / 8, f3759a);
    }
}
