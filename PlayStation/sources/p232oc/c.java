package p232oc;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.C;
import p187lc.C2955d;
import p187lc.C2961j;
import p187lc.G;
import p187lc.K;
import p187lc.v;
import p187lc.y;

/* JADX INFO: compiled from: BranchEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f41810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Object> f41811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f41812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONObject f41813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<p157jc.a> f41814f;

    /* JADX INFO: compiled from: BranchEvent.java */
    public interface b {
        void onFailure(Exception exc);
    }

    public c(p232oc.a aVar) {
        this(aVar.d());
    }

    private c d(String str, Object obj) {
        if (obj != null) {
            try {
                this.f41812d.put(str, obj);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        } else {
            this.f41812d.remove(str);
        }
        return this;
    }

    private c e(String str, Object obj) {
        if (this.f41811c.containsKey(str)) {
            this.f41811c.remove(str);
        } else {
            this.f41811c.put(str, obj);
        }
        return this;
    }

    public c a(List<p157jc.a> list) {
        this.f41814f.addAll(list);
        return this;
    }

    public c b(p157jc.a... aVarArr) {
        Collections.addAll(this.f41814f, aVarArr);
        return this;
    }

    public c c(String str, String str2) {
        try {
            this.f41813e.put(str, str2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return this;
    }

    public boolean f(Context context) {
        return g(context, null);
    }

    public boolean g(Context context, b bVar) {
        y yVar = this.f41810b ? y.TrackStandardEvent : y.TrackCustomEvent;
        if (C2955d.V() == null) {
            if (bVar != null) {
                bVar.onFailure(new Exception("Failed logEvent server request: The Branch instance was not available"));
            }
            return false;
        }
        a aVar = new a(context, yVar, this.f41809a, this.f41811c, this.f41812d, this.f41813e, this.f41814f, bVar);
        C2961j.i("Preparing V2 event, user agent is " + C2955d.f39396x);
        if (TextUtils.isEmpty(C2955d.f39396x)) {
            C2961j.i("handleNewRequest adding process wait lock USER_AGENT_STRING_LOCK");
            aVar.b(C.b.USER_AGENT_STRING_LOCK);
        }
        C2955d.V().f39406h.k(aVar);
        return true;
    }

    public c h(String str) {
        return d(v.Affiliation.d(), str);
    }

    public c i(String str) {
        return d(v.Coupon.d(), str);
    }

    public c j(e eVar) {
        return d(v.Currency.d(), eVar.toString());
    }

    public c k(String str) {
        return e(v.CustomerEventAlias.d(), str);
    }

    public c l(String str) {
        return d(v.Description.d(), str);
    }

    public c m(double d10) {
        return d(v.Revenue.d(), Double.valueOf(d10));
    }

    public c n(String str) {
        return d(v.SearchQuery.d(), str);
    }

    public c o(double d10) {
        return d(v.Shipping.d(), Double.valueOf(d10));
    }

    public c p(double d10) {
        return d(v.Tax.d(), Double.valueOf(d10));
    }

    public c q(String str) {
        return d(v.TransactionID.d(), str);
    }

    public c(String str) {
        this.f41811c = new HashMap<>();
        this.f41812d = new JSONObject();
        this.f41813e = new JSONObject();
        this.f41809a = str;
        boolean z10 = false;
        for (p232oc.a aVar : p232oc.a.values()) {
            if (str.equals(aVar.d())) {
                z10 = true;
                break;
            }
        }
        this.f41810b = z10;
        this.f41814f = new ArrayList();
    }

    /* JADX INFO: compiled from: BranchEvent.java */
    class a extends G {
        a(Context context, y yVar, String str, HashMap map, JSONObject jSONObject, JSONObject jSONObject2, List list, b bVar) {
            super(context, yVar, str, map, jSONObject, jSONObject2, list);
        }

        @Override // p187lc.C
        public void o(int i10, String str) {
        }

        @Override // p187lc.C
        public void w(K k10, C2955d c2955d) {
        }
    }
}
