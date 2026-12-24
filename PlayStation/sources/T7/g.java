package T7;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f8564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f8565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f8566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f8567d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f8567d == null) {
            boolean z10 = false;
            if (l.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f8567d = Boolean.valueOf(z10);
        }
        return f8567d.booleanValue();
    }

    public static boolean b() {
        int i10 = com.google.android.gms.common.g.f26716a;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean c(Context context) {
        return g(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean d(Context context) {
        if (c(context) && !l.g()) {
            return true;
        }
        if (e(context)) {
            return !l.h() || l.k();
        }
        return false;
    }

    @TargetApi(21)
    public static boolean e(Context context) {
        if (f8565b == null) {
            boolean z10 = false;
            if (l.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z10 = true;
            }
            f8565b = Boolean.valueOf(z10);
        }
        return f8565b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f8566c == null) {
            boolean z10 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z10 = false;
            }
            f8566c = Boolean.valueOf(z10);
        }
        return f8566c.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean g(PackageManager packageManager) {
        if (f8564a == null) {
            boolean z10 = false;
            if (l.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z10 = true;
            }
            f8564a = Boolean.valueOf(z10);
        }
        return f8564a.booleanValue();
    }
}
