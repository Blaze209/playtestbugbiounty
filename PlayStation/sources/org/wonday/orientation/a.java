package org.wonday.orientation;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: OrientationActivityLifecycle.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static AtomicInteger f42161u = new AtomicInteger(0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static a f42162v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f42163q;

    private a() {
    }

    public static a a() {
        if (f42162v == null) {
            f42162v = new a();
        }
        return f42162v;
    }

    public void b(b bVar) {
        this.f42163q = bVar;
        if (f42161u.get() == 1) {
            this.f42163q.start();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Log.d("OrientationModule", "onActivityCreated");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        b bVar;
        Log.d("OrientationModule", "onActivityDestroyed");
        if (f42161u.get() != 0 || (bVar = this.f42163q) == null) {
            return;
        }
        bVar.release();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Log.d("OrientationModule", "onActivityPaused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Log.d("OrientationModule", "onActivityResumed");
        if (f42161u.incrementAndGet() != 1 || this.f42163q == null) {
            return;
        }
        Log.d("OrientationModule", "Start orientation");
        this.f42163q.start();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Log.d("OrientationModule", "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Log.d("OrientationModule", "onActivityStarted");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        b bVar;
        Log.d("OrientationModule", "onActivityStopped");
        if (f42161u.decrementAndGet() != 0 || (bVar = this.f42163q) == null) {
            return;
        }
        bVar.stop();
    }
}
