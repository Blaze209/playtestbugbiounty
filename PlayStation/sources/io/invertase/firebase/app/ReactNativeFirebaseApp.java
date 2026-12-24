package io.invertase.firebase.app;

import Y8.e;
import Y8.l;
import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ReactNativeFirebaseApp {
    private static Context applicationContext;

    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void initializeSecondaryApp(String str) {
        e.v(applicationContext, l.a(applicationContext), str);
    }

    public static void setApplicationContext(Context context) {
        Log.d("ReactNativeFirebaseApp", "received application context.");
        applicationContext = context;
    }

    public static void initializeSecondaryApp(String str, Context context) {
        e.v(context, l.a(context), str);
    }
}
