package Sa;

import Ob.o;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import com.sony.sie.mps.rn.account.nauth.d;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import p079eb.e;
import p079eb.f;
import p079eb.h;

/* JADX INFO: compiled from: Prefetcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f7985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f7986d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7987a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f7988b = Executors.newSingleThreadExecutor();

    static {
        HashMap map = new HashMap();
        map.put("token_format", "jwt");
        map.put("support_scheme", "sneiprls");
        map.put("service_logo", "ps");
        map.put("access_type", "offline");
        map.put("elements_visibility", "no_aclink");
        map.put("enable_scheme_error_code", "true");
        map.put("turnOnTrustedBrowser", "true");
        f7986d = Collections.unmodifiableMap(map);
    }

    private a() {
    }

    private String a(Context context, Xa.a aVar, String str) {
        try {
            Wa.b.c(context, aVar);
            return com.sony.sie.metropolis.credential.a.b().a(context, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized a b() {
        try {
            if (f7985c == null) {
                f7985c = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7985c;
    }

    private d e(String str) {
        try {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : f7986d.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            JSONObject jSONObject = new JSONObject(str);
            return new d(false, null, jSONObject.getString("client_id"), jSONObject.getString("client_secret"), jSONObject.getString("redirect_uri"), jSONObject.getString("scope"), jSONObject.getString("service_entity"), bundle);
        } catch (JSONException unused) {
            return null;
        }
    }

    public void c(ReactContext reactContext) {
        String strB = b.b();
        if (reactContext == null || TextUtils.isEmpty(strB)) {
            return;
        }
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = new NativeTelemetryEventEmitter((ReactApplicationContext) reactContext);
        HashMap map = new HashMap();
        map.put("errorMessage", strB);
        map.put("severity", LogEvent.LEVEL_INFO);
        map.put("mobileFeatureArea", "authentication");
        nativeTelemetryEventEmitter.sendApplicationError(map);
        b.a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    public void d(Context context, Xa.a aVar, String str) {
        String str2;
        if (this.f7987a) {
            return;
        }
        this.f7987a = true;
        try {
            JSONObject jSONObject = new JSONObject(com.playstation.persistent.a.e(context).f("top_config")).getJSONObject("overrides").getJSONObject("features");
            if (jSONObject.has("dars")) {
                Db.d.c(jSONObject.getBoolean("dars"));
            } else {
                Db.d.c(false);
            }
        } catch (NullPointerException e10) {
            e = e10;
            if (e instanceof NullPointerException) {
                str2 = "Android:Prefetcher:no top_config in persistent storage";
            } else {
                str2 = "";
            }
            if (e instanceof JSONException) {
                str2 = "Android:Prefetcher:top_config:DARS key not found";
            }
            o.o(getClass().getSimpleName(), str2, new Object[0]);
            Db.d.c(false);
            b.c(str2);
        } catch (JSONException e11) {
            e = e11;
            if (e instanceof NullPointerException) {
                str2 = "Android:Prefetcher:no top_config in persistent storage";
            } else {
                str2 = "";
            }
            if (e instanceof JSONException) {
                str2 = "Android:Prefetcher:top_config:DARS key not found";
            }
            o.o(getClass().getSimpleName(), str2, new Object[0]);
            Db.d.c(false);
            b.c(str2);
        }
        String strA = a(context, aVar, str);
        if (strA == null) {
            return;
        }
        com.sony.sie.mps.rn.account.nauth.a aVar2 = new com.sony.sie.mps.rn.account.nauth.a(context, aVar);
        d dVarE = e(strA);
        if (dVarE == null) {
            return;
        }
        try {
            aVar2.a(this.f7988b, 60000, dVarE);
        } catch (e | f | h unused) {
        }
    }
}
