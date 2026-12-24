package Vc;

/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10165b;

    protected y0(String name, boolean z10) {
        kotlin.jvm.internal.l.g(name, "name");
        this.f10164a = name;
        this.f10165b = z10;
    }

    public Integer a(y0 visibility) {
        kotlin.jvm.internal.l.g(visibility, "visibility");
        return x0.f10151a.a(this, visibility);
    }

    public String b() {
        return this.f10164a;
    }

    public final boolean c() {
        return this.f10165b;
    }

    public final String toString() {
        return b();
    }

    public y0 d() {
        return this;
    }
}
