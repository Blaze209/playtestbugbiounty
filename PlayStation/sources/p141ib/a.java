package p141ib;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import org.json.JSONObject;
import p079eb.p;
import p079eb.q;

/* JADX INFO: compiled from: AccountManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a {
    Integer a();

    void b();

    boolean c(String str);

    AccountManagerFuture<Bundle> d(Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);

    AccountManagerFuture<Boolean> e(Activity activity, String str, String str2, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler);

    AccountManagerFuture<Bundle> f(AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);

    String f();

    AccountManagerFuture<Bundle> g(String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);

    AccountManagerFuture<Boolean> h(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler);

    String i();

    AccountManagerFuture<Bundle> j(Activity activity, String str, String str2, String str3, String str4, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler, boolean z10);

    p k();

    AccountManagerFuture<Bundle> l(boolean z10, Activity activity, String str, String str2, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);

    AccountManagerFuture<JSONObject> m(q qVar, String str, String str2, String str3, AccountManagerCallback<JSONObject> accountManagerCallback, Handler handler);

    AccountManagerFuture<Boolean> n(q qVar, String str, String str2, String str3, AccountManagerCallback<Boolean> accountManagerCallback, Handler handler);

    AccountManagerFuture<Bundle> o(boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);

    boolean p(boolean z10, boolean z11);

    AccountManagerFuture<Bundle> q(String str, AccountManagerCallback<Bundle> accountManagerCallback, Handler handler);
}
