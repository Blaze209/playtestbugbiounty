package B6;

import android.net.Uri;
import io.branch.rnbranch.RNBranchModule;
import java.util.Map;
import org.json.JSONObject;
import ze.C3376h;

/* JADX INFO: compiled from: JSPackagerClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements e.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f990c = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, f> f992b;

    /* JADX INFO: compiled from: JSPackagerClient.java */
    private class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f993a;

        public a(Object obj) {
            this.f993a = obj;
        }

        @Override // B6.h
        public void a(Object obj) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f993a);
                jSONObject.put("result", obj);
                b.this.f991a.n(jSONObject.toString());
            } catch (Exception e10) {
                M4.a.n(b.f990c, "Responding failed", e10);
            }
        }

        @Override // B6.h
        public void b(Object obj) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f993a);
                jSONObject.put("error", obj);
                b.this.f991a.n(jSONObject.toString());
            } catch (Exception e10) {
                M4.a.n(b.f990c, "Responding with error failed", e10);
            }
        }
    }

    public b(String str, d dVar, Map<String, f> map, e.b bVar) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("ws").encodedAuthority(dVar.b()).appendPath("message").appendQueryParameter("device", com.facebook.react.modules.systeminfo.a.d()).appendQueryParameter("app", dVar.getPackageName()).appendQueryParameter("clientid", str);
        this.f991a = new e(builder.build().toString(), this, bVar);
        this.f992b = map;
    }

    private void d(Object obj, String str) {
        if (obj != null) {
            new a(obj).b(str);
        }
        M4.a.m(f990c, "Handling the message failed with reason: " + str);
    }

    @Override // B6.e.c
    public void a(C3376h c3376h) {
        M4.a.J(f990c, "Websocket received message with payload of unexpected type binary");
    }

    public void e() {
        this.f991a.i();
    }

    public void f() {
        this.f991a.k();
    }

    @Override // B6.e.c
    public void onMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("version");
            String strOptString = jSONObject.optString("method");
            Object objOpt = jSONObject.opt("id");
            Object objOpt2 = jSONObject.opt(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS);
            if (iOptInt != 2) {
                M4.a.m(f990c, "Message with incompatible or missing version of protocol received: " + iOptInt);
                return;
            }
            if (strOptString == null) {
                d(objOpt, "No method provided");
                return;
            }
            f fVar = this.f992b.get(strOptString);
            if (fVar == null) {
                d(objOpt, "No request handler for method: " + strOptString);
                return;
            }
            if (objOpt == null) {
                fVar.a(objOpt2);
            } else {
                fVar.b(objOpt2, new a(objOpt));
            }
        } catch (Exception e10) {
            M4.a.n(f990c, "Handling the message failed", e10);
        }
    }
}
