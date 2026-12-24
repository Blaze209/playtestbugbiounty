package com.sony.sie.mps.rn.account.ls.module;

import Db.c;
import Ya.d;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p079eb.f;

/* JADX INFO: compiled from: LandspeederResponseUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, String> f30022a;

    static {
        HashMap<String, String> map = new HashMap<>();
        f30022a = map;
        map.put("ndb", "versa_http_status_code");
        map.put("Lqz", "versa_error");
        map.put("Lqz", "versa_error_code");
        map.put("pob", "versa_error_description");
        map.put("mzX", "pdr_scheme_error");
    }

    public static WritableMap a(Bundle bundle) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        String string = bundle.getString("authtoken");
        String string2 = bundle.getString("pl1");
        long j10 = bundle.getLong("SRQ");
        String string3 = bundle.getString("V4e");
        writableMapCreateMap.putString("access_token", string);
        writableMapCreateMap.putString("user_id", string2);
        writableMapCreateMap.putDouble("expiry_date", j10);
        if (string3 != null) {
            writableMapCreateMap.putString("id_token", string3);
        }
        return writableMapCreateMap;
    }

    public static WritableMap b(Bundle bundle) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("code", bundle.getString("authtoken"));
        return writableMapCreateMap;
    }

    public static Ya.b c(Bundle bundle) {
        return new Ya.b(d.a(l(bundle).getInt("9qz")), i(bundle));
    }

    static Ya.b d(Exception exc) {
        int iK = k(exc);
        return new Ya.b(d.a(iK), j(exc, iK));
    }

    static Ya.b e(String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("9qz", 1879048193);
        bundle.putString("web_view_name", str);
        return c(bundle);
    }

    static WritableMap f(Boolean bool) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("result", bool.booleanValue());
        return writableMapCreateMap;
    }

    public static WritableMap g(Bundle bundle) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        String string = bundle.getString("cSf");
        String string2 = bundle.getString("bRt");
        long j10 = bundle.getLong("l3g");
        writableMapCreateMap.putString("npsso", string);
        writableMapCreateMap.putString("dars", string2);
        writableMapCreateMap.putString("npsso_expires", String.valueOf(j10));
        return writableMapCreateMap;
    }

    static WritableMap h(int i10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("sso_validation_state", i10);
        return writableMapCreateMap;
    }

    private static String i(Bundle bundle) {
        int i10 = bundle.getInt("9qz");
        String string = bundle.containsKey("errorMessage") ? bundle.getString("errorMessage") : d.a(i10);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", i10);
            jSONObject.put("message", string);
            jSONObject.put("is_network_error", c.f(i10).d());
            for (Map.Entry<String, String> entry : f30022a.entrySet()) {
                String key = entry.getKey();
                if (bundle.containsKey(key)) {
                    jSONObject.put(entry.getValue(), bundle.get(key));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("platform", "android");
            jSONObject2.put("with_intent", bundle.containsKey("intent"));
            String string2 = bundle.getString("webViewName");
            if (!TextUtils.isEmpty(string2)) {
                jSONObject2.put("web_view_name", string2);
            }
            jSONObject.put("native_error_info", jSONObject2);
            return jSONObject.toString(0);
        } catch (JSONException unused) {
            return "{ \"reason_code\":-1895825153,\"message\":\"An internal error has occurred\" }";
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    private static String j(Exception exc, int i10) {
        String message;
        HashMap map = new HashMap();
        if (exc instanceof OperationCanceledException) {
            message = "The operation was canceled";
        } else if (exc instanceof AuthenticatorException) {
            message = exc.getCause().getMessage();
            if (exc.getCause() instanceof IllegalStateException) {
                if (TextUtils.isEmpty(message)) {
                    message = "Invalid state";
                }
            } else if (exc.getCause() instanceof IllegalArgumentException) {
                if (TextUtils.isEmpty(message)) {
                    message = "Invalid argument was specified";
                }
            } else if (!(exc.getCause() instanceof UnsupportedOperationException)) {
                message = "An internal error has occurred";
            } else if (TextUtils.isEmpty(message)) {
                message = "Unsupported operation was specified";
            }
        } else if (exc instanceof f) {
            map.put("insufficient_permissions", Arrays.toString(((f) exc).a()));
            message = "Permissions to run application is not granted";
        } else {
            message = "An internal error has occurred";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", i10);
            jSONObject.put("message", message);
            jSONObject.put("is_network_error", c.f(i10).d());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("platform", "android");
            jSONObject2.put("domain", exc.getClass().getSimpleName());
            jSONObject2.put("description", exc.getMessage());
            Throwable cause = exc.getCause();
            if (cause != null) {
                jSONObject2.put("cause_domain", cause.getClass().getCanonicalName());
                jSONObject2.put("cause_description", cause.getMessage());
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put("native_error_info", jSONObject2);
            return jSONObject.toString(0);
        } catch (JSONException unused) {
            return "{ \"reason_code\":-1895825153,\"message\":\"An internal error has occurred\" }";
        }
    }

    private static int k(Exception exc) {
        if (exc instanceof OperationCanceledException) {
            return -2146500607;
        }
        if (!(exc instanceof AuthenticatorException)) {
            return -1895825153;
        }
        if (exc.getCause() instanceof IllegalStateException) {
            return -2131755001;
        }
        return ((exc.getCause() instanceof IllegalArgumentException) || (exc.getCause() instanceof UnsupportedOperationException)) ? -2131755002 : -1895825153;
    }

    private static Bundle l(Bundle bundle) {
        if (bundle.getInt("9qz") == -2147352573) {
            bundle.putInt("9qz", -2147352575);
        }
        return bundle;
    }
}
