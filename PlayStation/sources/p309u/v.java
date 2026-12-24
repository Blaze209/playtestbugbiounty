package p309u;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StillCaptureFlow.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46912a;

    public v() {
        this.f46912a = ((StillCaptureFlashStopRepeatingQuirk) b.b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    public boolean a(List<CaptureRequest> list, boolean z10) {
        if (this.f46912a && z10) {
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next().get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
