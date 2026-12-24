package p041c5;

/* JADX INFO: compiled from: RetryManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22599c;

    public d() {
        a();
    }

    public void a() {
        this.f22597a = false;
        this.f22598b = 4;
        c();
    }

    public void b() {
        this.f22599c++;
    }

    public void c() {
        this.f22599c = 0;
    }

    public void d(boolean z10) {
        this.f22597a = z10;
    }

    public boolean e() {
        return this.f22597a && this.f22599c < this.f22598b;
    }
}
