package p187lc;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Branch.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2955d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static boolean f39382A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static boolean f39383B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static boolean f39384C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static C2955d f39385D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static boolean f39386E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static boolean f39387F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String[] f39388G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static String f39389H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static boolean f39390I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static String f39391J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static String f39392K;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f39393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f39394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static boolean f39395w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static String f39396x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f39397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static boolean f39398z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f39399a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final A f39401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z f39402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2963l f39403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f39404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2965n f39405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H f39406h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private L f39411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    WeakReference<Activity> f39412n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C2956e f39416r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final P f39417s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l f39418t;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final ConcurrentHashMap<C2960i, String> f39407i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f39408j = k.PENDING;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    n f39409k = n.UNINITIALISED;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f39410l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CountDownLatch f39413o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    CountDownLatch f39414p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39415q = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p217nc.a f39400b = new p217nc.b(this);

    /* JADX INFO: renamed from: lc.d$a */
    /* JADX INFO: compiled from: Branch.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2955d.this.A0();
        }
    }

    /* JADX INFO: renamed from: lc.d$b */
    /* JADX INFO: compiled from: Branch.java */
    class b implements N.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C f39420a;

        b(C c10) {
            this.f39420a = c10;
        }

        @Override // lc.N.f
        public void a() {
            this.f39420a.C(C.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
            C2955d.this.f39406h.w("onInstallReferrersFinished");
        }
    }

    /* JADX INFO: renamed from: lc.d$c */
    /* JADX INFO: compiled from: Branch.java */
    class c implements N.e {
        c() {
        }

        @Override // lc.N.e
        public void a() {
            C2955d.this.f39406h.A(C.b.GAID_FETCH_WAIT_LOCK);
            C2955d.this.f39406h.w("onAdsParamsFetchFinished");
        }
    }

    /* JADX INFO: renamed from: lc.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Branch.java */
    public interface InterfaceC0449d {
        void a(String str, C2958g c2958g);
    }

    /* JADX INFO: renamed from: lc.d$e */
    /* JADX INFO: compiled from: Branch.java */
    public interface e {
        void a();

        void b();

        void d(String str);

        void e(String str, String str2, C2958g c2958g);
    }

    /* JADX INFO: renamed from: lc.d$f */
    /* JADX INFO: compiled from: Branch.java */
    public interface f {
        void a(JSONObject jSONObject, C2958g c2958g);
    }

    /* JADX INFO: renamed from: lc.d$g */
    /* JADX INFO: compiled from: Branch.java */
    public interface g {
    }

    /* JADX INFO: renamed from: lc.d$h */
    /* JADX INFO: compiled from: Branch.java */
    public interface h extends e {
        boolean c(String str, p157jc.a aVar, p232oc.g gVar);
    }

    /* JADX INFO: renamed from: lc.d$i */
    /* JADX INFO: compiled from: Branch.java */
    private class i extends AsyncTask<C, Void, K> {
        private i() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public K doInBackground(C... cArr) {
            p217nc.a aVar = C2955d.this.f39400b;
            JSONObject jSONObjectK = cArr[0].k();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C2955d.this.f39401c.f());
            y yVar = y.GetURL;
            sb2.append(yVar.d());
            return aVar.f(jSONObjectK, sb2.toString(), yVar.d(), C2955d.this.f39401c.q());
        }

        /* synthetic */ i(C2955d c2955d, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: lc.d$j */
    /* JADX INFO: compiled from: Branch.java */
    public interface j {
    }

    /* JADX INFO: renamed from: lc.d$k */
    /* JADX INFO: compiled from: Branch.java */
    enum k {
        PENDING,
        READY
    }

    /* JADX INFO: renamed from: lc.d$l */
    /* JADX INFO: compiled from: Branch.java */
    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f39427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f39428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f39429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Uri f39430d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f39431e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f39432f;

        /* synthetic */ l(Activity activity, a aVar) {
            this(activity);
        }

        private void a(l lVar) {
            C2955d.V().f39418t = this;
            C2961j.i("Session initialization deferred until plugin invokes notifyNativeToInit()\nCaching Session Builder " + C2955d.V().f39418t + "\nuri: " + C2955d.V().f39418t.f39430d + "\ncallback: " + C2955d.V().f39418t.f39427a + "\nisReInitializing: " + C2955d.V().f39418t.f39432f + "\ndelay: " + C2955d.V().f39418t.f39429c + "\nisAutoInitialization: " + C2955d.V().f39418t.f39428b + "\nignoreIntent: " + C2955d.V().f39418t.f39431e);
        }

        public void b() {
            C2961j.i("Beginning session initialization");
            C2961j.i("Session uri is " + this.f39430d);
            C2961j.i("Callback is " + this.f39427a);
            C2961j.i("Is auto init " + this.f39428b);
            C2961j.i("Will ignore intent " + this.f39431e);
            C2961j.i("Is reinitializing " + this.f39432f);
            if (C2955d.f39387F) {
                C2961j.i("Session init is deferred until signaled by plugin.");
                a(this);
                return;
            }
            C2955d c2955dV = C2955d.V();
            if (c2955dV == null) {
                C2961j.d("Branch is not setup properly, make sure to call getAutoInstance in your application class or declare BranchApp in your manifest.");
                return;
            }
            Boolean bool = this.f39431e;
            if (bool != null) {
                C2955d.m(bool.booleanValue());
            }
            Activity activityP = c2955dV.P();
            Intent intent = activityP != null ? activityP.getIntent() : null;
            if (activityP != null && intent != null && androidx.core.app.b.s(activityP) != null) {
                A.C(activityP).A0(androidx.core.app.b.s(activityP).toString());
            }
            Uri uri = this.f39430d;
            if (uri != null) {
                c2955dV.w0(uri, activityP);
            } else if (this.f39432f && c2955dV.o0(intent)) {
                c2955dV.w0(intent != null ? intent.getData() : null, activityP);
            } else if (this.f39432f) {
                f fVar = this.f39427a;
                if (fVar != null) {
                    fVar.a(null, new C2958g("", -119));
                    return;
                }
                return;
            }
            C2961j.i("isInstantDeepLinkPossible " + c2955dV.f39415q);
            if (c2955dV.f39415q) {
                c2955dV.f39415q = false;
                f fVar2 = this.f39427a;
                if (fVar2 != null) {
                    fVar2.a(c2955dV.X(), null);
                }
                C2955d.V().f39406h.b(v.InstantDeepLinkSession.d(), "true");
                c2955dV.n();
                this.f39427a = null;
            }
            if (this.f39429c > 0) {
                C2955d.D(true);
            }
            F fU = c2955dV.U(this.f39427a, this.f39428b);
            C2961j.a("Creating " + fU + " from init on thread " + Thread.currentThread().getName());
            c2955dV.h0(fU, this.f39429c);
        }

        l c(boolean z10) {
            this.f39428b = z10;
            return this;
        }

        public void d() {
            this.f39432f = true;
            b();
        }

        public l e(f fVar) {
            C2961j.i("InitSessionBuilder setting BranchReferralInitListener withCallback with " + fVar);
            this.f39427a = fVar;
            return this;
        }

        public l f(Uri uri) {
            C2961j.i("InitSessionBuilder setting withData with " + uri);
            this.f39430d = uri;
            return this;
        }

        private l(Activity activity) {
            C2955d c2955dV = C2955d.V();
            if (activity != null) {
                if (c2955dV.P() == null || !c2955dV.P().getLocalClassName().equals(activity.getLocalClassName())) {
                    c2955dV.f39412n = new WeakReference<>(activity);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lc.d$m */
    /* JADX INFO: compiled from: Branch.java */
    public interface m {
        void a(boolean z10, C2958g c2958g);
    }

    /* JADX INFO: renamed from: lc.d$n */
    /* JADX INFO: compiled from: Branch.java */
    enum n {
        INITIALISED,
        INITIALISING,
        UNINITIALISED
    }

    /* JADX INFO: renamed from: lc.d$o */
    /* JADX INFO: compiled from: Branch.java */
    public interface o {
        void a(boolean z10, JSONObject jSONObject, C2958g c2958g);
    }

    static {
        String str = "io.branch.sdk.android:library:" + c0();
        f39393u = str;
        f39394v = "!SDK-VERSION-STRING!:" + str;
        f39396x = "";
        f39398z = false;
        f39382A = false;
        f39384C = false;
        f39386E = false;
        f39387F = false;
        f39388G = new String[]{"extra_launch_uri", "branch_intent"};
        f39389H = null;
        f39390I = false;
        f39391J = null;
        f39392K = null;
    }

    private C2955d(Context context) {
        this.f39404f = context;
        this.f39401c = A.C(context);
        this.f39417s = new P(context);
        this.f39402d = new z(context);
        this.f39403e = new C2963l(context);
        this.f39405g = new C2965n(context);
        this.f39406h = H.h(context);
    }

    public static void A(p172kc.a aVar) {
        C2961j.e(aVar);
        C2961j.d(f39394v);
        C2961j.f(true);
    }

    public static void B() {
        s.j(true);
        C2961j.d("enableTestMode has been changed. It now uses the test key but will not log or randomize the device IDs. If you wish to enable logging, please invoke enableLogging. If you wish to simulate installs, please see add a Test Device (https://help.branch.io/using-branch/docs/adding-test-devices) then reset your test device's data (https://help.branch.io/using-branch/docs/adding-test-devices#section-resetting-your-test-device-data).");
    }

    public static l B0(Activity activity) {
        return new l(activity, null);
    }

    private void C() {
        n nVar = this.f39409k;
        n nVar2 = n.UNINITIALISED;
        if (nVar != nVar2) {
            H0(nVar2);
        }
    }

    public static void C0(String str) {
        if (TextUtils.isEmpty(str)) {
            C2961j.j("setAPIUrl: URL cannot be empty or null");
            return;
        }
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        A.i0(str);
        C2961j.i("setAPIUrl: Branch API URL was set to " + str);
    }

    public static void D(boolean z10) {
        f39383B = z10;
    }

    private void D0(Application application) {
        try {
            C2956e c2956e = new C2956e();
            this.f39416r = c2956e;
            application.unregisterActivityLifecycleCallbacks(c2956e);
            application.registerActivityLifecycleCallbacks(this.f39416r);
            f39386E = true;
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            f39386E = false;
            C2961j.i(new C2958g("", -108).b());
        }
    }

    private void E(Uri uri, Activity activity) {
        if (uri == null || activity == null) {
            return;
        }
        String scheme = uri.getScheme();
        Intent intent = activity.getIntent();
        if (scheme == null || intent == null) {
            return;
        }
        if ((!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) || TextUtils.isEmpty(uri.getHost()) || m0(activity)) {
            return;
        }
        if (uri.toString().equalsIgnoreCase(Q.d(this.f39404f).e(uri.toString()))) {
            this.f39401c.p0(uri.toString());
        }
        intent.putExtra(u.BranchLinkUsed.d(), true);
        activity.setIntent(intent);
    }

    private boolean F(Activity activity) {
        String string;
        C2961j.i("extractBranchLinkFromIntentExtra " + activity);
        if (activity == null) {
            return false;
        }
        try {
            if (activity.getIntent() == null || activity.getIntent().getExtras() == null || m0(activity)) {
                return false;
            }
            Object obj = activity.getIntent().getExtras().get(u.BranchURI.d());
            if (obj instanceof String) {
                string = (String) obj;
            } else {
                string = obj instanceof Uri ? ((Uri) obj).toString() : null;
            }
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            this.f39401c.J0(string);
            Intent intent = activity.getIntent();
            intent.putExtra(u.BranchLinkUsed.d(), true);
            activity.setIntent(intent);
            return true;
        } catch (Exception e10) {
            C2961j.a(e10.getMessage());
            return false;
        }
    }

    private boolean G(Uri uri, Activity activity) {
        String queryParameter;
        String str;
        if (uri != null) {
            try {
                if (!uri.isHierarchical() || (queryParameter = uri.getQueryParameter(v.LinkClickID.d())) == null) {
                    return false;
                }
                this.f39401c.H0(queryParameter);
                String str2 = "link_click_id=" + queryParameter;
                String string = uri.toString();
                if (str2.equals(uri.getQuery())) {
                    str = "\\?" + str2;
                } else if (string.length() - str2.length() == string.indexOf(str2)) {
                    str = "&" + str2;
                } else {
                    str = str2 + "&";
                }
                activity.getIntent().setData(Uri.parse(string.replaceFirst(str, "")));
                activity.getIntent().putExtra(u.BranchLinkUsed.d(), true);
                return true;
            } catch (Exception e10) {
                C2961j.a(e10.getMessage());
            }
        }
        return false;
    }

    private void H(Uri uri, Activity activity) {
        C2961j.i("extractExternalUriAndIntentExtras " + uri + " " + activity);
        try {
            if (m0(activity)) {
                return;
            }
            String strE = Q.d(this.f39404f).e(uri.toString());
            this.f39401c.x0(strE);
            if (strE.equals(uri.toString())) {
                Bundle extras = activity.getIntent().getExtras();
                Set<String> setKeySet = extras.keySet();
                if (setKeySet.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                for (String str : f39388G) {
                    if (setKeySet.contains(str)) {
                        jSONObject.put(str, extras.get(str));
                    }
                }
                if (jSONObject.length() > 0) {
                    this.f39401c.w0(jSONObject.toString());
                }
            }
        } catch (Exception e10) {
            C2961j.a(e10.getMessage());
        }
    }

    private void I(Uri uri, Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (uri != null) {
            try {
                if (!m0(activity)) {
                    u uVar = u.BranchData;
                    if (!TextUtils.isEmpty(intent.getStringExtra(uVar.d()))) {
                        String stringExtra = intent.getStringExtra(uVar.d());
                        if (stringExtra != null) {
                            JSONObject jSONObject = new JSONObject(stringExtra);
                            jSONObject.put(v.Clicked_Branch_Link.d(), true);
                            this.f39401c.Q0(jSONObject.toString());
                            this.f39415q = true;
                        }
                        intent.removeExtra(uVar.d());
                        activity.setIntent(intent);
                        return;
                    }
                    if (uri.isHierarchical() && Boolean.valueOf(uri.getQueryParameter(v.Instant.d())).booleanValue()) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (String str : uri.getQueryParameterNames()) {
                            jSONObject2.put(str, uri.getQueryParameter(str));
                        }
                        jSONObject2.put(v.Clicked_Branch_Link.d(), true);
                        this.f39401c.Q0(jSONObject2.toString());
                        this.f39415q = true;
                        return;
                    }
                    return;
                }
            } catch (JSONException e10) {
                C2961j.a(e10.getMessage());
                return;
            }
        }
        if (this.f39401c.B().equals("bnc_no_value")) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(v.IsFirstSession.d(), false);
        this.f39401c.Q0(jSONObject3.toString());
        this.f39415q = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String K(D d10) {
        K k10;
        try {
            k10 = new i(this, 0 == true ? 1 : 0).execute(d10).get(this.f39401c.Y() + 2000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C2961j.a(e10.getMessage());
            k10 = null;
        }
        String strS = d10.W() ? d10.S() : null;
        if (k10 != null && k10.d() == 200) {
            try {
                strS = k10.c().getString("url");
                if (d10.R() != null) {
                    this.f39407i.put(d10.R(), strS);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return strS;
    }

    public static synchronized C2955d M(Context context) {
        try {
            if (f39385D == null) {
                if (s.e(context)) {
                    z();
                }
                w(s.c(context));
                s.i(context);
                s.j(s.a(context));
                C2955d c2955dF0 = f0(context, s.g(context));
                f39385D = c2955dF0;
                C2964m.c(c2955dF0, context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39385D;
    }

    public static synchronized C2955d V() {
        try {
            if (f39385D == null) {
                C2961j.i("Branch instance is not created yet. Make sure you call getAutoInstance(Context).");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39385D;
    }

    static String Z() {
        return f39392K;
    }

    public static String a0() {
        return f39391J;
    }

    public static String c0() {
        return "5.11.0";
    }

    private static synchronized C2955d f0(Context context, String str) {
        if (f39385D != null) {
            C2961j.j("Warning, attempted to reinitialize Branch SDK singleton!");
            return f39385D;
        }
        f39385D = new C2955d(context.getApplicationContext());
        if (TextUtils.isEmpty(str)) {
            C2961j.j("Warning: Please enter your branch_key in your project's Manifest file!");
            f39385D.f39401c.u0("bnc_no_value");
        } else {
            f39385D.f39401c.u0(str);
        }
        if (context instanceof Application) {
            f39385D.D0((Application) context);
        }
        return f39385D;
    }

    private void g0(C c10, boolean z10) {
        C2961j.i("initTasks " + c10 + " ignoreWaitLocks " + z10);
        if (!z10) {
            if (this.f39408j != k.READY && q0()) {
                C2961j.i("Adding INTENT_PENDING_WAIT_LOCK");
                c10.b(C.b.INTENT_PENDING_WAIT_LOCK);
            }
            c10.b(C.b.GAID_FETCH_WAIT_LOCK);
            if (c10 instanceof I) {
                c10.b(C.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
                this.f39402d.f().d(this.f39404f, new b(c10));
            }
        }
        this.f39402d.f().a(this.f39404f, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(F f10, int i10) {
        C2961j.i("initializeSession " + f10 + " delay " + i10);
        if (this.f39401c.q() == null || this.f39401c.q().equalsIgnoreCase("bnc_no_value")) {
            H0(n.UNINITIALISED);
            f fVar = f10.f39267k;
            if (fVar != null) {
                fVar.a(null, new C2958g("Trouble initializing Branch.", -114));
            }
            C2961j.j("Warning: Please enter your branch_key in your project's manifest");
            return;
        }
        if (s.f()) {
            C2961j.j("Warning: You are using your test app's Branch Key. Remember to change it to live Branch Key during deployment.");
        }
        if (i10 > 0) {
            f10.b(C.b.USER_SET_WAIT_LOCK);
            new Handler().postDelayed(new a(), i10);
        }
        Intent intent = P() != null ? P().getIntent() : null;
        boolean zO0 = o0(intent);
        n nVarT = T();
        C2961j.i("Intent: " + intent + " forceBranchSession: " + zO0 + " initState: " + nVarT);
        if (nVarT == n.UNINITIALISED || zO0) {
            if (zO0 && intent != null) {
                intent.removeExtra(u.ForceNewBranchSession.d());
            }
            x0(f10, false, zO0);
            return;
        }
        f fVar2 = f10.f39267k;
        if (fVar2 != null) {
            fVar2.a(null, new C2958g("Warning.", -118));
        }
    }

    private boolean i0(Activity activity) {
        return (activity == null || activity.getIntent() == null || (activity.getIntent().getFlags() & 1048576) == 0) ? false : true;
    }

    public static boolean j0() {
        return f39397y;
    }

    private JSONObject k(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = this.f39399a;
                if (jSONObject2 != null) {
                    if (jSONObject2.length() > 0) {
                        C2961j.i("You're currently in deep link debug mode. Please comment out 'setDeepLinkDebugMode' to receive the deep link parameters from a real Branch link");
                    }
                    Iterator<String> itKeys = this.f39399a.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.f39399a.get(next));
                    }
                }
            } catch (Exception e10) {
                C2961j.a(e10.getMessage());
            }
        }
        return jSONObject;
    }

    public static boolean l() {
        return f39382A;
    }

    public static void m(boolean z10) {
        f39398z = z10;
    }

    private boolean m0(Activity activity) {
        boolean z10 = false;
        if (activity != null && activity.getIntent() != null && activity.getIntent().getBooleanExtra(u.BranchLinkUsed.d(), false)) {
            z10 = true;
        }
        C2961j.i("isIntentParamsAlreadyConsumed " + z10);
        return z10;
    }

    public static boolean n0() {
        return f39384C;
    }

    private boolean o(JSONObject jSONObject, ActivityInfo activityInfo) {
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_keys") != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_keys").split(",")) {
                if (jSONObject.has(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean p(JSONObject jSONObject, ActivityInfo activityInfo) {
        String string = null;
        try {
            v vVar = v.AndroidDeepLinkPath;
            if (jSONObject.has(vVar.d())) {
                string = jSONObject.getString(vVar.d());
            } else {
                v vVar2 = v.DeepLinkPath;
                if (jSONObject.has(vVar2.d())) {
                    string = jSONObject.getString(vVar2.d());
                }
            }
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
        }
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null && string != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_path").split(",")) {
                if (v0(str.trim(), string)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean q(Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra(u.ForceNewBranchSession.d(), false);
        }
        return false;
    }

    public static boolean q0() {
        return !f39398z;
    }

    private boolean r(Intent intent) {
        if (intent != null) {
            return (intent.getStringExtra(u.BranchURI.d()) != null) && !intent.getBooleanExtra(u.BranchLinkUsed.d(), false);
        }
        return false;
    }

    public static void t0() {
        C2961j.i("notifyNativeToInit deferredSessionBuilder " + V().f39418t);
        n nVarT = V().T();
        if (nVarT == n.UNINITIALISED) {
            f39387F = false;
            if (V().f39418t != null) {
                V().f39418t.b();
                return;
            }
            return;
        }
        C2961j.i("notifyNativeToInit session is not uninitialized. Session state is " + nVarT);
    }

    private JSONObject v(String str) {
        if (str.equals("bnc_no_value")) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            try {
                return new JSONObject(new String(C2954c.a(str.getBytes(), 2)));
            } catch (JSONException e10) {
                e10.printStackTrace();
                return new JSONObject();
            }
        }
    }

    private boolean v0(String str, String str2) {
        String[] strArrSplit = str.split("\\?")[0].split("/");
        String[] strArrSplit2 = str2.split("\\?")[0].split("/");
        if (strArrSplit.length != strArrSplit2.length) {
            return false;
        }
        for (int i10 = 0; i10 < strArrSplit.length && i10 < strArrSplit2.length; i10++) {
            String str3 = strArrSplit[i10];
            if (!str3.equals(strArrSplit2[i10]) && !str3.contains("*")) {
                return false;
            }
        }
        return true;
    }

    static void w(boolean z10) {
        C2961j.i("deferInitForPluginRuntime " + z10);
        f39387F = z10;
        if (z10) {
            D(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(Uri uri, Activity activity) {
        C2961j.i("Read params uri: " + uri + " bypassCurrentActivityIntentState: " + f39382A + " intent state: " + this.f39408j);
        if (f39390I) {
            boolean z10 = this.f39408j == k.READY || !this.f39416r.a();
            boolean zO0 = o0(activity != null ? activity.getIntent() : null);
            if (z10 && !zO0) {
                I(uri, activity);
            }
        }
        if (f39382A) {
            this.f39408j = k.READY;
        }
        if (this.f39408j == k.READY) {
            H(uri, activity);
            if (F(activity) || i0(activity) || G(uri, activity)) {
                return;
            }
            E(uri, activity);
        }
    }

    public static void y0(String str, String str2) {
        f39392K = str;
        f39391J = str2;
    }

    public static void z() {
        A(null);
    }

    public void A0() {
        this.f39406h.A(C.b.USER_SET_WAIT_LOCK);
        this.f39406h.w("removeSessionInitializationDelay");
    }

    public void E0(boolean z10, boolean z11, boolean z12) {
        this.f39401c.v0(z10);
        this.f39401c.m0(z11);
        this.f39401c.n0(z12);
    }

    public void F0(String str) {
        G0(str, null);
    }

    public void G0(String str, f fVar) {
        if (str != null && !str.equals(this.f39401c.x())) {
            f39389H = str;
            this.f39401c.z0(str);
        }
        if (fVar != null) {
            fVar.a(S(), null);
        }
    }

    void H0(n nVar) {
        this.f39409k = nVar;
    }

    public void I0(boolean z10) {
        this.f39415q = z10;
    }

    String J(D d10) {
        if (d10.f39247g || d10.U(this.f39404f)) {
            return null;
        }
        if (this.f39407i.containsKey(d10.R())) {
            String str = this.f39407i.get(d10.R());
            d10.X(str);
            return str;
        }
        if (!d10.V()) {
            return K(d10);
        }
        this.f39406h.k(d10);
        return null;
    }

    void J0(k kVar) {
        this.f39408j = kVar;
    }

    public C2955d K0(String str) {
        i(x.campaign.d(), str);
        return this;
    }

    public Context L() {
        return this.f39404f;
    }

    public C2955d L0(String str) {
        i(x.partner.d(), str);
        return this;
    }

    public void M0(String str, String str2) {
        this.f39401c.O0(str, str2);
    }

    public C2965n N() {
        return this.f39405g;
    }

    void N0(C2966o c2966o) {
        L l10 = this.f39411m;
        if (l10 != null) {
            l10.p(true);
        }
        L l11 = new L();
        this.f39411m = l11;
        l11.v(c2966o);
    }

    public p217nc.a O() {
        return this.f39400b;
    }

    void O0() {
        H h10 = this.f39406h;
        if (h10 == null) {
            return;
        }
        h10.u();
        this.f39406h.A(C.b.SDK_INIT_WAIT_LOCK);
        this.f39406h.w("unlockSDKInitWaitLock");
    }

    Activity P() {
        WeakReference<Activity> weakReference = this.f39412n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    void P0() {
        Q.d(this.f39404f).c(this.f39404f);
    }

    public JSONObject Q() {
        JSONObject jSONObject = this.f39399a;
        if (jSONObject != null && jSONObject.length() > 0) {
            C2961j.i("You're currently in deep link debug mode. Please comment out 'setDeepLinkDebugMode' to receive the deep link parameters from a real Branch link");
        }
        return this.f39399a;
    }

    public z R() {
        return this.f39402d;
    }

    public JSONObject S() {
        return k(v(this.f39401c.B()));
    }

    n T() {
        return this.f39409k;
    }

    F U(f fVar, boolean z10) {
        return this.f39406h.n() ? new J(this.f39404f, fVar, z10) : new I(this.f39404f, fVar, z10);
    }

    public void W(E.a aVar, int i10) {
        if (this.f39404f != null) {
            this.f39406h.k(new E(this.f39404f, y.GetLATD, aVar, i10));
        }
    }

    public JSONObject X() {
        return k(v(this.f39401c.V()));
    }

    public JSONObject Y() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f39414p = countDownLatch;
        try {
            if (this.f39409k != n.INITIALISED) {
                countDownLatch.await(2500L, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException unused) {
        }
        JSONObject jSONObjectK = k(v(this.f39401c.V()));
        this.f39414p = null;
        return jSONObjectK;
    }

    A b0() {
        return this.f39401c;
    }

    L d0() {
        return this.f39411m;
    }

    public P e0() {
        return this.f39417s;
    }

    public void h(String str, String str2) {
        if (this.f39417s.c()) {
            return;
        }
        this.f39401c.f39236f.a(str, str2);
    }

    public C2955d i(String str, String str2) {
        this.f39401c.a(str, str2);
        return this;
    }

    public void j(String str, String str2) {
        if (this.f39417s.c()) {
            return;
        }
        this.f39401c.f39236f.c(str, str2);
    }

    boolean k0() {
        return Boolean.parseBoolean(V().f39406h.f39277f.get(v.InstantDeepLinkSession.d()));
    }

    public boolean l0() {
        return this.f39415q;
    }

    void n() {
        Bundle bundle;
        JSONObject jSONObjectX = X();
        String str = null;
        try {
            v vVar = v.Clicked_Branch_Link;
            if (jSONObjectX.has(vVar.d()) && jSONObjectX.getBoolean(vVar.d())) {
                if (jSONObjectX.length() > 0) {
                    Bundle bundle2 = this.f39404f.getPackageManager().getApplicationInfo(this.f39404f.getPackageName(), 128).metaData;
                    if (bundle2 == null || !bundle2.getBoolean("io.branch.sdk.auto_link_disable", false)) {
                        ActivityInfo[] activityInfoArr = this.f39404f.getPackageManager().getPackageInfo(this.f39404f.getPackageName(), 129).activities;
                        int i10 = 1501;
                        if (activityInfoArr != null) {
                            for (ActivityInfo activityInfo : activityInfoArr) {
                                if (activityInfo != null && (bundle = activityInfo.metaData) != null && ((bundle.getString("io.branch.sdk.auto_link_keys") != null || activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null) && (o(jSONObjectX, activityInfo) || p(jSONObjectX, activityInfo)))) {
                                    str = activityInfo.name;
                                    i10 = activityInfo.metaData.getInt("io.branch.sdk.auto_link_request_code", 1501);
                                    break;
                                }
                            }
                        }
                        if (str == null || P() == null) {
                            C2961j.i("No activity reference to launch deep linked activity");
                            return;
                        }
                        C2961j.i("deepLinkActivity " + str + " getCurrentActivity " + P());
                        Activity activityP = P();
                        Intent intent = new Intent(activityP, Class.forName(str));
                        intent.putExtra(u.AutoDeepLinked.d(), "true");
                        intent.putExtra(v.ReferringData.d(), jSONObjectX.toString());
                        Iterator<String> itKeys = jSONObjectX.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            intent.putExtra(next, jSONObjectX.getString(next));
                        }
                        activityP.startActivityForResult(intent, i10);
                        return;
                    }
                    return;
                }
                return;
            }
            C2961j.i("Does not have Clicked_Branch_Link or Clicked_Branch_Link is false, returning");
        } catch (PackageManager.NameNotFoundException unused) {
            C2961j.j("Warning: Please make sure Activity names set for auto deep link are correct!");
        } catch (ClassNotFoundException unused2) {
            C2961j.j("Warning: Please make sure Activity names set for auto deep link are correct! Error while looking for activity " + ((String) null));
        } catch (Exception unused3) {
        }
    }

    boolean o0(Intent intent) {
        return q(intent) || r(intent);
    }

    public boolean p0() {
        return this.f39417s.c();
    }

    public void r0() {
        s0(null);
    }

    public void s() {
        this.f39401c.f39236f.e();
    }

    public void s0(m mVar) {
        this.f39401c.z0("bnc_no_value");
        this.f39401c.d();
        this.f39407i.clear();
        this.f39406h.e();
        if (mVar != null) {
            mVar.a(true, null);
        }
    }

    void t() {
        this.f39406h.e();
    }

    void u() {
        s();
        C();
        this.f39401c.Q0("bnc_no_value");
        this.f39401c.x0(null);
        this.f39417s.h(this.f39404f);
    }

    void u0(Activity activity) {
        C2961j.i("onIntentReady " + activity + " removing INTENT_PENDING_WAIT_LOCK");
        J0(k.READY);
        this.f39406h.A(C.b.INTENT_PENDING_WAIT_LOCK);
        if (activity.getIntent() != null && T() != n.INITIALISED) {
            w0(activity.getIntent().getData(), activity);
        }
        this.f39406h.w("onIntentReady");
    }

    public void x(boolean z10) {
        y(z10, null);
    }

    void x0(F f10, boolean z10, boolean z11) {
        C2961j.i("registerAppInit " + f10);
        H0(n.INITIALISING);
        F fI = this.f39406h.i();
        C2961j.i("Ordering init calls");
        this.f39406h.v();
        if (fI == null || z11) {
            C2961j.i("Moving " + f10 + "  to front of the queue or behind network-in-progress request");
            this.f39406h.p(f10);
        } else {
            C2961j.i("Retrieved " + fI + " with callback " + fI.f39267k + " in queue currently");
            fI.f39267k = f10.f39267k;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fI);
            sb2.append(" now has callback ");
            sb2.append(f10.f39267k);
            C2961j.i(sb2.toString());
        }
        C2961j.i("Finished ordering init calls");
        this.f39406h.v();
        g0(f10, z10);
        this.f39406h.w("registerAppInit");
    }

    public void y(boolean z10, o oVar) {
        this.f39417s.b(this.f39404f, z10, oVar);
    }

    public void z0(p157jc.a aVar, jc.a.d dVar) {
        if (this.f39404f != null) {
            new p232oc.c(p232oc.a.VIEW_ITEM).b(aVar).f(this.f39404f);
        }
    }
}
