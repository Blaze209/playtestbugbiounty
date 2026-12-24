package p156jb;

import Kb.i;
import Lb.k;
import Ob.o;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;
import p079eb.p;
import p079eb.q;

/* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends p141ib.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class<? extends Activity> f37633l;

    /* JADX INFO: renamed from: jb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class C0424a extends p156jb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p079eb.b f37634g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37635h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Jb.b f37636i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37637j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Lb.d f37638k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f37639l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f37640m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Activity f37641n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Uri f37642o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f37643p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f37644q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0424a(Context context, AccountManagerCallback accountManagerCallback, Handler handler, p079eb.b bVar, String str, Jb.b bVar2, String str2, Lb.d dVar, boolean z10, String str3, Activity activity, Uri uri, String str4, String str5) {
            super(context, accountManagerCallback, handler);
            this.f37634g = bVar;
            this.f37635h = str;
            this.f37636i = bVar2;
            this.f37637j = str2;
            this.f37638k = dVar;
            this.f37639l = z10;
            this.f37640m = str3;
            this.f37641n = activity;
            this.f37642o = uri;
            this.f37643p = str4;
            this.f37644q = str5;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            if (this.f37634g == p079eb.b.CREATE_ACCOUNT && !TextUtils.isEmpty(this.f37635h)) {
                throw new IllegalStateException("Already signIn this account. Please signOut for createAccont. reasonCode:-2131755003");
            }
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f37636i.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f37637j)) {
                throw new IllegalArgumentException();
            }
            if (this.f37638k.f("access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            if (bundle.getBoolean("booleanResult")) {
                bVar.b(p171kb.a.SignedIn, null);
            }
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return a.X(bVar, exc, this.f37642o);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws OperationCanceledException, Kb.a, Kb.f, Kb.d {
            Jb.h hVarH;
            if (this.f37639l) {
                hVarH = null;
            } else {
                SSLSocketFactory sSLSocketFactoryF0 = a.f0(this.f37640m);
                if (TextUtils.isEmpty(this.f37635h)) {
                    hVarH = null;
                } else {
                    try {
                        hVarH = k.J(this.f37640m, this.f37636i, this.f37638k, this.f37635h, sSLSocketFactoryF0);
                    } catch (Kb.f e10) {
                        if (!a.b0(e10)) {
                            throw e10;
                        }
                        hVarH = null;
                    }
                }
            }
            if (hVarH == null) {
                Activity activity = this.f37641n;
                if (activity == null) {
                    throw new Kb.d(-2131755004);
                }
                hVarH = k.H(this.f37640m, this.f37636i, this.f37638k, a.S(r(activity, a.this.v0(), this.f37642o, this.f37638k), this.f37638k), a.f0(this.f37640m));
            }
            try {
                Lb.c cVarQ = k.q(this.f37640m, hVarH);
                a.this.u(cVarQ.f5642a, this.f37640m, this.f37643p, this.f37644q, this.f37637j, hVarH.f4473b);
                return a.this.P(hVarH, cVarQ);
            } catch (NoSuchAlgorithmException e11) {
                throw new Kb.d(-2146566143, e11);
            }
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class b extends p156jb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f37646g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37647h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Activity f37648i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37649j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, AccountManagerCallback accountManagerCallback, Handler handler, String str, String str2, Activity activity, String str3) {
            super(context, accountManagerCallback, handler);
            this.f37646g = str;
            this.f37647h = str2;
            this.f37648i = activity;
            this.f37649j = str3;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (TextUtils.isEmpty(this.f37646g) || TextUtils.isEmpty(this.f37647h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            if (bool.booleanValue()) {
                a.this.y(null);
                a.this.I().e();
                bVar.b(p171kb.a.SignedOut, null);
            }
            return bool;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean c(p201mb.b bVar, Exception exc) throws Exception {
            if (!l()) {
                return Boolean.FALSE;
            }
            if (!(exc instanceof Kb.b)) {
                throw exc;
            }
            if (k.m(exc)) {
                a.this.y(null);
                a.this.I().e();
                bVar.b(p171kb.a.SignedOut, null);
            }
            return Boolean.FALSE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) throws i, Kb.h, OperationCanceledException, Kb.d {
            if (TextUtils.isEmpty(a.this.B())) {
                return Boolean.FALSE;
            }
            if (this.f37648i == null) {
                throw new Kb.d(-2131755004);
            }
            Jb.b bVar2 = new Jb.b(this.f37646g, null, this.f37647h, null);
            Lb.d dVar = new Lb.d();
            dVar.p(p141ib.d.H());
            a.Z(r(this.f37648i, a.this.v0(), k.r(this.f37649j, bVar2, dVar), dVar));
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class c extends p156jb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f37651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37652h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Activity f37653i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Uri f37654j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Lb.d f37655k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f37656l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, AccountManagerCallback accountManagerCallback, Handler handler, String str, String str2, Activity activity, Uri uri, Lb.d dVar, boolean z10) {
            super(context, accountManagerCallback, handler);
            this.f37651g = str;
            this.f37652h = str2;
            this.f37653i = activity;
            this.f37654j = uri;
            this.f37655k = dVar;
            this.f37656l = z10;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (TextUtils.isEmpty(this.f37651g) || TextUtils.isEmpty(this.f37652h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            if (bundle.getBoolean("booleanResult") || this.f37656l) {
                a.this.y(null);
                a.this.I().e();
                bVar.b(p171kb.a.SignedOut, null);
            }
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            if (k.m(exc) || this.f37656l) {
                a.this.y(null);
                a.this.I().e();
                bVar.b(p171kb.a.SignedOut, null);
            }
            return a.X(bVar, exc, this.f37654j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws i, Kb.h, OperationCanceledException, Kb.d {
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(a.this.B())) {
                bundle.putBoolean("booleanResult", false);
            } else {
                Activity activity = this.f37653i;
                if (activity == null) {
                    throw new Kb.d(-2131755004);
                }
                a.Z(r(activity, a.this.v0(), this.f37654j, this.f37655k));
                bundle.putBoolean("booleanResult", true);
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class g extends p156jb.c<JSONObject> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f37680g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37681h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f37682i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37683j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f37684k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f37685l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f37680g = bVar;
            this.f37681h = str;
            this.f37682i = qVar;
            this.f37683j = str2;
            this.f37684k = str3;
            this.f37685l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f37680g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f37681h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public JSONObject d(p201mb.b bVar, JSONObject jSONObject) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public JSONObject c(p201mb.b bVar, Exception exc) throws Exception {
            if (l() && !(exc instanceof Kb.b)) {
                throw exc;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public JSONObject i(p201mb.b bVar) throws Kb.d {
            if (q.REFRESH_TOKEN != this.f37682i) {
                return null;
            }
            String strD = a.this.I().d(this.f37683j, a.this.B(), this.f37684k, this.f37685l, this.f37681h);
            if (TextUtils.isEmpty(strD)) {
                throw new Kb.d(-2146435071);
            }
            o.o("BwDelg", "refreshToken is exist. %s", strD);
            return Ob.q.f(strD);
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f37688b;

        static {
            int[] iArr = new int[p171kb.a.values().length];
            f37688b = iArr;
            try {
                iArr[p171kb.a.Disposed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37688b[p171kb.a.Invalidated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37688b[p171kb.a.SignedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[p079eb.b.values().length];
            f37687a = iArr2;
            try {
                iArr2[p079eb.b.CREATE_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37687a[p079eb.b.SIGN_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public a(Context context, List<p141ib.e> list, int i10, p141ib.i iVar) {
        super(context, list, i10, iVar);
        Class<? extends Activity> clsA = C().a(p079eb.c.class);
        this.f37633l = clsA;
        if (clsA == null) {
            throw new IllegalStateException("BrowserActivity is not found.");
        }
    }

    private Lb.d M(p079eb.b bVar, String str, Bundle bundle) {
        Lb.d dVar = new Lb.d();
        dVar.r(str);
        dVar.o(s(bundle));
        dVar.q(bundle);
        dVar.p(p141ib.d.H());
        if (h.f37687a[bVar.ordinal()] == 1) {
            dVar.k("v3");
        }
        return dVar;
    }

    private AccountManagerFuture<Bundle> N(p079eb.b bVar, boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        Jb.b bVar2 = new Jb.b(str, str2, str4, str3);
        Lb.d dVarM = M(bVar, str5, bundle);
        return t(new C0424a(D(), accountManagerCallback, r(handler), bVar, I().d(strF, I().l(strF), str, str3, str5), bVar2, str5, dVarM, z10, strF, activity, h.f37687a[bVar.ordinal()] != 1 ? k.o(strF, "code", bVar2, dVarM) : k.p(strF, "code", bVar2, dVarM), str, str3));
    }

    private static Intent O(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle P(Jb.h hVar, Lb.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("booleanResult", true);
        bundle.putString("authAccount", cVar.f5643b);
        bundle.putString("accountType", "com.sony.snei.np.android.account");
        bundle.putString("authtoken", hVar.f4472a);
        bundle.putLong("SRQ", hVar.f4477f.longValue());
        bundle.putString("dfg", hVar.f4474c);
        if (!TextUtils.isEmpty(hVar.f4478g)) {
            bundle.putString("V4e", hVar.f4478g);
        }
        bundle.putString("pl1", cVar.f5642a);
        return bundle;
    }

    protected static String S(Bundle bundle, Lb.d dVar) throws i, Kb.h, OperationCanceledException, Kb.a {
        try {
            if (bundle == null) {
                throw new OperationCanceledException();
            }
            Jb.f fVarB = Jb.g.b(Uri.parse(bundle.getString("MPc")));
            String strA = Jb.g.a(fVarB, 302);
            if (!TextUtils.isEmpty(dVar.h()) && !dVar.h().equals(strA)) {
                throw new Kb.h(302, 1);
            }
            dVar.n(strA);
            try {
                String strE = fVarB.e();
                if (TextUtils.isEmpty(strE)) {
                    throw new Kb.h(302, 1);
                }
                return strE;
            } catch (Kb.e e10) {
                throw new Kb.h(302, 1, e10);
            }
        } catch (Kb.a e11) {
            if (Db.b.b(Db.b.c(-2146238464, e11.a()))) {
                throw new OperationCanceledException();
            }
            throw e11;
        } catch (i e12) {
            if (Db.b.b(Db.b.c(-2147287040, e12.c()))) {
                throw new OperationCanceledException();
            }
            throw e12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle X(p201mb.b bVar, Exception exc, Uri uri) throws Exception {
        Bundle bundleH = p291sb.e.h(exc);
        if (Db.c.f(bundleH.getInt("9qz")).e()) {
            bundleH.putParcelable("intent", O(uri));
        }
        return bundleH;
    }

    protected static void Z(Bundle bundle) throws i, Kb.h, OperationCanceledException {
        if (bundle == null) {
            throw new OperationCanceledException();
        }
        Jb.f fVarB = Jb.g.b(Uri.parse(bundle.getString("MPc")));
        if (fVarB.m()) {
            try {
                if (fVarB.n()) {
                    throw new i(302, fVarB.getErrorCode(), fVarB.a(), fVarB.c(null), "");
                }
                if (!k.D(fVarB.a())) {
                    throw new Kb.h(302, fVarB.a(), fVarB.c(null), 4, "");
                }
                throw new Kb.h(302, fVarB.a(), fVarB.c(null), 5, "");
            } catch (Kb.e unused) {
                throw new Kb.h(302, 4, "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b0(Kb.f fVar) {
        try {
            return Db.c.f(p291sb.e.h(fVar).getInt("9qz")).e();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SSLSocketFactory f0(String str) {
        return p126hb.b.c().d(k.A(str).getHost());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Class<? extends Activity> v0() {
        return this.f37633l;
    }

    @Override // p141ib.d, p141ib.a
    public boolean c(String str) {
        return super.c(str);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> d(Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return N(p079eb.b.CREATE_ACCOUNT, true, activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> e(Activity activity, String str, String str2, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        return t(new b(D(), accountManagerCallback, r(handler), str, str2, activity, f()));
    }

    @Override // p141ib.d, p141ib.a
    public String f() {
        return super.f();
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> g(String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        Jb.b bVar = new Jb.b(str, str2, str4, str3);
        Lb.d dVar = new Lb.d();
        dVar.r(str5);
        dVar.o(s(bundle));
        dVar.q(bundle);
        dVar.p(p141ib.d.H());
        return t(new d(D(), accountManagerCallback, r(handler), bVar, str5, dVar, strF, str, str3, k.o(strF, "code", bVar, dVar)));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> h(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        return t(new e(D(), accountManagerCallback, r(handler), new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> j(Activity activity, String str, String str2, String str3, String str4, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler, boolean z10) {
        throw new UnsupportedOperationException("This API is no longer supported.");
    }

    @Override // p141ib.a
    public p k() {
        return p.WEB_BROWSER;
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> l(boolean z10, Activity activity, String str, String str2, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        Jb.b bVar = new Jb.b(str, null, str2, null);
        Lb.d dVar = new Lb.d();
        dVar.p(p141ib.d.H());
        return t(new c(D(), accountManagerCallback, r(handler), str, str2, activity, k.r(strF, bVar, dVar), dVar, z10));
    }

    @Override // p141ib.a
    public AccountManagerFuture<JSONObject> m(q qVar, String str, String str2, String str3, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler) {
        String strF = f();
        return t(new g(D(), accountManagerCallback, r(handler), new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> n(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        return t(new f(D(), accountManagerCallback, r(handler), new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> o(boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return N(p079eb.b.SIGN_IN, z10, activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    @Override // p141ib.d, p141ib.a
    public boolean p(boolean z10, boolean z11) {
        return super.p(z10, z11);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> q(String str, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        throw new UnsupportedOperationException("This API is no longer supported.");
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> f(AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        throw new UnsupportedOperationException("This API is no longer supported.");
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class d extends p156jb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f37658g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37659h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Lb.d f37660i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37661j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f37662k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f37663l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Uri f37664m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, Lb.d dVar, String str2, String str3, String str4, Uri uri) {
            super(context, accountManagerCallback, handler);
            this.f37658g = bVar;
            this.f37659h = str;
            this.f37660i = dVar;
            this.f37661j = str2;
            this.f37662k = str3;
            this.f37663l = str4;
            this.f37664m = uri;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f37658g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f37659h)) {
                throw new IllegalArgumentException();
            }
            if (this.f37660i.f("access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return a.X(bVar, exc, this.f37664m);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws Kb.h, Kb.d {
            String strD = a.this.I().d(this.f37661j, a.this.B(), this.f37662k, this.f37663l, this.f37659h);
            if (TextUtils.isEmpty(strD)) {
                throw new Kb.d(-2146435071);
            }
            Jb.h hVarJ = k.J(this.f37661j, this.f37658g, this.f37660i, strD, a.f0(this.f37661j));
            try {
                return a.this.P(hVarJ, k.q(this.f37661j, hVarJ));
            } catch (NoSuchAlgorithmException e10) {
                throw new Kb.d(-2146566143, e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return bundle;
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class e extends p156jb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f37666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37667h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f37668i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37669j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f37670k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f37671l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f37666g = bVar;
            this.f37667h = str;
            this.f37668i = qVar;
            this.f37669j = str2;
            this.f37670k = str3;
            this.f37671l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f37666g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f37667h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean c(p201mb.b bVar, Exception exc) throws Exception {
            if (!l()) {
                return Boolean.FALSE;
            }
            if (exc instanceof Kb.b) {
                return Boolean.FALSE;
            }
            throw exc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) throws Kb.d {
            if (q.REFRESH_TOKEN != this.f37668i) {
                return Boolean.FALSE;
            }
            a.this.I().e();
            if (!TextUtils.isEmpty(a.this.I().d(this.f37669j, a.this.B(), this.f37670k, this.f37671l, this.f37667h))) {
                throw new Kb.d(-2146435071);
            }
            o.o("BwDelg", "refreshToken is deleted.", new Object[0]);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: compiled from: BrowserAccountManagerDelegate.java */
    class f extends p156jb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f37673g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f37674h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f37675i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f37676j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f37677k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f37678l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f37673g = bVar;
            this.f37674h = str;
            this.f37675i = qVar;
            this.f37676j = str2;
            this.f37677k = str3;
            this.f37678l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f37688b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f37673g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f37674h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean c(p201mb.b bVar, Exception exc) throws Exception {
            if (!l()) {
                return Boolean.FALSE;
            }
            if (exc instanceof Kb.b) {
                return Boolean.FALSE;
            }
            throw exc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) throws Kb.d {
            if (q.REFRESH_TOKEN != this.f37675i) {
                return Boolean.FALSE;
            }
            String strD = a.this.I().d(this.f37676j, a.this.B(), this.f37677k, this.f37678l, this.f37674h);
            if (TextUtils.isEmpty(strD)) {
                throw new Kb.d(-2146435071);
            }
            o.o("BwDelg", "refreshToken is exist. %s", strD);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }
}
