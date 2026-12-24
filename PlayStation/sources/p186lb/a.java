package p186lb;

import Ob.o;
import Ob.q;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.io.IOException;
import java.nio.channels.IllegalSelectorException;
import java.util.List;
import org.json.JSONObject;
import p079eb.p;

/* JADX INFO: compiled from: SsoServiceClientDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends p141ib.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final BroadcastReceiver f39149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Intent f39150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p276rb.a f39151n;

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f39169b;

        static {
            int[] iArr = new int[p079eb.b.values().length];
            f39169b = iArr;
            try {
                iArr[p079eb.b.CREATE_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39169b[p079eb.b.SIGN_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[p171kb.a.values().length];
            f39168a = iArr2;
            try {
                iArr2[p171kb.a.Invalidated.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39168a[p171kb.a.Disposed.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39168a[p171kb.a.SignedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            a.this.R(context, intent);
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class f extends p186lb.b<Bundle> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Jb.b f39171h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39172i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Bundle f39173j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39174k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39175l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f39176m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f39177n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Activity f39178o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Jb.b bVar, String str, Bundle bundle, String str2, String str3, String str4, boolean z10, Activity activity) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39171h = bVar;
            this.f39172i = str;
            this.f39173j = bundle;
            this.f39174k = str2;
            this.f39175l = str3;
            this.f39176m = str4;
            this.f39177n = z10;
            this.f39178o = activity;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException();
            }
            if (!this.f39171h.g()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39172i)) {
                throw new IllegalArgumentException();
            }
            if (a.a0(this.f39173j, "access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return p291sb.e.g(bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws OperationCanceledException, IOException, AuthenticatorException {
            try {
                p276rb.a aVarT = t();
                String strF = a.this.f();
                Bundle bundle = new Bundle();
                bundle.putInt("Z3v", 2);
                bundle.putString("Pdw", strF);
                bundle.putString("QVd", this.f39172i);
                bundle.putString("DRm", a.this.s(this.f39173j));
                Bundle bundle2 = this.f39173j;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                bundle.putString("lFo", this.f39174k);
                bundle.putString("nzD", this.f39175l);
                bundle.putString("RLN", this.f39176m);
                if (this.f39177n) {
                    bundle.putBoolean("zqq", true);
                }
                aVarT.l();
                aVarT.v();
                Bundle bundleJ = u().j(bundle);
                aVarT.s(bundleJ);
                Intent intent = null;
                try {
                    g(bundleJ);
                } catch (p095fb.a e10) {
                    Intent intent2 = (Intent) e10.a().getParcelable("intent");
                    if (intent2 == null || this.f39178o == null) {
                        throw e10;
                    }
                    bundleJ = null;
                    intent = intent2;
                }
                if (bundleJ == null) {
                    aVarT.m();
                    aVarT.v();
                    Bundle bundleB = u().b(this.f39178o, intent);
                    aVarT.s(bundleB);
                    g(bundleB);
                    aVarT.l();
                    bundle.putBoolean("zqq", false);
                    aVarT.v();
                    bundleJ = u().j(bundle);
                    aVarT.s(bundleJ);
                    g(bundleJ);
                }
                if (bundleJ.containsKey("3Rc")) {
                    bundleJ.putString("authtoken", bundleJ.getString("3Rc"));
                }
                return bundleJ;
            } catch (p095fb.a e11) {
                o.g("SsoSvc", "authorize.onExecute", e11);
                return a(e11, this.f39178o);
            }
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class h extends p186lb.b<Bundle> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f39181h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, String str) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39181h = str;
        }

        private void w(Bundle bundle, Uri uri, String str, Long l10) {
            if (uri == null || TextUtils.isEmpty(str)) {
                return;
            }
            bundle.putAll(Ob.b.b(q.h(uri, str, l10, null, null)));
        }

        private Long x(Bundle bundle) {
            if (bundle == null || !bundle.containsKey("l3g")) {
                o.f("SsoSvc", "setSsoCookie: extractNpssoExpiresIn returned null.");
                return null;
            }
            try {
                long j10 = bundle.getLong("l3g", -1L);
                if (j10 > 0) {
                    return Long.valueOf(j10);
                }
                return null;
            } catch (Exception e10) {
                o.g("SsoSvc", "setSsoCookie.extractNpssoExpiresIn", e10);
                return null;
            }
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (TextUtils.isEmpty(Lb.k.z(this.f39181h))) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return p291sb.e.g(bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws Kb.d {
            String strF = a.this.f();
            Uri uriA = Lb.k.A(strF);
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            bundle.putString("5Kv", this.f39181h);
            Long lX = x(u().k(bundle));
            if (lX == null) {
                throw new Kb.d(1);
            }
            Bundle bundle2 = new Bundle();
            w(bundle2, uriA, this.f39181h, lX);
            q.e(bundle2, a.this.J());
            Bundle bundle3 = new Bundle();
            bundle3.putInt("Z3v", 2);
            bundle3.putString("Pdw", strF);
            bundle3.putString("5Kv", this.f39181h);
            Bundle bundleL = u().l(bundle3);
            if (bundleL == null || !bundleL.getBoolean("booleanResult", false)) {
                o.q("SsoSvc", "setSsoCookie: setStoredSsoToken to service failed.");
            }
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("booleanResult", true);
            bundle4.putBundle("XA2", bundle2);
            return bundle4;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class i extends p186lb.b<Bundle> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ p079eb.b f39183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f39185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39186k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39187l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Jb.b f39188m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Bundle f39189n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f39190o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f39191p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f39192q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Activity f39193r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, p079eb.b bVar, String str, String str2, String str3, String str4, Jb.b bVar2, Bundle bundle, String str5, String str6, boolean z10, Activity activity) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39183h = bVar;
            this.f39184i = str;
            this.f39185j = str2;
            this.f39186k = str3;
            this.f39187l = str4;
            this.f39188m = bVar2;
            this.f39189n = bundle;
            this.f39190o = str5;
            this.f39191p = str6;
            this.f39192q = z10;
            this.f39193r = activity;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            if (this.f39183h == p079eb.b.CREATE_ACCOUNT) {
                String strD = a.this.I().d(this.f39184i, a.this.I().l(this.f39184i), this.f39185j, this.f39186k, this.f39187l);
                String strZ = Lb.k.z(a.this.J().a(Lb.k.A(this.f39184i)));
                if (!TextUtils.isEmpty(strD) || !TextUtils.isEmpty(strZ)) {
                    throw new IllegalStateException("Already signIn this account. Please signOut for createAccont. reasonCode:-2131755003");
                }
            }
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException();
            }
            if (!this.f39188m.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39187l)) {
                throw new IllegalArgumentException();
            }
            if (a.a0(this.f39189n, "access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            if (bundle.getBoolean("booleanResult")) {
                bVar.b(p171kb.a.SignedIn, bundle);
            }
            return p291sb.e.g(bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:22:0x0099  */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws OperationCanceledException, IOException, AuthenticatorException {
            Intent intent;
            Bundle bundleI;
            try {
                p276rb.a aVarT = t();
                Bundle bundleN = a.this.N(this.f39183h, this.f39184i, this.f39185j, this.f39190o, this.f39187l, this.f39186k, this.f39191p, this.f39189n);
                Bundle bundleB = null;
                if (this.f39192q) {
                    intent = null;
                    bundleI = null;
                } else {
                    Bundle bundleC = u().c(bundleN);
                    g(bundleC);
                    String string = bundleC.getString("authtoken");
                    String strD = a.this.I().d(this.f39184i, string, this.f39185j, this.f39186k, this.f39187l);
                    if (TextUtils.isEmpty(strD)) {
                        intent = null;
                        bundleI = null;
                    } else {
                        aVarT.i();
                        bundleN.putString("adh", strD);
                        bundleN.putString("pl1", string);
                        aVarT.v();
                        bundleI = u().h(bundleN);
                        aVarT.s(bundleI);
                        try {
                            g(bundleI);
                            intent = null;
                        } catch (p095fb.a e10) {
                            intent = (Intent) e10.a().getParcelable("intent");
                            if (intent == null) {
                                throw e10;
                            }
                            if (!TextUtils.isEmpty(bundleI.getString("Dsn"))) {
                                bundleN.putString("Dsn", bundleI.getString("Dsn"));
                            }
                            bundleI = null;
                        }
                    }
                }
                if (bundleI != null) {
                    bundleB = bundleI;
                } else {
                    if (a.this.z()) {
                        aVarT.k();
                    } else {
                        aVarT.j();
                    }
                    aVarT.v();
                    bundleI = u().i(bundleN);
                    aVarT.s(bundleI);
                    try {
                        g(bundleI);
                        bundleB = bundleI;
                    } catch (p095fb.a e11) {
                        int i10 = e11.a().getInt("9qz", 0);
                        if (i10 != -2147286937 && i10 != -2147282878 && i10 != -2147282818) {
                            a.this.v(bVar);
                        }
                        intent = (Intent) e11.a().getParcelable("intent");
                        if (intent == null || this.f39193r == null) {
                            throw e11;
                        }
                        if (!TextUtils.isEmpty(bundleI.getString("Dsn"))) {
                            bundleN.putString("Dsn", bundleI.getString("Dsn"));
                        }
                    }
                }
                if (bundleB == null) {
                    aVarT.m();
                    aVarT.v();
                    bundleB = u().b(this.f39193r, intent);
                    aVarT.s(bundleB);
                    g(bundleB);
                    if (TextUtils.isEmpty(bundleN.getString("Dsn"))) {
                        bundleN.putString("Dsn", bundleB.getString("Dsn"));
                    }
                    if (bundleB.containsKey("3Rc")) {
                        aVarT.h();
                        bundleN.putString("3Rc", bundleB.getString("3Rc"));
                        aVarT.v();
                        bundleB = u().g(bundleN);
                        aVarT.s(bundleB);
                        g(bundleB);
                    }
                }
                a.this.u(bundleB.getString("pl1"), this.f39184i, this.f39185j, this.f39186k, this.f39187l, bundleB.getString("adh"));
                return bundleB;
            } catch (p095fb.a e12) {
                o.g("SsoSvc", "signIn.onExecute", e12);
                return a(e12, this.f39193r);
            }
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class l extends p186lb.b<Bundle> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Jb.b f39203h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39204i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Bundle f39205j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39206k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39207l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f39208m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f39209n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Jb.b bVar, String str, Bundle bundle, String str2, String str3, String str4, String str5) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39203h = bVar;
            this.f39204i = str;
            this.f39205j = bundle;
            this.f39206k = str2;
            this.f39207l = str3;
            this.f39208m = str4;
            this.f39209n = str5;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                throw new IllegalStateException();
            }
            if (!this.f39203h.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39204i)) {
                throw new IllegalArgumentException();
            }
            if (a.a0(this.f39205j, "access_type", "game")) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return p291sb.e.g(bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws OperationCanceledException, IOException, AuthenticatorException {
            Bundle bundleI;
            try {
                p276rb.a aVarT = t();
                String strF = a.this.f();
                Bundle bundle = new Bundle();
                bundle.putInt("Z3v", 2);
                bundle.putString("Pdw", strF);
                Bundle bundle2 = this.f39205j;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                String strL = a.this.I().l(strF);
                String strD = a.this.I().d(strF, strL, this.f39206k, this.f39207l, this.f39204i);
                bundle.putString("lFo", this.f39206k);
                bundle.putString("uRs", this.f39208m);
                bundle.putString("nzD", this.f39209n);
                bundle.putString("RLN", this.f39207l);
                bundle.putString("DRm", a.this.s(this.f39205j));
                bundle.putString("QVd", this.f39204i);
                if (TextUtils.isEmpty(strD)) {
                    bundleI = null;
                } else {
                    aVarT.i();
                    bundle.putString("adh", strD);
                    bundle.putString("pl1", strL);
                    aVarT.v();
                    bundleI = u().h(bundle);
                    aVarT.s(bundleI);
                    try {
                        g(bundleI);
                    } catch (p095fb.a e10) {
                        if (!e10.a().containsKey("intent")) {
                            throw e10;
                        }
                        if (!TextUtils.isEmpty(bundleI.getString("Dsn"))) {
                            bundle.putString("Dsn", bundleI.getString("Dsn"));
                        }
                        bundleI = null;
                    }
                }
                if (bundleI == null) {
                    aVarT.j();
                    aVarT.v();
                    bundleI = u().i(bundle);
                    aVarT.s(bundleI);
                    g(bundleI);
                }
                Bundle bundle3 = bundleI;
                String string = bundle3.getString("pl1");
                a.this.y(string);
                a.this.I().j(strF, string, this.f39206k, this.f39207l, this.f39204i, bundle3.getString("adh"));
                return bundle3;
            } catch (p095fb.a e11) {
                o.g("SsoSvc", "getAccessToken.onExecute", e11);
                return a(e11, null);
            }
        }
    }

    public a(Context context, List<p141ib.e> list, int i10, p141ib.i iVar, sb.h.a aVar) {
        super(context, list, i10, iVar);
        p079eb.k kVarC = p126hb.b.c();
        Intent intent = new Intent(kVarC.e());
        this.f39150m = intent;
        intent.setComponent(new ComponentName(F().i().c(), kVarC.f()));
        e eVar = new e();
        this.f39149l = eVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.sony.snei.np.android.sso.service.action.ACCOUNT_ADDED");
        intentFilter.addAction("com.sony.snei.np.android.sso.service.action.ACCOUNT_CHANGED");
        intentFilter.addAction("com.sony.snei.np.android.sso.service.action.ACCOUNT_REMOVED");
        D().registerReceiver(eVar, intentFilter, "com.sony.snei.np.android.sso.service.permission.ACCOUNT_BROADCAST", null, 2);
        this.f39151n = p276rb.a.w(D(), !aVar.f46238f);
    }

    private AccountManagerFuture<Bundle> M(p079eb.b bVar, boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        return t(new i(D(), t0(), accountManagerCallback, r(handler), this.f39151n, bVar, f(), str, str3, str5, new Jb.b(str, str2, str4, str3), bundle, str2, str4, z10, activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle N(p079eb.b bVar, String str, String str2, String str3, String str4, String str5, String str6, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("Z3v", 2);
        bundle2.putString("Pdw", str);
        bundle2.putString("QVd", str4);
        bundle2.putString("DRm", s(bundle));
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putString("lFo", str2);
        bundle2.putString("uRs", str3);
        bundle2.putString("nzD", str6);
        bundle2.putString("RLN", str5);
        if (d.f39169b[bVar.ordinal()] == 1) {
            bundle2.putString("AuF", "v3");
            bundle2.putString("8Fz", "create");
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Context context, Intent intent) {
        t(new c(D(), t0(), null, r(null), this.f39151n, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a0(Bundle bundle, String str, String str2) {
        Bundle bundle2;
        if (bundle == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (bundle2 = bundle.getBundle("3OC")) == null || bundle2.isEmpty()) {
            return false;
        }
        return str2.equals(bundle2.getString(str));
    }

    @Override // p141ib.d
    public boolean A() {
        return super.A();
    }

    @Override // p141ib.d, p141ib.a
    public Integer a() {
        sb.h.a aVarB = p291sb.h.b(D());
        if (aVarB != null) {
            return Integer.valueOf(aVarB.f46233a);
        }
        return null;
    }

    @Override // p141ib.d, p141ib.a
    public void b() {
        if (!p171kb.a.Disposed.equals(E())) {
            D().unregisterReceiver(this.f39149l);
        }
        super.b();
    }

    @Override // p141ib.d, p141ib.a
    public boolean c(String str) {
        return super.c(str);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> d(Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return M(p079eb.b.CREATE_ACCOUNT, true, activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> e(Activity activity, String str, String str2, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        return t(new j(D(), t0(), accountManagerCallback, r(handler), this.f39151n, str, str2));
    }

    @Override // p141ib.d, p141ib.a
    public String f() {
        return super.f();
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> g(String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        return t(new l(D(), t0(), accountManagerCallback, r(handler), this.f39151n, new Jb.b(str, str2, str4, str3), str5, bundle, str, str3, str2, str4));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> h(p079eb.q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        return t(new m(D(), t0(), accountManagerCallback, r(handler), this.f39151n, new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> j(Activity activity, String str, String str2, String str3, String str4, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler, boolean z10) {
        L();
        return t(new f(D(), t0(), accountManagerCallback, r(handler), this.f39151n, new Jb.b(str, null, str3, str2), str4, bundle, str, str3, str2, z10, activity));
    }

    @Override // p141ib.a
    public p k() {
        return p.SSO_SERVICE;
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> l(boolean z10, Activity activity, String str, String str2, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        return t(new k(D(), t0(), accountManagerCallback, r(handler), this.f39151n, str, str2, z10, activity));
    }

    @Override // p141ib.a
    public AccountManagerFuture<JSONObject> m(p079eb.q qVar, String str, String str2, String str3, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        return t(new b(D(), t0(), accountManagerCallback, r(handler), this.f39151n, new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Boolean> n(p079eb.q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        L();
        String strF = f();
        return t(new C0446a(D(), t0(), accountManagerCallback, r(handler), this.f39151n, new Jb.b(str, "_", "_", str2), str3, qVar, strF, str, str2));
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> o(boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return M(p079eb.b.SIGN_IN, z10, activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    @Override // p141ib.d, p141ib.a
    public boolean p(boolean z10, boolean z11) {
        return super.p(z10, z11);
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> q(String str, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        return t(new h(D(), t0(), accountManagerCallback, r(handler), this.f39151n, str));
    }

    protected Intent t0() {
        this.f39150m.putExtra("FeF", A());
        this.f39150m.putExtra("DaR", z());
        return this.f39150m;
    }

    @Override // p141ib.d
    public boolean z() {
        return super.z();
    }

    @Override // p141ib.a
    public AccountManagerFuture<Bundle> f(AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        L();
        return t(new g(D(), t0(), accountManagerCallback, r(handler), this.f39151n));
    }

    /* JADX INFO: renamed from: lb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class C0446a extends p186lb.b<Boolean> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Jb.b f39152h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39153i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p079eb.q f39154j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39155k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39156l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f39157m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0446a(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Jb.b bVar, String str, p079eb.q qVar, String str2, String str3, String str4) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39152h = bVar;
            this.f39153i = str;
            this.f39154j = qVar;
            this.f39155k = str2;
            this.f39156l = str3;
            this.f39157m = str4;
        }

        private Boolean y() {
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            Bundle bundleE = u().e(bundle);
            try {
                g(bundleE);
                return Boolean.valueOf(bundleE.getString("T8a") != null);
            } catch (Exception e10) {
                o.g("SsoSvc", "isExistToken.onExecuteIsExistSsoToken", e10);
                return Boolean.FALSE;
            }
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f39152h.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39153i)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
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
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) throws Kb.d {
            p079eb.q qVar = p079eb.q.REFRESH_TOKEN;
            p079eb.q qVar2 = this.f39154j;
            if (qVar != qVar2) {
                return p079eb.q.SSO_TOKEN == qVar2 ? y() : Boolean.FALSE;
            }
            String strD = a.this.I().d(this.f39155k, a.this.B(), this.f39156l, this.f39157m, this.f39153i);
            if (TextUtils.isEmpty(strD)) {
                throw new Kb.d(-2146435071);
            }
            o.o("SsoSvc", "refreshToken is exist. %s", strD);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class b extends p186lb.b<JSONObject> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Jb.b f39159h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39160i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p079eb.q f39161j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39162k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39163l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f39164m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Jb.b bVar, String str, p079eb.q qVar, String str2, String str3, String str4) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39159h = bVar;
            this.f39160i = str;
            this.f39161j = qVar;
            this.f39162k = str2;
            this.f39163l = str3;
            this.f39164m = str4;
        }

        private JSONObject y() {
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            Bundle bundleE = u().e(bundle);
            try {
                g(bundleE);
                return q.g(bundleE.getString("T8a"), bundleE.getString("DaR"));
            } catch (Exception e10) {
                o.g("SsoSvc", "getToken.onExecuteGetSsoToken", e10);
                return null;
            }
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f39159h.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39160i)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public JSONObject c(p201mb.b bVar, Exception exc) throws Exception {
            if (l() && !(exc instanceof Kb.b)) {
                throw exc;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public JSONObject i(p201mb.b bVar) throws Kb.d {
            p079eb.q qVar = p079eb.q.REFRESH_TOKEN;
            p079eb.q qVar2 = this.f39161j;
            if (qVar != qVar2) {
                if (p079eb.q.SSO_TOKEN == qVar2) {
                    return y();
                }
                return null;
            }
            String strD = a.this.I().d(this.f39162k, a.this.B(), this.f39163l, this.f39164m, this.f39160i);
            if (TextUtils.isEmpty(strD)) {
                throw new Kb.d(-2146435071);
            }
            o.o("SsoSvc", "refreshToken is exist. %s", strD);
            return q.f(strD);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public JSONObject d(p201mb.b bVar, JSONObject jSONObject) {
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class c extends p186lb.b<Boolean> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Intent f39166h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Intent intent2) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39166h = intent2;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) {
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalSelectorException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            if (bool.booleanValue()) {
                String strB = a.this.B();
                a.this.y(null);
                a.this.I().e();
                Bundle bundle = new Bundle();
                bundle.putBoolean("qOm", true);
                Bundle bundle2 = new Bundle();
                bundle2.putString("pl1", strB);
                bundle.putBundle("D7o", bundle2);
                bVar.b(p171kb.a.SignedOut, bundle);
            }
            return bool;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:14:0x005e  */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) {
            boolean zEquals;
            if (p171kb.a.SignedIn.equals(bVar.a())) {
                String action = this.f39166h.getAction();
                if ("com.sony.snei.np.android.sso.service.action.ACCOUNT_REMOVED".equals(action) || "com.sony.snei.np.android.sso.service.action.ACCOUNT_ADDED".equals(action) || "com.sony.snei.np.android.sso.service.action.ACCOUNT_CHANGED".equals(action)) {
                    try {
                        String strF = a.this.f();
                        Bundle bundle = new Bundle();
                        bundle.putString("Pdw", strF);
                        Bundle bundleC = u().c(bundle);
                        g(bundleC);
                        String string = bundleC.getString("authtoken");
                        zEquals = true;
                        if (!TextUtils.isEmpty(string)) {
                            zEquals = true ^ string.equals(a.this.B());
                        }
                    } catch (Kb.d | p095fb.a unused) {
                        zEquals = false;
                    }
                } else {
                    zEquals = false;
                }
            } else {
                zEquals = false;
            }
            return Boolean.valueOf(zEquals);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Boolean c(p201mb.b bVar, Exception exc) throws Exception {
            throw exc;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class g extends p186lb.b<Bundle> {
        g(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar) {
            super(context, intent, accountManagerCallback, handler, aVar);
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws Kb.d {
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            Bundle bundleE = u().e(bundle);
            String string = bundleE.getString("T8a");
            String string2 = bundleE.getString("DaR");
            if (TextUtils.isEmpty(string)) {
                throw new Kb.d(-2146435071);
            }
            String str = "npsso=" + string;
            if (!TextUtils.isEmpty(string2)) {
                str = str + "; dars=" + string2;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("Z3v", 2);
            bundle2.putString("Pdw", strF);
            bundle2.putString("5Kv", str);
            Bundle bundleK = u().k(bundle2);
            long j10 = bundleK.getLong("l3g", -1L);
            if (!bundleK.containsKey("l3g") || j10 < 0) {
                bundleK.putLong("K8h", 0L);
            } else {
                bundleK.putLong("K8h", Math.max(0L, j10 - System.currentTimeMillis()));
            }
            return bundleK;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return bundle;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class j extends p186lb.b<Boolean> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f39195h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39196i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, String str, String str2) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39195h = str;
            this.f39196i = str2;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException();
            }
            if (TextUtils.isEmpty(this.f39195h) || TextUtils.isEmpty(this.f39196i)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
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
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) {
            p276rb.a aVarT = t();
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            bundle.putString("lFo", this.f39195h);
            bundle.putString("nzD", this.f39196i);
            aVarT.n();
            aVarT.v();
            Bundle bundleM = u().m(bundle);
            if (Lb.k.l(bundleM)) {
                a.this.y(null);
                a.this.I().e();
                a.this.J().d(strF);
                bVar.b(p171kb.a.SignedOut, null);
            }
            aVarT.s(bundleM);
            return Boolean.valueOf(bundleM.getBoolean("booleanResult"));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class k extends p186lb.b<Bundle> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f39198h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39199i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f39200j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Activity f39201k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, String str, String str2, boolean z10, Activity activity) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39198h = str;
            this.f39199i = str2;
            this.f39200j = z10;
            this.f39201k = activity;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException();
            }
            if (TextUtils.isEmpty(this.f39198h) || TextUtils.isEmpty(this.f39199i)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Bundle c(p201mb.b bVar, Exception exc) {
            return p291sb.e.h(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle i(p201mb.b bVar) throws OperationCanceledException, IOException, AuthenticatorException {
            p276rb.a aVarT = t();
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            bundle.putString("lFo", this.f39198h);
            bundle.putString("nzD", this.f39199i);
            bundle.putBoolean("yxT", this.f39200j);
            aVarT.n();
            aVarT.v();
            Bundle bundleM = u().m(bundle);
            if (Lb.k.l(bundleM) || this.f39200j) {
                a.this.y(null);
                a.this.I().e();
                a.this.J().d(strF);
                bVar.b(p171kb.a.SignedOut, null);
            }
            aVarT.s(bundleM);
            try {
                g(bundleM);
                return bundleM;
            } catch (p095fb.a e10) {
                return a(e10, this.f39201k);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Bundle d(p201mb.b bVar, Bundle bundle) {
            return bundle;
        }
    }

    /* JADX INFO: compiled from: SsoServiceClientDelegate.java */
    class m extends p186lb.b<Boolean> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Jb.b f39211h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f39212i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p079eb.q f39213j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f39214k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f39215l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f39216m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, Intent intent, AccountManagerCallback accountManagerCallback, Handler handler, p276rb.a aVar, Jb.b bVar, String str, p079eb.q qVar, String str2, String str3, String str4) {
            super(context, intent, accountManagerCallback, handler, aVar);
            this.f39211h = bVar;
            this.f39212i = str;
            this.f39213j = qVar;
            this.f39214k = str2;
            this.f39215l = str3;
            this.f39216m = str4;
        }

        private Boolean y() {
            String strF = a.this.f();
            Bundle bundle = new Bundle();
            bundle.putInt("Z3v", 2);
            bundle.putString("Pdw", strF);
            Bundle bundleF = u().f(bundle);
            try {
                g(bundleF);
                return Boolean.valueOf(bundleF.getBoolean("booleanResult"));
            } catch (Exception e10) {
                o.g("SsoSvc", "deleteToken.onExecuteDeleteSsoToken", e10);
                return Boolean.FALSE;
            }
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) throws Kb.d {
            p291sb.b.a().c();
            int i10 = d.f39168a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
            if (!this.f39211h.f()) {
                throw new IllegalArgumentException();
            }
            if (TextUtils.isEmpty(this.f39212i)) {
                throw new IllegalArgumentException();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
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
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Boolean i(p201mb.b bVar) throws Kb.d {
            p079eb.q qVar = p079eb.q.REFRESH_TOKEN;
            p079eb.q qVar2 = this.f39213j;
            if (qVar != qVar2) {
                return p079eb.q.SSO_TOKEN == qVar2 ? y() : Boolean.FALSE;
            }
            a.this.I().e();
            if (!TextUtils.isEmpty(a.this.I().d(this.f39214k, a.this.B(), this.f39215l, this.f39216m, this.f39212i))) {
                throw new Kb.d(-2146435071);
            }
            o.o("SsoSvc", "refreshToken is deleted.", new Object[0]);
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Boolean d(p201mb.b bVar, Boolean bool) {
            return bool;
        }
    }
}
