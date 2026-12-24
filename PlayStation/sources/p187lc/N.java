package p187lc;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import app.notifee.core.event.BlockStateEvent;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import p142ic.InstallReferrerResult;
import p262qc.n;
import p352wc.h;

/* JADX INFO: compiled from: SystemObserver.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f39342a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39343b = 0;

    /* JADX INFO: compiled from: SystemObserver.java */
    class a implements p352wc.d<AdvertisingIdClient.Info> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f39344q;

        a(e eVar) {
            this.f39344q = eVar;
        }

        @Override // p352wc.d
        public p352wc.g getContext() {
            return h.f48253q;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p352wc.d
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    try {
                        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
                        boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                        String id2 = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                        N.this.J(zIsLimitAdTrackingEnabled ? 1 : 0);
                        N.this.I(id2);
                    } catch (Exception e10) {
                        C2961j.b("Error in continuation: " + e10);
                        eVar = this.f39344q;
                        if (eVar == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    e eVar2 = this.f39344q;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                    throw th;
                }
            }
            eVar = this.f39344q;
            if (eVar == null) {
                return;
            }
            eVar.a();
        }
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    class b implements p352wc.d<com.google.android.gms.ads.identifier.AdvertisingIdClient.Info> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f39346q;

        b(e eVar) {
            this.f39346q = eVar;
        }

        @Override // p352wc.d
        public p352wc.g getContext() {
            return h.f48253q;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p352wc.d
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    try {
                        com.google.android.gms.ads.identifier.AdvertisingIdClient.Info info = (com.google.android.gms.ads.identifier.AdvertisingIdClient.Info) obj;
                        boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                        String id2 = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                        N.this.J(zIsLimitAdTrackingEnabled ? 1 : 0);
                        N.this.I(id2);
                    } catch (Exception e10) {
                        C2961j.b("Error in continuation: " + e10);
                        eVar = this.f39346q;
                        if (eVar == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    e eVar2 = this.f39346q;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                    throw th;
                }
            }
            eVar = this.f39346q;
            if (eVar == null) {
                return;
            }
            eVar.a();
        }
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    class c implements p352wc.d<n<? extends Integer, ? extends String>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f39348q;

        c(e eVar) {
            this.f39348q = eVar;
        }

        @Override // p352wc.d
        public p352wc.g getContext() {
            return h.f48253q;
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    try {
                        n nVar = (n) obj;
                        N.this.J(((Integer) nVar.a()).intValue());
                        if (((Integer) nVar.a()).intValue() == 0) {
                            N.this.I((String) nVar.b());
                        } else {
                            N.this.I((String) nVar.b());
                        }
                    } catch (Exception e10) {
                        C2961j.b("Error in continuation: " + e10);
                        eVar = this.f39348q;
                        if (eVar == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    e eVar2 = this.f39348q;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                    throw th;
                }
            }
            eVar = this.f39348q;
            if (eVar == null) {
                return;
            }
            eVar.a();
        }
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    class d implements p352wc.d<InstallReferrerResult> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f39350q;

        d(Context context) {
            this.f39350q = context;
        }

        @Override // p352wc.d
        public p352wc.g getContext() {
            return h.f48253q;
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            if (obj != null) {
                InstallReferrerResult installReferrerResult = (InstallReferrerResult) obj;
                C2953b.b(this.f39350q, installReferrerResult.getLatestRawReferrer(), installReferrerResult.getLatestClickTimestamp(), installReferrerResult.getLatestInstallTimestamp(), installReferrerResult.getAppStore(), Boolean.valueOf(installReferrerResult.getIsClickThrough()));
            }
        }
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    interface e {
        void a();
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    interface f {
        void a();
    }

    /* JADX INFO: compiled from: SystemObserver.java */
    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f39352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f39353b;

        @SuppressLint({"HardwareIds"})
        g(Context context, boolean z10) {
            this.f39353b = !z10;
            this.f39352a = "bnc_no_value";
            String string = (context == null || z10 || !TextUtils.isEmpty(z.d().f().e())) ? null : Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                if (z10) {
                    string = UUID.randomUUID().toString();
                } else {
                    String strN = A.C(context).N();
                    if (TextUtils.isEmpty(strN) || strN.equals("bnc_no_value")) {
                        strN = UUID.randomUUID().toString();
                        A.C(context).M0(strN);
                    }
                    string = strN;
                }
                this.f39353b = false;
            }
            this.f39352a = string;
        }

        String a() {
            return this.f39352a;
        }

        boolean b() {
            return this.f39353b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            g gVar = (g) obj;
            return this.f39352a.equals(gVar.f39352a) && this.f39353b == gVar.f39353b;
        }

        public int hashCode() {
            int i10 = ((this.f39353b ? 1 : 0) + 1) * 31;
            String str = this.f39352a;
            return i10 + (str == null ? 0 : str.hashCode());
        }
    }

    N() {
    }

    static g A(Context context, boolean z10) {
        return new g(context, z10);
    }

    static boolean B(Context context) {
        return "wifi".equalsIgnoreCase(k(context));
    }

    static boolean C() {
        return w().equalsIgnoreCase("amazon");
    }

    static boolean D(Context context) {
        try {
            int i10 = com.google.android.gms.common.d.f26709d;
            Object objInvoke = com.google.android.gms.common.d.class.getDeclaredMethod("isGooglePlayServicesAvailable", Context.class).invoke(com.google.android.gms.common.d.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]), context);
            return (objInvoke instanceof Integer) && ((Integer) objInvoke).intValue() == 0;
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + e10.getMessage());
            return false;
        }
    }

    static boolean E() {
        return w().equalsIgnoreCase("huawei");
    }

    static boolean F(Context context) {
        return E() && !D(context);
    }

    static boolean G(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                return false;
            }
            return !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty();
        } catch (Exception e10) {
            C2961j.b("Caught Exception, error obtaining PackageInfo " + e10.getMessage());
            return false;
        }
    }

    private void H(Context context, e eVar) {
        C2961j.i("setFireAdId");
        p127hc.a.a(context, new c(eVar));
    }

    private void b(Context context, e eVar) {
        if (p232oc.f.a("com.google.android.gms.ads.identifier.AdvertisingIdClient")) {
            p127hc.a.b(context, new b(eVar));
            return;
        }
        if (eVar != null) {
            eVar.a();
        }
        C2961j.i("Play Store advertising service not found. If not expected, import com.google.android.gms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    private void c(Context context, e eVar) {
        if (p232oc.f.a("com.huawei.hms.ads.identifier.AdvertisingIdClient")) {
            p127hc.a.c(context, new a(eVar));
            return;
        }
        if (eVar != null) {
            eVar.a();
        }
        C2961j.i("Huawei advertising service not found. If not expected, import com.huawei.hms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    static int f() {
        return Build.VERSION.SDK_INT;
    }

    static String g(Context context) {
        String strK = A.C(context).k();
        if (!TextUtils.isEmpty(strK) && !strK.equals("bnc_no_value")) {
            return strK;
        }
        String string = UUID.randomUUID().toString();
        A.C(context).o0(string);
        return string;
    }

    static String h(Context context) {
        String str;
        if (context != null) {
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                C2961j.b("Caught Exception, error obtaining AppVersion " + e10.getMessage());
                str = "";
            }
        } else {
            str = "";
        }
        return TextUtils.isEmpty(str) ? "bnc_no_value" : str;
    }

    static String i() {
        return System.getProperty("os.arch");
    }

    static String j(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (TextUtils.isEmpty(networkOperatorName)) {
            return null;
        }
        return networkOperatorName;
    }

    static String k(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        return activeNetworkInfo.getType() == 1 ? "wifi" : "mobile";
    }

    static String l() {
        return Build.DISPLAY;
    }

    static long m(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
            } catch (Exception e10) {
                C2961j.b("Caught Exception, error obtaining FirstInstallTime " + e10.getMessage());
            }
        }
        return 0L;
    }

    static String n() {
        return Locale.getDefault().getCountry();
    }

    static String o() {
        return Locale.getDefault().getLanguage();
    }

    static long q(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
            } catch (Exception e10) {
                C2961j.b("Caught Exception, error obtaining LastUpdateTime " + e10.getMessage());
            }
        }
        return 0L;
    }

    static String r() {
        String str = "";
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress.indexOf(58) < 0) {
                            str = hostAddress;
                            break;
                        }
                    }
                }
            }
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + e10.getMessage());
        }
        return str;
    }

    static String s() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }

    static String t(Context context) {
        if (!C()) {
            return "Android";
        }
        if (context == null) {
            return x().contains("AFT") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE";
        }
        return context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE";
    }

    static String u() {
        return Build.VERSION.RELEASE;
    }

    static String v(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            } catch (Exception e10) {
                C2961j.b("Caught Exception, error obtaining PackageName " + e10.getMessage());
            }
        }
        return "";
    }

    static String w() {
        return Build.MANUFACTURER;
    }

    static String x() {
        return Build.MODEL;
    }

    static DisplayMetrics y(Context context) {
        DisplayManager displayManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = null;
        if (context != null && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
            display = displayManager.getDisplay(0);
        }
        if (display != null) {
            display.getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    static String z(Context context) {
        UiModeManager uiModeManager;
        if (context != null) {
            try {
                uiModeManager = (UiModeManager) context.getSystemService("uimode");
            } catch (Exception e10) {
                C2961j.b("Caught Exception " + e10.getMessage());
                return "UI_MODE_TYPE_UNDEFINED";
            }
        } else {
            uiModeManager = null;
        }
        if (uiModeManager == null) {
            return "UI_MODE_TYPE_UNDEFINED";
        }
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return "UI_MODE_TYPE_NORMAL";
            case 2:
                return "UI_MODE_TYPE_DESK";
            case 3:
                return "UI_MODE_TYPE_CAR";
            case 4:
                return "UI_MODE_TYPE_TELEVISION";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "UI_MODE_TYPE_APPLIANCE";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "UI_MODE_TYPE_WATCH";
            default:
                return "UI_MODE_TYPE_UNDEFINED";
        }
    }

    void I(String str) {
        this.f39342a = str;
    }

    void J(int i10) {
        this.f39343b = i10;
    }

    public void a(Context context, e eVar) {
        if (C()) {
            H(context, eVar);
        } else if (F(context)) {
            c(context, eVar);
        } else {
            b(context, eVar);
        }
    }

    public void d(Context context, f fVar) {
        try {
            p127hc.c.b(context, new d(context));
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + e10.getMessage());
        } finally {
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    String e() {
        return this.f39342a;
    }

    int p() {
        return this.f39343b;
    }
}
