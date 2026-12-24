package p291sb;

import Ob.o;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ManifestActivityResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46228a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<Class<? extends Activity>> f46229b;

    public c(Context context) {
        d(context);
    }

    private static Class<? extends Activity> b(ClassLoader classLoader, ActivityInfo activityInfo) {
        try {
            Class<?> clsLoadClass = classLoader.loadClass(activityInfo.name);
            if (Activity.class.isAssignableFrom(clsLoadClass)) {
                return clsLoadClass.asSubclass(Activity.class);
            }
            return null;
        } catch (ClassNotFoundException e10) {
            o.o(f46228a, "Activity not found. %s", e10.getMessage());
            return null;
        }
    }

    private static void d(Context context) {
        if (f46229b == null) {
            f46229b = e(context);
        }
    }

    private static List<Class<? extends Activity>> e(Context context) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        ClassLoader classLoader = context.getClassLoader();
        String packageName = context.getPackageName();
        o.o(f46228a, "packageName=%s", packageName);
        try {
            for (ActivityInfo activityInfo : packageManager.getPackageInfo(packageName, 1).activities) {
                Class<? extends Activity> clsB = b(classLoader, activityInfo);
                if (clsB != null) {
                    arrayList.add(clsB);
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            o.i(f46228a, "PackageInfo not found. %s", e10.getMessage());
        }
        return arrayList;
    }

    public Class<? extends Activity> a(Class<? extends Activity> cls) {
        for (Class<? extends Activity> cls2 : f46229b) {
            if (cls.isAssignableFrom(cls2)) {
                return cls2;
            }
        }
        return null;
    }

    public Map<Class<? extends Activity>, Class<? extends Activity>> c(Collection<Class<? extends Activity>> collection) {
        HashMap map = new HashMap();
        for (Class<? extends Activity> cls : collection) {
            map.put(cls, a(cls));
        }
        return map;
    }
}
