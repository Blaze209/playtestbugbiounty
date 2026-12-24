package androidx.camera.extensions.internal.compat.quirk;

import A.P0;
import A.Q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceQuirksLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    static List<P0> a(Q0 q10) {
        ArrayList arrayList = new ArrayList();
        if (q10.a(ExtensionDisabledQuirk.class, ExtensionDisabledQuirk.k())) {
            arrayList.add(new ExtensionDisabledQuirk());
        }
        if (q10.a(CrashWhenOnDisableTooSoon.class, CrashWhenOnDisableTooSoon.g())) {
            arrayList.add(new CrashWhenOnDisableTooSoon());
        }
        if (q10.a(GetAvailableKeysNeedsOnInit.class, GetAvailableKeysNeedsOnInit.g())) {
            arrayList.add(new GetAvailableKeysNeedsOnInit());
        }
        if (q10.a(CaptureOutputSurfaceOccupiedQuirk.class, CaptureOutputSurfaceOccupiedQuirk.g())) {
            arrayList.add(new CaptureOutputSurfaceOccupiedQuirk());
        }
        return arrayList;
    }
}
