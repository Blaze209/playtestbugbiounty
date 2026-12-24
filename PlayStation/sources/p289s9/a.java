package p289s9;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.content.b;
import p154j9.c;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f46202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f46203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f46204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46205d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f46202a = contextA;
        this.f46203b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f46204c = cVar;
        this.f46205d = c();
    }

    private static Context a(Context context) {
        return b.b(context);
    }

    private boolean c() {
        return this.f46203b.contains("firebase_data_collection_default_enabled") ? this.f46203b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f46202a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f46202a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void f(boolean z10) {
        if (this.f46205d != z10) {
            this.f46205d = z10;
            this.f46204c.b(new p154j9.a<>(Y8.b.class, new Y8.b(z10)));
        }
    }

    public synchronized boolean b() {
        return this.f46205d;
    }

    public synchronized void e(Boolean bool) {
        try {
            if (bool == null) {
                this.f46203b.edit().remove("firebase_data_collection_default_enabled").apply();
                f(d());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.f46203b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                f(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
