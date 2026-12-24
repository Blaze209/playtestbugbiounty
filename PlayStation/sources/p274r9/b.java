package p274r9;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f45763a;

    private b() {
    }

    public static b b() {
        if (f45763a == null) {
            f45763a = new b();
        }
        return f45763a;
    }

    @Override // p274r9.a
    public long a() {
        return System.currentTimeMillis();
    }
}
