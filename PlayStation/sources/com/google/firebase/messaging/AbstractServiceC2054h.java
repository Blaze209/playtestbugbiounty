package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;
import p213n8.InterfaceC3016f;

/* JADX INFO: renamed from: com.google.firebase.messaging.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnhancedIntentService.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class AbstractServiceC2054h extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    private int lastStartId;
    final ExecutorService executor = C2060n.d();
    private final Object lock = new Object();
    private int runningTasks = 0;

    /* JADX INFO: renamed from: com.google.firebase.messaging.h$a */
    /* JADX INFO: compiled from: EnhancedIntentService.java */
    class a implements WithinAppServiceBinder.a {
        a() {
        }

        @Override // com.google.firebase.messaging.WithinAppServiceBinder.a
        public AbstractC3022l<Void> a(Intent intent) {
            return AbstractServiceC2054h.this.processIntent(intent);
        }
    }

    private void finishTask(Intent intent) {
        if (intent != null) {
            k0.c(intent);
        }
        synchronized (this.lock) {
            try {
                int i10 = this.runningTasks - 1;
                this.runningTasks = i10;
                if (i10 == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartCommand$1(Intent intent, AbstractC3022l abstractC3022l) {
        finishTask(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processIntent$0(Intent intent, C3023m c3023m) {
        try {
            handleIntent(intent);
        } finally {
            c3023m.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC3022l<Void> processIntent(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return C3025o.f(null);
        }
        final C3023m c3023m = new C3023m();
        this.executor.execute(new Runnable() { // from class: com.google.firebase.messaging.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f28803q.lambda$processIntent$0(intent, c3023m);
            }
        });
        return c3023m.a();
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Service received bind request");
            }
            if (this.binder == null) {
                this.binder = new WithinAppServiceBinder(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, int i11) {
        synchronized (this.lock) {
            this.lastStartId = i11;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            finishTask(intent);
            return 2;
        }
        AbstractC3022l<Void> abstractC3022lProcessIntent = processIntent(startCommandIntent);
        if (abstractC3022lProcessIntent.n()) {
            finishTask(intent);
            return 2;
        }
        abstractC3022lProcessIntent.b(new p267r2.b(), new InterfaceC3016f() { // from class: com.google.firebase.messaging.f
            @Override // p213n8.InterfaceC3016f
            public final void a(AbstractC3022l abstractC3022l) {
                this.f28797a.lambda$onStartCommand$1(intent, abstractC3022l);
            }
        });
        return 3;
    }

    boolean stopSelfResultHook(int i10) {
        return stopSelfResult(i10);
    }

    protected Intent getStartCommandIntent(Intent intent) {
        return intent;
    }
}
