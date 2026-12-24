package p309u;

import A.T0;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;

/* JADX INFO: renamed from: u.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoFlashAEModeDisabler.java */
/* JADX INFO: loaded from: classes.dex */
public class C3196a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f46886b;

    public C3196a(T0 t10) {
        this.f46885a = t10.a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f46886b = b.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int a(int i10) {
        if ((this.f46885a || this.f46886b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
