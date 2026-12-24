package Db;

/* JADX INFO: compiled from: FeatureFlag.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1645a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1646b = false;

    public static boolean a() {
        return f1646b;
    }

    public static boolean b() {
        return f1645a;
    }

    public static void c(boolean z10) {
        f1646b = z10;
    }

    public static void d(boolean z10) {
        f1645a = z10;
    }
}
