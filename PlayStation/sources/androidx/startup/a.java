package androidx.startup;

import A2.b;
import A2.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AppInitializer.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f20765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f20766e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f20769c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<Class<? extends A2.a<?>>> f20768b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<Class<?>, Object> f20767a = new HashMap();

    a(Context context) {
        this.f20769c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends A2.a<?>> cls, Set<Class<?>> set) {
        T t10;
        if (C2.a.h()) {
            try {
                C2.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                C2.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f20767a.containsKey(cls)) {
            t10 = (T) this.f20767a.get(cls);
        } else {
            set.add(cls);
            try {
                A2.a<?> aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends A2.a<?>>> listB = aVarNewInstance.b();
                if (!listB.isEmpty()) {
                    for (Class<? extends A2.a<?>> cls2 : listB) {
                        if (!this.f20767a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t10 = (T) aVarNewInstance.a(this.f20769c);
                set.remove(cls);
                this.f20767a.put(cls, t10);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        C2.a.f();
        return t10;
    }

    public static a e(Context context) {
        if (f20765d == null) {
            synchronized (f20766e) {
                try {
                    if (f20765d == null) {
                        f20765d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20765d;
    }

    void a() {
        try {
            try {
                C2.a.c("Startup");
                b(this.f20769c.getPackageManager().getProviderInfo(new ComponentName(this.f20769c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                C2.a.f();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f20769c.getString(b.f455a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (A2.a.class.isAssignableFrom(cls)) {
                            this.f20768b.add((Class<? extends A2.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends A2.a<?>>> it = this.f20768b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    <T> T c(Class<? extends A2.a<?>> cls) {
        T t10;
        synchronized (f20766e) {
            try {
                t10 = (T) this.f20767a.get(cls);
                if (t10 == null) {
                    t10 = (T) d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    public <T> T f(Class<? extends A2.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends A2.a<?>> cls) {
        return this.f20768b.contains(cls);
    }
}
