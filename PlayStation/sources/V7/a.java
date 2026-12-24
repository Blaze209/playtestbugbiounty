package V7;

import T7.l;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f9823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f9824b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f9823a;
        if (context2 != null && (bool = f9824b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f9824b = null;
        if (l.h()) {
            f9824b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f9824b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f9824b = Boolean.FALSE;
            }
        }
        f9823a = applicationContext;
        return f9824b.booleanValue();
    }
}
