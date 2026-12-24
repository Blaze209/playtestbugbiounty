package D;

import android.location.Location;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p354x.C3236g0;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1454c = "g";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f1455d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f1456e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f1457f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f1458g = n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f1459h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.exifinterface.media.a f1460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1461b = false;

    /* JADX INFO: compiled from: Exif.java */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    private static final class d {

        /* JADX INFO: compiled from: Exif.java */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final double f1462a;

            a(double d10) {
                this.f1462a = d10;
            }

            double a() {
                return this.f1462a / 2.23694d;
            }
        }

        static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        static a c(double d10) {
            return new a(d10);
        }
    }

    private g(androidx.exifinterface.media.a aVar) {
        this.f1460a = aVar;
    }

    private void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strF = f(jCurrentTimeMillis);
        this.f1460a.d0("DateTime", strF);
        try {
            this.f1460a.d0("SubSecTime", Long.toString(jCurrentTimeMillis - d(strF).getTime()));
        } catch (ParseException unused) {
        }
    }

    private static Date c(String str) {
        return f1455d.get().parse(str);
    }

    private static Date d(String str) {
        return f1457f.get().parse(str);
    }

    private static Date e(String str) {
        return f1456e.get().parse(str);
    }

    private static String f(long j10) {
        return f1457f.get().format(new Date(j10));
    }

    public static g h(File file) {
        return i(file.toString());
    }

    public static g i(String str) {
        return new g(new androidx.exifinterface.media.a(str));
    }

    public static g j(androidx.camera.core.n nVar) {
        ByteBuffer byteBufferE = nVar.v()[0].e();
        byteBufferE.rewind();
        byte[] bArr = new byte[byteBufferE.capacity()];
        byteBufferE.get(bArr);
        return k(new ByteArrayInputStream(bArr));
    }

    public static g k(InputStream inputStream) {
        return new g(new androidx.exifinterface.media.a(inputStream));
    }

    public static List<String> n() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    private long x(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return d(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private long y(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return c(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return e(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return x(str + " " + str2);
    }

    public void A() throws Throwable {
        if (!this.f1461b) {
            a();
        }
        this.f1460a.Y();
    }

    public void b(Location location) {
        this.f1460a.e0(location);
    }

    public void g(g gVar) {
        ArrayList<String> arrayList = new ArrayList(f1458g);
        arrayList.removeAll(f1459h);
        for (String str : arrayList) {
            String strG = this.f1460a.g(str);
            String strG2 = gVar.f1460a.g(str);
            if (strG != null && !strG.equals(strG2)) {
                gVar.f1460a.d0(str, strG);
            }
        }
    }

    public void l() {
        int i10;
        switch (r()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                i10 = 6;
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                i10 = 5;
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                i10 = 8;
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f1460a.d0("Orientation", String.valueOf(i10));
    }

    public void m() {
        int i10;
        switch (r()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                i10 = 8;
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                i10 = 7;
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                i10 = 6;
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f1460a.d0("Orientation", String.valueOf(i10));
    }

    public String o() {
        return this.f1460a.g("ImageDescription");
    }

    public int p() {
        return this.f1460a.i("ImageLength", 0);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    public Location q() {
        byte b10;
        double dA;
        String strG = this.f1460a.g("GPSProcessingMethod");
        double[] dArrM = this.f1460a.m();
        double dF = this.f1460a.f(0.0d);
        double dH = this.f1460a.h("GPSSpeed", 0.0d);
        String strG2 = this.f1460a.g("GPSSpeedRef");
        if (strG2 == null) {
            strG2 = "K";
        }
        long jY = y(this.f1460a.g("GPSDateStamp"), this.f1460a.g("GPSTimeStamp"));
        if (dArrM == null) {
            return null;
        }
        if (strG == null) {
            strG = f1454c;
        }
        Location location = new Location(strG);
        location.setLatitude(dArrM[0]);
        location.setLongitude(dArrM[1]);
        if (dF != 0.0d) {
            location.setAltitude(dF);
        }
        if (dH != 0.0d) {
            int iHashCode = strG2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strG2.equals("N")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (strG2.equals("M")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (strG2.equals("K")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 != 0) {
                dA = b10 != 1 ? d.a(dH).a() : d.b(dH).a();
            } else {
                dA = d.c(dH).a();
            }
            location.setSpeed((float) dA);
        }
        if (jY != -1) {
            location.setTime(jY);
        }
        return location;
    }

    public int r() {
        return this.f1460a.i("Orientation", 0);
    }

    public int s() {
        switch (r()) {
            case 3:
            case 4:
                return 180;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 270;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 90;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 270;
            default:
                return 0;
        }
    }

    public long t() {
        long jX = x(this.f1460a.g("DateTimeOriginal"));
        if (jX == -1) {
            return -1L;
        }
        String strG = this.f1460a.g("SubSecTimeOriginal");
        if (strG == null) {
            return jX;
        }
        try {
            long j10 = Long.parseLong(strG);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jX + j10;
        } catch (NumberFormatException unused) {
            return jX;
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(u()), Integer.valueOf(p()), Integer.valueOf(s()), Boolean.valueOf(w()), Boolean.valueOf(v()), q(), Long.valueOf(t()), o());
    }

    public int u() {
        return this.f1460a.i("ImageWidth", 0);
    }

    public boolean v() {
        return r() == 2;
    }

    public boolean w() {
        int iR = r();
        return iR == 4 || iR == 5 || iR == 7;
    }

    public void z(int i10) {
        if (i10 % 90 != 0) {
            C3236g0.l(f1454c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f1460a.d0("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iR = r();
        while (i11 < 0) {
            i11 += 90;
            switch (iR) {
                case 2:
                    iR = 5;
                    break;
                case 3:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    iR = 6;
                    break;
                case 4:
                    iR = 7;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iR = 4;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iR = 1;
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iR = 2;
                    break;
                default:
                    iR = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iR) {
                case 2:
                    iR = 7;
                    break;
                case 3:
                    iR = 8;
                    break;
                case 4:
                    iR = 5;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iR = 2;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iR = 3;
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iR = 4;
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    iR = 1;
                    break;
                default:
                    iR = 6;
                    break;
            }
        }
        this.f1460a.d0("Orientation", String.valueOf(iR));
    }
}
