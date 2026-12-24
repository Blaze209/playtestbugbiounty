package com.facebook.react;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.react.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HeadlessJsTaskService.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractServiceC1927g extends Service implements p256q6.d {
    private static PowerManager.WakeLock sWakeLock;
    private final Set<Integer> mActiveTasks = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.facebook.react.g$a */
    /* JADX INFO: compiled from: HeadlessJsTaskService.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p256q6.c f24734q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p256q6.a f24735u;

        a(p256q6.c cVar, p256q6.a aVar) {
            this.f24734q = cVar;
            this.f24735u = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractServiceC1927g.this.mActiveTasks.add(Integer.valueOf(this.f24734q.n(this.f24735u)));
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.g$b */
    /* JADX INFO: compiled from: HeadlessJsTaskService.java */
    class b implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p256q6.a f24737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2003z f24738b;

        b(p256q6.a aVar, InterfaceC2003z interfaceC2003z) {
            this.f24737a = aVar;
            this.f24738b = interfaceC2003z;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            AbstractServiceC1927g.this.invokeStartTask(reactContext, this.f24737a);
            this.f24738b.o(this);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.g$c */
    /* JADX INFO: compiled from: HeadlessJsTaskService.java */
    class c implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p256q6.a f24740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ I f24741b;

        c(p256q6.a aVar, I i10) {
            this.f24740a = aVar;
            this.f24741b = i10;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            AbstractServiceC1927g.this.invokeStartTask(reactContext, this.f24740a);
            this.f24741b.t0(this);
        }
    }

    @SuppressLint({"WakelockTimeout"})
    public static void acquireWakeLockNow(Context context) {
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) p009a6.a.c((PowerManager) context.getSystemService("power"))).newWakeLock(1, AbstractServiceC1927g.class.getCanonicalName());
            sWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            sWakeLock.acquire();
        }
    }

    private void createReactContextAndScheduleTask(p256q6.a aVar) {
        if (p211n6.b.e()) {
            InterfaceC2003z reactHost = getReactHost();
            reactHost.s(new b(aVar, reactHost));
            reactHost.start();
        } else {
            I iP = getReactNativeHost().p();
            iP.r(new c(aVar, iP));
            iP.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeStartTask(ReactContext reactContext, p256q6.a aVar) {
        p256q6.c cVarF = p256q6.c.f(reactContext);
        cVarF.d(this);
        UiThreadUtil.runOnUiThread(new a(cVarF, aVar));
    }

    protected ReactContext getReactContext() {
        if (!p211n6.b.e()) {
            return getReactNativeHost().p().D();
        }
        InterfaceC2003z reactHost = getReactHost();
        p009a6.a.d(reactHost, "getReactHost() is null in New Architecture");
        return reactHost.j();
    }

    protected InterfaceC2003z getReactHost() {
        return ((InterfaceC2001x) getApplication()).b();
    }

    protected M getReactNativeHost() {
        return ((InterfaceC2001x) getApplication()).a();
    }

    protected p256q6.a getTaskConfig(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ReactContext reactContext = getReactContext();
        if (reactContext != null) {
            p256q6.c.f(reactContext).j(this);
        }
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // p256q6.d
    public void onHeadlessJsTaskFinish(int i10) {
        this.mActiveTasks.remove(Integer.valueOf(i10));
        if (this.mActiveTasks.size() == 0) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        p256q6.a taskConfig = getTaskConfig(intent);
        if (taskConfig == null) {
            return 2;
        }
        startTask(taskConfig);
        return 3;
    }

    protected void startTask(p256q6.a aVar) {
        UiThreadUtil.assertOnUiThread();
        acquireWakeLockNow(this);
        ReactContext reactContext = getReactContext();
        if (reactContext == null) {
            createReactContextAndScheduleTask(aVar);
        } else {
            invokeStartTask(reactContext, aVar);
        }
    }

    @Override // p256q6.d
    public void onHeadlessJsTaskStart(int i10) {
    }
}
