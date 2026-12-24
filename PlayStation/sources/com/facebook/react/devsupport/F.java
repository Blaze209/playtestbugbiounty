package com.facebook.react.devsupport;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.Inspector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InspectorPackagerConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public class F implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f24555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Inspector.LocalConnection> f24556b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24557c;

    /* JADX INFO: compiled from: InspectorPackagerConnection.java */
    class a implements Inspector.RemoteConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24558a;

        a(String str) {
            this.f24558a = str;
        }

        @Override // com.facebook.react.bridge.Inspector.RemoteConnection
        public void onDisconnect() {
            try {
                F.this.f24556b.remove(this.f24558a);
                F f10 = F.this;
                f10.l("disconnect", f10.k(this.f24558a));
            } catch (JSONException e10) {
                M4.a.K("InspectorPackagerConnection", "Couldn't send event to packager", e10);
            }
        }

        @Override // com.facebook.react.bridge.Inspector.RemoteConnection
        public void onMessage(String str) {
            try {
                F.this.m(this.f24558a, str);
            } catch (JSONException e10) {
                M4.a.K("InspectorPackagerConnection", "Couldn't send event to packager", e10);
            }
        }
    }

    /* JADX INFO: compiled from: InspectorPackagerConnection.java */
    private class b extends ke.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ke.z f24561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ke.H f24562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f24563d = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f24564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f24565f;

        /* JADX INFO: compiled from: InspectorPackagerConnection.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f24564e) {
                    return;
                }
                b.this.k();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.F$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InspectorPackagerConnection.java */
        class AsyncTaskC0309b extends AsyncTask<ke.H, Void, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f24568a;

            AsyncTaskC0309b(JSONObject jSONObject) {
                this.f24568a = jSONObject;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(ke.H... hArr) {
                if (hArr != null && hArr.length != 0) {
                    try {
                        hArr[0].b(this.f24568a.toString());
                    } catch (Exception e10) {
                        M4.a.K("InspectorPackagerConnection", "Couldn't send event to packager", e10);
                    }
                }
                return null;
            }
        }

        public b(String str) {
            this.f24560a = str;
        }

        private void h(String str, Throwable th) {
            M4.a.n("InspectorPackagerConnection", "Error occurred, shutting down websocket connection: " + str, th);
            F.this.e();
            j();
        }

        private void j() {
            ke.H h10 = this.f24562c;
            if (h10 != null) {
                try {
                    h10.e(1000, "End of session");
                } catch (Exception unused) {
                }
                this.f24562c = null;
            }
        }

        private void l() {
            if (this.f24564e) {
                throw new IllegalStateException("Can't reconnect closed client");
            }
            if (!this.f24565f) {
                M4.a.J("InspectorPackagerConnection", "Couldn't connect to packager, will silently retry");
                this.f24565f = true;
            }
            this.f24563d.postDelayed(new a(), 2000L);
        }

        @Override // ke.I
        public void a(ke.H h10, int i10, String str) {
            this.f24562c = null;
            F.this.e();
            if (this.f24564e) {
                return;
            }
            l();
        }

        @Override // ke.I
        public void c(ke.H h10, Throwable th, ke.D d10) {
            if (this.f24562c != null) {
                h("Websocket exception", th);
            }
            if (this.f24564e) {
                return;
            }
            l();
        }

        @Override // ke.I
        public void d(ke.H h10, String str) {
            try {
                F.this.i(new JSONObject(str));
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // ke.I
        public void f(ke.H h10, ke.D d10) {
            this.f24562c = h10;
        }

        public void i() {
            this.f24564e = true;
            ke.H h10 = this.f24562c;
            if (h10 != null) {
                try {
                    h10.e(1000, "End of session");
                } catch (Exception unused) {
                }
                this.f24562c = null;
            }
        }

        public void k() {
            if (this.f24564e) {
                throw new IllegalStateException("Can't connect closed client");
            }
            if (this.f24561b == null) {
                ke.z.a aVar = new ke.z.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.f24561b = aVar.f(10L, timeUnit).W(10L, timeUnit).S(0L, TimeUnit.MINUTES).c();
            }
            this.f24561b.E(new ke.B.a().l(this.f24560a).b(), this);
        }

        public void m(JSONObject jSONObject) {
            new AsyncTaskC0309b(jSONObject).execute(this.f24562c);
        }
    }

    public F(String str, String str2) {
        this.f24555a = new b(str);
        this.f24557c = str2;
    }

    private JSONArray f() throws JSONException {
        List<Inspector.Page> pages = Inspector.getPages();
        JSONArray jSONArray = new JSONArray();
        for (Inspector.Page page : pages) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", String.valueOf(page.getId()));
            jSONObject.put("title", page.getTitle());
            jSONObject.put("app", this.f24557c);
            jSONObject.put("vm", page.getVM());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private void g(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("pageId");
        if (this.f24556b.remove(string) != null) {
            throw new IllegalStateException("Already connected: " + string);
        }
        try {
            this.f24556b.put(string, Inspector.connect(Integer.parseInt(string), new a(string)));
        } catch (Exception e10) {
            M4.a.K("InspectorPackagerConnection", "Failed to open page: " + string, e10);
            l("disconnect", k(string));
        }
    }

    private void h(JSONObject jSONObject) throws JSONException {
        Inspector.LocalConnection localConnectionRemove = this.f24556b.remove(jSONObject.getString("pageId"));
        if (localConnectionRemove == null) {
            return;
        }
        localConnectionRemove.disconnect();
    }

    private void j(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("pageId");
        String string2 = jSONObject.getString("wrappedEvent");
        Inspector.LocalConnection localConnection = this.f24556b.get(string);
        if (localConnection != null) {
            localConnection.sendMessage(string2);
            return;
        }
        M4.a.J("InspectorPackagerConnection", "PageID " + string + " is disconnected. Dropping event: " + string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject k(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageId", str);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", str);
        jSONObject.put("payload", obj);
        this.f24555a.m(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageId", str);
        jSONObject.put("wrappedEvent", str2);
        l("wrappedEvent", jSONObject);
    }

    @Override // com.facebook.react.devsupport.E
    public void closeQuietly() {
        this.f24555a.i();
    }

    @Override // com.facebook.react.devsupport.E
    public void connect() {
        this.f24555a.k();
    }

    void e() {
        Iterator<Map.Entry<String, Inspector.LocalConnection>> it = this.f24556b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().disconnect();
        }
        this.f24556b.clear();
    }

    void i(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("event");
        string.hashCode();
        switch (string) {
            case "disconnect":
                h(jSONObject.getJSONObject("payload"));
                return;
            case "connect":
                g(jSONObject.getJSONObject("payload"));
                return;
            case "wrappedEvent":
                j(jSONObject.getJSONObject("payload"));
                return;
            case "getPages":
                l("getPages", f());
                return;
            default:
                throw new IllegalArgumentException("Unknown event: " + string);
        }
    }

    @Override // com.facebook.react.devsupport.E
    public void sendEventToAllConnections(String str) {
        Iterator<Map.Entry<String, Inspector.LocalConnection>> it = this.f24556b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().sendMessage(str);
        }
    }
}
