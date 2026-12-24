package p079eb;

import Ob.o;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p141ib.i;
import p246pb.d;
import p291sb.b;

/* JADX INFO: compiled from: SsoClientManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, q> f32053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ boolean f32054c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p141ib.a f32055a;

    /* JADX INFO: compiled from: SsoClientManager.java */
    public enum a {
        ACCOUNT_SIGNED_OUT,
        INSTANCE_INVALIDATED
    }

    static {
        HashMap map = new HashMap();
        map.put("refresh_token", q.REFRESH_TOKEN);
        map.put("sso_token", q.SSO_TOKEN);
        f32053b = Collections.unmodifiableMap(map);
    }

    private m(Context context, p141ib.a aVar) {
        if (!f32054c && context == null) {
            throw new AssertionError();
        }
        this.f32055a = aVar;
    }

    private q a(String str) {
        return f32053b.getOrDefault(str, q._INTERNAL_INVALID_TOKEN);
    }

    private p141ib.a b() {
        return this.f32055a;
    }

    public static boolean d(Context context) {
        return d.f(context);
    }

    public static m i(Context context, List<o> list, j jVar, Handler handler) {
        o.o(m.class.getSimpleName(), "buildType=%d, defaultNpenv=%s", 1, "e1-np");
        b.b(context);
        return new m(context, new p141ib.b().a(context, new i(jVar, handler), list));
    }

    public static Set<String> m(Context context, List<o> list, boolean z10) {
        return p141ib.b.c(context, list, z10);
    }

    public static void w(Fb.a aVar) {
        o.n(aVar);
    }

    public AccountManagerFuture<Bundle> A(boolean z10, Activity activity, String str, String str2, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return b().l(z10, activity, str, str2, accountManagerCallback, handler);
    }

    public AccountManagerFuture<Bundle> c(Activity activity, String str, String str2, String str3, String str4, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) throws h {
        try {
            return b().j(activity, str, str2, str3, str4, bundle, accountManagerCallback, handler, false);
        } catch (UnsupportedOperationException unused) {
            throw new h();
        }
    }

    public AccountManagerFuture<Bundle> e(Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return b().d(activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    public AccountManagerFuture<Boolean> f(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        return b().h(qVar, str, str2, str3, accountManagerCallback, handler);
    }

    @Deprecated
    public AccountManagerFuture<Boolean> g(String str, String str2, String str3, String str4, String str5, String str6, Bundle bundle, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        return f(a(str), str2, str4, str6, accountManagerCallback, handler);
    }

    public void h() {
        b().b();
    }

    public AccountManagerFuture<Bundle> j(String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return b().g(str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    public String k() {
        return b().i();
    }

    public String l() {
        return b().f();
    }

    public AccountManagerFuture<Bundle> n(AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) throws h {
        try {
            return b().f(accountManagerCallback, handler);
        } catch (UnsupportedOperationException unused) {
            throw new h();
        }
    }

    public Integer o() {
        return b().a();
    }

    public p p() {
        return b().k();
    }

    public AccountManagerFuture<JSONObject> q(q qVar, String str, String str2, String str3, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler) {
        return b().m(qVar, str, str2, str3, accountManagerCallback, handler);
    }

    @Deprecated
    public AccountManagerFuture<JSONObject> r(q qVar, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler) {
        return q(qVar, str, str3, str5, accountManagerCallback, handler);
    }

    public AccountManagerFuture<Boolean> s(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        return b().n(qVar, str, str2, str3, accountManagerCallback, handler);
    }

    @Deprecated
    public AccountManagerFuture<Boolean> t(String str, String str2, String str3, String str4, String str5, String str6, Bundle bundle, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        return s(a(str), str2, str4, str6, accountManagerCallback, handler);
    }

    public boolean u(String str) {
        return b().c(str);
    }

    public boolean v(boolean z10, boolean z11) {
        return b().p(z10, z11);
    }

    public AccountManagerFuture<Bundle> x(String str, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) throws h {
        try {
            return b().q(str, accountManagerCallback, handler);
        } catch (UnsupportedOperationException unused) {
            throw new h();
        }
    }

    public AccountManagerFuture<Bundle> y(boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler) {
        return b().o(z10, activity, str, str2, str3, str4, str5, bundle, accountManagerCallback, handler);
    }

    public AccountManagerFuture<Boolean> z(Activity activity, String str, String str2, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler) {
        return b().e(activity, str, str2, accountManagerCallback, handler);
    }
}
