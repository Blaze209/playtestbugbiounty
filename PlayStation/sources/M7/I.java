package M7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f5913a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f5915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f5916d;

    public static int a(Context context) {
        b(context);
        return f5916d;
    }

    private static void b(Context context) {
        synchronized (f5913a) {
            try {
                if (f5914b) {
                    return;
                }
                f5914b = true;
                try {
                    Bundle bundle = V7.c.a(context).b(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f5915c = bundle.getString("com.google.app.id");
                    f5916d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
