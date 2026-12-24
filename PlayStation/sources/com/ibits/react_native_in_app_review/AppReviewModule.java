package com.ibits.react_native_in_app_review;

import R8.a;
import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.google.android.gms.common.d;
import com.google.android.play.core.review.b;
import com.google.android.play.core.review.c;
import com.ibits.react_native_in_app_review.AppReviewModule;
import java.util.Objects;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3016f;

/* JADX INFO: loaded from: classes2.dex */
public class AppReviewModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    private final ReactApplicationContext mContext;
    private Promise pendingInAppCommentPromise;
    private Promise pendingPromise;

    public AppReviewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private boolean isGooglePlayServicesAvailable() {
        return d.n().g(this.mContext) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$fakeReview$2(Callback callback, AbstractC3022l abstractC3022l) {
        callback.invoke(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fakeReview$3(c cVar, final Callback callback, AbstractC3022l abstractC3022l) {
        if (abstractC3022l.o()) {
            try {
                cVar.a(getCurrentActivity(), (b) abstractC3022l.k()).c(new InterfaceC3016f() { // from class: R9.a
                    @Override // p213n8.InterfaceC3016f
                    public final void a(AbstractC3022l abstractC3022l2) {
                        AppReviewModule.lambda$fakeReview$2(callback, abstractC3022l2);
                    }
                });
            } catch (Exception unused) {
                Log.e("Fake Review Error", "getResult may have thrown an exception");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$0(AbstractC3022l abstractC3022l) {
        resolvePromise(abstractC3022l.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1(c cVar, AbstractC3022l abstractC3022l) {
        if (!abstractC3022l.o()) {
            Exception excJ = abstractC3022l.j();
            Objects.requireNonNull(excJ);
            rejectPromise("23", new Error(excJ.getMessage()));
        } else {
            b bVar = (b) abstractC3022l.k();
            Activity currentActivity = getCurrentActivity();
            if (currentActivity == null) {
                rejectPromise("24", new Error("ACTIVITY_DOESN'T_EXIST"));
            } else {
                cVar.a(currentActivity, bVar).c(new InterfaceC3016f() { // from class: R9.c
                    @Override // p213n8.InterfaceC3016f
                    public final void a(AbstractC3022l abstractC3022l2) {
                        this.f7843a.lambda$show$0(abstractC3022l2);
                    }
                });
            }
        }
    }

    private void rejectPromise(String str, Error error) {
        Promise promise = this.pendingPromise;
        if (promise != null) {
            promise.reject(str, error);
            this.pendingPromise = null;
        }
    }

    private void rejectPromiseHMS(String str, Error error) {
        Promise promise = this.pendingInAppCommentPromise;
        if (promise != null) {
            promise.reject(str, error);
            this.pendingInAppCommentPromise = null;
        }
    }

    private void resolvePromise(boolean z10) {
        Promise promise = this.pendingPromise;
        if (promise != null) {
            promise.resolve(Boolean.valueOf(z10));
            this.pendingPromise = null;
        }
    }

    private void resolvePromiseHMS(int i10) {
        Promise promise = this.pendingInAppCommentPromise;
        if (promise != null) {
            promise.resolve(Integer.valueOf(i10));
        }
    }

    @ReactMethod
    public void fakeReview(final Callback callback) {
        if (isGooglePlayServicesAvailable()) {
            final a aVar = new a(this.mContext);
            aVar.b().c(new InterfaceC3016f() { // from class: R9.d
                @Override // p213n8.InterfaceC3016f
                public final void a(AbstractC3022l abstractC3022l) {
                    this.f7844a.lambda$fakeReview$3(aVar, callback, abstractC3022l);
                }
            });
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "InAppReviewModule";
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        if (i10 == 1001) {
            if (i11 == 101) {
                Log.e("msg->101", isGooglePlayServicesAvailable() + "");
                rejectPromiseHMS("101", new Error("Ensure that your app has been correctly released on AppGallery"));
                return;
            }
            if (i11 == 0) {
                Log.e("msg->0", "Unknown error");
                rejectPromiseHMS("0", new Error("in app comment Unknown error"));
                return;
            }
            if (i11 == 102) {
                Log.e("msg->102", "rating done");
                resolvePromiseHMS(102);
                return;
            }
            if (i11 == 103) {
                Log.e("msg->103", "rating done");
                resolvePromiseHMS(103);
                return;
            }
            if (i11 == 104) {
                rejectPromiseHMS("104", new Error("check the HUAWEI ID sign-in status"));
                Log.e("msg->104", "");
                return;
            }
            if (i11 == 105) {
                rejectPromiseHMS("105", new Error("The user does not meet the conditions for displaying the comment pop-up"));
                Log.e("msg->105", "");
                return;
            }
            if (i11 == 106) {
                rejectPromiseHMS("106", new Error("The commenting function is disabled"));
                Log.e(" msg->106", "disabled");
            } else if (i11 == 107) {
                rejectPromiseHMS("107", new Error("The in-app commenting service is not supported. (Apps released in the Chinese mainland do not support this service.)"));
                Log.e("msg->107", "in-app commenting service is not supported");
            } else if (i11 == 108) {
                rejectPromiseHMS("108", new Error("The user canceled the comment"));
                Log.e("msg->108", "user canceled");
            }
        }
    }

    @ReactMethod
    public void show(Promise promise) {
        this.pendingPromise = promise;
        if (!isGooglePlayServicesAvailable()) {
            Log.e("msg->GP", isGooglePlayServicesAvailable() + "");
            rejectPromise("22", new Error("GOOGLE_SERVICES_NOT_AVAILABLE"));
            return;
        }
        Log.e("msg->GP", isGooglePlayServicesAvailable() + "");
        final c cVarA = com.google.android.play.core.review.d.a(this.mContext);
        cVarA.b().c(new InterfaceC3016f() { // from class: R9.b
            @Override // p213n8.InterfaceC3016f
            public final void a(AbstractC3022l abstractC3022l) {
                this.f7841a.lambda$show$1(cVarA, abstractC3022l);
            }
        });
    }

    @ReactMethod
    public void showInAppCommentHMS(Promise promise) {
        this.pendingInAppCommentPromise = promise;
        Activity currentActivity = getCurrentActivity();
        Intent intent = new Intent("com.huawei.appmarket.intent.action.guidecomment");
        intent.setPackage("com.huawei.appmarket");
        if (currentActivity != null) {
            currentActivity.startActivityForResult(intent, 1001);
        } else {
            rejectPromiseHMS("24", new Error("ACTIVITY_DOESN'T_EXIST"));
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
