package com.google.android.gms.auth.api.signin.internal;

import M7.C0860j;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f26453c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f26454d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f26455a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f26456b;

    c(Context context) {
        this.f26456b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static c b(Context context) {
        C0860j.l(context);
        f26453c.lock();
        try {
            if (f26454d == null) {
                f26454d = new c(context.getApplicationContext());
            }
            return f26454d;
        } finally {
            f26453c.unlock();
        }
    }

    private static final String i(String str, String str2) {
        return str + ":" + str2;
    }

    public void a() {
        this.f26455a.lock();
        try {
            this.f26456b.edit().clear().apply();
        } finally {
            this.f26455a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strG2) || (strG = g(i("googleSignInAccount", strG2))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.B(strG);
        } catch (JSONException unused) {
            return null;
        }
    }

    public GoogleSignInOptions d() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strG2) || (strG = g(i("googleSignInOptions", strG2))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.z(strG);
        } catch (JSONException unused) {
            return null;
        }
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        C0860j.l(googleSignInAccount);
        C0860j.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.C());
        C0860j.l(googleSignInAccount);
        C0860j.l(googleSignInOptions);
        String strC = googleSignInAccount.C();
        h(i("googleSignInAccount", strC), googleSignInAccount.D());
        h(i("googleSignInOptions", strC), googleSignInOptions.D());
    }

    protected final String g(String str) {
        this.f26455a.lock();
        try {
            return this.f26456b.getString(str, null);
        } finally {
            this.f26455a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.f26455a.lock();
        try {
            this.f26456b.edit().putString(str, str2).apply();
        } finally {
            this.f26455a.unlock();
        }
    }
}
