package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class<?> f15918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f15919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f15920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f15921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f15922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f15923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f15924g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C0198d f15925q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Object f15926u;

        a(C0198d c0198d, Object obj) {
            this.f15925q = c0198d;
            this.f15926u = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15925q.f15931q = this.f15926u;
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Application f15927q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ C0198d f15928u;

        b(Application application, C0198d c0198d) {
            this.f15927q = application;
            this.f15928u = c0198d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15927q.unregisterActivityLifecycleCallbacks(this.f15928u);
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f15929q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Object f15930u;

        c(Object obj, Object obj2) {
            this.f15929q = obj;
            this.f15930u = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f15921d;
                if (method != null) {
                    method.invoke(this.f15929q, this.f15930u, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f15922e.invoke(this.f15929q, this.f15930u, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    static {
        Class<?> clsA = a();
        f15918a = clsA;
        f15919b = b();
        f15920c = f();
        f15921d = d(clsA);
        f15922e = c(clsA);
        f15923f = e(clsA);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f15920c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f15924g.postAtFrontOfQueue(new c(f15919b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f15923f == null) {
            return false;
        }
        if (f15922e == null && f15921d == null) {
            return false;
        }
        try {
            Object obj2 = f15920c.get(activity);
            if (obj2 == null || (obj = f15919b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0198d c0198d = new C0198d(activity);
            application.registerActivityLifecycleCallbacks(c0198d);
            f15924g.post(new a(c0198d, obj2));
            try {
                if (g()) {
                    Method method = f15923f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f15924g.post(new b(application, c0198d));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityRecreator.java */
    private static final class C0198d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f15931q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Activity f15932u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f15933v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f15934w = false;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f15935x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f15936y = false;

        C0198d(Activity activity) {
            this.f15932u = activity;
            this.f15933v = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f15932u == activity) {
                this.f15932u = null;
                this.f15935x = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f15935x || this.f15936y || this.f15934w || !d.h(this.f15931q, this.f15933v, activity)) {
                return;
            }
            this.f15936y = true;
            this.f15931q = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f15932u == activity) {
                this.f15934w = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
