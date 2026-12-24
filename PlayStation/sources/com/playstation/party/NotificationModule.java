package com.playstation.party;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.playstation.party.notification.NativeNotification;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p017ae.C1326p0;
import p215na.C3028c;

/* JADX INFO: compiled from: NotificationModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/playstation/party/NotificationModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "loadsNativeLibrary", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Z)V", "", "key", "json", "Lcom/facebook/react/bridge/WritableMap;", "toWritableMap", "(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "eventName", "Lqc/E;", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "addListener", "(Ljava/lang/String;)V", "", "count", "removeListeners", "(I)V", "Lcom/playstation/party/notification/NativeNotification;", "nativeVoiceChatNotificationWrapper", "Lcom/playstation/party/notification/NativeNotification;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationModule extends ReactContextBaseJavaModule {
    private final NativeNotification nativeVoiceChatNotificationWrapper;

    /* JADX INFO: compiled from: NotificationModule.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/playstation/party/NotificationModule$a", "Lra/a;", "", "stateJson", "Lqc/E;", "a", "(Ljava/lang/String;)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements p275ra.a {
        a() {
        }

        @Override // p275ra.a
        public void a(String stateJson) {
            l.g(stateJson, "stateJson");
            NotificationModule.this.sendEvent("VOICE_CHAT_NOTIFICATION_EVENT_TYPE_RECEIVE", stateJson);
        }
    }

    public /* synthetic */ NotificationModule(ReactApplicationContext reactApplicationContext, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i10 & 2) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, String json) {
        C3028c.f40820a.a("eventName: " + eventName + ", json: " + json);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, toWritableMap(eventName, json));
    }

    private final WritableMap toWritableMap(String key, String json) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(key, json);
        return writableNativeMap;
    }

    @ReactMethod
    public final void addListener(String eventName) {
        l.g(eventName, "eventName");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "VoiceChatNotification";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationModule(ReactApplicationContext reactContext, boolean z10) {
        super(reactContext);
        l.g(reactContext, "reactContext");
        a aVar = new a();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.nativeVoiceChatNotificationWrapper = new NativeNotification(aVar, C1326p0.c(executorServiceNewSingleThreadExecutor), z10);
    }

    @ReactMethod
    public final void removeListeners(int count) {
    }
}
