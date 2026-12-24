package com.bugsnag.android;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: loaded from: classes.dex */
class BugsnagReactNativeImpl {
    private static final String ADD_FEATURE_FLAG = "AddFeatureFlag";
    private static final String CLEAR_FEATURE_FLAG = "ClearFeatureFlag";
    private static final String DATA_KEY = "data";
    static final String MODULE_NAME = "BugsnagReactNative";
    private static final String SYNC_KEY = "bugsnag::sync";
    private static final String UPDATE_CONTEXT = "ContextUpdate";
    private static final String UPDATE_METADATA = "MetadataUpdate";
    private static final String UPDATE_USER = "UserUpdate";
    private DeviceEventManagerModule.RCTDeviceEventEmitter bridge;
    private Logger logger;
    private BugsnagReactNativePlugin plugin;
    private final ReactApplicationContext reactContext;

    public BugsnagReactNativeImpl(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
    }

    private void logFailure(String str, Throwable th) {
        this.logger.e("Failed to call " + str + " on bugsnag-plugin-react-native, continuing", th);
    }

    private String safeGetString(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.getString(str);
        }
        return null;
    }

    void addFeatureFlag(String str, String str2) {
        try {
            this.plugin.addFeatureFlag(str, str2);
        } catch (Throwable th) {
            logFailure("addFeatureFlag", th);
        }
    }

    void addFeatureFlags(ReadableArray readableArray) {
        try {
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                String strSafeGetString = safeGetString(map, "name");
                if (strSafeGetString != null) {
                    this.plugin.addFeatureFlag(strSafeGetString, safeGetString(map, "variant"));
                }
            }
        } catch (Throwable th) {
            logFailure("addFeatureFlags", th);
        }
    }

    void addMetadata(String str, ReadableMap readableMap) {
        try {
            this.plugin.addMetadata(str, readableMap != null ? readableMap.toHashMap() : null);
        } catch (Throwable th) {
            logFailure("addMetadata", th);
        }
    }

    void clearFeatureFlag(String str) {
        try {
            this.plugin.clearFeatureFlag(str);
        } catch (Throwable th) {
            logFailure("clearFeatureFlag", th);
        }
    }

    void clearFeatureFlags() {
        try {
            this.plugin.clearFeatureFlags();
        } catch (Throwable th) {
            logFailure("clearFeatureFlags", th);
        }
    }

    void clearMetadata(String str, String str2) {
        try {
            this.plugin.clearMetadata(str, str2);
        } catch (Throwable th) {
            logFailure("clearMetadata", th);
        }
    }

    public WritableMap configure(ReadableMap readableMap) {
        try {
            Client client = Bugsnag.getClient();
            try {
                this.bridge = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
                this.logger = client.getLogger();
                BugsnagReactNativePlugin bugsnagReactNativePlugin = (BugsnagReactNativePlugin) client.getPlugin(BugsnagReactNativePlugin.class);
                this.plugin = bugsnagReactNativePlugin;
                bugsnagReactNativePlugin.registerForMessageEvents(new Function1<MessageEvent, E>() { // from class: com.bugsnag.android.BugsnagReactNativeImpl.1
                    @Override // kotlin.jvm.functions.Function1
                    public E invoke(MessageEvent messageEvent) {
                        BugsnagReactNativeImpl.this.emitEvent(messageEvent);
                        return E.f45250a;
                    }
                });
                return ReactNativeCompat.toWritableMap(this.plugin.configure(readableMap.toHashMap()));
            } catch (Throwable th) {
                logFailure("configure", th);
                return new WritableNativeMap();
            }
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Failed to initialise the native Bugsnag Android client, please check you have added Bugsnag.start() in the onCreate() method of your Application subclass");
        }
    }

    public void configureAsync(ReadableMap readableMap, Promise promise) {
        promise.resolve(configure(readableMap));
    }

    boolean dispatch(ReadableMap readableMap) {
        try {
            this.plugin.dispatch(readableMap.toHashMap());
            return true;
        } catch (Throwable th) {
            logFailure("dispatch", th);
            return false;
        }
    }

    void dispatchAsync(ReadableMap readableMap, Promise promise) {
        promise.resolve(Boolean.valueOf(dispatch(readableMap)));
    }

    void emitEvent(MessageEvent messageEvent) {
        this.logger.d("Received MessageEvent: " + messageEvent.getType());
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("type", messageEvent.getType());
        String type = messageEvent.getType();
        type.hashCode();
        switch (type) {
            case "AddFeatureFlag":
            case "UserUpdate":
            case "ClearFeatureFlag":
            case "MetadataUpdate":
                writableMapCreateMap.putMap(DATA_KEY, messageEvent.getData() != null ? Arguments.makeNativeMap((Map<String, Object>) messageEvent.getData()) : null);
                break;
            case "ContextUpdate":
                writableMapCreateMap.putString(DATA_KEY, (String) messageEvent.getData());
                break;
            default:
                this.logger.w("Received unknown message event " + messageEvent.getType() + ", ignoring");
                break;
        }
        this.bridge.emit(SYNC_KEY, writableMapCreateMap);
    }

    WritableMap getPayloadInfo(ReadableMap readableMap) {
        try {
            return ReactNativeCompat.toWritableMap(this.plugin.getPayloadInfo(readableMap.getBoolean("unhandled")));
        } catch (Throwable th) {
            logFailure("dispatch", th);
            return new WritableNativeMap();
        }
    }

    void getPayloadInfoAsync(ReadableMap readableMap, Promise promise) {
        promise.resolve(getPayloadInfo(readableMap));
    }

    void leaveBreadcrumb(ReadableMap readableMap) {
        try {
            this.plugin.leaveBreadcrumb(readableMap.toHashMap());
        } catch (Throwable th) {
            logFailure("leaveBreadcrumb", th);
        }
    }

    void pauseSession() {
        try {
            this.plugin.pauseSession();
        } catch (Throwable th) {
            logFailure("pauseSession", th);
        }
    }

    void resumeSession() {
        try {
            this.plugin.resumeSession();
        } catch (Throwable th) {
            logFailure("resumeSession", th);
        }
    }

    void resumeSessionOnStartup() {
        try {
            if (Boolean.TRUE.equals(Boolean.valueOf(Bugsnag.getClient().sessionTracker.isInForeground()))) {
                this.plugin.resumeSession();
            }
        } catch (Throwable th) {
            logFailure("resumeSessionOnStartup", th);
        }
    }

    void startSession() {
        try {
            this.plugin.startSession();
        } catch (Throwable th) {
            logFailure("startSession", th);
        }
    }

    void updateCodeBundleId(String str) {
        try {
            this.plugin.updateCodeBundleId(str);
        } catch (Throwable th) {
            logFailure("updateCodeBundleId", th);
        }
    }

    void updateContext(String str) {
        try {
            this.plugin.updateContext(str);
        } catch (Throwable th) {
            logFailure("updateContext", th);
        }
    }

    void updateUser(String str, String str2, String str3) {
        try {
            this.plugin.updateUser(str, str2, str3);
        } catch (Throwable th) {
            logFailure("updateUser", th);
        }
    }
}
