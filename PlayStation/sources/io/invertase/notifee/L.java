package io.invertase.notifee;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import androidx.p018lifecycle.AbstractC1440j;
import app.notifee.core.EventSubscriber;
import com.facebook.react.InterfaceC2001x;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: NotifeeReactUtils.java */
/* JADX INFO: loaded from: classes2.dex */
class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<c> f37362a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p256q6.d f37363b = new a();

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    class b implements com.facebook.react.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.facebook.react.I f37364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f37365b;

        b(com.facebook.react.I i10, c cVar) {
            this.f37364a = i10;
            this.f37365b = cVar;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            this.f37364a.t0(this);
            Handler handler = new Handler(Looper.getMainLooper());
            final c cVar = this.f37365b;
            Objects.requireNonNull(cVar);
            handler.postDelayed(new Runnable() { // from class: io.invertase.notifee.M
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.call();
                }
            }, 100L);
        }
    }

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    interface c {
        void call();
    }

    static void d() {
        int i10 = 0;
        while (true) {
            SparseArray<c> sparseArray = f37362a;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.valueAt(i10).call();
            sparseArray.remove(i10);
            i10++;
        }
    }

    private static ReactContext e() {
        return ((InterfaceC2001x) EventSubscriber.getContext()).a().p().D();
    }

    static void f() {
        try {
            Object systemService = EventSubscriber.getContext().getSystemService("statusbar");
            Method method = Class.forName("android.app.StatusBarManager").getMethod("collapsePanels", new Class[0]);
            method.setAccessible(true);
            method.invoke(systemService, new Object[0]);
        } catch (Exception e10) {
            Log.e("HIDE_NOTIF_DRAWER", "", e10);
        }
    }

    private static void g(c cVar) {
        com.facebook.react.I iP = ((InterfaceC2001x) EventSubscriber.getContext()).a().p();
        iP.r(new b(iP, cVar));
        if (iP.K()) {
            return;
        }
        iP.y();
    }

    static boolean h() {
        return androidx.p018lifecycle.A.l().p().getState().d(AbstractC1440j.b.RESUMED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(p256q6.c cVar, c cVar2) {
        SparseArray<c> sparseArray = f37362a;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() == 0) {
                    cVar.j(f37363b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar2 != null) {
            cVar2.call();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(String str, WritableMap writableMap, long j10, final c cVar) {
        final p256q6.c cVarF = p256q6.c.f(e());
        p256q6.a aVar = new p256q6.a(str, writableMap, j10, true);
        SparseArray<c> sparseArray = f37362a;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() == 0) {
                    cVarF.d(f37363b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sparseArray.put(cVarF.n(aVar), new c() { // from class: io.invertase.notifee.K
            @Override // io.invertase.notifee.L.c
            public final void call() {
                L.i(cVarF, cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void k(Promise promise, Exception exc, Boolean bool) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void l(Promise promise, Exception exc) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void m(Promise promise, Exception exc, Bundle bundle) {
        if (exc != null) {
            promise.reject(exc);
        } else if (bundle != null) {
            promise.resolve(Arguments.fromBundle(bundle));
        } else {
            promise.resolve(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void n(Promise promise, Exception exc, List<Bundle> list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(Arguments.fromBundle(it.next()));
        }
        promise.resolve(writableArrayCreateArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o(Promise promise, Exception exc, List<String> list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void p(String str, WritableMap writableMap) {
        try {
            ReactContext reactContextE = e();
            if (reactContextE != null && reactContextE.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextE.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
            }
        } catch (Exception e10) {
            Log.e("SEND_EVENT", "", e10);
        }
    }

    static void q(final String str, final WritableMap writableMap, final long j10, final c cVar) {
        c cVar2 = new c() { // from class: io.invertase.notifee.J
            @Override // io.invertase.notifee.L.c
            public final void call() {
                L.j(str, writableMap, j10, cVar);
            }
        };
        if (e() == null) {
            g(cVar2);
        } else {
            cVar2.call();
        }
    }

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    class a implements p256q6.d {
        a() {
        }

        @Override // p256q6.d
        public void onHeadlessJsTaskFinish(int i10) {
            synchronized (L.f37362a) {
                try {
                    c cVar = (c) L.f37362a.get(i10);
                    if (cVar != null) {
                        L.f37362a.remove(i10);
                        cVar.call();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p256q6.d
        public void onHeadlessJsTaskStart(int i10) {
        }
    }
}
