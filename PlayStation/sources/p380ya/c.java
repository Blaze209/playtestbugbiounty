package p380ya;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.d;

/* JADX INFO: compiled from: WebViewEventDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f50057a;

    public c(ReactContext reactContext) {
        this.f50057a = reactContext;
    }

    public void a(d dVar) {
        J0.c(b(), dVar.getViewTag()).c(dVar);
    }

    public ReactContext b() {
        return this.f50057a;
    }
}
