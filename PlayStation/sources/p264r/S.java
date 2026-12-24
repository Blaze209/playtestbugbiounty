package p264r;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* JADX INFO: compiled from: CameraManagerCompatApi30Impl.java */
/* JADX INFO: loaded from: classes.dex */
class S extends Q {
    S(Context context) {
        super(context);
    }

    @Override // p264r.T, r.O.b
    public Set<Set<String>> e() throws C3151g {
        try {
            return this.f45370a.getConcurrentCameraIds();
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }
}
