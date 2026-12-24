package p309u;

import A.T0;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;

/* JADX INFO: compiled from: CloseCameraBeforeCreateNewSession.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static boolean a(T0 t10) {
        return t10.a(LegacyCameraOutputConfigNullPointerQuirk.class) || t10.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
    }
}
