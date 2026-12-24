package p354x;

import android.graphics.PointF;

/* JADX INFO: compiled from: SurfaceOrientedMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class x0 extends AbstractC3244k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f48679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f48680c;

    public x0(float f10, float f11) {
        this.f48679b = f10;
        this.f48680c = f11;
    }

    @Override // p354x.AbstractC3244k0
    protected PointF a(float f10, float f11) {
        return new PointF(f10 / this.f48679b, f11 / this.f48680c);
    }
}
