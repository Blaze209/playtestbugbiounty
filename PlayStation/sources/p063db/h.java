package p063db;

/* JADX INFO: compiled from: WebSocketConfiguration.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<? extends m> f31143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f31144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f31145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f31147e;

    public h(Class<? extends m> cls, String str, String str2, int i10, j jVar) {
        this.f31144b = "";
        this.f31145c = "";
        this.f31143a = cls;
        if (str != null) {
            this.f31144b = str;
        }
        if (str2 != null) {
            this.f31145c = str2;
        }
        this.f31146d = i10;
        this.f31147e = jVar;
    }

    String a() {
        return this.f31144b;
    }

    j b() {
        return this.f31147e;
    }

    String c() {
        return this.f31145c;
    }

    int d() {
        return this.f31146d;
    }

    Class<? extends m> e() {
        return this.f31143a;
    }
}
