package p187lc;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p127hc.b;
import p352wc.d;
import p352wc.g;
import p352wc.h;

/* JADX INFO: compiled from: ServerRequestInitSession.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class F extends C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f39266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    C2955d.f f39267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f39268l;

    /* JADX INFO: compiled from: ServerRequestInitSession.java */
    class a implements d<String> {
        a() {
        }

        @Override // p352wc.d
        public g getContext() {
            return h.f48253q;
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            if (obj != null) {
                C2961j.i("onInitSessionCompleted resumeWith userAgent " + obj + " on thread " + Thread.currentThread().getName());
                C2955d.f39396x = (String) obj;
            }
            C2955d.V().f39406h.A(C.b.USER_AGENT_STRING_LOCK);
            C2955d.V().f39406h.w("getUserAgentAsync resumeWith");
        }
    }

    F(Context context, y yVar, boolean z10) {
        super(context, yVar);
        this.f39266j = context;
        this.f39268l = !z10;
    }

    private void R(JSONObject jSONObject) throws JSONException {
        String strA = z.d().a();
        long jB = z.d().b();
        long jE = z.d().e();
        int i10 = 2;
        if ("bnc_no_value".equals(this.f39243c.o())) {
            if (jE - jB < 86400000) {
                i10 = 0;
            }
        } else if (this.f39243c.o().equals(strA)) {
            i10 = 1;
        }
        jSONObject.put(v.Update.d(), i10);
        jSONObject.put(v.FirstInstallTime.d(), jB);
        jSONObject.put(v.LastUpdateTime.d(), jE);
        long jH = this.f39243c.H("bnc_original_install_time");
        if (jH == 0) {
            this.f39243c.I0("bnc_original_install_time", jB);
        } else {
            jB = jH;
        }
        jSONObject.put(v.OriginalInstallTime.d(), jB);
        long jH2 = this.f39243c.H("bnc_last_known_update_time");
        if (jH2 < jE) {
            this.f39243c.I0("bnc_previous_update_time", jH2);
            this.f39243c.I0("bnc_last_known_update_time", jE);
        }
        jSONObject.put(v.PreviousUpdateTime.d(), this.f39243c.H("bnc_previous_update_time"));
    }

    @Override // p187lc.C
    protected void E(JSONObject jSONObject) throws JSONException {
        super.E(jSONObject);
        this.f39243c.e0(jSONObject);
        String strA = z.d().a();
        if (!z.g(strA)) {
            jSONObject.put(v.AppVersion.d(), strA);
        }
        if (!TextUtils.isEmpty(this.f39243c.y()) && !this.f39243c.y().equals("bnc_no_value")) {
            jSONObject.put(v.InitialReferrer.d(), this.f39243c.y());
        }
        R(jSONObject);
        M(this.f39266j, jSONObject);
        String str = C2955d.f39389H;
        if (TextUtils.isEmpty(str) || str.equals("bnc_no_value")) {
            return;
        }
        jSONObject.put(v.Identity.d(), str);
    }

    @Override // p187lc.C
    protected boolean F() {
        return true;
    }

    @Override // p187lc.C
    protected boolean H() {
        return true;
    }

    @Override // p187lc.C
    public JSONObject I() {
        JSONObject jSONObjectI = super.I();
        try {
            jSONObjectI.put("INITIATED_BY_CLIENT", this.f39268l);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        return jSONObjectI;
    }

    void Q(K k10, C2955d c2955d) {
        p247pc.a.g(c2955d.f39412n);
        c2955d.P0();
        if (C2955d.f39395w || !TextUtils.isEmpty(C2955d.f39396x)) {
            C2961j.i("Deferring userAgent string call for sync retrieval");
        } else {
            b.b(c2955d.L(), new a());
        }
        C2961j.i("onInitSessionCompleted on thread " + Thread.currentThread().getName());
    }

    void S() {
        String strG = this.f39243c.G();
        if (!strG.equals("bnc_no_value")) {
            try {
                k().put(v.LinkIdentifier.d(), strG);
            } catch (JSONException e10) {
                C2961j.j("Caught JSONException " + e10.getMessage());
            }
        }
        String strW = this.f39243c.w();
        if (!strW.equals("bnc_no_value")) {
            try {
                k().put(v.GoogleSearchInstallReferrer.d(), strW);
            } catch (JSONException e11) {
                C2961j.j("Caught JSONException " + e11.getMessage());
            }
        }
        String strM = this.f39243c.m();
        if (!strM.equals("bnc_no_value")) {
            try {
                k().put(v.GooglePlayInstallReferrer.d(), strM);
            } catch (JSONException e12) {
                C2961j.j("Caught JSONException " + e12.getMessage());
            }
        }
        String strN = this.f39243c.n();
        if (!"bnc_no_value".equals(strN)) {
            try {
                if (strN.equals(v.Meta_Install_Referrer.d())) {
                    k().put(v.App_Store.d(), v.Google_Play_Store.d());
                    k().put(v.Is_Meta_Click_Through.d(), this.f39243c.E());
                } else {
                    k().put(v.App_Store.d(), strN);
                }
            } catch (JSONException e13) {
                C2961j.j("Caught JSONException " + e13.getMessage());
            }
        }
        if (this.f39243c.d0()) {
            try {
                k().put(v.AndroidAppLinkURL.d(), this.f39243c.l());
                k().put(v.IsFullAppConv.d(), true);
            } catch (JSONException e14) {
                C2961j.j("Caught JSONException " + e14.getMessage());
            }
        }
    }

    @Override // p187lc.C
    public void u() {
        super.u();
        JSONObject jSONObjectK = k();
        try {
            if (!this.f39243c.l().equals("bnc_no_value")) {
                jSONObjectK.put(v.AndroidAppLinkURL.d(), this.f39243c.l());
            }
            if (!this.f39243c.K().equals("bnc_no_value")) {
                jSONObjectK.put(v.AndroidPushIdentifier.d(), this.f39243c.K());
            }
            if (!this.f39243c.v().equals("bnc_no_value")) {
                jSONObjectK.put(v.External_Intent_URI.d(), this.f39243c.v());
            }
            if (!this.f39243c.u().equals("bnc_no_value")) {
                jSONObjectK.put(v.External_Intent_Extra.d(), this.f39243c.u());
            }
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        C2955d.D(false);
    }

    @Override // p187lc.C
    public void w(K k10, C2955d c2955d) {
        C2955d.V().O0();
    }

    @Override // p187lc.C
    protected boolean y() {
        JSONObject jSONObjectK = k();
        if (!jSONObjectK.has(v.AndroidAppLinkURL.d()) && !jSONObjectK.has(v.AndroidPushIdentifier.d()) && !jSONObjectK.has(v.LinkIdentifier.d())) {
            return super.y();
        }
        jSONObjectK.remove(v.RandomizedDeviceToken.d());
        jSONObjectK.remove(v.RandomizedBundleToken.d());
        jSONObjectK.remove(v.External_Intent_Extra.d());
        jSONObjectK.remove(v.External_Intent_URI.d());
        jSONObjectK.remove(v.FirstInstallTime.d());
        jSONObjectK.remove(v.LastUpdateTime.d());
        jSONObjectK.remove(v.OriginalInstallTime.d());
        jSONObjectK.remove(v.PreviousUpdateTime.d());
        jSONObjectK.remove(v.InstallBeginTimeStamp.d());
        jSONObjectK.remove(v.ClickedReferrerTimeStamp.d());
        jSONObjectK.remove(v.HardwareID.d());
        jSONObjectK.remove(v.IsHardwareIDReal.d());
        jSONObjectK.remove(v.LocalIP.d());
        jSONObjectK.remove(v.ReferrerGclid.d());
        jSONObjectK.remove(v.Identity.d());
        jSONObjectK.remove(v.AnonID.d());
        try {
            jSONObjectK.put(v.TrackingDisabled.d(), true);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        return true;
    }

    F(y yVar, JSONObject jSONObject, Context context, boolean z10) {
        super(yVar, jSONObject, context);
        this.f39266j = context;
        this.f39268l = !z10;
    }
}
