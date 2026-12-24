package com.sayem.keepawake;

import android.app.Activity;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: KCKeepAwakeImpl.java */
/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ReactApplicationContext f29929a;

    /* JADX INFO: renamed from: com.sayem.keepawake.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCKeepAwakeImpl.java */
    class RunnableC0362a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f29930q;

        RunnableC0362a(Activity activity) {
            this.f29930q = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29930q.getWindow().addFlags(128);
        }
    }

    /* JADX INFO: compiled from: KCKeepAwakeImpl.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f29932q;

        b(Activity activity) {
            this.f29932q = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29932q.getWindow().clearFlags(128);
        }
    }

    public a(ReactApplicationContext reactApplicationContext) {
        f29929a = reactApplicationContext;
    }

    public void a() {
        Activity currentActivity = f29929a.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new RunnableC0362a(currentActivity));
        }
    }

    public void b() {
        Activity currentActivity = f29929a.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new b(currentActivity));
        }
    }
}
