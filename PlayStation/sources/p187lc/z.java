package p187lc;

import android.app.UiModeManager;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import org.json.JSONException;
import org.json.JSONObject;
import p352wc.d;
import p352wc.g;
import p352wc.h;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes2.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f39757a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f39758b;

    /* JADX INFO: compiled from: DeviceInfo.java */
    class a implements d<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject f39759q;

        a(JSONObject jSONObject) {
            this.f39759q = jSONObject;
        }

        @Override // p352wc.d
        public g getContext() {
            return h.f48253q;
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            if (obj != null) {
                C2955d.f39396x = (String) obj;
                C2961j.i("onUserAgentStringFetchFinished getUserAgentSync resumeWith releasing lock");
                try {
                    this.f39759q.put(v.UserAgent.d(), C2955d.f39396x);
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                }
            }
            C2955d.V().f39406h.A(C.b.USER_AGENT_STRING_LOCK);
            C2955d.V().f39406h.w("onUserAgentStringFetchFinished");
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    class b implements d<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject f39761q;

        b(JSONObject jSONObject) {
            this.f39761q = jSONObject;
        }

        @Override // p352wc.d
        public g getContext() {
            return h.f48253q;
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            if (obj != null) {
                C2955d.f39396x = (String) obj;
                C2961j.i("onUserAgentStringFetchFinished getUserAgentAsync resumeWith releasing lock");
                try {
                    this.f39761q.put(v.UserAgent.d(), C2955d.f39396x);
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                }
            }
            C2955d.V().f39406h.A(C.b.USER_AGENT_STRING_LOCK);
            C2955d.V().f39406h.w("getUserAgentAsync resumeWith");
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    private class c extends N {
        public c() {
        }
    }

    z(Context context) {
        this.f39758b = context;
    }

    static z d() {
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return null;
        }
        return c2955dV.R();
    }

    public static boolean g(String str) {
        return TextUtils.isEmpty(str) || str.equals("bnc_no_value");
    }

    private void j(JSONObject jSONObject) {
        C2961j.i("setPostUserAgent " + Thread.currentThread().getName());
        try {
            if (!TextUtils.isEmpty(C2955d.f39396x)) {
                C2961j.i("userAgent was cached: " + C2955d.f39396x);
                jSONObject.put(v.UserAgent.d(), C2955d.f39396x);
                C2955d.V().f39406h.A(C.b.USER_AGENT_STRING_LOCK);
                C2955d.V().f39406h.w("setPostUserAgent");
            } else if (C2955d.f39395w) {
                C2961j.i("Start invoking getUserAgentSync from thread " + Thread.currentThread().getName());
                p127hc.b.c(this.f39758b, new a(jSONObject));
            } else {
                p127hc.b.b(this.f39758b, new b(jSONObject));
            }
        } catch (Exception e10) {
            C2961j.j("Caught exception trying to set userAgent " + e10.getMessage());
        }
    }

    public String a() {
        return N.h(this.f39758b);
    }

    public long b() {
        return N.m(this.f39758b);
    }

    public N.g c() {
        f();
        return N.A(this.f39758b, C2955d.j0());
    }

    public long e() {
        return N.q(this.f39758b);
    }

    N f() {
        return this.f39757a;
    }

    public boolean h() {
        return N.G(this.f39758b);
    }

    boolean i() {
        UiModeManager uiModeManager = (UiModeManager) this.f39758b.getSystemService("uimode");
        if (uiModeManager != null) {
            return uiModeManager.getCurrentModeType() == 4;
        }
        C2961j.i("uiModeManager is null, mark this as a non-TV device by default.");
        return false;
    }

    void k(C c10, JSONObject jSONObject) {
        try {
            N.g gVarC = c();
            if (!g(gVarC.a())) {
                jSONObject.put(v.HardwareID.d(), gVarC.a());
                jSONObject.put(v.IsHardwareIDReal.d(), gVarC.b());
            }
            String strG = N.g(this.f39758b);
            if (!g(strG)) {
                jSONObject.put(v.AnonID.d(), strG);
            }
            String strW = N.w();
            if (!g(strW)) {
                jSONObject.put(v.Brand.d(), strW);
            }
            String strX = N.x();
            if (!g(strX)) {
                jSONObject.put(v.Model.d(), strX);
            }
            DisplayMetrics displayMetricsY = N.y(this.f39758b);
            jSONObject.put(v.ScreenDpi.d(), displayMetricsY.densityDpi);
            jSONObject.put(v.ScreenHeight.d(), displayMetricsY.heightPixels);
            jSONObject.put(v.ScreenWidth.d(), displayMetricsY.widthPixels);
            jSONObject.put(v.WiFi.d(), N.B(this.f39758b));
            jSONObject.put(v.UIMode.d(), N.z(this.f39758b));
            String strT = N.t(this.f39758b);
            if (!g(strT)) {
                jSONObject.put(v.OS.d(), strT);
            }
            jSONObject.put(v.APILevel.d(), N.f());
            if (C2955d.Z() != null) {
                jSONObject.put(v.PluginName.d(), C2955d.Z());
                jSONObject.put(v.PluginVersion.d(), C2955d.a0());
            }
            String strN = N.n();
            if (!TextUtils.isEmpty(strN)) {
                jSONObject.put(v.Country.d(), strN);
            }
            String strO = N.o();
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put(v.Language.d(), strO);
            }
            String strR = N.r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObject.put(v.LocalIP.d(), strR);
            }
            if (c10.r()) {
                jSONObject.put(v.CPUType.d(), N.i());
                jSONObject.put(v.DeviceBuildId.d(), N.l());
                jSONObject.put(v.Locale.d(), N.s());
                jSONObject.put(v.ConnectionType.d(), N.k(this.f39758b));
                jSONObject.put(v.DeviceCarrier.d(), N.j(this.f39758b));
                jSONObject.put(v.OSVersionAndroid.d(), N.u());
            }
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException" + e10.getMessage());
        }
    }

    void l(C c10, A a10, JSONObject jSONObject) {
        try {
            N.g gVarC = c();
            if (!g(gVarC.a())) {
                jSONObject.put(v.AndroidID.d(), gVarC.a());
            }
            String strG = N.g(this.f39758b);
            if (!g(strG)) {
                jSONObject.put(v.AnonID.d(), strG);
            }
            String strW = N.w();
            if (!g(strW)) {
                jSONObject.put(v.Brand.d(), strW);
            }
            String strX = N.x();
            if (!g(strX)) {
                jSONObject.put(v.Model.d(), strX);
            }
            DisplayMetrics displayMetricsY = N.y(this.f39758b);
            jSONObject.put(v.ScreenDpi.d(), displayMetricsY.densityDpi);
            jSONObject.put(v.ScreenHeight.d(), displayMetricsY.heightPixels);
            jSONObject.put(v.ScreenWidth.d(), displayMetricsY.widthPixels);
            jSONObject.put(v.UIMode.d(), N.z(this.f39758b));
            String strT = N.t(this.f39758b);
            if (!g(strT)) {
                jSONObject.put(v.OS.d(), strT);
            }
            jSONObject.put(v.APILevel.d(), N.f());
            if (C2955d.Z() != null) {
                jSONObject.put(v.PluginName.d(), C2955d.Z());
                jSONObject.put(v.PluginVersion.d(), C2955d.a0());
            }
            String strN = N.n();
            if (!TextUtils.isEmpty(strN)) {
                jSONObject.put(v.Country.d(), strN);
            }
            String strO = N.o();
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put(v.Language.d(), strO);
            }
            String strR = N.r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObject.put(v.LocalIP.d(), strR);
            }
            if (a10 != null) {
                if (!g(a10.M())) {
                    jSONObject.put(v.RandomizedDeviceToken.d(), a10.M());
                }
                String strX2 = a10.x();
                if (!g(strX2)) {
                    jSONObject.put(v.DeveloperIdentity.d(), strX2);
                }
                Object objN = a10.n();
                if (!"bnc_no_value".equals(objN)) {
                    jSONObject.put(v.App_Store.d(), objN);
                }
            }
            jSONObject.put(v.AppVersion.d(), a());
            jSONObject.put(v.SDK.d(), "android");
            jSONObject.put(v.SdkVersion.d(), C2955d.c0());
            j(jSONObject);
            if (c10 instanceof E) {
                jSONObject.put(v.LATDAttributionWindow.d(), ((E) c10).Q());
            }
            if (c10.r()) {
                jSONObject.put(v.CPUType.d(), N.i());
                jSONObject.put(v.DeviceBuildId.d(), N.l());
                jSONObject.put(v.Locale.d(), N.s());
                jSONObject.put(v.ConnectionType.d(), N.k(this.f39758b));
                jSONObject.put(v.DeviceCarrier.d(), N.j(this.f39758b));
                jSONObject.put(v.OSVersionAndroid.d(), N.u());
            }
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException" + e10.getMessage());
        }
    }
}
