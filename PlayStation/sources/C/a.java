package C;

import A.InterfaceC0628m0;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import p354x.C3236g0;

/* JADX INFO: compiled from: EncoderProfilesProxyCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static InterfaceC0628m0 a(CamcorderProfile camcorderProfile) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            C3236g0.l("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i10 + "instead. CamcorderProfile is deprecated on API 31.");
        }
        return d.a(camcorderProfile);
    }

    public static InterfaceC0628m0 b(EncoderProfiles encoderProfiles) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return c.a(encoderProfiles);
        }
        if (i10 >= 31) {
            return b.a(encoderProfiles);
        }
        throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i10 + ". Version 31 or higher required.");
    }
}
