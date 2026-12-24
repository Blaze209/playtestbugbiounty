package p264r;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* JADX INFO: loaded from: classes.dex */
class V extends W {
    V(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // r.U.a
    public Size[] c(int i10) {
        return this.f45379a.getOutputSizes(i10);
    }
}
