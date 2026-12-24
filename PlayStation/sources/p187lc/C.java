package p187lc;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class C {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final y[] f39240i = {y.RegisterInstall, y.RegisterOpen, y.ContentEvent, y.TrackStandardEvent, y.TrackCustomEvent};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f39241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final y f39242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final A f39243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f39244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f39245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<b> f39246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39248h;

    /* JADX INFO: compiled from: ServerRequest.java */
    public enum a {
        V1,
        V1_LATD,
        V2
    }

    /* JADX INFO: compiled from: ServerRequest.java */
    public enum b {
        SDK_INIT_WAIT_LOCK,
        GAID_FETCH_WAIT_LOCK,
        INTENT_PENDING_WAIT_LOCK,
        USER_SET_WAIT_LOCK,
        INSTALL_REFERRER_FETCH_WAIT_LOCK,
        USER_AGENT_STRING_LOCK
    }

    public C(Context context, y yVar) {
        this.f39244d = 0L;
        this.f39247g = false;
        this.f39248h = 0;
        this.f39245e = context;
        this.f39242b = yVar;
        this.f39243c = A.C(context);
        this.f39241a = new JSONObject();
        this.f39246f = new HashSet();
    }

    private boolean A(JSONObject jSONObject) {
        return C2955d.n0() && jSONObject.has(v.LinkIdentifier.d());
    }

    private void B(JSONObject jSONObject) {
        jSONObject.remove(x.partner.d());
        jSONObject.remove(x.campaign.d());
        jSONObject.remove(v.GooglePlayInstallReferrer.d());
    }

    private void D() {
        try {
            N.g gVarC = z.d().c();
            this.f39241a.put(v.HardwareID.d(), gVarC.a());
            this.f39241a.put(v.IsHardwareIDReal.d(), gVarC.b());
            JSONObject jSONObject = this.f39241a;
            v vVar = v.UserData;
            if (jSONObject.has(vVar.d())) {
                JSONObject jSONObject2 = this.f39241a.getJSONObject(vVar.d());
                v vVar2 = v.AndroidID;
                if (jSONObject2.has(vVar2.d())) {
                    jSONObject2.put(vVar2.d(), gVarC.a());
                }
            }
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    private void J(String str) {
        String strD;
        try {
            if (N.C()) {
                strD = v.FireAdId.d();
            } else {
                strD = N.F(C2955d.V().L()) ? v.OpenAdvertisingID.d() : v.AAID.d();
            }
            this.f39241a.put(v.AdvertisingIDs.d(), new JSONObject().put(strD, str));
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    private void K() {
        JSONObject jSONObjectOptJSONObject;
        if (h() != a.V2 || (jSONObjectOptJSONObject = this.f39241a.optJSONObject(v.UserData.d())) == null) {
            return;
        }
        try {
            jSONObjectOptJSONObject.put(v.DeveloperIdentity.d(), this.f39243c.x());
            jSONObjectOptJSONObject.put(v.RandomizedDeviceToken.d(), this.f39243c.M());
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    private void L() {
        boolean zH;
        JSONObject jSONObjectOptJSONObject = h() == a.V1 ? this.f39241a : this.f39241a.optJSONObject(v.UserData.d());
        if (jSONObjectOptJSONObject == null || !(zH = this.f39243c.h())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(v.DisableAdNetworkCallouts.d(), Boolean.valueOf(zH));
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    private void O() {
        boolean zB0;
        JSONObject jSONObjectOptJSONObject = h() == a.V1 ? this.f39241a : this.f39241a.optJSONObject(v.UserData.d());
        if (jSONObjectOptJSONObject == null || !(zB0 = this.f39243c.b0())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(v.limitFacebookTracking.d(), Boolean.valueOf(zB0));
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    private void P() {
        try {
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = this.f39243c.R().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, this.f39243c.R().get(next));
            }
            JSONObject jSONObjectOptJSONObject = this.f39241a.optJSONObject(v.Metadata.d());
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectOptJSONObject.get(next2));
                }
            }
            if ((this instanceof I) && this.f39243c.A().length() > 0) {
                Iterator<String> itKeys3 = this.f39243c.A().keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    this.f39241a.putOpt(next3, this.f39243c.A().get(next3));
                }
            }
            this.f39241a.put(v.Metadata.d(), jSONObject);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException. Could not merge metadata, ignoring user metadata. " + e10.getMessage());
        }
    }

    public static C g(JSONObject jSONObject, Context context) {
        JSONObject jSONObject2;
        String string = "";
        try {
            jSONObject2 = jSONObject.has("REQ_POST") ? jSONObject.getJSONObject("REQ_POST") : null;
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        try {
            if (jSONObject.has("REQ_POST_PATH")) {
                string = jSONObject.getString("REQ_POST_PATH");
            }
        } catch (JSONException e11) {
            C2961j.j("Caught JSONException " + e11.getMessage());
        }
        boolean z10 = true;
        try {
            if (jSONObject.has("INITIATED_BY_CLIENT")) {
                z10 = jSONObject.getBoolean("INITIATED_BY_CLIENT");
            }
        } catch (JSONException e12) {
            C2961j.j("Caught JSONException " + e12.getMessage());
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return i(string, jSONObject2, context, z10);
    }

    private static C i(String str, JSONObject jSONObject, Context context, boolean z10) {
        y yVar = y.GetURL;
        if (str.equalsIgnoreCase(yVar.d())) {
            return new D(yVar, jSONObject, context);
        }
        y yVar2 = y.RegisterInstall;
        if (str.equalsIgnoreCase(yVar2.d())) {
            return new I(yVar2, jSONObject, context, z10);
        }
        y yVar3 = y.RegisterOpen;
        if (str.equalsIgnoreCase(yVar3.d())) {
            return new J(yVar3, jSONObject, context, z10);
        }
        return null;
    }

    private boolean x(JSONObject jSONObject) {
        return jSONObject.has(v.AndroidID.d()) || jSONObject.has(v.RandomizedDeviceToken.d());
    }

    public void C(b bVar) {
        this.f39246f.remove(bVar);
    }

    protected void E(JSONObject jSONObject) throws JSONException {
        this.f39241a = jSONObject;
        if (h() == a.V1) {
            z.d().k(this, this.f39241a);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            this.f39241a.put(v.UserData.d(), jSONObject2);
            z.d().l(this, this.f39243c, jSONObject2);
        }
        this.f39241a.put(v.Debug.d(), C2955d.j0());
    }

    protected boolean F() {
        return false;
    }

    public boolean G() {
        return false;
    }

    protected boolean H() {
        return false;
    }

    public JSONObject I() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("REQ_POST", this.f39241a);
            jSONObject.put("REQ_POST_PATH", this.f39242b.d());
            return jSONObject;
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
            return null;
        }
    }

    protected void M(Context context, JSONObject jSONObject) {
        try {
            String strD = (z.d().h() ? v.NativeApp : v.InstantApp).d();
            if (h() != a.V2) {
                jSONObject.put(v.Environment.d(), strD);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(v.UserData.d());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(v.Environment.d(), strD);
            }
        } catch (Exception e10) {
            C2961j.a(e10.getMessage());
        }
    }

    void N() {
        a aVarH = h();
        int iP = z.d().f().p();
        String strE = z.d().f().e();
        if (!TextUtils.isEmpty(strE)) {
            J(strE);
            D();
        }
        try {
            if (aVarH == a.V1) {
                this.f39241a.put(v.LATVal.d(), iP);
                if (!TextUtils.isEmpty(strE)) {
                    if (!N.F(this.f39245e)) {
                        this.f39241a.put(v.GoogleAdvertisingID.d(), strE);
                    }
                    this.f39241a.remove(v.UnidentifiedDevice.d());
                    return;
                } else {
                    if (x(this.f39241a)) {
                        return;
                    }
                    JSONObject jSONObject = this.f39241a;
                    v vVar = v.UnidentifiedDevice;
                    if (jSONObject.optBoolean(vVar.d())) {
                        return;
                    }
                    this.f39241a.put(vVar.d(), true);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject = this.f39241a.optJSONObject(v.UserData.d());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(v.LimitedAdTracking.d(), iP);
                if (!TextUtils.isEmpty(strE)) {
                    if (!N.F(this.f39245e)) {
                        jSONObjectOptJSONObject.put(v.AAID.d(), strE);
                    }
                    jSONObjectOptJSONObject.remove(v.UnidentifiedDevice.d());
                } else {
                    if (x(jSONObjectOptJSONObject)) {
                        return;
                    }
                    v vVar2 = v.UnidentifiedDevice;
                    if (jSONObjectOptJSONObject.optBoolean(vVar2.d())) {
                        return;
                    }
                    jSONObjectOptJSONObject.put(vVar2.d(), true);
                }
            }
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
    }

    void a() {
        if (this.f39243c.c0()) {
            try {
                if (h() == a.V1) {
                    this.f39241a.put(v.DMA_EEA.d(), this.f39243c.t());
                    this.f39241a.put(v.DMA_Ad_Personalization.d(), this.f39243c.i());
                    this.f39241a.put(v.DMA_Ad_User_Data.d(), this.f39243c.j());
                } else {
                    JSONObject jSONObjectOptJSONObject = this.f39241a.optJSONObject(v.UserData.d());
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put(v.DMA_EEA.d(), this.f39243c.t());
                        jSONObjectOptJSONObject.put(v.DMA_Ad_Personalization.d(), this.f39243c.i());
                        jSONObjectOptJSONObject.put(v.DMA_Ad_User_Data.d(), this.f39243c.j());
                    }
                }
            } catch (JSONException e10) {
                C2961j.a(e10.getMessage());
            }
        }
    }

    public void b(b bVar) {
        if (bVar != null) {
            this.f39246f.add(bVar);
        }
    }

    public abstract void c();

    void d() {
        if (this instanceof F) {
            ((F) this).S();
            if (A(this.f39241a)) {
                B(this.f39241a);
            }
        }
        K();
        L();
        if (p()) {
            N();
        }
    }

    void e() {
        P();
        if (H()) {
            O();
        }
        if (F()) {
            a();
        }
    }

    protected boolean f(Context context) {
        int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("android.permission.INTERNET");
        if (iCheckCallingOrSelfPermission != 0) {
            C2961j.i("Trouble executing your request. Please add 'android.permission.INTERNET' in your applications manifest file");
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    public a h() {
        return a.V1;
    }

    public JSONObject j() {
        return this.f39241a;
    }

    public JSONObject k() {
        return this.f39241a;
    }

    public JSONObject l(ConcurrentHashMap<String, String> concurrentHashMap) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (this.f39241a != null) {
                    JSONObject jSONObject2 = new JSONObject(this.f39241a.toString());
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.get(next));
                    }
                }
                if (concurrentHashMap.size() <= 0) {
                    return jSONObject;
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    for (String str : concurrentHashMap.keySet()) {
                        jSONObject3.put(str, concurrentHashMap.get(str));
                        concurrentHashMap.remove(str);
                    }
                    jSONObject.put(v.Branch_Instrumentation.d(), jSONObject3);
                    return jSONObject;
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                    return jSONObject;
                }
            } catch (ConcurrentModificationException unused) {
                return this.f39241a;
            }
        } catch (JSONException e11) {
            C2961j.a(e11.getMessage());
            return jSONObject;
        }
    }

    public final String m() {
        return this.f39242b.d();
    }

    public String n() {
        return this.f39243c.f() + this.f39242b.d();
    }

    public abstract void o(int i10, String str);

    public boolean p() {
        return true;
    }

    public abstract boolean q();

    boolean r() {
        for (y yVar : f39240i) {
            if (yVar.equals(this.f39242b)) {
                return true;
            }
        }
        return false;
    }

    boolean s() {
        return true;
    }

    public boolean t() {
        return this.f39246f.size() > 0;
    }

    public void u() {
        C2961j.i("onPreExecute " + this);
        if ((this instanceof J) || (this instanceof G)) {
            try {
                B b10 = new B(this.f39243c);
                b10.h(this.f39243c.v());
                JSONObject jSONObjectF = b10.f(this);
                Iterator<String> itKeys = jSONObjectF.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f39241a.put(next, jSONObjectF.get(next));
                }
            } catch (Exception e10) {
                C2961j.b("Caught exception in onPreExecute: " + e10.getMessage() + " stacktrace " + C2961j.g(e10));
            }
        }
    }

    public void v() {
        this.f39244d = System.currentTimeMillis();
    }

    public abstract void w(K k10, C2955d c2955d);

    protected boolean y() {
        return false;
    }

    public String z() {
        return Arrays.toString(this.f39246f.toArray());
    }

    protected C(y yVar, JSONObject jSONObject, Context context) {
        this.f39244d = 0L;
        this.f39247g = false;
        this.f39248h = 0;
        this.f39245e = context;
        this.f39242b = yVar;
        this.f39241a = jSONObject;
        this.f39243c = A.C(context);
        this.f39246f = new HashSet();
    }
}
