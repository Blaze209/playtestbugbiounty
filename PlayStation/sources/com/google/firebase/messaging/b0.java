package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: classes2.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f28769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28771c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f28773e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque<String> f28772d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28774f = false;

    private b0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f28769a = sharedPreferences;
        this.f28770b = str;
        this.f28771c = str2;
        this.f28773e = executor;
    }

    private boolean c(boolean z10) {
        if (z10 && !this.f28774f) {
            j();
        }
        return z10;
    }

    static b0 d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        b0 b0Var = new b0(sharedPreferences, str, str2, executor);
        b0Var.e();
        return b0Var;
    }

    private void e() {
        synchronized (this.f28772d) {
            try {
                this.f28772d.clear();
                String string = this.f28769a.getString(this.f28770b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f28771c)) {
                    String[] strArrSplit = string.split(this.f28771c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f28772d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f28772d) {
            this.f28769a.edit().putString(this.f28770b, h()).commit();
        }
    }

    private void j() {
        this.f28773e.execute(new Runnable() { // from class: com.google.firebase.messaging.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f28766q.i();
            }
        });
    }

    public boolean b(String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f28771c)) {
            return false;
        }
        synchronized (this.f28772d) {
            zC = c(this.f28772d.add(str));
        }
        return zC;
    }

    public String f() {
        String strPeek;
        synchronized (this.f28772d) {
            strPeek = this.f28772d.peek();
        }
        return strPeek;
    }

    public boolean g(Object obj) {
        boolean zC;
        synchronized (this.f28772d) {
            zC = c(this.f28772d.remove(obj));
        }
        return zC;
    }

    public String h() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f28772d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f28771c);
        }
        return sb2.toString();
    }
}
