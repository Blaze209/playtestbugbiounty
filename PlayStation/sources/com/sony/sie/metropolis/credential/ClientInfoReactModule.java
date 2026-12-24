package com.sony.sie.metropolis.credential;

import Va.c;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ClientInfoReactModule extends ReactContextBaseJavaModule {
    private static final String NAME = "ClientInfo";

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f29961q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f29962u;

        a(String str, Promise promise) {
            this.f29961q = str;
            this.f29962u = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f29962u.resolve(com.sony.sie.metropolis.credential.a.b().a(ClientInfoReactModule.this.getReactApplicationContext(), this.f29961q));
            } catch (Exception e10) {
                HashMap map = new HashMap();
                map.put("severity", "major");
                new NativeTelemetryEventEmitter(ClientInfoReactModule.this.getReactApplicationContext()).sendApplicationError(map);
                this.f29962u.reject("fail to get clientId and clientSecret", e10);
            }
        }
    }

    public ClientInfoReactModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void getClientInfo(String str, String str2, Promise promise) {
        c.a().b().execute(new a(str, promise));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
