package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import p213n8.InterfaceC3018h;

/* JADX INFO: compiled from: ProxyNotificationPreferences.java */
/* JADX INFO: loaded from: classes2.dex */
final class T {
    private static SharedPreferences b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }

    static void f(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    static void g(final Context context, F f10, final boolean z10) {
        if (T7.l.j() && !d(b(context), z10)) {
            f10.l(z10).f(new p267r2.b(), new InterfaceC3018h() { // from class: com.google.firebase.messaging.S
                @Override // p213n8.InterfaceC3018h
                public final void onSuccess(Object obj) {
                    T.h(context, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void h(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }
}
