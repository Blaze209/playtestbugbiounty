package p279s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
class l extends p {
    l(Object obj) {
        super(obj);
    }

    @Override // p279s.p, s.k.a
    public Surface a() {
        return ((OutputConfiguration) i()).getSurface();
    }

    @Override // p279s.p, s.k.a
    public Object i() {
        throw null;
    }
}
