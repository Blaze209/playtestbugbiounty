package p281s1;

import Z0.C1266j;
import Z0.C1276u;
import Z0.I;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p146j1.c;

/* JADX INFO: compiled from: MediaCodecInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f45999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f46000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f46001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f46002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f46003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f46004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f46005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f46006k;

    m(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f45996a = (String) C1774a.f(str);
        this.f45997b = str2;
        this.f45998c = str3;
        this.f45999d = codecCapabilities;
        this.f46003h = z10;
        this.f46004i = z11;
        this.f46005j = z12;
        this.f46000e = z13;
        this.f46001f = z14;
        this.f46002g = z15;
        this.f46006k = I.s(str2);
    }

    private static boolean A(String str, int i10) {
        if ("video/hevc".equals(str) && 2 == i10) {
            String str2 = S.f22448b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean B(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(S.f22448b)) ? false : true;
    }

    public static m C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new m(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z14 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((S.f22447a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        r.i("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + "]");
        return i11;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(S.n(i10, widthAlignment) * widthAlignment, S.n(i11, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointC = c(videoCapabilities, i10, i11);
        int i12 = pointC.x;
        int i13 = pointC.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i10 = 1024;
        } else if (iIntValue >= 120000000) {
            i10 = 512;
        } else if (iIntValue >= 60000000) {
            i10 = 256;
        } else if (iIntValue >= 30000000) {
            i10 = 128;
        } else if (iIntValue >= 18000000) {
            i10 = 64;
        } else if (iIntValue >= 12000000) {
            i10 = 32;
        } else if (iIntValue >= 7200000) {
            i10 = 16;
        } else if (iIntValue >= 3600000) {
            i10 = 8;
        } else if (iIntValue >= 1800000) {
            i10 = 4;
        } else {
            i10 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean k(C1276u c1276u, boolean z10) {
        Pair<Integer, Integer> pairR = F.r(c1276u);
        if (pairR == null) {
            return true;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        int iIntValue2 = ((Integer) pairR.second).intValue();
        if ("video/dolby-vision".equals(c1276u.f12337n)) {
            if (!"video/avc".equals(this.f45997b)) {
                iIntValue = "video/hevc".equals(this.f45997b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f46006k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (S.f22447a <= 23 && "video/x-vnd.on2.vp9".equals(this.f45997b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f45999d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z10) && !A(this.f45997b, iIntValue))) {
                return true;
            }
        }
        w("codec.profileLevel, " + c1276u.f12333j + ", " + this.f45998c);
        return false;
    }

    private boolean o(C1276u c1276u) {
        return this.f45997b.equals(c1276u.f12337n) || this.f45997b.equals(F.m(c1276u));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return S.f22447a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return S.f22447a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        r.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f45996a + ", " + this.f45997b + "] [" + S.f22451e + "]");
    }

    private void w(String str) {
        r.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f45996a + ", " + this.f45997b + "] [" + S.f22451e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return S.f22450d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (S.f22447a <= 22) {
            String str2 = S.f22450d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    public Point b(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45999d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i10, i11);
    }

    public c e(C1276u c1276u, C1276u c1276u2) {
        int i10 = !S.f(c1276u.f12337n, c1276u2.f12337n) ? 8 : 0;
        if (this.f46006k) {
            if (c1276u.f12346w != c1276u2.f12346w) {
                i10 |= 1024;
            }
            if (!this.f46000e && (c1276u.f12343t != c1276u2.f12343t || c1276u.f12344u != c1276u2.f12344u)) {
                i10 |= 512;
            }
            if ((!C1266j.i(c1276u.f12312A) || !C1266j.i(c1276u2.f12312A)) && !S.f(c1276u.f12312A, c1276u2.f12312A)) {
                i10 |= 2048;
            }
            if (y(this.f45996a) && !c1276u.g(c1276u2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new c(this.f45996a, c1276u, c1276u2, c1276u.g(c1276u2) ? 3 : 2, 0);
            }
        } else {
            if (c1276u.f12313B != c1276u2.f12313B) {
                i10 |= 4096;
            }
            if (c1276u.f12314C != c1276u2.f12314C) {
                i10 |= 8192;
            }
            if (c1276u.f12315D != c1276u2.f12315D) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f45997b)) {
                Pair<Integer, Integer> pairR = F.r(c1276u);
                Pair<Integer, Integer> pairR2 = F.r(c1276u2);
                if (pairR != null && pairR2 != null) {
                    int iIntValue = ((Integer) pairR.first).intValue();
                    int iIntValue2 = ((Integer) pairR2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new c(this.f45996a, c1276u, c1276u2, 3, 0);
                    }
                }
            }
            if (!c1276u.g(c1276u2)) {
                i10 |= 32;
            }
            if (x(this.f45997b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new c(this.f45996a, c1276u, c1276u2, 1, 0);
            }
        }
        return new c(this.f45996a, c1276u, c1276u2, 0, i10);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45999d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45999d;
        if (codecCapabilities == null) {
            w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("channelCount.aCaps");
            return false;
        }
        if (a(this.f45996a, this.f45997b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        w("channelCount.support, " + i10);
        return false;
    }

    public boolean j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45999d;
        if (codecCapabilities == null) {
            w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        w("sampleRate.support, " + i10);
        return false;
    }

    public boolean l(C1276u c1276u) {
        return o(c1276u) && k(c1276u, false);
    }

    public boolean m(C1276u c1276u) {
        int i10;
        if (!o(c1276u) || !k(c1276u, true)) {
            return false;
        }
        if (!this.f46006k) {
            if (S.f22447a >= 21) {
                int i11 = c1276u.f12314C;
                if (i11 != -1 && !j(i11)) {
                    return false;
                }
                int i12 = c1276u.f12313B;
                if (i12 != -1 && !i(i12)) {
                    return false;
                }
            }
            return true;
        }
        int i13 = c1276u.f12343t;
        if (i13 <= 0 || (i10 = c1276u.f12344u) <= 0) {
            return true;
        }
        if (S.f22447a >= 21) {
            return u(i13, i10, c1276u.f12345v);
        }
        boolean z10 = i13 * i10 <= F.P();
        if (!z10) {
            w("legacyFrameSize, " + c1276u.f12343t + "x" + c1276u.f12344u);
        }
        return z10;
    }

    public boolean n() {
        if (S.f22447a >= 29 && "video/x-vnd.on2.vp9".equals(this.f45997b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(C1276u c1276u) {
        if (this.f46006k) {
            return this.f46000e;
        }
        Pair<Integer, Integer> pairR = F.r(c1276u);
        return pairR != null && ((Integer) pairR.first).intValue() == 42;
    }

    public String toString() {
        return this.f45996a;
    }

    public boolean u(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45999d;
        if (codecCapabilities == null) {
            w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            w("sizeAndRate.vCaps");
            return false;
        }
        if (S.f22447a >= 29) {
            int iC = s.c(videoCapabilities, i10, i11, d10);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                w("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !B(this.f45996a) || !d(videoCapabilities, i11, i10, d10)) {
                w("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            v("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }
}
