package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p264r.B;
import p264r.U;
import p354x.C3236g0;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f15032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Size> f15033b = null;

    public CamcorderProfileResolutionQuirk(B b10) {
        this.f15032a = b10.d();
    }

    static boolean h(B b10) {
        Integer num = (Integer) b10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public List<Size> g() {
        if (this.f15033b == null) {
            Size[] sizeArrC = this.f15032a.c(34);
            this.f15033b = sizeArrC != null ? Arrays.asList((Size[]) sizeArrC.clone()) : Collections.emptyList();
            C3236g0.a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f15033b);
        }
        return new ArrayList(this.f15033b);
    }
}
