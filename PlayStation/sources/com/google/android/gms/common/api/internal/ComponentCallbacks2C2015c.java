package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentCallbacks2C2015c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ComponentCallbacks2C2015c f26587x = new ComponentCallbacks2C2015c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f26588q = new AtomicBoolean();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicBoolean f26589u = new AtomicBoolean();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ArrayList f26590v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f26591w = false;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface a {
        void a(boolean z10);
    }

    private ComponentCallbacks2C2015c() {
    }

    public static ComponentCallbacks2C2015c b() {
        return f26587x;
    }

    public static void c(Application application) {
        ComponentCallbacks2C2015c componentCallbacks2C2015c = f26587x;
        synchronized (componentCallbacks2C2015c) {
            try {
                if (!componentCallbacks2C2015c.f26591w) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C2015c);
                    application.registerComponentCallbacks(componentCallbacks2C2015c);
                    componentCallbacks2C2015c.f26591w = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z10) {
        synchronized (f26587x) {
            try {
                Iterator it = this.f26590v.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (f26587x) {
            this.f26590v.add(aVar);
        }
    }

    public boolean d() {
        return this.f26588q.get();
    }

    @TargetApi(16)
    public boolean e(boolean z10) {
        if (!this.f26589u.get()) {
            if (!T7.l.b()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f26589u.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f26588q.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f26589u;
        boolean zCompareAndSet = this.f26588q.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f26589u;
        boolean zCompareAndSet = this.f26588q.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f26588q.compareAndSet(false, true)) {
            this.f26589u.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
