package com.dylanvann.fastimage;

import android.app.Activity;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewModule extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "FastImageView";

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReadableArray f23434q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Activity f23435u;

        a(ReadableArray readableArray, Activity activity) {
            this.f23434q = readableArray;
            this.f23435u = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.f23434q.size(); i10++) {
                ReadableMap map = this.f23434q.getMap(i10);
                FastImageSource fastImageSourceD = com.dylanvann.fastimage.b.d(this.f23435u, map);
                com.bumptech.glide.c.C(this.f23435u.getApplicationContext()).mo43load(fastImageSourceD.isBase64Resource() ? fastImageSourceD.getSource() : fastImageSourceD.get_isResource() ? fastImageSourceD.getUri() : fastImageSourceD.getGlideUrl()).apply((com.bumptech.glide.request.a<?>) com.dylanvann.fastimage.b.e(this.f23435u, fastImageSourceD, map, -1)).preload();
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f23437q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f23438u;

        b(Activity activity, Promise promise) {
            this.f23437q = activity;
            this.f23438u = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bumptech.glide.c.e(this.f23437q.getApplicationContext()).c();
            this.f23438u.resolve(null);
        }
    }

    FastImageViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void clearDiskCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            com.bumptech.glide.c.e(currentActivity.getApplicationContext()).b();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void clearMemoryCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            currentActivity.runOnUiThread(new b(currentActivity, promise));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public void preload(ReadableArray readableArray) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        currentActivity.runOnUiThread(new a(readableArray, currentActivity));
    }
}
