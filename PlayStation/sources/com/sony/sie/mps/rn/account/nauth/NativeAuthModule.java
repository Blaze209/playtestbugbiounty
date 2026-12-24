package com.sony.sie.mps.rn.account.nauth;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAuthModule extends ReactContextBaseJavaModule {
    private static final String NAME = "NativeAuth";

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f30025q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f30026u;

        a(int i10, Promise promise) {
            this.f30025q = i10;
            this.f30026u = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a().d(this.f30025q, this.f30026u);
        }
    }

    public NativeAuthModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void getSignInResultNative(int i10, Promise promise) {
        new Thread(new a(i10, promise)).start();
    }
}
