package com.zoontek.rnpermissions;

import android.util.SparseArray;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import java.util.Map;
import p271r6.a;
import p331v6.g;

/* JADX INFO: loaded from: classes2.dex */
@a(name = "RNPermissions")
public class RNPermissionsModule extends ReactContextBaseJavaModule implements g {
    private final SparseArray<Callback> mCallbacks;

    public RNPermissionsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mCallbacks = new SparseArray<>();
    }

    @ReactMethod
    public void check(String str, Promise promise) {
        p112gc.a.a(getReactApplicationContext(), str, promise);
    }

    @ReactMethod
    public void checkLocationAccuracy(Promise promise) {
        p112gc.a.b(promise);
    }

    @ReactMethod
    public void checkMultiple(ReadableArray readableArray, Promise promise) {
        p112gc.a.c(getReactApplicationContext(), readableArray, promise);
    }

    @ReactMethod
    public void checkNotifications(Promise promise) {
        p112gc.a.d(getReactApplicationContext(), promise);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return p112gc.a.e();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNPermissions";
    }

    @Override // p331v6.g
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        return p112gc.a.i(getReactApplicationContext(), this.mCallbacks, i10, iArr);
    }

    @ReactMethod
    public void openPhotoPicker(Promise promise) {
        p112gc.a.j(promise);
    }

    @ReactMethod
    public void openSettings(Promise promise) {
        p112gc.a.k(getReactApplicationContext(), promise);
    }

    @ReactMethod
    public void request(String str, Promise promise) {
        p112gc.a.l(getReactApplicationContext(), this, this.mCallbacks, str, promise);
    }

    @ReactMethod
    public void requestLocationAccuracy(String str, Promise promise) {
        p112gc.a.m(promise);
    }

    @ReactMethod
    public void requestMultiple(ReadableArray readableArray, Promise promise) {
        p112gc.a.n(getReactApplicationContext(), this, this.mCallbacks, readableArray, promise);
    }

    @ReactMethod
    public void requestNotifications(ReadableArray readableArray, Promise promise) {
        p112gc.a.o(getReactApplicationContext(), promise);
    }

    @ReactMethod
    public void shouldShowRequestRationale(String str, Promise promise) {
        p112gc.a.p(getReactApplicationContext(), str, promise);
    }
}
