package T8;

/* JADX INFO: renamed from: T8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectPreconditions.java */
/* JADX INFO: loaded from: classes2.dex */
final class C1080k {
    static void a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    static int b(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i10);
    }

    static void c(boolean z10) {
        S8.n.q(z10, "no calls to next() since the last call to remove()");
    }
}
