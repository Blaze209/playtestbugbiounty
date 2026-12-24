package p354x;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: renamed from: x.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3244k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rational f48608a;

    public AbstractC3244k0() {
        this(null);
    }

    public static float d() {
        return 0.15f;
    }

    protected abstract PointF a(float f10, float f11);

    public final C3242j0 b(float f10, float f11) {
        return c(f10, f11, d());
    }

    public final C3242j0 c(float f10, float f11, float f12) {
        PointF pointFA = a(f10, f11);
        return new C3242j0(pointFA.x, pointFA.y, f12, this.f48608a);
    }

    protected void e(Rational rational) {
        this.f48608a = rational;
    }

    public AbstractC3244k0(Rational rational) {
        this.f48608a = rational;
    }
}
