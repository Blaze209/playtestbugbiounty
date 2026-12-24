package p264r;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import p354x.C3236g0;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class W implements U.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamConfigurationMap f45379a;

    /* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    W(StreamConfigurationMap streamConfigurationMap) {
        this.f45379a = streamConfigurationMap;
    }

    @Override // r.U.a
    public StreamConfigurationMap a() {
        return this.f45379a;
    }

    @Override // r.U.a
    public Size[] b(int i10) {
        return a.a(this.f45379a, i10);
    }

    @Override // r.U.a
    public int[] d() {
        try {
            return this.f45379a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            C3236g0.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }
}
