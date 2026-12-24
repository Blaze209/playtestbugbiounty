package D;

import A.EnumC0650y;
import android.os.Build;
import android.util.Pair;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p354x.C3236g0;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f1471c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k[] f1472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k[] f1473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final k[] f1474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final k[] f1475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final k[] f1476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k[][] f1477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashSet<String> f1478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1479k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Map<String, h>> f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteOrder f1481b;

    /* JADX INFO: compiled from: ExifData.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1482a;

        static {
            int[] iArr = new int[EnumC0650y.values().length];
            f1482a = iArr;
            try {
                iArr[EnumC0650y.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1482a[EnumC0650y.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1482a[EnumC0650y.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f1483c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f1484d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f1485e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final List<HashMap<String, k>> f1486f = Collections.list(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Map<String, h>> f1487a = Collections.list(new C0024b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteOrder f1488b;

        /* JADX INFO: compiled from: ExifData.java */
        class a implements Enumeration<HashMap<String, k>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1489a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, k> nextElement() {
                HashMap<String, k> map = new HashMap<>();
                for (k kVar : i.f1477i[this.f1489a]) {
                    map.put(kVar.f1505b, kVar);
                }
                this.f1489a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f1489a < i.f1477i.length;
            }
        }

        /* JADX INFO: renamed from: D.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExifData.java */
        class C0024b implements Enumeration<Map<String, h>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1490a = 0;

            C0024b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, h> nextElement() {
                this.f1490a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f1490a < i.f1477i.length;
            }
        }

        /* JADX INFO: compiled from: ExifData.java */
        class c implements Enumeration<Map<String, h>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Enumeration<Map<String, h>> f1492a;

            c() {
                this.f1492a = Collections.enumeration(b.this.f1487a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, h> nextElement() {
                return new HashMap(this.f1492a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f1492a.hasMoreElements();
            }
        }

        b(ByteOrder byteOrder) {
            this.f1488b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairB = b(strArrSplit[0]);
                if (((Integer) pairB.first).intValue() == 2) {
                    return pairB;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairB2 = b(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairB2.first).equals(pairB.first) || ((Integer) pairB2.second).equals(pairB.first)) ? ((Integer) pairB.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairB.second).intValue() == -1 || !(((Integer) pairB2.first).equals(pairB.second) || ((Integer) pairB2.second).equals(pairB.second))) ? -1 : ((Integer) pairB.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairB;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > 65535) {
                            return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        private void d(String str, String str2, List<Map<String, h>> list) {
            Iterator<Map<String, h>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private void e(String str, String str2, List<Map<String, h>> list) {
            int i10;
            int i11;
            int i12;
            b bVar = this;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = f1484d.matcher(strReplaceAll).find();
                boolean zFind2 = f1485e.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    C3236g0.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str4 = str3;
            int i13 = 2;
            int i14 = 1;
            if (strReplaceAll != null && i.f1478j.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = f1483c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        C3236g0.l("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) p340w0.f.g(matcher.group(1))) + "/1," + Integer.parseInt((String) p340w0.f.g(matcher.group(2))) + "/1," + Integer.parseInt((String) p340w0.f.g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new m(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        C3236g0.m("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll, e10);
                        return;
                    }
                }
            }
            int i15 = 0;
            int i16 = 0;
            while (i16 < i.f1477i.length) {
                k kVar = f1486f.get(i16).get(str4);
                if (kVar == null) {
                    i10 = i16;
                    i11 = i14;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairB = b(strReplaceAll);
                        if (kVar.f1506c == ((Integer) pairB.first).intValue() || kVar.f1506c == ((Integer) pairB.second).intValue()) {
                            i12 = kVar.f1506c;
                        } else {
                            int i17 = kVar.f1507d;
                            if (i17 == -1 || !(i17 == ((Integer) pairB.first).intValue() || kVar.f1507d == ((Integer) pairB.second).intValue())) {
                                i12 = kVar.f1506c;
                                if (i12 == i14 || i12 == 7 || i12 == i13) {
                                }
                            } else {
                                i12 = kVar.f1507d;
                            }
                        }
                        String str5 = "/";
                        switch (i12) {
                            case 1:
                                i10 = i16;
                                i11 = i14;
                                list.get(i10).put(str4, h.a(strReplaceAll));
                                break;
                            case 2:
                            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                                i10 = i16;
                                i11 = i14;
                                list.get(i10).put(str4, h.e(strReplaceAll));
                                break;
                            case 3:
                                i10 = i16;
                                i11 = i14;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                                    iArr[i18] = Integer.parseInt(strArrSplit[i18]);
                                }
                                list.get(i10).put(str4, h.i(iArr, bVar.f1488b));
                                break;
                            case 4:
                                i10 = i16;
                                i11 = i14;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i19 = 0; i19 < strArrSplit2.length; i19++) {
                                    jArr[i19] = Long.parseLong(strArrSplit2[i19]);
                                }
                                list.get(i10).put(str4, h.g(jArr, bVar.f1488b));
                                break;
                            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                                String str6 = "/";
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                m[] mVarArr = new m[strArrSplit3.length];
                                int i20 = i15;
                                while (i20 < strArrSplit3.length) {
                                    String str7 = str6;
                                    String[] strArrSplit4 = strArrSplit3[i20].split(str7, -1);
                                    mVarArr[i20] = new m((long) Double.parseDouble(strArrSplit4[i15]), (long) Double.parseDouble(strArrSplit4[1]));
                                    i20++;
                                    str6 = str7;
                                    i16 = i16;
                                    i15 = 0;
                                }
                                i10 = i16;
                                i11 = 1;
                                list.get(i10).put(str4, h.h(mVarArr, bVar.f1488b));
                                break;
                            case 9:
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i21 = i15; i21 < strArrSplit5.length; i21++) {
                                    iArr2[i21] = Integer.parseInt(strArrSplit5[i21]);
                                }
                                list.get(i16).put(str4, h.c(iArr2, bVar.f1488b));
                                i10 = i16;
                                i11 = 1;
                                break;
                            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                m[] mVarArr2 = new m[strArrSplit6.length];
                                int i22 = i15;
                                while (i22 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i22].split(str5, -1);
                                    mVarArr2[i22] = new m((long) Double.parseDouble(strArrSplit7[i15]), (long) Double.parseDouble(strArrSplit7[i14]));
                                    i22++;
                                    str5 = str5;
                                    i14 = 1;
                                }
                                bVar = this;
                                list.get(i16).put(str4, h.d(mVarArr2, bVar.f1488b));
                                i10 = i16;
                                i11 = 1;
                                break;
                            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i23 = i15; i23 < strArrSplit8.length; i23++) {
                                    dArr[i23] = Double.parseDouble(strArrSplit8[i23]);
                                }
                                list.get(i16).put(str4, h.b(dArr, bVar.f1488b));
                                break;
                        }
                    } else {
                        list.get(i16).remove(str4);
                    }
                    i10 = i16;
                    i11 = i14;
                }
                i16 = i10 + 1;
                i14 = i11;
                i13 = 2;
                i15 = 0;
            }
        }

        public i a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                d("ExposureProgram", String.valueOf(0), list);
                d("ExifVersion", "0230", list);
                d("ComponentsConfiguration", i.f1479k, list);
                d("MeteringMode", String.valueOf(0), list);
                d("LightSource", String.valueOf(0), list);
                d("FlashpixVersion", "0100", list);
                d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                d("FileSource", String.valueOf(3), list);
                d("SceneType", String.valueOf(1), list);
                d("CustomRendered", String.valueOf(0), list);
                d("SceneCaptureType", String.valueOf(0), list);
                d("Contrast", String.valueOf(0), list);
                d("Saturation", String.valueOf(0), list);
                d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                d("GPSVersionID", "2300", list);
                d("GPSSpeedRef", "K", list);
                d("GPSTrackRef", "T", list);
                d("GPSImgDirectionRef", "T", list);
                d("GPSDestBearingRef", "T", list);
                d("GPSDestDistanceRef", "K", list);
            }
            return new i(this.f1488b, list);
        }

        public b c(String str, String str2) {
            e(str, str2, this.f1487a);
            return this;
        }

        public b f(long j10) {
            return c("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(EnumC0650y enumC0650y) {
            int i10;
            if (enumC0650y == EnumC0650y.UNKNOWN) {
                return this;
            }
            int i11 = a.f1482a[enumC0650y.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    C3236g0.l("ExifData", "Unknown flash state: " + enumC0650y);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i10));
        }

        public b h(float f10) {
            return c("FocalLength", new m((long) (f10 * 1000.0f), 1000L).toString());
        }

        public b i(int i10) {
            return c("ImageLength", String.valueOf(i10));
        }

        public b j(int i10) {
            return c("ImageWidth", String.valueOf(i10));
        }

        public b k(int i10) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        public b l(float f10) {
            return c("FNumber", String.valueOf(f10));
        }

        public b m(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                C3236g0.l("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return c("Orientation", String.valueOf(i11));
        }

        public b n(c cVar) {
            String strValueOf;
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            return c("WhiteBalance", strValueOf);
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        k[] kVarArr = {new k("ImageWidth", 256, 3, 4), new k("ImageLength", 257, 3, 4), new k("Make", 271, 2), new k("Model", 272, 2), new k("Orientation", 274, 3), new k("XResolution", 282, 5), new k("YResolution", 283, 5), new k("ResolutionUnit", 296, 3), new k("Software", 305, 2), new k("DateTime", 306, 2), new k("YCbCrPositioning", 531, 3), new k("SubIFDPointer", 330, 4), new k("ExifIFDPointer", 34665, 4), new k("GPSInfoIFDPointer", 34853, 4)};
        f1472d = kVarArr;
        k[] kVarArr2 = {new k("ExposureTime", 33434, 5), new k("FNumber", 33437, 5), new k("ExposureProgram", 34850, 3), new k("PhotographicSensitivity", 34855, 3), new k("SensitivityType", 34864, 3), new k("ExifVersion", 36864, 2), new k("DateTimeOriginal", 36867, 2), new k("DateTimeDigitized", 36868, 2), new k("ComponentsConfiguration", 37121, 7), new k("ShutterSpeedValue", 37377, 10), new k("ApertureValue", 37378, 5), new k("BrightnessValue", 37379, 10), new k("ExposureBiasValue", 37380, 10), new k("MaxApertureValue", 37381, 5), new k("MeteringMode", 37383, 3), new k("LightSource", 37384, 3), new k("Flash", 37385, 3), new k("FocalLength", 37386, 5), new k("SubSecTime", 37520, 2), new k("SubSecTimeOriginal", 37521, 2), new k("SubSecTimeDigitized", 37522, 2), new k("FlashpixVersion", 40960, 7), new k("ColorSpace", 40961, 3), new k("PixelXDimension", 40962, 3, 4), new k("PixelYDimension", 40963, 3, 4), new k("InteroperabilityIFDPointer", 40965, 4), new k("FocalPlaneResolutionUnit", 41488, 3), new k("SensingMethod", 41495, 3), new k("FileSource", 41728, 7), new k("SceneType", 41729, 7), new k("CustomRendered", 41985, 3), new k("ExposureMode", 41986, 3), new k("WhiteBalance", 41987, 3), new k("SceneCaptureType", 41990, 3), new k("Contrast", 41992, 3), new k("Saturation", 41993, 3), new k("Sharpness", 41994, 3)};
        f1473e = kVarArr2;
        k[] kVarArr3 = {new k("GPSVersionID", 0, 1), new k("GPSLatitudeRef", 1, 2), new k("GPSLatitude", 2, 5, 10), new k("GPSLongitudeRef", 3, 2), new k("GPSLongitude", 4, 5, 10), new k("GPSAltitudeRef", 5, 1), new k("GPSAltitude", 6, 5), new k("GPSTimeStamp", 7, 5), new k("GPSSpeedRef", 12, 2), new k("GPSTrackRef", 14, 2), new k("GPSImgDirectionRef", 16, 2), new k("GPSDestBearingRef", 23, 2), new k("GPSDestDistanceRef", 25, 2)};
        f1474f = kVarArr3;
        f1475g = new k[]{new k("SubIFDPointer", 330, 4), new k("ExifIFDPointer", 34665, 4), new k("GPSInfoIFDPointer", 34853, 4), new k("InteroperabilityIFDPointer", 40965, 4)};
        k[] kVarArr4 = {new k("InteroperabilityIndex", 1, 2)};
        f1476h = kVarArr4;
        f1477i = new k[][]{kVarArr, kVarArr2, kVarArr3, kVarArr4};
        f1478j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        f1479k = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    i(ByteOrder byteOrder, List<Map<String, h>> list) {
        p340w0.f.j(list.size() == f1477i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f1481b = byteOrder;
        this.f1480a = list;
    }

    public static b b() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static i c(androidx.camera.core.n nVar, int i10) {
        b bVarB = b();
        if (nVar.l() != null) {
            nVar.l().d(bVarB);
        }
        bVarB.m(i10);
        return bVarB.j(nVar.getWidth()).i(nVar.getHeight()).a();
    }

    Map<String, h> d(int i10) {
        p340w0.f.c(i10, 0, f1477i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f1480a.get(i10);
    }

    public ByteOrder e() {
        return this.f1481b;
    }
}
