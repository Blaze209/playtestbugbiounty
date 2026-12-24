package com.playstation.pushcluster;

import Fc.o;
import Yd.i;
import android.util.ArrayMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.playstation.pushcluster.PushClusterModule;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;
import p017ae.AbstractC1322n0;
import p017ae.C1311i;
import p017ae.C1326p0;
import p017ae.InterfaceC1341x0;
import p017ae.M;
import p262qc.E;
import p262qc.n;
import p262qc.p;
import p262qc.t;
import p277rc.I;
import p352wc.g;
import p365xa.C3311a;
import p365xa.D;
import p365xa.MockWebSocketTransitionResult;
import p365xa.z;

/* JADX INFO: compiled from: PushClusterModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001BB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\u0016\u0010\"J\u001f\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b+\u0010,J3\u00101\u001a\u00020&2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/playstation/pushcluster/PushClusterModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lae/M;", "Lcom/playstation/pushcluster/a;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lqc/E;", "emitConnectionStateChanged", "()V", "Lorg/json/JSONObject;", "object", "fixJsonObject", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "array", "fixJsonArray", "(Lorg/json/JSONArray;)Lorg/json/JSONArray;", "", "getName", "()Ljava/lang/String;", "initialize", "invalidate", "message", "onWebSocketMessageReceived", "(Ljava/lang/String;)V", "onConnectionStatusChanged", "json", "fixJson", "(Ljava/lang/String;)Ljava/lang/String;", "npEnv", "Lcom/facebook/react/bridge/ReadableMap;", "baseUrlOverrides", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "accountId", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lae/x0;", "start", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Lae/x0;", "stop", "(Lcom/facebook/react/bridge/Promise;)Lae/x0;", "getMockWebSocketState", "(Lcom/facebook/react/bridge/Promise;)V", "", "enabled", "mockWebSocketUrl", "sessionId", "setMockWebSocketEnabled", "(ZLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Lae/x0;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEventEmitter", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "Lae/n0;", "dispatcher", "Lae/n0;", "Ljava/util/concurrent/atomic/AtomicLong;", "connectionStateRevision", "Ljava/util/concurrent/atomic/AtomicLong;", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "Companion", "a", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushClusterModule extends ReactContextBaseJavaModule implements M, a {
    public static final String NAME = "PushCluster";
    private final AtomicLong connectionStateRevision;
    private final AbstractC1322n0 dispatcher;
    private final NativeTelemetryEventEmitter nativeTelemetryEventEmitter;
    private final ReactApplicationContext reactContext;

    /* JADX INFO: compiled from: PushClusterModule.kt */
    @f(c = "com.playstation.pushcluster.PushClusterModule$setMockWebSocketEnabled$1", f = "PushClusterModule.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29622q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f29623u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f29624v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f29625w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f29626x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ PushClusterModule f29627y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Promise promise, boolean z10, String str, String str2, PushClusterModule pushClusterModule, p352wc.d<? super b> dVar) {
            super(2, dVar);
            this.f29623u = promise;
            this.f29624v = z10;
            this.f29625w = str;
            this.f29626x = str2;
            this.f29627y = pushClusterModule;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new b(this.f29623u, this.f29624v, this.f29625w, this.f29626x, this.f29627y, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29622q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            this.f29623u.resolve(D.b(new MockWebSocketTransitionResult(false, "PUSH_CLUSTER_MOCK_SOCKET_UNSUPPORTED", "Mock WebSocket controls are unavailable in production builds")));
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PushClusterModule.kt */
    @f(c = "com.playstation.pushcluster.PushClusterModule$start$1", f = "PushClusterModule.kt", l = {148}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29628q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f29629u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Promise f29630v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Promise promise, p352wc.d<? super c> dVar) {
            super(2, dVar);
            this.f29629u = str;
            this.f29630v = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new c(this.f29629u, this.f29630v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f29628q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    z zVar = z.f49604a;
                    String str = this.f29629u;
                    this.f29628q = 1;
                    if (zVar.a0(str, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                this.f29630v.resolve(kotlin.coroutines.jvm.internal.b.b(0));
            } catch (Exception unused) {
                this.f29630v.resolve(kotlin.coroutines.jvm.internal.b.b(0));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PushClusterModule.kt */
    @f(c = "com.playstation.pushcluster.PushClusterModule$stop$1", f = "PushClusterModule.kt", l = {159}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29631q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f29632u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Promise promise, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f29632u = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new d(this.f29632u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f29631q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    z zVar = z.f49604a;
                    this.f29631q = 1;
                    if (zVar.p0(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                this.f29632u.resolve(kotlin.coroutines.jvm.internal.b.b(0));
            } catch (Exception unused) {
                this.f29632u.resolve(kotlin.coroutines.jvm.internal.b.b(0));
            }
            return E.f45250a;
        }
    }

    static {
        System.loadLibrary("push_cluster");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushClusterModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.nativeTelemetryEventEmitter = new NativeTelemetryEventEmitter(reactContext);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.dispatcher = C1326p0.c(executorServiceNewSingleThreadExecutor);
        this.connectionStateRevision = new AtomicLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitConnectionStateChanged() {
        long jIncrementAndGet = this.connectionStateRevision.incrementAndGet();
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("revision", jIncrementAndGet);
        E e10 = E.f45250a;
        rCTDeviceEventEmitter.emit("PushClusterConnectionStateChanged", writableMapCreateMap);
    }

    private final JSONArray fixJsonArray(JSONArray array) {
        ArrayList arrayList = new ArrayList();
        int length = array.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = array.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(fixJsonObject(jSONObjectOptJSONObject));
            } else {
                JSONArray jSONArrayOptJSONArray = array.optJSONArray(i10);
                if (jSONArrayOptJSONArray != null) {
                    arrayList.add(fixJsonArray(jSONArrayOptJSONArray));
                } else {
                    arrayList.add(array.get(i10));
                }
            }
        }
        return new JSONArray((Collection) arrayList);
    }

    private final JSONObject fixJsonObject(JSONObject object) {
        ArrayMap arrayMap = new ArrayMap();
        Iterator<String> itKeys = object.keys();
        kotlin.jvm.internal.l.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = object.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                arrayMap.put(next, fixJsonObject(jSONObjectOptJSONObject));
            } else {
                JSONArray jSONArrayOptJSONArray = object.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    arrayMap.put(next, fixJsonArray(jSONArrayOptJSONArray));
                } else if (object.optDouble(next) != Double.NaN && kotlin.jvm.internal.l.c(next, "accountId")) {
                    arrayMap.put(next, object.getString(next));
                } else {
                    arrayMap.put(next, object.get(next));
                }
            }
        }
        return new JSONObject(arrayMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initialize$lambda$1(Map.Entry it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.getValue() instanceof String;
    }

    public final String fixJson(String json) {
        kotlin.jvm.internal.l.g(json, "json");
        try {
            String string = fixJsonObject(new JSONObject(json)).toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return string;
        } catch (Throwable unused) {
            return json;
        }
    }

    @Override // p017ae.M
    public g getCoroutineContext() {
        return this.dispatcher;
    }

    @ReactMethod
    public final void getMockWebSocketState(Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("enabled", C3311a.f49578a.a());
        writableMapCreateMap.putString("connectionStatus", z.f49604a.H());
        writableMapCreateMap.putDouble("revision", this.connectionStateRevision.get());
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        z zVar = z.f49604a;
        zVar.J(this.reactContext, this.nativeTelemetryEventEmitter);
        zVar.A(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        z.f49604a.V(this);
        super.invalidate();
    }

    @Override // com.playstation.pushcluster.a
    public void onConnectionStatusChanged() {
        emitConnectionStateChanged();
    }

    @Override // com.playstation.pushcluster.a
    public void onSessionTimeoutTimerExpired() {
        a.C0356a.b(this);
    }

    @Override // com.playstation.pushcluster.a
    public void onWebSocketMessageReceived(String message) {
        kotlin.jvm.internal.l.g(message, "message");
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("WebSocketMessageReceived", fixJson(message));
    }

    @ReactMethod
    public final InterfaceC1341x0 setMockWebSocketEnabled(boolean enabled, String mockWebSocketUrl, String sessionId, Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        return C1311i.d(this, null, null, new b(promise, enabled, mockWebSocketUrl, sessionId, this, null), 3, null);
    }

    @ReactMethod
    public final InterfaceC1341x0 start(String accountId, Promise promise) {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        kotlin.jvm.internal.l.g(promise, "promise");
        return C1311i.d(this, null, null, new c(accountId, promise, null), 3, null);
    }

    @ReactMethod
    public final InterfaceC1341x0 stop(Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        return C1311i.d(this, null, null, new d(promise, null), 3, null);
    }

    @ReactMethod
    public final void initialize(String npEnv, ReadableMap baseUrlOverrides) {
        Map mapH;
        Iterator<Map.Entry<String, Object>> entryIterator;
        i iVarC;
        i<Map.Entry> iVarQ;
        kotlin.jvm.internal.l.g(npEnv, "npEnv");
        if (baseUrlOverrides != null && (entryIterator = baseUrlOverrides.getEntryIterator()) != null && (iVarC = Yd.l.c(entryIterator)) != null && (iVarQ = Yd.l.q(iVarC, new Function1() { // from class: xa.C
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PushClusterModule.initialize$lambda$1((Map.Entry) obj));
            }
        })) != null) {
            mapH = new LinkedHashMap();
            for (Map.Entry entry : iVarQ) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type kotlin.String");
                n nVarA = t.a(key, (String) value);
                mapH.put(nVarA.c(), nVarA.d());
            }
        } else {
            mapH = I.h();
        }
        WebApiConfig.c(WebApiConfig.f29633a, npEnv, mapH, this.nativeTelemetryEventEmitter, null, 8, null);
    }
}
