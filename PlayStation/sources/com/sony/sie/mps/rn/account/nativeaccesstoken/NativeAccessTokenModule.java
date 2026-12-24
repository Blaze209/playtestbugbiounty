package com.sony.sie.mps.rn.account.nativeaccesstoken;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.sony.sie.mps.rn.account.nativeaccesstoken.NativeAccessTokenModule;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: NativeAccessTokenModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u000e\u0010\fJ0\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001d\u0010\u0019J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/sony/sie/mps/rn/account/nativeaccesstoken/NativeAccessTokenModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "nativeInitialize", "()J", "nativePointer", "Lqc/E;", "nativeInvalidate", "(J)V", "nativeThreadMain", "nativeClearCachedAccessToken", "", "requestId", "", "accessToken", "expiryDate", "nativeNotifyAccessToken", "(JILjava/lang/String;J)V", "getName", "()Ljava/lang/String;", "initialize", "()V", "invalidate", "getAccessToken", "(I)V", "clearCachedAccessToken", "", "notifyAccessToken", "(DLjava/lang/String;D)V", "J", "Ljava/lang/Thread;", "thread", "Ljava/lang/Thread;", "Companion", "a", "sie_ps-mobile-rn-account_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NativeAccessTokenModule extends ReactContextBaseJavaModule {
    public static final String NAME = "NativeAccessToken";
    private long nativePointer;
    private Thread thread;

    static {
        System.loadLibrary("native_access_token");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAccessTokenModule(ReactApplicationContext reactContext) {
        super(reactContext);
        l.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(NativeAccessTokenModule nativeAccessTokenModule) {
        nativeAccessTokenModule.nativeThreadMain(nativeAccessTokenModule.nativePointer);
    }

    private final native void nativeClearCachedAccessToken(long nativePointer);

    private final native long nativeInitialize();

    private final native void nativeInvalidate(long nativePointer);

    private final native void nativeNotifyAccessToken(long nativePointer, int requestId, String accessToken, long expiryDate);

    private final native void nativeThreadMain(long nativePointer);

    @ReactMethod
    public final void clearCachedAccessToken() {
        nativeClearCachedAccessToken(this.nativePointer);
    }

    public final void getAccessToken(int requestId) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("GetAccessToken", Integer.valueOf(requestId));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        this.nativePointer = nativeInitialize();
        Thread thread = new Thread(new Runnable() { // from class: Za.a
            @Override // java.lang.Runnable
            public final void run() {
                NativeAccessTokenModule.initialize$lambda$0(this.f12804q);
            }
        }, NAME);
        this.thread = thread;
        thread.start();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() throws InterruptedException {
        nativeInvalidate(this.nativePointer);
        Thread thread = this.thread;
        if (thread != null) {
            thread.join();
        }
        super.invalidate();
    }

    @ReactMethod
    public final void notifyAccessToken(double requestId, String accessToken, double expiryDate) {
        l.g(accessToken, "accessToken");
        nativeNotifyAccessToken(this.nativePointer, (int) requestId, accessToken, (long) expiryDate);
    }
}
