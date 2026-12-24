package p264r;

import android.hardware.camera2.CameraCharacteristics;
import java.util.Collections;
import java.util.Set;
import p354x.C3236g0;

/* JADX INFO: compiled from: CameraCharacteristicsApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class y extends z {
    y(CameraCharacteristics cameraCharacteristics) {
        super(cameraCharacteristics);
    }

    @Override // p264r.z, r.B.a
    public Set<String> c() {
        try {
            return this.f45436a.getPhysicalCameraIds();
        } catch (Exception e10) {
            C3236g0.d("CameraCharacteristicsImpl", "CameraCharacteristics.getPhysicalCameraIds throws an exception.", e10);
            return Collections.emptySet();
        }
    }
}
