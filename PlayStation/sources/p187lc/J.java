package p187lc;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequestRegisterOpen.java */
/* JADX INFO: loaded from: classes2.dex */
class J extends F {
    J(Context context, C2955d.f fVar, boolean z10) {
        super(context, y.RegisterOpen, z10);
        this.f39267k = fVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(v.RandomizedDeviceToken.d(), this.f39243c.M());
            jSONObject.put(v.RandomizedBundleToken.d(), this.f39243c.L());
            E(jSONObject);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
            this.f39247g = true;
        }
    }

    @Override // p187lc.C
    public boolean G() {
        return false;
    }

    @Override // p187lc.C
    public void c() {
        C2961j.i(this + " clearCallbacks " + this.f39267k);
        this.f39267k = null;
    }

    @Override // p187lc.C
    public void o(int i10, String str) {
        if (this.f39267k == null || C2955d.V().k0()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        this.f39267k.a(jSONObject, new C2958g("Trouble initializing Branch. " + str, i10));
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.F, p187lc.C
    public void u() {
        super.u();
        if (C2955d.V().l0()) {
            C2955d.f fVar = this.f39267k;
            if (fVar != null) {
                fVar.a(C2955d.V().X(), null);
            }
            C2955d.V().f39406h.b(v.InstantDeepLinkSession.d(), "true");
            C2955d.V().I0(false);
        }
    }

    @Override // p187lc.F, p187lc.C
    public void w(K k10, C2955d c2955d) {
        super.w(k10, c2955d);
        C2961j.i("onRequestSucceeded " + this + " " + k10 + " on callback " + this.f39267k);
        try {
            JSONObject jSONObjectC = k10.c();
            v vVar = v.LinkClickID;
            if (jSONObjectC.has(vVar.d())) {
                this.f39243c.G0(k10.c().getString(vVar.d()));
            } else {
                this.f39243c.G0("bnc_no_value");
            }
            JSONObject jSONObjectC2 = k10.c();
            v vVar2 = v.Data;
            if (jSONObjectC2.has(vVar2.d())) {
                this.f39243c.Q0(k10.c().getString(vVar2.d()));
            } else {
                this.f39243c.Q0("bnc_no_value");
            }
            if (this.f39267k != null && !C2955d.V().k0()) {
                this.f39267k.a(c2955d.X(), null);
            }
            this.f39243c.s0(z.d().a());
        } catch (Exception e10) {
            C2961j.j("Caught Exception " + e10.getMessage());
        }
        Q(k10, c2955d);
    }

    J(y yVar, JSONObject jSONObject, Context context, boolean z10) {
        super(yVar, jSONObject, context, z10);
    }
}
