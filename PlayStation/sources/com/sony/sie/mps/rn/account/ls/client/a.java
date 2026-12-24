package com.sony.sie.mps.rn.account.ls.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: SsoClientStateManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f29986c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<InterfaceC0363a> f29988a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f29985b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f29987d = new Object();

    /* JADX INFO: renamed from: com.sony.sie.mps.rn.account.ls.client.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoClientStateManager.java */
    public interface InterfaceC0363a {
        void a(int i10, boolean z10);
    }

    private int b(Context context) {
        return d(context).getInt("account_change_event_by_external_app", 0);
    }

    public static a c() {
        return f29985b;
    }

    private static SharedPreferences d(Context context) {
        synchronized (f29987d) {
            try {
                if (!TextUtils.isEmpty(f29986c)) {
                    return context.getSharedPreferences(f29986c, 0);
                }
                if (context instanceof Activity) {
                    f29986c = "";
                    return ((Activity) context).getPreferences(0);
                }
                String str = context.getPackageName() + "_preferences";
                f29986c = str;
                return context.getSharedPreferences(str, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean f(Context context, int i10) {
        return i10 == context.getApplicationInfo().uid;
    }

    private void g(Context context, int i10) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putInt("account_change_event_by_external_app", i10);
        editorEdit.commit();
    }

    public void a(Context context) {
        g(context, 0);
    }

    void e(Context context, Intent intent) {
        int i10 = 2;
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "com.sony.snei.np.android.sso.service.action.ACCOUNT_ADDED":
                i10 = 1;
                break;
            case "com.sony.snei.np.android.sso.service.action.ACCOUNT_CHANGED":
                break;
            case "com.sony.snei.np.android.sso.service.action.ACCOUNT_REMOVED":
                i10 = 3;
                break;
            default:
                return;
        }
        boolean zF = f(context, intent.getExtras().getInt("callerUid"));
        if (zF) {
            a(context);
        } else {
            g(context, i10);
        }
        Iterator<InterfaceC0363a> it = this.f29988a.iterator();
        while (it.hasNext()) {
            it.next().a(i10, zF);
        }
    }

    public int h(Context context) {
        int iB = b(context);
        if (iB == 1 || iB == 2) {
            return 1;
        }
        return iB != 3 ? 0 : 2;
    }
}
