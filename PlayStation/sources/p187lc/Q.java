package p187lc;

import android.content.Context;
import android.net.TrafficStats;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UniversalResourceAnalyser.java */
/* JADX INFO: loaded from: classes2.dex */
class Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static JSONObject f39355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Q f39356d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f39357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f39358b;

    /* JADX INFO: compiled from: UniversalResourceAnalyser.java */
    private static class b extends AbstractAsyncTaskC2957f<Void, Void, JSONObject> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f39359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f39360b;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:25:0x0082  */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JSONObject doInBackground(Void... voidArr) throws Throwable {
            HttpsURLConnection httpsURLConnection;
            Exception e10;
            TrafficStats.setThreadStatsTag(0);
            JSONObject jSONObject = new JSONObject();
            HttpsURLConnection httpsURLConnection2 = null;
            try {
                try {
                    httpsURLConnection = (HttpsURLConnection) new URL("%sdk/uriskiplist_v#.json".replace("%", A.r()).replace("#", Integer.toString(Q.f39355c.optInt("version") + 1))).openConnection();
                    try {
                        httpsURLConnection.setConnectTimeout(1500);
                        httpsURLConnection.setReadTimeout(1500);
                        if (httpsURLConnection.getResponseCode() == 200 && httpsURLConnection.getInputStream() != null) {
                            jSONObject = new JSONObject(new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream())).readLine());
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        C2961j.a(e10.getMessage());
                        if (httpsURLConnection != null) {
                        }
                        return jSONObject;
                    }
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection2 = httpsURLConnection;
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e12) {
                httpsURLConnection = null;
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
            httpsURLConnection.disconnect();
            return jSONObject;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            super.onPostExecute(jSONObject);
            if (jSONObject.optInt("version") > Q.f39355c.optInt("version")) {
                JSONObject unused = Q.f39355c = jSONObject;
                this.f39359a.R0("skip_url_format_key", Q.f39355c.toString());
            }
        }

        private b(Context context) {
            this.f39360b = 1500;
            this.f39359a = A.C(context);
        }
    }

    private Q(Context context) {
        JSONObject jSONObject = new JSONObject();
        this.f39358b = jSONObject;
        try {
            jSONObject.putOpt("version", 0);
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt("uri_skip_list", jSONArray);
            jSONArray.put("^fb\\d+:((?!campaign_ids).)*$");
            jSONArray.put("^li\\d+:");
            jSONArray.put("^pdk\\d+:");
            jSONArray.put("^twitterkit-.*:");
            jSONArray.put("^com\\.googleusercontent\\.apps\\.\\d+-.*:\\/oauth");
            jSONArray.put("^(?i)(?!(http|https):).*(:|:.*\\b)(password|o?auth|o?auth.?token|access|access.?token)\\b");
            jSONArray.put("^(?i)((http|https):\\/\\/).*[\\/|?|#].*\\b(password|o?auth|o?auth.?token|access|access.?token)\\b");
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
        }
        f39355c = f(context);
        this.f39357a = new ArrayList<>();
    }

    public static Q d(Context context) {
        if (f39356d == null) {
            f39356d = new Q(context);
        }
        return f39356d;
    }

    private JSONObject f(Context context) {
        A aC = A.C(context);
        JSONObject jSONObject = new JSONObject();
        String strW = aC.W("skip_url_format_key");
        if (TextUtils.isEmpty(strW) || "bnc_no_value".equals(strW)) {
            return this.f39358b;
        }
        try {
            return new JSONObject(strW);
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
            return jSONObject;
        }
    }

    void c(Context context) {
        try {
            new b(context).a(new Void[0]);
        } catch (Exception e10) {
            C2961j.a(e10.getMessage());
        }
    }

    String e(String str) {
        String string;
        try {
            JSONArray jSONArrayOptJSONArray = f39355c.optJSONArray("uri_skip_list");
            if (jSONArrayOptJSONArray == null) {
                string = null;
                break;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= jSONArrayOptJSONArray.length()) {
                    string = null;
                    break;
                }
                try {
                    string = jSONArrayOptJSONArray.getString(i10);
                    if (Pattern.compile(string).matcher(str).find()) {
                        break;
                    }
                    i10++;
                } catch (JSONException e10) {
                    C2961j.a(e10.getMessage());
                }
            }
            if (string == null) {
                if (this.f39357a.size() <= 0) {
                    return str;
                }
                Iterator<String> it = this.f39357a.iterator();
                while (it.hasNext()) {
                    if (str.matches(it.next())) {
                        return str;
                    }
                }
            }
            return string;
        } catch (Exception unused) {
            return str;
        }
    }
}
