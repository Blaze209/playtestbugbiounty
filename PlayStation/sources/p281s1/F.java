package p281s1;

import T8.AbstractC1093y;
import Z0.C1266j;
import Z0.C1276u;
import Z0.I;
import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: MediaCodecUtil.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f45924a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<b, List<m>> f45925b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f45926c = -1;

    /* JADX INFO: compiled from: MediaCodecUtil.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f45927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f45928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f45929c;

        public b(String str, boolean z10, boolean z11) {
            this.f45927a = str;
            this.f45928b = z10;
            this.f45929c = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f45927a, bVar.f45927a) && this.f45928b == bVar.f45928b && this.f45929c == bVar.f45929c;
        }

        public int hashCode() {
            return ((((this.f45927a.hashCode() + 31) * 31) + (this.f45928b ? 1231 : 1237)) * 31) + (this.f45929c ? 1231 : 1237);
        }
    }

    /* JADX INFO: compiled from: MediaCodecUtil.java */
    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: compiled from: MediaCodecUtil.java */
    private interface d {
        MediaCodecInfo a(int i10);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    /* JADX INFO: compiled from: MediaCodecUtil.java */
    private static final class e implements d {
        private e() {
        }

        @Override // s1.F.d
        public MediaCodecInfo a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // s1.F.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // s1.F.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // s1.F.d
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // s1.F.d
        public boolean e() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MediaCodecUtil.java */
    private static final class f implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f45931b;

        public f(boolean z10, boolean z11) {
            this.f45930a = (z10 || z11) ? 1 : 0;
        }

        private void f() {
            if (this.f45931b == null) {
                this.f45931b = new MediaCodecList(this.f45930a).getCodecInfos();
            }
        }

        @Override // s1.F.d
        public MediaCodecInfo a(int i10) {
            f();
            return this.f45931b[i10];
        }

        @Override // s1.F.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // s1.F.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // s1.F.d
        public int d() {
            f();
            return this.f45931b.length;
        }

        @Override // s1.F.d
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaCodecUtil.java */
    interface g<T> {
        int a(T t10);
    }

    private static Pair<Integer, Integer> A(String str, String[] strArr) {
        if (strArr.length < 3) {
            r.i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iT = T(i10);
            if (iT == -1) {
                r.i("MediaCodecUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iS = S(i11);
            if (iS != -1) {
                return new Pair<>(Integer.valueOf(iT), Integer.valueOf(iS));
            }
            r.i("MediaCodecUtil", "Unknown VP9 level: " + i11);
            return null;
        } catch (NumberFormatException unused) {
            r.i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    private static Integer B(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean C(MediaCodecInfo mediaCodecInfo) {
        return S.f22447a >= 29 && D(mediaCodecInfo);
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = S.f22447a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(S.f22449c))) {
            String str3 = S.f22448b;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i10 == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(S.f22449c)) {
            String str4 = S.f22448b;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i10 == 19 && S.f22448b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo, String str) {
        return S.f22447a >= 29 ? G(mediaCodecInfo) : !H(mediaCodecInfo, str);
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo, String str) {
        if (S.f22447a >= 29) {
            return I(mediaCodecInfo);
        }
        if (I.o(str)) {
            return true;
        }
        String strE = S8.b.e(mediaCodecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        if (strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) {
            return true;
        }
        return (strE.startsWith("omx.") || strE.startsWith("c2.")) ? false : true;
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean J(MediaCodecInfo mediaCodecInfo) {
        if (S.f22447a >= 29) {
            return K(mediaCodecInfo);
        }
        String strE = S8.b.e(mediaCodecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    private static boolean K(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int L(m mVar) {
        String str = mVar.f45996a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (S.f22447a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int M(m mVar) {
        return mVar.f45996a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int N(C1276u c1276u, m mVar) {
        return mVar.l(c1276u) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int O(g gVar, Object obj, Object obj2) {
        return gVar.a(obj2) - gVar.a(obj);
    }

    public static int P() {
        if (f45926c == -1) {
            int iMax = 0;
            m mVarS = s("video/avc", false, false);
            if (mVarS != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = mVarS.g();
                int length = codecProfileLevelArrG.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrG[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, S.f22447a >= 21 ? 345600 : 172800);
            }
            f45926c = iMax;
        }
        return f45926c;
    }

    private static int Q(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                                        return 5;
                                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    private static <T> void R(List<T> list, final g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: s1.D
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return F.O(gVar, obj, obj2);
            }
        });
    }

    private static int S(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return 128;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int T(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    private static void e(String str, List<m> list) {
        if ("audio/raw".equals(str)) {
            if (S.f22447a < 26 && S.f22448b.equals("R9") && list.size() == 1 && list.get(0).f45996a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(m.C("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            R(list, new g() { // from class: s1.B
                @Override // s1.F.g
                public final int a(Object obj) {
                    return F.L((m) obj);
                }
            });
        }
        int i10 = S.f22447a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = list.get(0).f45996a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                R(list, new g() { // from class: s1.C
                    @Override // s1.F.g
                    public final int a(Object obj) {
                        return F.M((m) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f45996a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int f(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 32;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 64;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 128;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 256;
            case 9:
                return 512;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 1024;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 2048;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int i10) {
        switch (i10) {
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 1;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 4;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 16:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    private static int i(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    private static Integer j(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    private static Integer k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static Pair<Integer, Integer> l(String str, String[] strArr) {
        int iQ;
        if (strArr.length != 3) {
            r.i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(I.h(Integer.parseInt(strArr[1], 16))) && (iQ = Q(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iQ), 0);
            }
        } catch (NumberFormatException unused) {
            r.i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static String m(C1276u c1276u) {
        Pair<Integer, Integer> pairR;
        if ("audio/eac3-joc".equals(c1276u.f12337n)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(c1276u.f12337n) || (pairR = r(c1276u)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static List<m> n(w wVar, C1276u c1276u, boolean z10, boolean z11) {
        String strM = m(c1276u);
        return strM == null ? AbstractC1093y.z() : wVar.a(strM, z10, z11);
    }

    private static Pair<Integer, Integer> o(String str, String[] strArr, C1266j c1266j) {
        int i10;
        if (strArr.length < 4) {
            r.i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                r.i("MediaCodecUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                r.i("MediaCodecUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (c1266j == null || !(c1266j.f12233d != null || (i10 = c1266j.f12232c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iF = f(i13);
            if (iF != -1) {
                return new Pair<>(Integer.valueOf(i11), Integer.valueOf(iF));
            }
            r.i("MediaCodecUtil", "Unknown AV1 level: " + i13);
            return null;
        } catch (NumberFormatException unused) {
            r.i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> p(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            r.i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    r.i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int i13 = i(i11);
            if (i13 == -1) {
                r.i("MediaCodecUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iG = g(i10);
            if (iG != -1) {
                return new Pair<>(Integer.valueOf(i13), Integer.valueOf(iG));
            }
            r.i("MediaCodecUtil", "Unknown AVC level: " + i10);
            return null;
        } catch (NumberFormatException unused) {
            r.i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    private static String q(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static Pair<Integer, Integer> r(C1276u c1276u) {
        byte b10 = 0;
        String str = c1276u.f12333j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c1276u.f12337n)) {
            return y(c1276u.f12333j, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b10 = -1;
                }
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return o(c1276u.f12333j, strArrSplit, c1276u.f12312A);
            case 1:
            case 2:
                return p(c1276u.f12333j, strArrSplit);
            case 3:
            case 4:
                return z(c1276u.f12333j, strArrSplit, c1276u.f12312A);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return l(c1276u.f12333j, strArrSplit);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return A(c1276u.f12333j, strArrSplit);
            default:
                return null;
        }
    }

    public static m s(String str, boolean z10, boolean z11) {
        List<m> listT = t(str, z10, z11);
        if (listT.isEmpty()) {
            return null;
        }
        return listT.get(0);
    }

    public static synchronized List<m> t(String str, boolean z10, boolean z11) {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<m>> map = f45925b;
            List<m> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i10 = S.f22447a;
            ArrayList<m> arrayListU = u(bVar, i10 >= 21 ? new f(z10, z11) : new e());
            if (z10 && arrayListU.isEmpty() && 21 <= i10 && i10 <= 23) {
                arrayListU = u(bVar, new e());
                if (!arrayListU.isEmpty()) {
                    r.i("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListU.get(0).f45996a);
                }
            }
            e(str, arrayListU);
            AbstractC1093y abstractC1093yV = AbstractC1093y.v(arrayListU);
            map.put(bVar, abstractC1093yV);
            return abstractC1093yV;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[Catch: Exception -> 0x012e, TRY_ENTER, TryCatch #1 {Exception -> 0x012e, blocks: (B:3:0x0008, B:5:0x001b, B:61:0x0124, B:8:0x002d, B:11:0x0038, B:55:0x00fd, B:58:0x0105, B:60:0x010b, B:64:0x0130, B:65:0x0153), top: B:71:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static ArrayList<m> u(b bVar, d dVar) throws c {
        String strQ;
        String str;
        int i10;
        boolean z10;
        int i11;
        b bVar2 = bVar;
        try {
            ArrayList<m> arrayList = new ArrayList<>();
            String str2 = bVar2.f45927a;
            int iD = dVar.d();
            boolean zE = dVar.e();
            int i12 = 0;
            while (i12 < iD) {
                MediaCodecInfo mediaCodecInfoA = dVar.a(i12);
                if (C(mediaCodecInfoA)) {
                    i10 = i12;
                    z10 = zE;
                    i11 = iD;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (E(mediaCodecInfoA, name, zE, str2) && (strQ = q(mediaCodecInfoA, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strQ);
                            boolean zB = dVar.b("tunneled-playback", strQ, capabilitiesForType);
                            boolean zC = dVar.c("tunneled-playback", strQ, capabilitiesForType);
                            boolean z11 = bVar2.f45929c;
                            if ((z11 || !zC) && (!z11 || zB)) {
                                boolean zB2 = dVar.b("secure-playback", strQ, capabilitiesForType);
                                boolean zC2 = dVar.c("secure-playback", strQ, capabilitiesForType);
                                boolean z12 = bVar2.f45928b;
                                if ((z12 || !zC2) && (!z12 || zB2)) {
                                    boolean zF = F(mediaCodecInfoA, str2);
                                    boolean zH = H(mediaCodecInfoA, str2);
                                    boolean zJ = J(mediaCodecInfoA);
                                    if (zE && bVar2.f45928b == zB2) {
                                        i10 = i12;
                                        z10 = zE;
                                        i11 = iD;
                                        arrayList.add(m.C(name, str2, strQ, capabilitiesForType, zF, zH, zJ, false, false));
                                    } else {
                                        if (!zE) {
                                            try {
                                                if (!bVar2.f45928b) {
                                                    i10 = i12;
                                                    z10 = zE;
                                                    i11 = iD;
                                                    try {
                                                        arrayList.add(m.C(name, str2, strQ, capabilitiesForType, zF, zH, zJ, false, false));
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        str = name;
                                                        if (S.f22447a <= 23) {
                                                        }
                                                        r.d("MediaCodecUtil", "Failed to query codec " + str + " (" + strQ + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                i10 = i12;
                                                z10 = zE;
                                                i11 = iD;
                                                str = name;
                                                if (S.f22447a <= 23 || arrayList.isEmpty()) {
                                                    r.d("MediaCodecUtil", "Failed to query codec " + str + " (" + strQ + ")");
                                                    throw e;
                                                }
                                                r.d("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                i12 = i10 + 1;
                                                bVar2 = bVar;
                                                iD = i11;
                                                zE = z10;
                                            }
                                        }
                                        strQ = strQ;
                                        i10 = i12;
                                        z10 = zE;
                                        i11 = iD;
                                        if (!z10 && zB2) {
                                            StringBuilder sb2 = new StringBuilder();
                                            try {
                                                sb2.append(name);
                                                sb2.append(".secure");
                                                str = name;
                                                try {
                                                    arrayList.add(m.C(sb2.toString(), str2, strQ, capabilitiesForType, zF, zH, zJ, false, true));
                                                    return arrayList;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    if (S.f22447a <= 23) {
                                                    }
                                                    r.d("MediaCodecUtil", "Failed to query codec " + str + " (" + strQ + ")");
                                                    throw e;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                str = name;
                                            }
                                        }
                                    }
                                } else {
                                    i10 = i12;
                                    z10 = zE;
                                    i11 = iD;
                                }
                            } else {
                                i10 = i12;
                                z10 = zE;
                                i11 = iD;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            strQ = strQ;
                            str = name;
                            i10 = i12;
                            z10 = zE;
                            i11 = iD;
                        }
                    } else {
                        i10 = i12;
                        z10 = zE;
                        i11 = iD;
                    }
                }
                i12 = i10 + 1;
                bVar2 = bVar;
                iD = i11;
                zE = z10;
            }
            return arrayList;
        } catch (Exception e15) {
            throw new c(e15);
        }
    }

    public static List<m> v(w wVar, C1276u c1276u, boolean z10, boolean z11) {
        List<m> listA = wVar.a(c1276u.f12337n, z10, z11);
        return AbstractC1093y.s().j(listA).j(n(wVar, c1276u, z10, z11)).k();
    }

    public static List<m> w(List<m> list, final C1276u c1276u) {
        ArrayList arrayList = new ArrayList(list);
        R(arrayList, new g() { // from class: s1.E
            @Override // s1.F.g
            public final int a(Object obj) {
                return F.N(c1276u, (m) obj);
            }
        });
        return arrayList;
    }

    public static m x() {
        return s("audio/raw", false, false);
    }

    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        if (strArr.length < 3) {
            r.i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f45924a.matcher(strArr[1]);
        if (!matcher.matches()) {
            r.i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numK = k(strGroup);
        if (numK == null) {
            r.i("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numJ = j(str2);
        if (numJ != null) {
            return new Pair<>(numK, numJ);
        }
        r.i("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> z(String str, String[] strArr, C1266j c1266j) {
        if (strArr.length < 4) {
            r.i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f45924a.matcher(strArr[1]);
        if (!matcher.matches()) {
            r.i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                r.i("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i10 = (c1266j == null || c1266j.f12232c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair<>(Integer.valueOf(i10), numB);
        }
        r.i("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
