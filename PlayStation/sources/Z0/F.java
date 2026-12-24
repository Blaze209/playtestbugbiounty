package Z0;

import java.util.HashSet;

/* JADX INFO: compiled from: MediaLibraryInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f11812a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f11813b = "media3.common";

    public static synchronized void a(String str) {
        if (f11812a.add(str)) {
            f11813b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f11813b;
    }
}
