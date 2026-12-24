package p264r;

import android.hardware.camera2.CameraCharacteristics;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: CameraCharacteristicsBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class z implements B.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CameraCharacteristics f45436a;

    z(CameraCharacteristics cameraCharacteristics) {
        this.f45436a = cameraCharacteristics;
    }

    @Override // r.B.a
    public CameraCharacteristics a() {
        return this.f45436a;
    }

    @Override // r.B.a
    public <T> T b(CameraCharacteristics.Key<T> key) {
        return (T) this.f45436a.get(key);
    }

    @Override // r.B.a
    public Set<String> c() {
        return Collections.emptySet();
    }
}
