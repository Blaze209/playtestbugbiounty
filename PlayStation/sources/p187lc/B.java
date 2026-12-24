package p187lc;

import android.net.Uri;
import app.notifee.core.event.BlockStateEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReferringUrlUtility.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\nJ#\u0010\u001f\u001a\u00020\b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001d2\u0006\u0010!\u001a\u00020\bH\u0001¢\u0006\u0004\b\"\u0010#R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'¨\u0006)"}, d2 = {"Llc/B;", "", "Llc/A;", "prefHelper", "<init>", "(Llc/A;)V", "Llc/C;", "request", "Lorg/json/JSONObject;", "a", "(Llc/C;)Lorg/json/JSONObject;", "", "paramName", "", "g", "(Ljava/lang/String;)Z", "Llc/r;", "e", "(Ljava/lang/String;)Llc/r;", "", "c", "(Ljava/lang/String;)J", "Lqc/E;", "b", "()V", "urlString", "h", "(Ljava/lang/String;)V", "f", "", "urlQueryParameters", "i", "(Ljava/util/Map;)Lorg/json/JSONObject;", "json", "d", "(Lorg/json/JSONObject;)Ljava/util/Map;", "Ljava/util/Map;", "Llc/A;", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<String, BranchUrlQueryParameter> urlQueryParameters;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private A prefHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat dateFormat;

    public B(A prefHelper) {
        l.g(prefHelper, "prefHelper");
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
        this.prefHelper = prefHelper;
        JSONObject jSONObjectQ = prefHelper.Q();
        l.f(jSONObjectQ, "prefHelper.referringURLQueryParameters");
        this.urlQueryParameters = d(jSONObjectQ);
        b();
    }

    private final JSONObject a(C request) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if ((request instanceof G) || (request instanceof J)) {
            Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
            v vVar = v.Gclid;
            BranchUrlQueryParameter branchUrlQueryParameter = map.get(vVar.d());
            if (branchUrlQueryParameter != null && branchUrlQueryParameter.getValue() != null && !l.c(branchUrlQueryParameter.getValue(), "bnc_no_value")) {
                long time = new Date().getTime();
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                Long lValueOf = timestamp != null ? Long.valueOf(timestamp.getTime()) : null;
                long validityWindow = branchUrlQueryParameter.getValidityWindow() * 1000;
                if (lValueOf != null) {
                    if (branchUrlQueryParameter.getValidityWindow() == 0 || time < lValueOf.longValue() + validityWindow) {
                        jSONObject.put(vVar.d(), branchUrlQueryParameter.getValue());
                        if (request instanceof J) {
                            jSONObject.put(v.IsDeeplinkGclid.d(), branchUrlQueryParameter.getIsDeepLink());
                        }
                        branchUrlQueryParameter.f(false);
                        this.prefHelper.N0(i(this.urlQueryParameters));
                    } else {
                        this.urlQueryParameters.remove(vVar.d());
                        this.prefHelper.N0(i(this.urlQueryParameters));
                    }
                }
            }
        }
        return jSONObject;
    }

    private final void b() {
        String strO;
        Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
        v vVar = v.Gclid;
        BranchUrlQueryParameter branchUrlQueryParameter = map.get(vVar.d());
        if ((branchUrlQueryParameter != null ? branchUrlQueryParameter.getValue() : null) != null || (strO = this.prefHelper.O()) == null || l.c(strO, "bnc_no_value")) {
            return;
        }
        BranchUrlQueryParameter branchUrlQueryParameter2 = new BranchUrlQueryParameter(vVar.d(), strO, new Date(), false, this.prefHelper.P());
        Map<String, BranchUrlQueryParameter> map2 = this.urlQueryParameters;
        String strD = vVar.d();
        l.f(strD, "Gclid.key");
        map2.put(strD, branchUrlQueryParameter2);
        this.prefHelper.N0(i(this.urlQueryParameters));
        this.prefHelper.b();
        C2961j.i("Updated old Gclid (" + strO + ") to new BranchUrlQueryParameter (" + branchUrlQueryParameter2 + ')');
    }

    private final long c(String paramName) {
        if (l.c(paramName, v.Gclid.d())) {
            return this.prefHelper.P() / 1000;
        }
        return 0L;
    }

    private final BranchUrlQueryParameter e(String paramName) {
        BranchUrlQueryParameter branchUrlQueryParameter = this.urlQueryParameters.get(paramName);
        return branchUrlQueryParameter == null ? new BranchUrlQueryParameter(paramName, null, null, false, 0L, 30, null) : branchUrlQueryParameter;
    }

    private final boolean g(String paramName) {
        String lowerCase = paramName.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return C3181o.e(v.Gclid.d()).contains(lowerCase);
    }

    public final Map<String, BranchUrlQueryParameter> d(JSONObject json) {
        l.g(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = json.keys();
            while (itKeys.hasNext()) {
                JSONObject jSONObject = json.getJSONObject(itKeys.next());
                BranchUrlQueryParameter branchUrlQueryParameter = new BranchUrlQueryParameter(null, null, null, false, 0L, 31, null);
                branchUrlQueryParameter.g(jSONObject.getString("name"));
                if (jSONObject.has("value")) {
                    branchUrlQueryParameter.j(jSONObject.getString("value"));
                }
                if (jSONObject.has("timestamp")) {
                    try {
                        try {
                            try {
                                branchUrlQueryParameter.h(this.dateFormat.parse(jSONObject.getString("timestamp")));
                            } catch (ParseException e10) {
                                e = e10;
                                C2961j.b("Caught JSONException when parsing referring URL query parameter timestamp " + e.getMessage());
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            C2961j.b("Caught JSONException when deserializing JSON for referring URL query parameters " + e.getMessage());
                            return linkedHashMap;
                        }
                    } catch (ParseException e12) {
                        e = e12;
                    }
                }
                if (jSONObject.has("validityWindow")) {
                    branchUrlQueryParameter.i(jSONObject.getLong("validityWindow"));
                }
                if (jSONObject.has("isDeeplink")) {
                    branchUrlQueryParameter.f(jSONObject.getBoolean("isDeeplink"));
                } else {
                    branchUrlQueryParameter.f(false);
                }
                String name = branchUrlQueryParameter.getName();
                if (name != null) {
                    linkedHashMap.put(name, branchUrlQueryParameter);
                }
            }
        } catch (JSONException e13) {
            e = e13;
        }
        return linkedHashMap;
    }

    public final JSONObject f(C request) throws JSONException {
        l.g(request, "request");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectA = a(request);
        if (jSONObjectA.length() > 0) {
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                l.f(key, "key");
                Object obj = jSONObjectA.get(key);
                l.f(obj, "gclid.get(key)");
                linkedHashMap.put(key, obj);
            }
        }
        return new JSONObject(linkedHashMap);
    }

    public final void h(String urlString) {
        l.g(urlString, "urlString");
        if (C2955d.V().p0()) {
            C2961j.a("Skipping referring URL query parameter parsing due to disabled tracking.");
            return;
        }
        Uri uri = Uri.parse(urlString);
        if (!uri.isHierarchical()) {
            C2961j.a("Skipping referring URL query parameter parsing because the URI is not hierarchical. URI: " + urlString);
            return;
        }
        for (String originalParamName : uri.getQueryParameterNames()) {
            l.f(originalParamName, "originalParamName");
            String lowerCase = originalParamName.toLowerCase(Locale.ROOT);
            l.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String queryParameter = uri.getQueryParameter(originalParamName);
            C2961j.i("Found URL Query Parameter - Key: " + lowerCase + ", Value: " + queryParameter);
            if (g(lowerCase)) {
                BranchUrlQueryParameter branchUrlQueryParameterE = e(lowerCase);
                branchUrlQueryParameterE.j(queryParameter);
                branchUrlQueryParameterE.h(new Date());
                branchUrlQueryParameterE.f(true);
                if (branchUrlQueryParameterE.getValidityWindow() == 0) {
                    branchUrlQueryParameterE.i(c(lowerCase));
                }
                this.urlQueryParameters.put(lowerCase, branchUrlQueryParameterE);
            }
        }
        this.prefHelper.N0(i(this.urlQueryParameters));
        C2961j.i("Current referringURLQueryParameters: " + this.prefHelper.Q());
    }

    public final JSONObject i(Map<String, BranchUrlQueryParameter> urlQueryParameters) {
        l.g(urlQueryParameters, "urlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        try {
            for (BranchUrlQueryParameter branchUrlQueryParameter : urlQueryParameters.values()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", branchUrlQueryParameter.getName());
                Object value = branchUrlQueryParameter.getValue();
                if (value == null) {
                    value = JSONObject.NULL;
                }
                jSONObject2.put("value", value);
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                jSONObject2.put("timestamp", timestamp != null ? this.dateFormat.format(timestamp) : null);
                jSONObject2.put("isDeeplink", branchUrlQueryParameter.getIsDeepLink());
                jSONObject2.put("validityWindow", branchUrlQueryParameter.getValidityWindow());
                jSONObject.put(String.valueOf(branchUrlQueryParameter.getName()), jSONObject2);
            }
        } catch (JSONException e10) {
            C2961j.b("Caught JSONException when serializing JSON for referring URL query parameters " + e10.getMessage());
        }
        return jSONObject;
    }
}
