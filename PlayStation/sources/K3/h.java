package K3;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f4567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4568b;

    public void a(float f10) {
        float f11 = this.f4567a + f10;
        this.f4567a = f11;
        int i10 = this.f4568b + 1;
        this.f4568b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f4567a = f11 / 2.0f;
            this.f4568b = i10 / 2;
        }
    }
}
