package p216nb;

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
import p079eb.r;
import p141ib.i;

/* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends p141ib.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class<? extends Activity> f40844l;

    /* JADX INFO: renamed from: nb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class C0457a extends p216nb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p079eb.b f40845g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40846h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f40847i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Jb.b f40848j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40849k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Lb.d f40850l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f40851m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f40852n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f40853o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Activity f40854p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Uri f40855q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f40856r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f40857s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0457a(Context context, AccountManagerCallback accountManagerCallback, Handler handler, p079eb.b bVar, String str, String str2, Jb.b bVar2, String str3, Lb.d dVar, String str4, String str5, boolean z10, Activity activity, Uri uri, String str6, String str7) {
            super(context, accountManagerCallback, handler);
            this.f40845g = bVar;
            this.f40846h = str;
            this.f40847i = str2;
            this.f40848j = bVar2;
            this.f40849k = str3;
            this.f40850l = dVar;
            this.f40851m = str4;
            this.f40852n = str5;
            this.f40853o = z10;
            this.f40854p = activity;
            this.f40855q = uri;
            this.f40856r = str6;
            this.f40857s = str7;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            if (this.f40845g == p079eb.b.CREATE_ACCOUNT && (!TextUtils.isEmpty(this.f40846h) || !TextUtils.isEmpty(this.f40847i))) {
                throw new IllegalStateException("Already signIn this account. Please signOut for createAccont. reasonCode:-2131755003");
            }
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f40848j.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f40849k)) {
                throw new IllegalArgumentException();
            }
            if (this.f40850l.f("access_type", "game")) {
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
            return a.this.Q(exc, this.f40855q);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws Kb.f, Kb.d {
            Jb.h hVarH = null;
            String strY = Db.d.a() ? k.y(this.f40851m) : null;
            SSLSocketFactory sSLSocketFactoryE0 = a.e0(this.f40852n);
            if (!this.f40853o && !TextUtils.isEmpty(this.f40846h)) {
                try {
                    hVarH = k.J(this.f40852n, this.f40848j, this.f40850l, this.f40846h, sSLSocketFactoryE0);
                } catch (Kb.f e10) {
                    if (!a.a0(e10)) {
                        throw e10;
                    }
                }
            }
            if (hVarH == null && !TextUtils.isEmpty(this.f40847i)) {
                try {
                    hVarH = k.I(this.f40852n, this.f40848j, this.f40850l, this.f40847i, strY, sSLSocketFactoryE0);
                } catch (Kb.f e11) {
                    if (!a.a0(e11)) {
                        throw e11;
                    }
                }
            }
            if (hVarH == null) {
                Activity activity = this.f40854p;
                if (activity == null) {
                    throw new Kb.d(-2131755004);
                }
                hVarH = k.H(this.f40852n, this.f40848j, this.f40850l, a.S(r(activity, a.this.v0(), this.f40855q, this.f40848j.c(), this.f40850l), this.f40850l), sSLSocketFactoryE0);
            }
            try {
                Lb.c cVarQ = k.q(this.f40852n, hVarH);
                a.this.u(cVarQ.f5642a, this.f40852n, this.f40856r, this.f40857s, this.f40849k, hVarH.f4473b);
                return a.Y(hVarH, cVarQ);
            } catch (NoSuchAlgorithmException e12) {
                throw new Kb.d(-2146566143, e12);
            }
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class b extends p216nb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f40859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40860h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f40861i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Lb.d f40862j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, AccountManagerCallback accountManagerCallback, Handler handler, String str, String str2, String str3, Lb.d dVar) {
            super(context, accountManagerCallback, handler);
            this.f40859g = str;
            this.f40860h = str2;
            this.f40861i = str3;
            this.f40862j = dVar;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (TextUtils.isEmpty(this.f40859g) || TextUtils.isEmpty(this.f40860h)) {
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
                a.this.J().d(this.f40861i);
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
                a.this.J().d(this.f40861i);
                bVar.b(p171kb.a.SignedOut, null);
            }
            return Boolean.FALSE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) {
            return k.K(this.f40861i, new Jb.b(this.f40859g, null, this.f40860h, null), a.this.J().a(k.w(this.f40861i)), this.f40862j, a.e0(this.f40861i)) ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class c extends p216nb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f40864g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40865h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f40866i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Jb.b f40867j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Lb.d f40868k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f40869l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, AccountManagerCallback accountManagerCallback, Handler handler, String str, String str2, String str3, Jb.b bVar, Lb.d dVar, boolean z10) {
            super(context, accountManagerCallback, handler);
            this.f40864g = str;
            this.f40865h = str2;
            this.f40866i = str3;
            this.f40867j = bVar;
            this.f40868k = dVar;
            this.f40869l = z10;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (TextUtils.isEmpty(this.f40864g) || TextUtils.isEmpty(this.f40865h)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            if (bundle.getBoolean("booleanResult") || this.f40869l) {
                a.this.y(null);
                a.this.I().e();
                a.this.J().d(this.f40866i);
                bVar.b(p171kb.a.SignedOut, null);
            }
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            if (k.m(exc) || this.f40869l) {
                a.this.y(null);
                a.this.I().e();
                a.this.J().d(this.f40866i);
                bVar.b(p171kb.a.SignedOut, null);
            }
            return a.this.Q(exc, k.r(this.f40866i, this.f40867j, this.f40868k));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) {
            String strA = a.this.J().a(k.w(this.f40866i));
            SSLSocketFactory sSLSocketFactoryE0 = a.e0(this.f40866i);
            Bundle bundle = new Bundle();
            if (k.K(this.f40866i, this.f40867j, strA, this.f40868k, sSLSocketFactoryE0)) {
                bundle.putBoolean("booleanResult", true);
            } else {
                bundle.putBoolean("booleanResult", false);
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f40901b;

        static {
            int[] iArr = new int[p171kb.a.values().length];
            f40901b = iArr;
            try {
                iArr[p171kb.a.Disposed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40901b[p171kb.a.Invalidated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f40901b[p171kb.a.SignedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[p079eb.b.values().length];
            f40900a = iArr2;
            try {
                iArr2[p079eb.b.CREATE_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f40900a[p079eb.b.SIGN_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public a(Context context, List<p141ib.e> list, int i10, i iVar) {
        super(context, list, i10, iVar);
        Class<? extends Activity> clsA = C().a(r.class);
        this.f40844l = clsA;
        if (clsA == null) {
            throw new IllegalStateException("WebViewActivity is not found.");
        }
    }

    private Lb.d M(p079eb.b bVar, String str, Bundle bundle) {
        Lb.d dVar = new Lb.d();
        dVar.r(str);
        dVar.o(s(bundle));
        dVar.q(bundle);
        dVar.p(p141ib.d.H());
        if (bVar == p079eb.b.CREATE_ACCOUNT) {
            dVar.k("v3");
        }
        return dVar;
    }

    private AccountManagerFuture<Bundle> N(p079eb.b bVar, boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        Jb.b bVar2 = new Jb.b(str, str2, str4, str3);
        Lb.d dVarM = M(bVar, str5, bundle);
        Uri uriO = h.f40900a[bVar.ordinal()] != 1 ? k.o(strF, "code", bVar2, dVarM) : k.p(strF, "code", bVar2, dVarM);
        String strD = I().d(strF, I().l(strF), str, str3, str5);
        String strA = J().a(uriO);
        return t(new C0457a(D(), accountManagerCallback, r(handler), bVar, strD, k.z(strA), bVar2, str5, dVarM, strA, strF, z10, activity, uriO, str, str3));
    }

    private static Intent O(Context context, Class<? extends Activity> cls, Uri uri) {
        Intent intent = new Intent(context, cls);
        intent.setData(uri);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle Q(Exception exc, Uri uri) throws Exception {
        Bundle bundleH = p291sb.e.h(exc);
        if (Db.c.f(bundleH.getInt("9qz")).e()) {
            bundleH.putParcelable("intent", O(D(), v0(), uri));
        }
        return bundleH;
    }

    protected static String S(Bundle bundle, Lb.d dVar) throws Kb.i, Kb.h, OperationCanceledException, Kb.a {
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
        } catch (Kb.i e12) {
            if (Db.b.b(Db.b.c(-2147287040, e12.c()))) {
                throw new OperationCanceledException();
            }
            throw e12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle Y(Jb.h hVar, Lb.c cVar) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a0(Kb.f fVar) {
        try {
            return Db.c.f(p291sb.e.h(fVar).getInt("9qz")).e();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SSLSocketFactory e0(String str) {
        return p126hb.b.c().d(k.A(str).getHost());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Class<? extends Activity> v0() {
        return this.f40844l;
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
        String strF = f();
        Lb.d dVar = new Lb.d();
        dVar.p(p141ib.d.H());
        return t(new b(D(), accountManagerCallback, r(handler), str, str2, strF, dVar));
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
        return p.INAPP_WEBVIEW;
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> l(boolean z10, Activity activity, String str, String str2, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        Jb.b bVar = new Jb.b(str, null, str2, null);
        Lb.d dVar = new Lb.d();
        dVar.p(p141ib.d.H());
        return t(new c(D(), accountManagerCallback, r(handler), str, str2, strF, bVar, dVar, z10));
    }

    @Override // p141ib.a
    public AccountManagerFuture<JSONObject> m(q qVar, String str, String str2, String str3, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler) {
        L();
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

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class d extends p216nb.c<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f40871g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40872h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Lb.d f40873i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f40874j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40875k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40876l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Uri f40877m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, Lb.d dVar, String str2, String str3, String str4, Uri uri) {
            super(context, accountManagerCallback, handler);
            this.f40871g = bVar;
            this.f40872h = str;
            this.f40873i = dVar;
            this.f40874j = str2;
            this.f40875k = str3;
            this.f40876l = str4;
            this.f40877m = uri;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f40871g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f40872h)) {
                throw new IllegalArgumentException();
            }
            if (this.f40873i.f("access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return a.this.Q(exc, this.f40877m);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws Kb.f, Kb.d {
            Jb.h hVarJ;
            String strD = a.this.I().d(this.f40874j, a.this.B(), this.f40875k, this.f40876l, this.f40872h);
            SSLSocketFactory sSLSocketFactoryE0 = a.e0(this.f40874j);
            if (TextUtils.isEmpty(strD)) {
                hVarJ = null;
            } else {
                try {
                    hVarJ = k.J(this.f40874j, this.f40871g, this.f40873i, strD, sSLSocketFactoryE0);
                } catch (Kb.f e10) {
                    if (!a.a0(e10)) {
                        throw e10;
                    }
                    hVarJ = null;
                }
            }
            if (hVarJ == null) {
                String strA = a.this.J().a(this.f40877m);
                String strZ = k.z(strA);
                String strY = k.y(strA);
                if (TextUtils.isEmpty(strZ)) {
                    throw new Kb.d(-2146435071);
                }
                hVarJ = k.I(this.f40874j, this.f40871g, this.f40873i, strZ, strY, sSLSocketFactoryE0);
            }
            try {
                Lb.c cVarQ = k.q(this.f40874j, hVarJ);
                a.this.I().j(this.f40874j, cVarQ.f5642a, this.f40875k, this.f40876l, this.f40872h, hVarJ.f4473b);
                return a.Y(hVarJ, cVarQ);
            } catch (NoSuchAlgorithmException e11) {
                throw new Kb.d(-2146566143, e11);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return bundle;
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class e extends p216nb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f40879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f40881i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f40882j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40883k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40884l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f40879g = bVar;
            this.f40880h = str;
            this.f40881i = qVar;
            this.f40882j = str2;
            this.f40883k = str3;
            this.f40884l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f40879g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f40880h)) {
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
            q qVar = q.REFRESH_TOKEN;
            q qVar2 = this.f40881i;
            if (qVar == qVar2) {
                a.this.I().e();
                if (!TextUtils.isEmpty(a.this.I().d(this.f40882j, a.this.B(), this.f40883k, this.f40884l, this.f40880h))) {
                    throw new Kb.d(-2146435071);
                }
                o.o("WvDelg", "refreshToken is deleted.", new Object[0]);
                return Boolean.TRUE;
            }
            if (q.SSO_TOKEN != qVar2) {
                return Boolean.FALSE;
            }
            Uri uriA = k.A(this.f40882j);
            k.E(a.this.J(), uriA);
            if (k.z(a.this.J().a(uriA)) != null) {
                throw new Kb.d(-2146435071);
            }
            o.o("WvDelg", "ssoToken is deleted.", new Object[0]);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class f extends p216nb.c<Boolean> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f40886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f40888i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f40889j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40890k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40891l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f40886g = bVar;
            this.f40887h = str;
            this.f40888i = qVar;
            this.f40889j = str2;
            this.f40890k = str3;
            this.f40891l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f40886g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f40887h)) {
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
            q qVar = q.REFRESH_TOKEN;
            q qVar2 = this.f40888i;
            if (qVar == qVar2) {
                String strD = a.this.I().d(this.f40889j, a.this.B(), this.f40890k, this.f40891l, this.f40887h);
                if (TextUtils.isEmpty(strD)) {
                    throw new Kb.d(-2146435071);
                }
                o.o("WvDelg", "refreshToken is exist. %s", strD);
                return Boolean.TRUE;
            }
            if (q.SSO_TOKEN != qVar2) {
                return Boolean.FALSE;
            }
            String strZ = k.z(a.this.J().a(k.A(this.f40889j)));
            if (strZ == null) {
                throw new Kb.d(-2146435071);
            }
            o.o("WvDelg", "ssoToken is exist. %s", strZ);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: compiled from: WebViewAccountManagerDelegate.java */
    class g extends p216nb.c<JSONObject> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Jb.b f40893g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f40894h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f40895i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f40896j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40897k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40898l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, AccountManagerCallback accountManagerCallback, Handler handler, Jb.b bVar, String str, q qVar, String str2, String str3, String str4) {
            super(context, accountManagerCallback, handler);
            this.f40893g = bVar;
            this.f40894h = str;
            this.f40895i = qVar;
            this.f40896j = str2;
            this.f40897k = str3;
            this.f40898l = str4;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = h.f40901b[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f40893g.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f40894h)) {
                throw new IllegalArgumentException();
            }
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
            q qVar = q.REFRESH_TOKEN;
            q qVar2 = this.f40895i;
            if (qVar == qVar2) {
                String strD = a.this.I().d(this.f40896j, a.this.B(), this.f40897k, this.f40898l, this.f40894h);
                if (TextUtils.isEmpty(strD)) {
                    throw new Kb.d(-2146435071);
                }
                o.o("WvDelg", "refreshToken is exist. %s", strD);
                return Ob.q.f(strD);
            }
            if (q.SSO_TOKEN != qVar2) {
                return null;
            }
            String strA = a.this.J().a(k.A(this.f40896j));
            String strZ = k.z(strA);
            String strY = k.y(strA);
            if (strZ != null) {
                o.o("WvDelg", "ssoToken is exist. %s", strZ);
                return Ob.q.g(strZ, strY);
            }
            o.o("WvDelg", "ssoToken is not exist.", new Object[0]);
            throw new Kb.d(-2146435071);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public JSONObject d(p201mb.b bVar, JSONObject jSONObject) {
            return jSONObject;
        }
    }
}
