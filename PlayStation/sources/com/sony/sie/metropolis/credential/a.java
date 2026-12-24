package com.sony.sie.metropolis.credential;

import android.content.Context;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f29964d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f29965a = "client_info";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29966b = "client_info_auth_test";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29967c = "MET_AUTH_TEST";

    public static a b() {
        if (f29964d == null) {
            f29964d = new a();
        }
        return f29964d;
    }

    private String c(Context context, String str) {
        String str2 = d(context) + "." + str;
        Ua.b.c().d(context);
        return Ua.b.c().a(str2);
    }

    private String d(Context context) {
        return this.f29967c.equals(com.playstation.persistent.a.e(context).f("clientName")) ? this.f29966b : this.f29965a;
    }

    public String a(Context context, String str) {
        String strC;
        if (context == null || (strC = c(context, str)) == null) {
            return null;
        }
        return strC;
    }
}
