package com.playstation.party;

import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.gson.f;
import com.playstation.party.PartyCoreModule;
import com.playstation.party.core.InitialParam;
import com.playstation.party.core.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import p215na.C3028c;
import p215na.D;
import p262qc.E;
import p262qc.o;
import p365xa.z;

/* JADX INFO: compiled from: PartyCoreModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\"\u0010\u001bJ'\u0010$\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010*\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b*\u0010'J\u0017\u0010+\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b,\u0010'J\u001f\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b.\u0010\u001bJ\u001f\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b0\u0010\u001bJ\u001f\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b2\u0010\u001bJ\u001f\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b4\u0010\u001bJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b5\u0010'J\u0017\u00106\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b6\u0010'J\u001f\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b8\u0010\u001bJ\u001f\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b:\u0010\u001bJ\u001f\u0010;\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b;\u0010\u001bJ\u001f\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b=\u0010\u001bJ\u001f\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b?\u0010\u001bJ\u001f\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\bA\u0010\u001bJ\u001f\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\bC\u0010\u001bJ\u001f\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\bE\u0010\u001bJ\u001f\u0010G\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\bG\u0010\u001bJ\u0017\u0010H\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lcom/playstation/party/PartyCoreModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "key", "json", "Lcom/facebook/react/bridge/WritableMap;", "toWritableMap", "(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "eventName", "Lqc/E;", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "initialize", "()V", "Lcom/playstation/party/core/e;", "getPartyCore", "()Lcom/playstation/party/core/e;", "partyInitialParamJson", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "createJoinSession", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "title", "message", "replaceMessage", "startForegroundService", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "accountId", "toggleMicMute", "platform", "toggleMemberMute", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "requestBlockListUpdate", "(Lcom/facebook/react/bridge/Promise;)V", "partySettingJson", "updatePartySetting", "toggleSpeaker", "leaveSession", "notifyFreeCommunicationFlagOff", "startWatchingJson", "startWatchingShareScreen", "streamerJson", "stopWatchingShareScreen", "audioVolumeJson", "updateShareScreenAudioVolume", "resolutionJson", "setWatchMaxResolution", "notifyNetworkInterfaceChange", "getSupportedMaxResolution", "memberVolumeJson", "setMemberVolume", "settingJson", "updateRoomSessionSetting", "kickOutFromRoomSession", "requestShareScreenJson", "requestShareScreen", "sendShareScreenPointerJson", "sendShareScreenPointer", "sendShareScreenReactionJson", "sendShareScreenReaction", "setShareScreenPointerSendingReadyJson", "setShareScreenPointerSendingReady", "setShareScreenReactionSendingModeJson", "setShareScreenReactionSendingMode", "setShareScreenWatcherInteractionViewableJson", "setShareScreenWatcherInteractionViewable", "addListener", "(Ljava/lang/String;)V", "", "count", "removeListeners", "(I)V", "Lcom/playstation/party/core/b;", "partyCore", "Lcom/playstation/party/core/b;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PartyCoreModule extends ReactContextBaseJavaModule {
    private com.playstation.party.core.b partyCore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartyCoreModule(ReactApplicationContext reactContext) {
        super(reactContext);
        l.g(reactContext, "reactContext");
        com.playstation.party.core.a.f29358a.c(reactContext);
        C3028c.f40820a.a("PARTY_COMPATIBLE_VERSION: 1000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E createJoinSession$lambda$2(Promise promise, o oVar) throws JSONException {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve((String) value);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            if (thD instanceof p260qa.b) {
                p260qa.b bVar = (p260qa.b) thD;
                promise.reject(bVar.getCode(), thD.getMessage(), D.f40816a.b(new JSONObject(bVar.getUserInfoJson())));
            } else {
                promise.reject(thD);
            }
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E getSupportedMaxResolution$lambda$44(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve((String) value);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E kickOutFromRoomSession$lambda$53(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E leaveSession$lambda$23(Promise promise, o oVar) throws JSONException {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            if (thD instanceof p260qa.b) {
                p260qa.b bVar = (p260qa.b) thD;
                promise.reject(bVar.getCode(), thD.getMessage(), D.f40816a.b(new JSONObject(bVar.getUserInfoJson())));
            } else {
                promise.reject(thD);
            }
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E notifyFreeCommunicationFlagOff$lambda$26(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E notifyNetworkInterfaceChange$lambda$41(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E requestBlockListUpdate$lambda$14(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E requestShareScreen$lambda$56(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, String json) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, toWritableMap(eventName, json));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E sendShareScreenPointer$lambda$59(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E sendShareScreenReaction$lambda$62(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setMemberVolume$lambda$47(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setShareScreenPointerSendingReady$lambda$65(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setShareScreenReactionSendingMode$lambda$68(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setShareScreenWatcherInteractionViewable$lambda$71(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setWatchMaxResolution$lambda$38(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E startForegroundService$lambda$5(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E startWatchingShareScreen$lambda$29(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E stopWatchingShareScreen$lambda$32(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    private final WritableMap toWritableMap(String key, String json) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(key, json);
        return writableNativeMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E toggleMemberMute$lambda$11(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E toggleMicMute$lambda$8(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E toggleSpeaker$lambda$20(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E updatePartySetting$lambda$17(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E updateRoomSessionSetting$lambda$50(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E updateShareScreenAudioVolume$lambda$35(Promise promise, o oVar) {
        Object value = oVar.getValue();
        if (o.g(value)) {
            promise.resolve(null);
        }
        Throwable thD = o.d(value);
        if (thD != null) {
            promise.reject(thD);
        }
        return E.f45250a;
    }

    @ReactMethod
    public final void addListener(String eventName) {
        l.g(eventName, "eventName");
    }

    @ReactMethod
    public final void createJoinSession(String partyInitialParamJson, final Promise promise) {
        InitialParam.DebugSettings debugSettings;
        l.g(partyInitialParamJson, "partyInitialParamJson");
        l.g(promise, "promise");
        try {
            InitialParam initialParam = (InitialParam) new f().j(partyInitialParamJson, InitialParam.class);
            InitialParam.Companion companion = InitialParam.INSTANCE;
            l.d(initialParam);
            companion.setInstance(initialParam);
        } catch (Exception e10) {
            C3028c.f40820a.a(String.valueOf(e10.getMessage()));
        }
        z zVar = z.f49604a;
        InitialParam companion2 = InitialParam.INSTANCE.getInstance();
        zVar.Y((companion2 == null || (debugSettings = companion2.getDebugSettings()) == null) ? 0 : debugSettings.getFakePushDropRate());
        e partyCore = getPartyCore();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        partyCore.p(reactApplicationContext, partyInitialParamJson, new Function1() { // from class: na.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.createJoinSession$lambda$2(promise, (o) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "PartyCore";
    }

    public final e getPartyCore() {
        com.playstation.party.core.b bVar = this.partyCore;
        if (bVar != null) {
            return bVar;
        }
        l.u("partyCore");
        return null;
    }

    @ReactMethod
    public final void getSupportedMaxResolution(final Promise promise) {
        l.g(promise, "promise");
        getPartyCore().u(new Function1() { // from class: na.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.getSupportedMaxResolution$lambda$44(promise, (o) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        this.partyCore = new com.playstation.party.core.b(reactApplicationContext, new a(), new b(), null, false, 24, null);
    }

    @ReactMethod
    public final void kickOutFromRoomSession(String accountId, final Promise promise) {
        l.g(accountId, "accountId");
        l.g(promise, "promise");
        getPartyCore().r(accountId, new Function1() { // from class: na.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.kickOutFromRoomSession$lambda$53(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void leaveSession(final Promise promise) {
        l.g(promise, "promise");
        getPartyCore().q(new Function1() { // from class: na.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.leaveSession$lambda$23(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void notifyFreeCommunicationFlagOff(final Promise promise) {
        l.g(promise, "promise");
        getPartyCore().n(new Function1() { // from class: na.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.notifyFreeCommunicationFlagOff$lambda$26(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void notifyNetworkInterfaceChange(final Promise promise) {
        l.g(promise, "promise");
        getPartyCore().g(new Function1() { // from class: na.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.notifyNetworkInterfaceChange$lambda$41(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void requestBlockListUpdate(final Promise promise) {
        l.g(promise, "promise");
        getPartyCore().i(new Function1() { // from class: na.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.requestBlockListUpdate$lambda$14(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void requestShareScreen(String requestShareScreenJson, final Promise promise) {
        l.g(requestShareScreenJson, "requestShareScreenJson");
        l.g(promise, "promise");
        getPartyCore().h(requestShareScreenJson, new Function1() { // from class: na.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.requestShareScreen$lambda$56(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void sendShareScreenPointer(String sendShareScreenPointerJson, final Promise promise) {
        l.g(sendShareScreenPointerJson, "sendShareScreenPointerJson");
        l.g(promise, "promise");
        getPartyCore().w(sendShareScreenPointerJson, new Function1() { // from class: na.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.sendShareScreenPointer$lambda$59(promise, (p262qc.o) obj);
            }
        });
    }

    @ReactMethod
    public final void sendShareScreenReaction(String sendShareScreenReactionJson, final Promise promise) {
        l.g(sendShareScreenReactionJson, "sendShareScreenReactionJson");
        l.g(promise, "promise");
        getPartyCore().y(sendShareScreenReactionJson, new Function1() { // from class: na.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.sendShareScreenReaction$lambda$62(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void setMemberVolume(String memberVolumeJson, final Promise promise) {
        l.g(memberVolumeJson, "memberVolumeJson");
        l.g(promise, "promise");
        getPartyCore().l(memberVolumeJson, new Function1() { // from class: na.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.setMemberVolume$lambda$47(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void setShareScreenPointerSendingReady(String setShareScreenPointerSendingReadyJson, final Promise promise) {
        l.g(setShareScreenPointerSendingReadyJson, "setShareScreenPointerSendingReadyJson");
        l.g(promise, "promise");
        getPartyCore().z(setShareScreenPointerSendingReadyJson, new Function1() { // from class: na.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.setShareScreenPointerSendingReady$lambda$65(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void setShareScreenReactionSendingMode(String setShareScreenReactionSendingModeJson, final Promise promise) {
        l.g(setShareScreenReactionSendingModeJson, "setShareScreenReactionSendingModeJson");
        l.g(promise, "promise");
        getPartyCore().B(setShareScreenReactionSendingModeJson, new Function1() { // from class: na.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.setShareScreenReactionSendingMode$lambda$68(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void setShareScreenWatcherInteractionViewable(String setShareScreenWatcherInteractionViewableJson, final Promise promise) {
        l.g(setShareScreenWatcherInteractionViewableJson, "setShareScreenWatcherInteractionViewableJson");
        l.g(promise, "promise");
        getPartyCore().a(setShareScreenWatcherInteractionViewableJson, new Function1() { // from class: na.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.setShareScreenWatcherInteractionViewable$lambda$71(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void setWatchMaxResolution(String resolutionJson, final Promise promise) {
        l.g(resolutionJson, "resolutionJson");
        l.g(promise, "promise");
        C3028c.f40820a.a("setWatchMaxResolution: " + resolutionJson);
        getPartyCore().s(resolutionJson, new Function1() { // from class: na.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.setWatchMaxResolution$lambda$38(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void startForegroundService(String title, String message, String replaceMessage, final Promise promise) {
        l.g(title, "title");
        l.g(message, "message");
        l.g(replaceMessage, "replaceMessage");
        l.g(promise, "promise");
        getPartyCore().f(title, message, replaceMessage, new Function1() { // from class: na.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.startForegroundService$lambda$5(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void startWatchingShareScreen(String startWatchingJson, final Promise promise) {
        l.g(startWatchingJson, "startWatchingJson");
        l.g(promise, "promise");
        C3028c.f40820a.a("startWatchingShareScreen: " + startWatchingJson);
        getPartyCore().x(startWatchingJson, new Function1() { // from class: na.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.startWatchingShareScreen$lambda$29(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void stopWatchingShareScreen(String streamerJson, final Promise promise) {
        l.g(streamerJson, "streamerJson");
        l.g(promise, "promise");
        C3028c.f40820a.a("stopWatchingShareScreen: " + streamerJson);
        getPartyCore().e(streamerJson, new Function1() { // from class: na.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.stopWatchingShareScreen$lambda$32(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void toggleMemberMute(String accountId, String platform, final Promise promise) {
        l.g(accountId, "accountId");
        l.g(platform, "platform");
        l.g(promise, "promise");
        getPartyCore().v(accountId, platform, new Function1() { // from class: na.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.toggleMemberMute$lambda$11(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void toggleMicMute(String accountId, final Promise promise) {
        l.g(accountId, "accountId");
        l.g(promise, "promise");
        getPartyCore().b(accountId, new Function1() { // from class: na.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.toggleMicMute$lambda$8(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void toggleSpeaker(final Promise promise) {
        l.g(promise, "promise");
        e partyCore = getPartyCore();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        partyCore.k(reactApplicationContext, new Function1() { // from class: na.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.toggleSpeaker$lambda$20(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void updatePartySetting(String partySettingJson, final Promise promise) {
        l.g(partySettingJson, "partySettingJson");
        l.g(promise, "promise");
        C3028c.f40820a.a("updatePartySetting: " + partySettingJson);
        getPartyCore().j(partySettingJson, new Function1() { // from class: na.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.updatePartySetting$lambda$17(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void updateRoomSessionSetting(String settingJson, final Promise promise) {
        l.g(settingJson, "settingJson");
        l.g(promise, "promise");
        getPartyCore().o(settingJson, new Function1() { // from class: na.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.updateRoomSessionSetting$lambda$50(promise, (o) obj);
            }
        });
    }

    @ReactMethod
    public final void updateShareScreenAudioVolume(String audioVolumeJson, final Promise promise) {
        l.g(audioVolumeJson, "audioVolumeJson");
        l.g(promise, "promise");
        C3028c.f40820a.a("updateShareScreenAudioVolume: " + audioVolumeJson);
        getPartyCore().c(audioVolumeJson, new Function1() { // from class: na.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyCoreModule.updateShareScreenAudioVolume$lambda$35(promise, (o) obj);
            }
        });
    }

    /* JADX INFO: compiled from: PartyCoreModule.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/playstation/party/PartyCoreModule$a", "Lcom/playstation/party/core/f;", "", "C", "()I", "Lqc/E;", "A", "()V", "d", "t", "", "eventName", "eventJson", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements com.playstation.party.core.f {
        a() {
        }

        @Override // p260qa.a
        public int C() {
            return 0;
        }

        @Override // p260qa.a
        public void m(String eventName, String eventJson) {
            l.g(eventName, "eventName");
            l.g(eventJson, "eventJson");
            PartyCoreModule.this.sendEvent(eventName, eventJson);
        }

        @Override // p260qa.a
        public int t() {
            return 0;
        }

        @Override // p260qa.a
        public void A() {
        }

        @Override // p260qa.a
        public void d() {
        }
    }

    /* JADX INFO: compiled from: PartyCoreModule.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/playstation/party/PartyCoreModule$b", "Loa/e;", "", "deviceJson", "Lqc/E;", "onChangeAudioDevice", "(Ljava/lang/String;)V", "onMicrophoneLost", "()V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements p230oa.e {
        b() {
        }

        @Override // p230oa.e
        public void onChangeAudioDevice(String deviceJson) {
            l.g(deviceJson, "deviceJson");
            PartyCoreModule.this.sendEvent("UPDATE_AUDIO_DEVICE", deviceJson);
        }

        @Override // p230oa.e
        public void onMicrophoneLost() {
        }
    }

    @ReactMethod
    public final void removeListeners(int count) {
    }
}
