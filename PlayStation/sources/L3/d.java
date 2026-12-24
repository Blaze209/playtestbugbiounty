package L3;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5588b;

    public d(float f10, float f11) {
        this.f5587a = f10;
        this.f5588b = f11;
    }

    public boolean a(float f10, float f11) {
        return this.f5587a == f10 && this.f5588b == f11;
    }

    public float b() {
        return this.f5587a;
    }

    public float c() {
        return this.f5588b;
    }

    public void d(float f10, float f11) {
        this.f5587a = f10;
        this.f5588b = f11;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
