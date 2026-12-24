package p249q;

import A.r;
import android.hardware.camera2.CaptureFailure;

/* JADX INFO: renamed from: q.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraCaptureFailure.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3079g extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureFailure f44385b;

    public C3079g(r.a aVar, CaptureFailure captureFailure) {
        super(aVar);
        this.f44385b = captureFailure;
    }

    @Override // A.r
    public Object a() {
        return this.f44385b;
    }
}
