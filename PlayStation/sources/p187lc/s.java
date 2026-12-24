package p187lc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BranchUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f39512a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f39513b;

    /* JADX INFO: compiled from: BranchUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JSONObject f39514a;

        public a(JSONObject jSONObject) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2 = new JSONObject(jSONObject.toString());
            } catch (JSONException e10) {
                C2961j.a(e10.getMessage());
            }
            this.f39514a = jSONObject2;
        }

        public JSONObject a() {
            return this.f39514a;
        }

        public Object b(String str) {
            Object objOpt = this.f39514a.opt(str);
            this.f39514a.remove(str);
            return objOpt;
        }

        public boolean c(String str) {
            boolean zOptBoolean = this.f39514a.optBoolean(str);
            this.f39514a.remove(str);
            return zOptBoolean;
        }

        public Double d(String str, Double d10) {
            if (!this.f39514a.has(str)) {
                return d10;
            }
            Double dValueOf = Double.valueOf(this.f39514a.optDouble(str));
            this.f39514a.remove(str);
            return dValueOf;
        }

        public Integer e(String str, Integer num) {
            if (!this.f39514a.has(str)) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.f39514a.optInt(str));
            this.f39514a.remove(str);
            return numValueOf;
        }

        public JSONArray f(String str) {
            JSONArray jSONArrayOptJSONArray = this.f39514a.optJSONArray(str);
            this.f39514a.remove(str);
            return jSONArrayOptJSONArray;
        }

        public long g(String str) {
            long jOptLong = this.f39514a.optLong(str);
            this.f39514a.remove(str);
            return jOptLong;
        }

        public String h(String str) {
            String strOptString = this.f39514a.optString(str);
            this.f39514a.remove(str);
            return strOptString;
        }
    }

    static boolean a(Context context) {
        if (!f39512a && f39513b == null) {
            C2959h c2959hE = C2959h.e(context);
            if (c2959hE.j(C2959h.a.useTestInstance)) {
                Boolean boolH = c2959hE.h();
                f39512a = boolH != null ? boolH.booleanValue() : false;
            } else {
                f39512a = h(context);
            }
            f39513b = Boolean.valueOf(f39512a);
        }
        return f39512a;
    }

    public static int b(Context context, int i10) {
        return Math.round(i10 * (context.getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    public static boolean c(Context context) {
        C2959h c2959hE = C2959h.e(context);
        if (c2959hE.i()) {
            return Boolean.TRUE.equals(c2959hE.c());
        }
        return false;
    }

    public static Drawable d(Context context, int i10) {
        return context.getResources().getDrawable(i10, context.getTheme());
    }

    public static boolean e(Context context) {
        C2959h c2959hE = C2959h.e(context);
        if (c2959hE.i()) {
            return Boolean.TRUE.equals(c2959hE.d());
        }
        return false;
    }

    public static boolean f() {
        return f39512a;
    }

    public static String g(Context context) {
        C2959h c2959hE = C2959h.e(context);
        String strB = c2959hE.i() ? c2959hE.b() : null;
        if (strB != null) {
            return strB;
        }
        String str = f() ? "io.branch.sdk.BranchKey.test" : "io.branch.sdk.BranchKey";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && (strB = bundle.getString(str)) == null && f()) {
                strB = applicationInfo.metaData.getString("io.branch.sdk.BranchKey");
            }
        } catch (PackageManager.NameNotFoundException e10) {
            C2961j.a(e10.getMessage());
        }
        if (strB != null) {
            return strB;
        }
        Resources resources = context.getResources();
        return resources.getString(resources.getIdentifier(str, "string", context.getPackageName()));
    }

    private static boolean h(Context context) {
        boolean z10;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.containsKey("io.branch.sdk.TestMode")) {
                Resources resources = context.getResources();
                z10 = Boolean.parseBoolean(resources.getString(resources.getIdentifier("io.branch.sdk.TestMode", "string", context.getPackageName())));
            } else {
                z10 = applicationInfo.metaData.getBoolean("io.branch.sdk.TestMode", false);
            }
            return z10;
        } catch (Exception unused) {
            return f39512a;
        }
    }

    public static void i(Context context) {
        C2955d.C0(C2959h.e(context).a());
    }

    static void j(boolean z10) {
        f39512a = z10;
    }
}
