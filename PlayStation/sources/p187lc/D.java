package p187lc;

import android.content.Context;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequestCreateUrl.java */
/* JADX INFO: loaded from: classes2.dex */
class D extends C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2960i f39260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C2955d.InterfaceC0449d f39262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39263m;

    public D(Context context, String str, int i10, int i11, Collection<String> collection, String str2, String str3, String str4, String str5, JSONObject jSONObject, C2955d.InterfaceC0449d interfaceC0449d, boolean z10, boolean z11) {
        super(context, y.GetURL);
        this.f39262l = interfaceC0449d;
        this.f39261k = z10;
        this.f39263m = z11;
        this.f39260j = new C2960i();
        try {
            if (!this.f39243c.F().equals("bnc_no_value")) {
                this.f39260j.put(v.LinkClickID.d(), this.f39243c.F());
            }
            this.f39260j.s(i10);
            this.f39260j.m(i11);
            this.f39260j.r(collection);
            this.f39260j.j(str);
            this.f39260j.l(str2);
            this.f39260j.n(str3);
            this.f39260j.q(str4);
            this.f39260j.k(str5);
            this.f39260j.o(jSONObject);
            this.f39260j.p();
            E(this.f39260j);
            this.f39260j.remove("anon_id");
            this.f39260j.remove("is_hardware_id_real");
            this.f39260j.remove("hardware_id");
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
            this.f39247g = true;
        }
    }

    private String Q(String str) {
        try {
            if (C2955d.V().p0() && !str.contains("https://bnc.lt/a/")) {
                str = str.replace(new URL(str).getQuery(), "");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(str.contains("?") ? "" : "?");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(string.endsWith("?") ? "" : "&");
            String string2 = sb3.toString();
            Collection<String> collectionH = this.f39260j.h();
            if (collectionH != null) {
                for (String str2 : collectionH) {
                    if (str2 != null && str2.length() > 0) {
                        string2 = string2 + w.Tags + "=" + URLEncoder.encode(str2, "UTF8") + "&";
                    }
                }
            }
            String strA = this.f39260j.a();
            if (strA != null && strA.length() > 0) {
                string2 = string2 + w.Alias + "=" + URLEncoder.encode(strA, "UTF8") + "&";
            }
            String strC = this.f39260j.c();
            if (strC != null && strC.length() > 0) {
                string2 = string2 + w.Channel + "=" + URLEncoder.encode(strC, "UTF8") + "&";
            }
            String strE = this.f39260j.e();
            if (strE != null && strE.length() > 0) {
                string2 = string2 + w.Feature + "=" + URLEncoder.encode(strE, "UTF8") + "&";
            }
            String strG = this.f39260j.g();
            if (strG != null && strG.length() > 0) {
                string2 = string2 + w.Stage + "=" + URLEncoder.encode(strG, "UTF8") + "&";
            }
            String strB = this.f39260j.b();
            if (strB != null && strB.length() > 0) {
                string2 = string2 + w.Campaign + "=" + URLEncoder.encode(strB, "UTF8") + "&";
            }
            String str3 = ((string2 + w.Type + "=" + this.f39260j.i() + "&") + w.Duration + "=" + this.f39260j.d()) + "&source=" + v.URLSource.d();
            JSONObject jSONObjectF = this.f39260j.f();
            if (jSONObjectF == null || jSONObjectF.length() <= 0) {
                return str3;
            }
            return str3 + "&data=" + URLEncoder.encode(C2954c.e(jSONObjectF.toString().getBytes(), 2), "UTF8");
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + C2961j.g(e10));
            this.f39262l.a(null, new C2958g("Trouble creating a URL.", -116));
            return str;
        }
    }

    public C2960i R() {
        return this.f39260j;
    }

    public String S() {
        if (!this.f39243c.Z().equals("bnc_no_value")) {
            return Q(this.f39243c.Z());
        }
        return Q("https://bnc.lt/a/" + this.f39243c.q());
    }

    public void T() {
        C2955d.InterfaceC0449d interfaceC0449d = this.f39262l;
        if (interfaceC0449d != null) {
            interfaceC0449d.a(null, new C2958g("Trouble creating a URL.", -105));
        }
    }

    public boolean U(Context context) {
        if (super.f(context)) {
            return false;
        }
        C2955d.InterfaceC0449d interfaceC0449d = this.f39262l;
        if (interfaceC0449d == null) {
            return true;
        }
        interfaceC0449d.a(null, new C2958g("Trouble creating a URL.", -102));
        return true;
    }

    public boolean V() {
        return this.f39261k;
    }

    boolean W() {
        return this.f39263m;
    }

    public void X(String str) {
        C2955d.InterfaceC0449d interfaceC0449d = this.f39262l;
        if (interfaceC0449d != null) {
            interfaceC0449d.a(str, null);
        }
    }

    @Override // p187lc.C
    public void c() {
        this.f39262l = null;
    }

    @Override // p187lc.C
    public void o(int i10, String str) {
        if (this.f39262l != null) {
            String strS = this.f39263m ? S() : null;
            this.f39262l.a(strS, new C2958g("Trouble creating a URL. " + str, i10));
        }
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.C
    boolean s() {
        return false;
    }

    @Override // p187lc.C
    public void w(K k10, C2955d c2955d) {
        try {
            String string = k10.c().getString("url");
            C2955d.InterfaceC0449d interfaceC0449d = this.f39262l;
            if (interfaceC0449d != null) {
                interfaceC0449d.a(string, null);
            }
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + C2961j.g(e10));
        }
    }

    @Override // p187lc.C
    protected boolean y() {
        return true;
    }

    public D(y yVar, JSONObject jSONObject, Context context) {
        super(yVar, jSONObject, context);
        this.f39261k = true;
        this.f39263m = true;
    }
}
