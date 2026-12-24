package Ya;

import android.util.Pair;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: LandspeederAnalyticsEventDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public enum a {
    INSTANCE;


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f11354y = a.class.getSimpleName();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ReactContext f11357u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f11356q = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11358v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayDeque<Pair<String, WritableMap>> f11359w = new ArrayDeque<>();

    a() {
    }

    private void d() {
        if (this.f11359w.isEmpty()) {
            return;
        }
        do {
            Pair<String, WritableMap> pairRemoveFirst = this.f11359w.removeFirst();
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f11357u.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit((String) pairRemoveFirst.first, pairRemoveFirst.second);
        } while (!this.f11359w.isEmpty());
    }

    public void e() {
        synchronized (this.f11356q) {
            this.f11359w.clear();
            this.f11357u = null;
            this.f11358v = false;
        }
    }

    public void f(ReactContext reactContext) {
        this.f11357u = reactContext;
    }

    public void h() {
        synchronized (this.f11356q) {
            this.f11358v = true;
            d();
        }
    }
}
