package p037c1;

import S8.d;
import W8.i;
import Z0.C1265i;
import Z0.C1276u;
import Z0.I;
import Z0.J;
import Z0.N;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.Service;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import com.google.common.util.concurrent.e;
import com.google.common.util.concurrent.k;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.t;
import com.google.common.util.concurrent.x;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f22447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f22448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f22449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f22450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f22451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f22452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f22453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f22454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f22455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f22456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f22457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static HashMap<String, String> f22458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f22459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f22460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f22461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f22462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f22463q;

    /* JADX INFO: compiled from: Util.java */
    private static final class a {
        public static Drawable a(Context context, Resources resources, int i10) {
            return resources.getDrawable(i10, context.getTheme());
        }
    }

    /* JADX INFO: compiled from: Util.java */
    private static class b {
        public static void a(Service service, int i10, Notification notification, int i11, String str) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (RuntimeException e10) {
                r.d("Util", "The service must be declared with a foregroundServiceType that includes " + str);
                throw e10;
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f22447a = i10;
        String str = Build.DEVICE;
        f22448b = str;
        String str2 = Build.MANUFACTURER;
        f22449c = str2;
        String str3 = Build.MODEL;
        f22450d = str3;
        f22451e = str + ", " + str3 + ", " + str2 + ", " + i10;
        f22452f = new byte[0];
        f22453g = new long[0];
        f22454h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f22455i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f22456j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f22457k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f22459m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f22460n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f22461o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f22462p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f22463q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static int A(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f22461o[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    public static String A0(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "metadata";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "camera motion";
            default:
                if (i10 < 10000) {
                    return "?";
                }
                return "custom (" + i10 + ")";
        }
    }

    public static void A1(Throwable th) throws Throwable {
        B1(th);
    }

    public static int B(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f22463q[i12 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i12;
    }

    public static String B0(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + "/" + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") AndroidXMedia3/1.4.1";
    }

    public static Handler C(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static byte[] C0(String str) {
        return str.getBytes(d.f7951c);
    }

    public static String[] C1(String str, String str2) {
        return str.split(str2, -1);
    }

    public static Handler D() {
        return E(null);
    }

    public static boolean D0(N n10) {
        if (n10 == null || !n10.S0(1)) {
            return false;
        }
        n10.a();
        return true;
    }

    public static String[] D1(String str, String str2) {
        return str.split(str2, 2);
    }

    public static Handler E(Handler.Callback callback) {
        return C((Looper) C1774a.j(Looper.myLooper()), callback);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    public static boolean E0(N n10) {
        boolean z10 = false;
        if (n10 == null) {
            return false;
        }
        int iB = n10.b();
        if (iB != 1 || !n10.S0(2)) {
            if (iB == 4 && n10.S0(4)) {
                n10.J();
            }
            if (n10.S0(1)) {
                return z10;
            }
            n10.e();
            return true;
        }
        n10.c();
        z10 = true;
        if (n10.S0(1)) {
            return z10;
        }
        n10.e();
        return true;
    }

    public static String[] E1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : C1(str.trim(), "(\\s*,\\s*)");
    }

    public static Handler F() {
        return G(null);
    }

    public static boolean F0(N n10, boolean z10) {
        return z1(n10, z10) ? E0(n10) : D0(n10);
    }

    public static long F1(long j10, long j11, long j12) {
        long j13 = j10 - j11;
        return ((j10 ^ j13) & (j11 ^ j10)) < 0 ? j12 : j13;
    }

    public static Handler G(Handler.Callback callback) {
        return C(b0(), callback);
    }

    public static int G0(Uri uri) {
        int iI0;
        String scheme = uri.getScheme();
        if (scheme != null && S8.b.a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iI0 = I0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iI0;
        }
        Matcher matcher = f22457k.matcher((CharSequence) C1774a.f(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static boolean G1(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    private static HashMap<String, String> H() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f22459m.length);
        int i10 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f22459m;
            if (i10 >= strArr.length) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    @Deprecated
    public static int H0(String str) {
        return G0(Uri.parse("file:///" + str));
    }

    public static String H1(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            sb2.append(Character.forDigit((bArr[i10] >> 4) & 15, 16));
            sb2.append(Character.forDigit(bArr[i10] & 15, 16));
        }
        return sb2.toString();
    }

    public static long I(long j10, int i10) {
        return u1(j10, i10, 1000000L, RoundingMode.CEILING);
    }

    public static int I0(String str) {
        String strE = S8.b.e(str);
        strE.hashCode();
        switch (strE) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    public static long I1(int i10, int i11) {
        return J1(i11) | (J1(i10) << 32);
    }

    public static Uri J(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = f22457k.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    public static int J0(Uri uri, String str) {
        if (str == null) {
            return G0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static long J1(int i10) {
        return ((long) i10) & 4294967295L;
    }

    public static String K(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean K0(C c10, C c11, Inflater inflater) {
        if (c10.a() <= 0) {
            return false;
        }
        if (c11.b() < c10.a()) {
            c11.c(c10.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c10.e(), c10.f(), c10.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c11.e(), iInflate, c11.b() - iInflate);
                if (inflater.finished()) {
                    c11.T(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c11.b()) {
                        c11.c(c11.b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    public static <T, U> q<T> K1(final q<U> qVar, final e<U, T> eVar) {
        final x xVarI = x.I();
        xVarI.d(new Runnable() { // from class: c1.N
            @Override // java.lang.Runnable
            public final void run() {
                S.X0(xVarI, qVar);
            }
        }, t.a());
        qVar.d(new Runnable() { // from class: c1.O
            @Override // java.lang.Runnable
            public final void run() {
                S.Y0(qVar, xVarI, eVar);
            }
        }, t.a());
        return xVarI;
    }

    public static String L(byte[] bArr) {
        return new String(bArr, d.f7951c);
    }

    public static String L0(int i10) {
        return Integer.toString(i10, 36);
    }

    public static String L1(String str) {
        int length = str.length();
        int iEnd = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) == '%') {
                i10++;
            }
        }
        if (i10 == 0) {
            return str;
        }
        int i12 = length - (i10 * 2);
        StringBuilder sb2 = new StringBuilder(i12);
        Matcher matcher = f22456j.matcher(str);
        while (i10 > 0 && matcher.find()) {
            char c10 = (char) Integer.parseInt((String) C1774a.f(matcher.group(1)), 16);
            sb2.append((CharSequence) str, iEnd, matcher.start());
            sb2.append(c10);
            iEnd = matcher.end();
            i10--;
        }
        if (iEnd < length) {
            sb2.append((CharSequence) str, iEnd, length);
        }
        if (sb2.length() != i12) {
            return null;
        }
        return sb2.toString();
    }

    public static String M(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, d.f7951c);
    }

    public static boolean M0(Context context) {
        return f22447a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static long M1(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    public static int N(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static boolean N0(String str) {
        str.hashCode();
        switch (str) {
            case "image/avif":
                return f22447a >= 34;
            case "image/heic":
            case "image/heif":
                return f22447a >= 26;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    public static void N1(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static int O(int i10) {
        if (i10 == 20) {
            return 30;
        }
        if (i10 == 22) {
            return 31;
        }
        if (i10 == 30) {
            return 34;
        }
        switch (i10) {
            case 2:
            case 3:
                return 3;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 21;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 23;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 28;
            default:
                switch (i10) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    public static boolean O0(int i10) {
        return i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4;
    }

    @Deprecated
    public static int P(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2 || i10 == 4 || i10 == 5 || i10 == 8) ? 4 : 2;
        }
        return 1;
    }

    public static boolean P0(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4;
    }

    public static AudioFormat Q(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    public static boolean Q0(Context context) {
        int i10 = f22447a;
        if (i10 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i10 == 30) {
                String str = f22450d;
                if (S8.b.a(str, "moto g(20)") || S8.b.a(str, "rmx3231")) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    @SuppressLint({"InlinedApi"})
    public static int R(int i10) {
        switch (i10) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 220;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 252;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 1276;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 6396;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            default:
                return 0;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                if (f22447a >= 32) {
                    return 737532;
                }
                return 6396;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 743676;
        }
    }

    public static boolean R0(int i10) {
        return i10 == 10 || i10 == 13;
    }

    public static int S(int i10) {
        if (i10 == 0) {
            return 2;
        }
        if (i10 == 1) {
            return 13;
        }
        if (i10 == 2) {
            return 6;
        }
        int i11 = 4;
        if (i10 != 4) {
            i11 = 5;
            if (i10 != 5) {
                return i10 != 8 ? 1 : 3;
            }
        }
        return i11;
    }

    public static boolean S0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static N.b T(N n10, N.b bVar) {
        boolean zQ = n10.q();
        boolean zQ0 = n10.Q0();
        boolean zP = n10.P();
        boolean zI0 = n10.i0();
        boolean zB1 = n10.b1();
        boolean zU0 = n10.U0();
        boolean zU = n10.w0().u();
        boolean z10 = false;
        N.b.a aVarE = new N.b.a().b(bVar).e(4, !zQ).e(5, zQ0 && !zQ).e(6, zP && !zQ).e(7, !zU && (zP || !zB1 || zQ0) && !zQ).e(8, zI0 && !zQ).e(9, !zU && (zI0 || (zB1 && zU0)) && !zQ).e(10, !zQ).e(11, zQ0 && !zQ);
        if (zQ0 && !zQ) {
            z10 = true;
        }
        return aVarE.e(12, z10).f();
    }

    public static boolean T0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static int U(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    public static boolean U0(Context context) {
        return f22447a >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static byte[] V(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) ((Character.digit(str.charAt(i11), 16) << 4) + Character.digit(str.charAt(i11 + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread V0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static int W(String str, int i10) {
        int i11 = 0;
        for (String str2 : E1(str)) {
            if (i10 == I.m(str2)) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W0(x xVar, Runnable runnable, Object obj) {
        try {
            if (xVar.isCancelled()) {
                return;
            }
            runnable.run();
            xVar.E(obj);
        } catch (Throwable th) {
            xVar.F(th);
        }
    }

    public static String X(String str, int i10) {
        String[] strArrE1 = E1(str);
        if (strArrE1.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrE1) {
            if (i10 == I.m(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X0(x xVar, q qVar) {
        if (xVar.isCancelled()) {
            qVar.cancel(false);
        }
    }

    public static String Y(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return S8.b.f(networkCountryIso);
            }
        }
        return S8.b.f(Locale.getDefault().getCountry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y0(q qVar, x xVar, e eVar) {
        try {
            try {
                xVar.G(eVar.apply(k.b(qVar)));
            } catch (Throwable th) {
                xVar.F(th);
            }
        } catch (Error e10) {
            e = e10;
            xVar.F(e);
        } catch (CancellationException unused) {
            xVar.cancel(false);
        } catch (RuntimeException e11) {
            e = e11;
            xVar.F(e);
        } catch (ExecutionException e12) {
            e = e12;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            xVar.F(e);
        }
    }

    public static Point Z(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) C1774a.f((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return a0(context, display);
    }

    public static int Z0(int[] iArr, int i10) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public static Point a0(Context context, Display display) {
        if (display.getDisplayId() == 0 && T0(context)) {
            String strZ0 = f22447a < 28 ? z0("sys.display-size") : z0("vendor.display-size");
            if (!TextUtils.isEmpty(strZ0)) {
                try {
                    String[] strArrC1 = C1(strZ0.trim(), "x");
                    if (strArrC1.length == 2) {
                        int i10 = Integer.parseInt(strArrC1[0]);
                        int i11 = Integer.parseInt(strArrC1[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                r.d("Util", "Invalid display size: " + strZ0);
            }
            if ("Sony".equals(f22449c) && f22450d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        if (f22447a >= 23) {
            d0(display, point);
        } else {
            display.getRealSize(point);
        }
        return point;
    }

    private static String a1(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f22460n;
            if (i10 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i10])) {
                return strArr[i10 + 1] + str.substring(strArr[i10].length());
            }
            i10 += 2;
        }
    }

    public static Looper b0() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static <T> void b1(List<T> list, int i10, int i11, int i12) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
            arrayDeque.addFirst(list.remove(i10 + i13));
        }
        list.addAll(Math.min(i12, list.size()), arrayDeque);
    }

    public static Locale c0() {
        return f22447a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    public static long c1(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    private static void d0(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static ExecutorService d1(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: c1.Q
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return S.V0(str, runnable);
            }
        });
    }

    public static long e(long j10, long j11, long j12) {
        long j13 = j10 + j11;
        return ((j10 ^ j13) & (j11 ^ j13)) < 0 ? j12 : j13;
    }

    public static Drawable e0(Context context, Resources resources, int i10) {
        return f22447a >= 21 ? a.a(context, resources, i10) : resources.getDrawable(i10);
    }

    public static String e1(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strE = S8.b.e(str);
        String str2 = D1(strE, "-")[0];
        if (f22458l == null) {
            f22458l = H();
        }
        String str3 = f22458l.get(str2);
        if (str3 != null) {
            strE = str3 + strE.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? a1(strE) : strE;
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static UUID f0(String str) {
        String strE = S8.b.e(str);
        strE.hashCode();
        switch (strE) {
            case "playready":
                return C1265i.f12220e;
            case "widevine":
                return C1265i.f12219d;
            case "clearkey":
                return C1265i.f12218c;
            default:
                try {
                    return UUID.fromString(str);
                } catch (RuntimeException unused) {
                    return null;
                }
        }
    }

    public static <T> T[] f1(T[] tArr, T t10) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t10;
        return (T[]) m(objArrCopyOf);
    }

    public static int g(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= jArr.length || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(jArr.length - 1, i11) : i11;
    }

    public static int g0(int i10) {
        if (i10 == 2 || i10 == 4) {
            return 6005;
        }
        if (i10 == 10) {
            return 6004;
        }
        if (i10 == 7) {
            return 6005;
        }
        if (i10 == 8) {
            return 6003;
        }
        switch (i10) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i10) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static <T> T[] g1(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static int h(C1791s c1791s, long j10, boolean z10, boolean z11) {
        int i10;
        int iC = c1791s.c() - 1;
        int i11 = 0;
        while (i11 <= iC) {
            int i12 = (i11 + iC) >>> 1;
            if (c1791s.b(i12) < j10) {
                i11 = i12 + 1;
            } else {
                iC = i12 - 1;
            }
        }
        if (z10 && (i10 = iC + 1) < c1791s.c() && c1791s.b(i10) == j10) {
            return i10;
        }
        if (z11 && iC == -1) {
            return 0;
        }
        return iC;
    }

    public static int h0(String str) {
        String[] strArrC1;
        int length;
        if (str == null || (length = (strArrC1 = C1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrC1[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrC1[length - 2]);
        try {
            int i10 = Integer.parseInt((String) C1774a.f(str2));
            return z10 ? -i10 : i10;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static <T> T[] h1(T[] tArr, int i10) {
        C1774a.a(i10 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    public static <T extends Comparable<? super T>> int i(List<? extends Comparable<? super T>> list, T t10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || list.get(i10).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    public static String i0(int i10) {
        if (i10 == 0) {
            return "NO";
        }
        if (i10 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i10 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i10 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i10 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static <T> T[] i1(T[] tArr, int i10, int i11) {
        C1774a.a(i10 >= 0);
        C1774a.a(i11 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i10, i11);
    }

    public static int j(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i12 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i11 = iBinarySearch - 1;
                if (i11 < 0 || iArr[i11] != i10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i12 = z10 ? iBinarySearch : i11;
        }
        return z11 ? Math.max(0, i12) : i12;
    }

    public static String j0(Locale locale) {
        return f22447a >= 21 ? k0(locale) : locale.toString();
    }

    public static long j1(String str) throws J {
        Matcher matcher = f22454h.matcher(str);
        if (!matcher.matches()) {
            throw J.a("Invalid date/time format: " + str, null);
        }
        int i10 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i10 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i10 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i10 != 0 ? timeInMillis - (((long) i10) * 60000) : timeInMillis;
    }

    public static int k(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    private static String k0(Locale locale) {
        return locale.toLanguageTag();
    }

    public static long k1(String str) {
        Matcher matcher = f22455i.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d10 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d11 = d10 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d12 = d11 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d13 = d12 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d14 = d13 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j10 = (long) ((d14 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j10 : j10;
    }

    public static int l0(Context context) {
        return Q0(context) ? 1 : 5;
    }

    public static boolean l1(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static long m0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    public static <T> q<T> m1(Handler handler, final Runnable runnable, final T t10) {
        final x xVarI = x.I();
        l1(handler, new Runnable() { // from class: c1.P
            @Override // java.lang.Runnable
            public final void run() {
                S.W0(xVarI, runnable, t10);
            }
        });
        return xVarI;
    }

    public static int n(int i10, int i11) {
        return ((i10 + i11) - 1) / i11;
    }

    public static long n0(long j10) {
        return j10 == -9223372036854775807L ? System.currentTimeMillis() : j10 + SystemClock.elapsedRealtime();
    }

    public static boolean n1(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static long o(long j10, long j11) {
        return ((j10 + j11) - 1) / j11;
    }

    public static int o0(int i10) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 2;
        }
        if (i10 != 24) {
            return i10 != 32 ? 0 : 22;
        }
        return 21;
    }

    public static Intent o1(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return f22447a < 33 ? context.registerReceiver(broadcastReceiver, intentFilter) : context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    public static void p(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static C1276u p0(int i10, int i11, int i12) {
        return new C1276u.b().o0("audio/raw").N(i11).p0(i12).i0(i10).K();
    }

    public static <T> void p1(List<T> list, int i10, int i11) {
        if (i10 < 0 || i11 > list.size() || i10 > i11) {
            throw new IllegalArgumentException();
        }
        if (i10 != i11) {
            list.subList(i10, i11).clear();
        }
    }

    public static int q(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public static int q0(int i10, int i11) {
        if (i10 != 2) {
            if (i10 == 3) {
                return i11;
            }
            if (i10 != 4) {
                if (i10 != 21) {
                    if (i10 != 22) {
                        if (i10 != 268435456) {
                            if (i10 != 1342177280) {
                                if (i10 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return i11 * 3;
            }
            return i11 * 4;
        }
        return i11 * 2;
    }

    public static long q1(long j10, int i10) {
        return u1(j10, 1000000L, i10, RoundingMode.FLOOR);
    }

    public static float r(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    public static long r0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    public static long r1(long j10, long j11, long j12) {
        return u1(j10, j11, j12, RoundingMode.FLOOR);
    }

    public static int s(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    public static List<String> s0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i10 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i10 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i10 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i10 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i10 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i10 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i10 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i10 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i10 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        return arrayList;
    }

    public static long[] s1(List<Long> list, long j10, long j11) {
        return w1(list, j10, j11, RoundingMode.FLOOR);
    }

    public static long t(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    public static List<String> t0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    public static void t1(long[] jArr, long j10, long j11) {
        x1(jArr, j10, j11, RoundingMode.FLOOR);
    }

    public static <T> boolean u(SparseArray<T> sparseArray, int i10) {
        return sparseArray.indexOfKey(i10) >= 0;
    }

    public static int u0(int i10) {
        if (i10 == 13) {
            return 1;
        }
        switch (i10) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 5;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 2;
            default:
                return 3;
        }
    }

    public static long u1(long j10, long j11, long j12, RoundingMode roundingMode) {
        if (j10 == 0 || j11 == 0) {
            return 0L;
        }
        if (j12 >= j11 && j12 % j11 == 0) {
            return V8.e.b(j10, V8.e.b(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return V8.e.d(j10, V8.e.b(j11, j12, RoundingMode.UNNECESSARY));
        }
        if (j12 < j10 || j12 % j10 != 0) {
            return (j12 >= j10 || j10 % j12 != 0) ? v1(j10, j11, j12, roundingMode) : V8.e.d(j11, V8.e.b(j10, j12, RoundingMode.UNNECESSARY));
        }
        return V8.e.b(j11, V8.e.b(j12, j10, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static boolean v(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (f(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static String v0(StringBuilder sb2, Formatter formatter, long j10) {
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        String str = j10 < 0 ? "-" : "";
        long jAbs = (Math.abs(j10) + 500) / 1000;
        long j11 = jAbs % 60;
        long j12 = (jAbs / 60) % 60;
        long j13 = jAbs / 3600;
        sb2.setLength(0);
        return j13 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j13), Long.valueOf(j12), Long.valueOf(j11)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11)).toString();
    }

    private static long v1(long j10, long j11, long j12, RoundingMode roundingMode) {
        long jD = V8.e.d(j10, j11);
        if (jD != Long.MAX_VALUE && jD != Long.MIN_VALUE) {
            return V8.e.b(jD, j12, roundingMode);
        }
        long jC = V8.e.c(Math.abs(j11), Math.abs(j12));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = V8.e.b(j11, jC, roundingMode2);
        long jB2 = V8.e.b(j12, jC, roundingMode2);
        long jC2 = V8.e.c(Math.abs(j10), Math.abs(jB2));
        long jB3 = V8.e.b(j10, jC2, roundingMode2);
        long jB4 = V8.e.b(jB2, jC2, roundingMode2);
        long jD2 = V8.e.d(jB3, jB);
        if (jD2 != Long.MAX_VALUE && jD2 != Long.MIN_VALUE) {
            return V8.e.b(jD2, jB4, roundingMode);
        }
        double d10 = jB3 * (jB / jB4);
        if (d10 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d10 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return V8.b.c(d10, roundingMode);
    }

    public static <T> boolean w(SparseArray<T> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (f22447a >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!Objects.equals(sparseArray.valueAt(i10), sparseArray2.get(sparseArray.keyAt(i10)))) {
                return false;
            }
        }
        return true;
    }

    public static String[] w0() {
        String[] strArrX0 = x0();
        for (int i10 = 0; i10 < strArrX0.length; i10++) {
            strArrX0[i10] = e1(strArrX0[i10]);
        }
        return strArrX0;
    }

    public static long[] w1(List<Long> list, long j10, long j11, RoundingMode roundingMode) {
        int i10;
        int size = list.size();
        long[] jArr = new long[size];
        if (j10 == 0) {
            return jArr;
        }
        int i11 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long jB = V8.e.b(j11, j10, RoundingMode.UNNECESSARY);
            while (i11 < size) {
                jArr[i11] = V8.e.b(list.get(i11).longValue(), jB, roundingMode);
                i11++;
            }
            return jArr;
        }
        if (j11 < j10 && j10 % j11 == 0) {
            long jB2 = V8.e.b(j10, j11, RoundingMode.UNNECESSARY);
            while (i11 < size) {
                jArr[i11] = V8.e.d(list.get(i11).longValue(), jB2);
                i11++;
            }
            return jArr;
        }
        int i12 = 0;
        while (i12 < size) {
            long jLongValue = list.get(i12).longValue();
            if (jLongValue != 0) {
                if (j11 >= jLongValue && j11 % jLongValue == 0) {
                    jArr[i12] = V8.e.b(j10, V8.e.b(j11, jLongValue, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j11 >= jLongValue || jLongValue % j11 != 0) {
                    i10 = i12;
                    jArr[i10] = v1(jLongValue, j10, j11, roundingMode);
                } else {
                    jArr[i12] = V8.e.d(j10, V8.e.b(jLongValue, j11, RoundingMode.UNNECESSARY));
                }
                i10 = i12;
            } else {
                i10 = i12;
            }
            i12 = i10 + 1;
        }
        return jArr;
    }

    public static <T> int x(SparseArray<T> sparseArray) {
        if (f22447a >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i10)) * 31) + Objects.hashCode(sparseArray.valueAt(i10));
        }
        return iKeyAt;
    }

    private static String[] x0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f22447a >= 24 ? y0(configuration) : new String[]{j0(configuration.locale)};
    }

    public static void x1(long[] jArr, long j10, long j11, RoundingMode roundingMode) {
        if (j10 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i10 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long jB = V8.e.b(j11, j10, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = V8.e.b(jArr[i10], jB, roundingMode);
                i10++;
            }
            return;
        }
        if (j11 < j10 && j10 % j11 == 0) {
            long jB2 = V8.e.b(j10, j11, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = V8.e.d(jArr[i10], jB2);
                i10++;
            }
            return;
        }
        for (int i11 = 0; i11 < jArr.length; i11++) {
            long j12 = jArr[i11];
            if (j12 != 0) {
                if (j11 >= j12 && j11 % j12 == 0) {
                    jArr[i11] = V8.e.b(j10, V8.e.b(j11, j12, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j11 >= j12 || j12 % j11 != 0) {
                    jArr[i11] = v1(j12, j10, j11, roundingMode);
                } else {
                    jArr[i11] = V8.e.d(j10, V8.e.b(j12, j11, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static int y(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            int iB = i.b(bArr[i10]);
            i12 = z(iB & 15, z(iB >> 4, i12));
            i10++;
        }
        return i12;
    }

    private static String[] y0(Configuration configuration) {
        return C1(configuration.getLocales().toLanguageTags(), ",");
    }

    public static void y1(Service service, int i10, Notification notification, int i11, String str) {
        if (f22447a >= 29) {
            b.a(service, i10, notification, i11, str);
        } else {
            service.startForeground(i10, notification);
        }
    }

    private static int z(int i10, int i11) {
        return (f22462p[(i10 ^ ((i11 >> 12) & 255)) & 255] ^ ((i11 << 4) & 65535)) & 65535;
    }

    private static String z0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            r.e("Util", "Failed to read system property " + str, e10);
            return null;
        }
    }

    public static boolean z1(N n10, boolean z10) {
        if (n10 == null || !n10.w() || n10.b() == 1 || n10.b() == 4) {
            return true;
        }
        return z10 && n10.t0() != 0;
    }

    private static <T extends Throwable> void B1(Throwable th) throws Throwable {
        throw th;
    }

    public static <T> T l(T t10) {
        return t10;
    }

    public static <T> T[] m(T[] tArr) {
        return tArr;
    }
}
