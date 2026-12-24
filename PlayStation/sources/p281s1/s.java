package p281s1;

import Z0.C1276u;
import android.media.MediaCodecInfo;
import java.util.List;
import p037c1.S;

/* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f46007a;

    /* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
    private static final class a {
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            p.a();
            int iB = b(supportedPerformancePoints, o.a(i10, i11, (int) d10));
            if (iB == 1 && s.f46007a == null) {
                Boolean unused = s.f46007a = Boolean.valueOf(c());
                if (s.f46007a.booleanValue()) {
                    return 0;
                }
            }
            return iB;
        }

        private static int b(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (q.a(list.get(i10)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            List supportedPerformancePoints;
            if (S.f22447a >= 35) {
                return false;
            }
            try {
                C1276u c1276uK = new C1276u.b().o0("video/avc").K();
                if (c1276uK.f12337n != null) {
                    List<m> listV = F.v(w.f46087a, c1276uK, false, false);
                    for (int i10 = 0; i10 < listV.size(); i10++) {
                        if (listV.get(i10).f45999d != null && listV.get(i10).f45999d.getVideoCapabilities() != null && (supportedPerformancePoints = listV.get(i10).f45999d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            p.a();
                            return b(supportedPerformancePoints, o.a(1280, 720, 60)) == 1;
                        }
                    }
                }
            } catch (F.c unused) {
            }
            return true;
        }
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (S.f22447a < 29) {
            return 0;
        }
        Boolean bool = f46007a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
