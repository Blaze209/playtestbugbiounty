package C;

import A.InterfaceC0628m0;
import android.media.CamcorderProfile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProxyCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class d {
    public static InterfaceC0628m0 a(CamcorderProfile camcorderProfile) {
        return InterfaceC0628m0.b.h(camcorderProfile.duration, camcorderProfile.fileFormat, b(camcorderProfile), c(camcorderProfile));
    }

    private static List<InterfaceC0628m0.a> b(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.audioCodec;
        arrayList.add(InterfaceC0628m0.a.a(i10, InterfaceC0628m0.e(i10), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, InterfaceC0628m0.f(camcorderProfile.audioCodec)));
        return arrayList;
    }

    private static List<InterfaceC0628m0.c> c(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.videoCodec;
        arrayList.add(InterfaceC0628m0.c.a(i10, InterfaceC0628m0.g(i10), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }
}
