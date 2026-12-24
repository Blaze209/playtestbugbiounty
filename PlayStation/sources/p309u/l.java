package p309u;

import A.T0;
import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import p354x.C3242j0;

/* JADX INFO: compiled from: MeteringRegionCorrection.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T0 f46895a;

    public l(T0 t10) {
        this.f46895a = t10;
    }

    public PointF a(C3242j0 c3242j0, int i10) {
        return (i10 == 1 && this.f46895a.a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - c3242j0.c(), c3242j0.d()) : new PointF(c3242j0.c(), c3242j0.d());
    }
}
