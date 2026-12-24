package D3;

import android.annotation.SuppressLint;
import android.graphics.PointF;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f1556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f1557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f1558c;

    public a() {
        this.f1556a = new PointF();
        this.f1557b = new PointF();
        this.f1558c = new PointF();
    }

    public PointF a() {
        return this.f1556a;
    }

    public PointF b() {
        return this.f1557b;
    }

    public PointF c() {
        return this.f1558c;
    }

    public void d(float f10, float f11) {
        this.f1556a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f1557b.set(f10, f11);
    }

    public void f(float f10, float f11) {
        this.f1558c.set(f10, f11);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f1558c.x), Float.valueOf(this.f1558c.y), Float.valueOf(this.f1556a.x), Float.valueOf(this.f1556a.y), Float.valueOf(this.f1557b.x), Float.valueOf(this.f1557b.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f1556a = pointF;
        this.f1557b = pointF2;
        this.f1558c = pointF3;
    }
}
