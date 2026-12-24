package Sa;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: PrefetcherErrorHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference<String> f7989a = new AtomicReference<>();

    public static void a() {
        f7989a.set(null);
    }

    public static String b() {
        return f7989a.get();
    }

    public static void c(String str) {
        f7989a.set(str);
    }
}
