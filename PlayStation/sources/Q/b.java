package Q;

/* JADX INFO: compiled from: ClientVersion.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f7450b = new b("1.4.0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f7451a;

    public b(String str) {
        this.f7451a = e.m(str);
    }

    public static b a() {
        return f7450b;
    }

    public static boolean c(e eVar) {
        return a().f7451a.b(eVar.j(), eVar.k()) >= 0;
    }

    public e b() {
        return this.f7451a;
    }

    public String d() {
        return this.f7451a.toString();
    }
}
