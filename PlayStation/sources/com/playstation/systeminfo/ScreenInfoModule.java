package com.playstation.systeminfo;

import Ca.d;
import Ca.e;
import Ca.h;
import Ca.j;
import Ca.m;
import Ca.n;
import Ca.o;
import android.app.Activity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenInfoModule extends ReactContextBaseJavaModule implements LifecycleEventListener, o, h, n {
    private static final String EVENT = "onScreenChange";
    private static final String KEYBOARD_HEIGHT_CHANGE_EVENT = "onKeyboardHeightChange";
    private static final String KEY_FOR_BOTTOM = "bottom";
    private static final String KEY_FOR_CONTENT = "content";
    private static final String KEY_FOR_HAS_NOTCH = "hasNotch";
    private static final String KEY_FOR_HEIGHT = "height";
    private static final String KEY_FOR_IS_LANDSCAPE = "isLandscape";
    private static final String KEY_FOR_KEYBOARD_HEIGHT = "keyboardHeight";
    private static final String KEY_FOR_LEFT = "left";
    private static final String KEY_FOR_NAVIGATION_BAR = "navigationBar";
    private static final String KEY_FOR_ORIENTATION = "orientation";
    private static final String KEY_FOR_RIGHT = "right";
    private static final String KEY_FOR_SAFE_AREA_INSETS = "safeAreaInsets";
    private static final String KEY_FOR_SCALE = "scale";
    private static final String KEY_FOR_STATUS_BAR = "statusBar";
    private static final String KEY_FOR_TOP = "top";
    private static final String KEY_FOR_WIDTH = "width";
    private static final String KEY_FOR_WINDOW = "window";
    private static final String KEY_FOR_X = "x";
    private static final String KEY_FOR_Y = "y";
    private static final String MODULE = "PSMScreenInfo";
    private final ReactApplicationContext reactContext;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f29679q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f29680u;

        a(Activity activity, int i10) {
            this.f29679q = activity;
            this.f29680u = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29679q.getWindow().getDecorView().setBackgroundColor(this.f29680u);
        }
    }

    public ScreenInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private Map<String, Object> frameToMap(d dVar) {
        HashMap map = new HashMap();
        map.put(KEY_FOR_X, Integer.valueOf(dVar.f1361a));
        map.put(KEY_FOR_Y, Integer.valueOf(dVar.f1362b));
        map.put("width", Integer.valueOf(dVar.f1363c));
        map.put("height", Integer.valueOf(dVar.f1364d));
        return map;
    }

    private WritableMap frameToWritableMap(d dVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(KEY_FOR_X, dVar.f1361a);
        writableMapCreateMap.putInt(KEY_FOR_Y, dVar.f1362b);
        writableMapCreateMap.putInt("width", dVar.f1363c);
        writableMapCreateMap.putInt("height", dVar.f1364d);
        return writableMapCreateMap;
    }

    private Map<String, Object> insetsToMap(e eVar) {
        HashMap map = new HashMap();
        map.put(KEY_FOR_TOP, Integer.valueOf(eVar.f1365a));
        map.put(KEY_FOR_LEFT, Integer.valueOf(eVar.f1366b));
        map.put(KEY_FOR_BOTTOM, Integer.valueOf(eVar.f1367c));
        map.put(KEY_FOR_RIGHT, Integer.valueOf(eVar.f1368d));
        return map;
    }

    private WritableMap insetsToWritableMap(e eVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(KEY_FOR_TOP, eVar.f1365a);
        writableMapCreateMap.putInt(KEY_FOR_LEFT, eVar.f1366b);
        writableMapCreateMap.putInt(KEY_FOR_BOTTOM, eVar.f1367c);
        writableMapCreateMap.putInt(KEY_FOR_RIGHT, eVar.f1368d);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        m mVarK = m.k();
        mVarK.x(this);
        mVarK.y(this);
        mVarK.z(this, this.reactContext);
        j jVarO = mVarK.o();
        map.put(KEY_FOR_HAS_NOTCH, Boolean.valueOf(jVarO.f1390b));
        map.put(KEY_FOR_ORIENTATION, jVarO.f1391c);
        map.put(KEY_FOR_IS_LANDSCAPE, Boolean.valueOf(jVarO.f1389a));
        map.put(KEY_FOR_SCALE, Float.valueOf(jVarO.f1392d));
        map.put(KEY_FOR_WINDOW, frameToMap(jVarO.f1393e));
        map.put(KEY_FOR_STATUS_BAR, frameToMap(jVarO.f1394f));
        map.put(KEY_FOR_CONTENT, frameToMap(jVarO.f1395g));
        map.put(KEY_FOR_NAVIGATION_BAR, frameToMap(jVarO.f1396h));
        map.put(KEY_FOR_SAFE_AREA_INSETS, insetsToMap(jVarO.f1397i));
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE;
    }

    @Override // Ca.h
    public void onKeyboardHeightChange(int i10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(KEY_FOR_KEYBOARD_HEIGHT, i10);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(KEYBOARD_HEIGHT_CHANGE_EVENT, writableMapCreateMap);
    }

    @Override // Ca.n
    public Activity onReturnActivity() {
        return getCurrentActivity();
    }

    @Override // Ca.o
    public void onScreenChange(j jVar) {
        if (this.reactContext.hasActiveReactInstance()) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean(KEY_FOR_IS_LANDSCAPE, jVar.f1389a);
            writableMapCreateMap.putString(KEY_FOR_ORIENTATION, jVar.f1391c);
            writableMapCreateMap.putMap(KEY_FOR_WINDOW, frameToWritableMap(jVar.f1393e));
            writableMapCreateMap.putMap(KEY_FOR_STATUS_BAR, frameToWritableMap(jVar.f1394f));
            writableMapCreateMap.putMap(KEY_FOR_CONTENT, frameToWritableMap(jVar.f1395g));
            writableMapCreateMap.putMap(KEY_FOR_NAVIGATION_BAR, frameToWritableMap(jVar.f1396h));
            writableMapCreateMap.putMap(KEY_FOR_SAFE_AREA_INSETS, insetsToWritableMap(jVar.f1397i));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(EVENT, writableMapCreateMap);
        }
    }

    @ReactMethod
    public void pauseUpdates() {
        m.k().v();
    }

    @ReactMethod
    public void resumeUpdates() {
        m.k().w();
    }

    @ReactMethod
    public void setRootViewBackgroundColor(int i10) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        currentActivity.runOnUiThread(new a(currentActivity, i10));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
