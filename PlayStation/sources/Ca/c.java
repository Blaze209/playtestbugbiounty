package Ca;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Locale f1350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f1359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TelephonyManager f1360l;

    public c(Context context) {
        this.f1349a = context;
        this.f1360l = (TelephonyManager) context.getSystemService("phone");
    }

    private void a() {
        if (!this.f1354f || !this.f1355g || this.f1357i == null || this.f1358j == null) {
            return;
        }
        this.f1349a = null;
    }

    private Locale c() {
        return this.f1349a.getResources().getConfiguration().getLocales().get(0);
    }

    private String f(Locale locale, String str) {
        return locale.toLanguageTag();
    }

    private void h(DisplayMetrics displayMetrics) {
        WindowManager windowManager = (WindowManager) this.f1349a.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
    }

    public String b() {
        return Build.BRAND;
    }

    public String d() {
        String str = this.f1359k;
        if (str != null) {
            return str;
        }
        if (this.f1350b == null) {
            this.f1350b = c();
        }
        String country = this.f1350b.getCountry();
        this.f1359k = country;
        return country;
    }

    public String e() {
        String str = this.f1358j;
        if (str != null) {
            return str;
        }
        if (this.f1350b == null) {
            this.f1350b = c();
        }
        if (this.f1359k == null) {
            this.f1359k = d();
        }
        this.f1358j = f(this.f1350b, this.f1359k);
        this.f1350b = null;
        a();
        return this.f1358j;
    }

    public String g() {
        return Build.MANUFACTURER;
    }

    public String i() {
        return Build.MODEL;
    }

    public String j() {
        TelephonyManager telephonyManager = this.f1360l;
        return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "unknown";
    }

    public String k() {
        if (this.f1355g) {
            return this.f1356h;
        }
        this.f1356h = new i(this.f1349a).i();
        this.f1355g = true;
        a();
        return this.f1356h;
    }

    public String l() {
        TelephonyManager telephonyManager = this.f1360l;
        return telephonyManager != null ? telephonyManager.getSimOperatorName() : "unknown";
    }

    public String m() {
        return Build.VERSION.RELEASE;
    }

    public String n() {
        String[] strArr = new String[2];
        Matcher matcher = Pattern.compile("[0-9]+").matcher(Build.VERSION.RELEASE);
        int i10 = 0;
        while (matcher.find()) {
            strArr[i10] = matcher.group();
            i10++;
            if (i10 >= 2) {
                break;
            }
        }
        while (i10 < 2) {
            strArr[i10] = "0";
            i10++;
        }
        return TextUtils.join(".", strArr);
    }

    public int o(Context context) {
        return DateFormat.is24HourFormat(context) ? 24 : 12;
    }

    public String p() {
        String str = this.f1357i;
        if (str != null) {
            return str;
        }
        this.f1357i = Settings.Secure.getString(this.f1349a.getContentResolver(), "android_id");
        a();
        return this.f1357i;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    public boolean q() {
        boolean z10;
        if (this.f1352d) {
            return this.f1351c;
        }
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown") || str.contains("userdebug")) {
            z10 = true;
        } else {
            String str2 = Build.MODEL;
            if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("VirtualBox") || str2.contains("Android SDK built for x86") || str2.startsWith("sdk_gphone64")) {
                z10 = true;
            } else {
                String str3 = Build.MANUFACTURER;
                if (str3.contains("Genymotion") || str3.contains("innotek") || ((Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        this.f1351c = z10;
        this.f1352d = true;
        return z10;
    }

    public boolean r() {
        if (this.f1354f) {
            return this.f1353e;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        h(displayMetrics);
        double dSqrt = Math.sqrt(Math.pow(((double) displayMetrics.widthPixels) / ((double) displayMetrics.xdpi), 2.0d) + Math.pow(((double) displayMetrics.heightPixels) / ((double) displayMetrics.ydpi), 2.0d));
        if ((dSqrt < 3.0d || dSqrt > 6.9d) && dSqrt > 6.9d && dSqrt <= 18.0d) {
            this.f1353e = true;
        }
        this.f1354f = true;
        a();
        return this.f1353e;
    }
}
