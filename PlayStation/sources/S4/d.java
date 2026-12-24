package S4;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f7923a = new d();

    private d() {
    }

    public static d a() {
        return f7923a;
    }

    @Override // S4.a
    public long now() {
        return System.currentTimeMillis();
    }
}
