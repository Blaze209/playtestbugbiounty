package S8;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f7964a = b();

    /* JADX INFO: compiled from: Platform.java */
    private static final class b implements l {
        private b() {
        }
    }

    static String a(String str) {
        if (c(str)) {
            return null;
        }
        return str;
    }

    private static l b() {
        return new b();
    }

    static boolean c(String str) {
        return str == null || str.isEmpty();
    }
}
