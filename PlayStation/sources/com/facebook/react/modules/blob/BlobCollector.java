package com.facebook.react.modules.blob;

import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactContext;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes2.dex */
class BlobCollector {

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReactContext f24774q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ BlobModule f24775u;

        a(ReactContext reactContext, BlobModule blobModule) {
            this.f24774q = reactContext;
            this.f24775u = blobModule;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaScriptContextHolder javaScriptContextHolder = this.f24774q.getJavaScriptContextHolder();
            if (javaScriptContextHolder == null || javaScriptContextHolder.get() == 0) {
                return;
            }
            BlobCollector.nativeInstall(this.f24775u, javaScriptContextHolder.get());
        }
    }

    static {
        SoLoader.t("reactnativeblob");
    }

    static void b(ReactContext reactContext, BlobModule blobModule) {
        reactContext.runOnJSQueueThread(new a(reactContext, blobModule));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeInstall(Object obj, long j10);
}
