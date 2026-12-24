package p187lc;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequestRegisterInstall.java */
/* JADX INFO: loaded from: classes2.dex */
class I extends F {
    I(Context context, C2955d.f fVar, boolean z10) {
        super(context, y.RegisterInstall, z10);
        this.f39267k = fVar;
        try {
            E(new JSONObject());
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
        C2961j.i(this + " clearCallbacks");
        this.f39267k = null;
    }

    @Override // p187lc.C
    public void o(int i10, String str) {
        if (this.f39267k != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
            } catch (JSONException e10) {
                C2961j.j("Caught JSONException " + e10.getMessage());
            }
            this.f39267k.a(jSONObject, new C2958g("Trouble initializing Branch. " + str, i10));
        }
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.F, p187lc.C
    public void u() {
        super.u();
        long jH = this.f39243c.H("bnc_referrer_click_ts");
        long jH2 = this.f39243c.H("bnc_install_begin_ts");
        if (jH > 0) {
            try {
                k().put(v.ClickedReferrerTimeStamp.d(), jH);
            } catch (JSONException e10) {
                C2961j.j("Caught JSONException " + e10.getMessage());
                return;
            }
        }
        if (jH2 > 0) {
            k().put(v.InstallBeginTimeStamp.d(), jH2);
        }
        if (C2953b.a().equals("bnc_no_value")) {
            return;
        }
        k().put(v.LinkClickID.d(), C2953b.a());
    }

    @Override // p187lc.F, p187lc.C
    public void w(K k10, C2955d c2955d) {
        super.w(k10, c2955d);
        try {
            this.f39243c.S0(k10.c().getString(v.Link.d()));
            JSONObject jSONObjectC = k10.c();
            v vVar = v.Data;
            if (jSONObjectC.has(vVar.d())) {
                JSONObject jSONObject = new JSONObject(k10.c().getString(vVar.d()));
                v vVar2 = v.Clicked_Branch_Link;
                if (jSONObject.has(vVar2.d()) && jSONObject.getBoolean(vVar2.d()) && this.f39243c.B().equals("bnc_no_value")) {
                    this.f39243c.B0(k10.c().getString(vVar.d()));
                }
            }
            JSONObject jSONObjectC2 = k10.c();
            v vVar3 = v.LinkClickID;
            if (jSONObjectC2.has(vVar3.d())) {
                this.f39243c.G0(k10.c().getString(vVar3.d()));
            } else {
                this.f39243c.G0("bnc_no_value");
            }
            if (k10.c().has(vVar.d())) {
                this.f39243c.Q0(k10.c().getString(vVar.d()));
            } else {
                this.f39243c.Q0("bnc_no_value");
            }
            C2955d.f fVar = this.f39267k;
            if (fVar != null) {
                fVar.a(c2955d.X(), null);
            }
            this.f39243c.s0(z.d().a());
        } catch (Exception e10) {
            C2961j.j("Caught Exception " + e10.getMessage());
        }
        Q(k10, c2955d);
    }

    I(y yVar, JSONObject jSONObject, Context context, boolean z10) {
        super(yVar, jSONObject, context, z10);
    }
}
