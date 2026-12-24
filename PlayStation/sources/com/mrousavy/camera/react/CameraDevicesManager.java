package com.mrousavy.camera.react;

import V9.C1138b;
import V9.C1145i;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import p017ae.C1311i;
import p017ae.C1326p0;
import p017ae.M;
import p017ae.N;
import p262qc.E;
import p277rc.C3175i;
import p277rc.I;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: CameraDevicesManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001)\u0018\u0000 ,2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u001d\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/mrousavy/camera/react/CameraDevicesManager;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/ReadableArray;", "getDevicesJson", "()Lcom/facebook/react/bridge/ReadableArray;", "", "getName", "()Ljava/lang/String;", "Lqc/E;", "initialize", "()V", "invalidate", "sendAvailableDevicesChangedEvent", "", "", "getConstants", "()Ljava/util/Map;", "eventName", "addListener", "(Ljava/lang/String;)V", "", "count", "removeListeners", "(I)V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ExecutorService;", "Lae/M;", "coroutineScope", "Lae/M;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "LT/h;", "cameraProvider", "LT/h;", "com/mrousavy/camera/react/CameraDevicesManager$b", "callback", "Lcom/mrousavy/camera/react/CameraDevicesManager$b;", "Companion", "a", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CameraDevicesManager extends ReactContextBaseJavaModule {
    private static final String TAG = "CameraDevices";
    private final b callback;
    private final CameraManager cameraManager;
    private T.h cameraProvider;
    private final M coroutineScope;
    private final ExecutorService executor;
    private final ReactApplicationContext reactContext;

    /* JADX INFO: compiled from: CameraDevicesManager.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tR$\u0010\u000e\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00020\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"com/mrousavy/camera/react/CameraDevicesManager$b", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "", "cameraId", "", "a", "(Ljava/lang/String;)Z", "Lqc/E;", "onCameraAvailable", "(Ljava/lang/String;)V", "onCameraUnavailable", "", "kotlin.jvm.PlatformType", "Ljava/util/List;", "deviceIds", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private List<String> deviceIds;

        b() throws CameraAccessException {
            String[] cameraIdList = CameraDevicesManager.this.cameraManager.getCameraIdList();
            kotlin.jvm.internal.l.f(cameraIdList, "getCameraIdList(...)");
            this.deviceIds = C3175i.z0(cameraIdList);
        }

        private final boolean a(String cameraId) {
            try {
                CameraDevicesManager.this.cameraManager.getCameraCharacteristics(cameraId);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String cameraId) {
            kotlin.jvm.internal.l.g(cameraId, "cameraId");
            Log.i(CameraDevicesManager.TAG, "Camera #" + cameraId + " is now available.");
            if (this.deviceIds.contains(cameraId)) {
                return;
            }
            this.deviceIds.add(cameraId);
            CameraDevicesManager.this.sendAvailableDevicesChangedEvent();
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String cameraId) {
            kotlin.jvm.internal.l.g(cameraId, "cameraId");
            Log.i(CameraDevicesManager.TAG, "Camera #" + cameraId + " is now unavailable.");
            if (!this.deviceIds.contains(cameraId) || a(cameraId)) {
                return;
            }
            this.deviceIds.remove(cameraId);
            CameraDevicesManager.this.sendAvailableDevicesChangedEvent();
        }
    }

    /* JADX INFO: compiled from: CameraDevicesManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraDevicesManager$initialize$1", f = "CameraDevicesManager.kt", l = {66}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f29196q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29197u;

        c(p352wc.d<? super c> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraDevicesManager.this.new c(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            CameraDevicesManager cameraDevicesManager;
            Object objE = p367xc.b.e();
            int i10 = this.f29197u;
            try {
                if (i10 == 0) {
                    p262qc.p.b(obj);
                    Log.i(CameraDevicesManager.TAG, "Initializing ProcessCameraProvider...");
                    CameraDevicesManager cameraDevicesManager2 = CameraDevicesManager.this;
                    com.google.common.util.concurrent.q<T.h> qVarB = T.h.INSTANCE.b(cameraDevicesManager2.reactContext);
                    ExecutorService executorService = CameraDevicesManager.this.executor;
                    this.f29196q = cameraDevicesManager2;
                    this.f29197u = 1;
                    Object objA = W9.f.a(qVarB, executorService, this);
                    if (objA == objE) {
                        return objE;
                    }
                    cameraDevicesManager = cameraDevicesManager2;
                    obj = objA;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cameraDevicesManager = (CameraDevicesManager) this.f29196q;
                    p262qc.p.b(obj);
                }
                cameraDevicesManager.cameraProvider = (T.h) obj;
                Log.i(CameraDevicesManager.TAG, "Successfully initialized!");
            } catch (Throwable th) {
                Log.e(CameraDevicesManager.TAG, "Failed to initialize ProcessCameraProvider/ExtensionsManager! Error: " + th.getMessage(), th);
            }
            CameraDevicesManager.this.sendAvailableDevicesChangedEvent();
            return E.f45250a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraDevicesManager(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        ExecutorService executorServiceB = C1145i.INSTANCE.b();
        this.executor = executorServiceB;
        this.coroutineScope = N.a(C1326p0.c(executorServiceB));
        Object systemService = reactContext.getSystemService("camera");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        this.cameraManager = (CameraManager) systemService;
        this.callback = new b();
    }

    private final ReadableArray getDevicesJson() {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        T.h hVar = this.cameraProvider;
        if (hVar == null) {
            kotlin.jvm.internal.l.d(writableArrayCreateArray);
            return writableArrayCreateArray;
        }
        Iterator<T> it = hVar.d().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(new C1138b((InterfaceC3250o) it.next()).l());
        }
        kotlin.jvm.internal.l.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    @ReactMethod
    public final void addListener(String eventName) {
        kotlin.jvm.internal.l.g(eventName, "eventName");
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        ReadableArray devicesJson = getDevicesJson();
        ReadableMap map = devicesJson.size() > 0 ? devicesJson.getMap(0) : null;
        return I.m(p262qc.t.a("availableCameraDevices", devicesJson), p262qc.t.a("userPreferredCameraDevice", map != null ? map.toHashMap() : null));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        this.cameraManager.registerAvailabilityCallback(this.callback, (Handler) null);
        C1311i.d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.cameraManager.unregisterAvailabilityCallback(this.callback);
        super.invalidate();
    }

    public final void sendAvailableDevicesChangedEvent() {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("CameraDevicesChanged", getDevicesJson());
    }

    @ReactMethod
    public final void removeListeners(int count) {
    }
}
