package com.mrousavy.camera.react;

import V9.AbstractC1139c;
import V9.C1145i;
import V9.u0;
import V9.x0;
import X9.TakeSnapshotOptions;
import android.content.ComponentCallbacks2;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.J0;
import com.mrousavy.camera.frameprocessors.VisionCameraInstaller;
import com.mrousavy.camera.frameprocessors.VisionCameraProxy;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p017ae.C1311i;
import p017ae.C1321n;
import p017ae.C1326p0;
import p017ae.InterfaceC1317l;
import p017ae.M;
import p017ae.N;
import p262qc.E;

/* JADX INFO: compiled from: CameraViewModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = "CameraView")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b!\u0010\"J'\u0010$\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b$\u0010\"J'\u0010'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b+\u0010*J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b,\u0010*J\u001f\u0010-\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b-\u0010*J'\u0010/\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020\u000bH\u0007¢\u0006\u0004\b0\u0010\u001bJ\u000f\u00101\u001a\u00020\u000bH\u0007¢\u0006\u0004\b1\u0010\u001bJ\u000f\u00102\u001a\u00020\u000bH\u0007¢\u0006\u0004\b2\u0010\u001bJ\u0017\u00103\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b6\u00104R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/mrousavy/camera/react/CameraViewModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "viewId", "Lcom/mrousavy/camera/react/o;", "findCameraView", "(ILwc/d;)Ljava/lang/Object;", "", "permission", "", "canRequestPermission", "(Ljava/lang/String;)Z", "LX9/k;", "getPermission", "(Ljava/lang/String;)LX9/k;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lqc/E;", "requestPermission", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "invalidate", "()V", "getName", "()Ljava/lang/String;", "installFrameProcessorBindings", "()Z", "viewTag", "Lcom/facebook/react/bridge/ReadableMap;", "options", "takePhoto", "(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "jsOptions", "takeSnapshot", "Lcom/facebook/react/bridge/Callback;", "onRecordCallback", "startRecording", "(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V", "pauseRecording", "(ILcom/facebook/react/bridge/Promise;)V", "resumeRecording", "stopRecording", "cancelRecording", "point", "focus", "getCameraPermissionStatus", "getMicrophonePermissionStatus", "getLocationPermissionStatus", "requestCameraPermission", "(Lcom/facebook/react/bridge/Promise;)V", "requestMicrophonePermission", "requestLocationPermission", "Lae/M;", "backgroundCoroutineScope", "Lae/M;", "Companion", "a", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CameraViewModule extends ReactContextBaseJavaModule {
    public static final String TAG = "CameraView";
    private final M backgroundCoroutineScope;
    private static int sharedRequestCode = 10;

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$cancelRecording$1", f = "CameraViewModule.kt", l = {172}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29199q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f29201v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Promise f29202w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, Promise promise, p352wc.d<? super b> dVar) {
            super(2, dVar);
            this.f29201v = i10;
            this.f29202w = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new b(this.f29201v, this.f29202w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            Object objE = p367xc.b.e();
            int i10 = this.f29199q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i11 = this.f29201v;
                this.f29199q = 1;
                obj = cameraViewModule.findCameraView(i11, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            o oVar = (o) obj;
            Promise promise = this.f29202w;
            try {
                w.c(oVar);
                promise.resolve(null);
            } catch (Throwable th) {
                th.printStackTrace();
                AbstractC1139c u0Var = th instanceof AbstractC1139c ? th : new u0(th);
                promise.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: runOnUiThread.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1317l f29203q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f29204u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ CameraViewModule f29205v;

        public c(InterfaceC1317l interfaceC1317l, int i10, CameraViewModule cameraViewModule) {
            this.f29203q = interfaceC1317l;
            this.f29204u = i10;
            this.f29205v = cameraViewModule;
        }

        @Override // java.lang.Runnable
        public final void run() throws x0 {
            if (this.f29203q.isCancelled()) {
                throw new CancellationException();
            }
            Log.d("CameraView", "Finding view " + this.f29204u + "...");
            ReactApplicationContext reactApplicationContext = this.f29205v.getReactApplicationContext();
            if (reactApplicationContext == null) {
                throw new Error("React Context was null!");
            }
            UIManager uIManagerG = J0.g(reactApplicationContext, 1);
            if (uIManagerG == null) {
                throw new Error("UIManager not found!");
            }
            View viewResolveView = uIManagerG.resolveView(this.f29204u);
            o oVar = viewResolveView instanceof o ? (o) viewResolveView : null;
            if (oVar == null) {
                throw new x0(this.f29204u);
            }
            Log.d("CameraView", "Found view " + this.f29204u + "!");
            this.f29203q.resumeWith(p262qc.o.b(oVar));
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$focus$1", f = "CameraViewModule.kt", l = {183, 185}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f29206q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29207u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f29209w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Promise f29210x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ ReadableMap f29211y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10, Promise promise, ReadableMap readableMap, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f29209w = i10;
            this.f29210x = promise;
            this.f29211y = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new d(this.f29209w, this.f29210x, this.f29211y, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0054  */
        /* JADX WARN: Code duplicated, block: B:30:0x0057  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            o oVar;
            Promise promise;
            ReadableMap readableMap;
            Promise promise2;
            AbstractC1139c u0Var;
            Object objE = p367xc.b.e();
            int i10 = this.f29207u;
            try {
                if (i10 == 0) {
                    p262qc.p.b(obj);
                    CameraViewModule cameraViewModule = CameraViewModule.this;
                    int i11 = this.f29209w;
                    this.f29207u = 1;
                    obj = cameraViewModule.findCameraView(i11, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        promise2 = (Promise) this.f29206q;
                        try {
                            p262qc.p.b(obj);
                            promise2.resolve(null);
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (th instanceof AbstractC1139c) {
                                u0Var = th;
                            } else {
                                u0Var = new u0(th);
                            }
                            promise2.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
                        }
                        return E.f45250a;
                    }
                    p262qc.p.b(obj);
                }
                this.f29206q = promise;
                this.f29207u = 2;
                if (t.a(oVar, readableMap, this) == objE) {
                    return objE;
                }
                promise2 = promise;
                promise2.resolve(null);
                return E.f45250a;
            } catch (Throwable th2) {
                th = th2;
                promise2 = promise;
                th.printStackTrace();
                if (th instanceof AbstractC1139c) {
                    u0Var = th;
                } else {
                    u0Var = new u0(th);
                }
                promise2.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
            }
            oVar = (o) obj;
            promise = this.f29210x;
            readableMap = this.f29211y;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$pauseRecording$1", f = "CameraViewModule.kt", l = {140}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f29212q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29213u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Promise f29214v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ CameraViewModule f29215w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f29216x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Promise promise, CameraViewModule cameraViewModule, int i10, p352wc.d<? super e> dVar) {
            super(2, dVar);
            this.f29214v = promise;
            this.f29215w = cameraViewModule;
            this.f29216x = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new e(this.f29214v, this.f29215w, this.f29216x, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((e) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0048  */
        /* JADX WARN: Code duplicated, block: B:24:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Promise promise;
            AbstractC1139c th;
            AbstractC1139c u0Var;
            Object objE = p367xc.b.e();
            int i10 = this.f29213u;
            if (i10 == 0) {
                p262qc.p.b(obj);
                Promise promise2 = this.f29214v;
                CameraViewModule cameraViewModule = this.f29215w;
                int i11 = this.f29216x;
                try {
                    this.f29212q = promise2;
                    this.f29213u = 1;
                    Object objFindCameraView = cameraViewModule.findCameraView(i11, this);
                    if (objFindCameraView == objE) {
                        return objE;
                    }
                    promise = promise2;
                    obj = objFindCameraView;
                } catch (Throwable th2) {
                    promise = promise2;
                    th = th2;
                    th.printStackTrace();
                    if (th instanceof AbstractC1139c) {
                        u0Var = th;
                    } else {
                        u0Var = new u0(th);
                    }
                    promise.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise = (Promise) this.f29212q;
                try {
                    p262qc.p.b(obj);
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                    if (th instanceof AbstractC1139c) {
                        u0Var = th;
                    } else {
                        u0Var = new u0(th);
                    }
                    promise.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
                }
            }
            w.d((o) obj);
            promise.resolve(null);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$resumeRecording$1", f = "CameraViewModule.kt", l = {150}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29217q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f29219v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Promise f29220w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10, Promise promise, p352wc.d<? super f> dVar) {
            super(2, dVar);
            this.f29219v = i10;
            this.f29220w = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new f(this.f29219v, this.f29220w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((f) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            Object objE = p367xc.b.e();
            int i10 = this.f29217q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i11 = this.f29219v;
                this.f29217q = 1;
                obj = cameraViewModule.findCameraView(i11, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            o oVar = (o) obj;
            Promise promise = this.f29220w;
            try {
                w.e(oVar);
                promise.resolve(null);
            } catch (Throwable th) {
                th.printStackTrace();
                AbstractC1139c u0Var = th instanceof AbstractC1139c ? th : new u0(th);
                promise.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$startRecording$1", f = "CameraViewModule.kt", l = {121}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29221q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f29223v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ReadableMap f29224w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Callback f29225x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i10, ReadableMap readableMap, Callback callback, p352wc.d<? super g> dVar) {
            super(2, dVar);
            this.f29223v = i10;
            this.f29224w = readableMap;
            this.f29225x = callback;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new g(this.f29223v, this.f29224w, this.f29225x, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((g) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            Object objE = p367xc.b.e();
            int i10 = this.f29221q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i11 = this.f29223v;
                this.f29221q = 1;
                obj = cameraViewModule.findCameraView(i11, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            o oVar = (o) obj;
            try {
                X9.p.Companion companion = X9.p.INSTANCE;
                ReactApplicationContext reactApplicationContext = CameraViewModule.this.getReactApplicationContext();
                kotlin.jvm.internal.l.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                w.f(oVar, companion.a(reactApplicationContext, this.f29224w), this.f29225x);
            } catch (AbstractC1139c e10) {
                this.f29225x.invoke(null, p013aa.a.c(e10.getDomain() + "/" + e10.getId(), e10.getMessage(), e10, null, 8, null));
            } catch (Throwable th) {
                this.f29225x.invoke(null, p013aa.a.c("capture/unknown", "An unknown error occurred while trying to start a video recording! " + th.getMessage(), th, null, 8, null));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$stopRecording$1", f = "CameraViewModule.kt", l = {161}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29226q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f29228v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Promise f29229w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i10, Promise promise, p352wc.d<? super h> dVar) {
            super(2, dVar);
            this.f29228v = i10;
            this.f29229w = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new h(this.f29228v, this.f29229w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((h) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            Object objE = p367xc.b.e();
            int i10 = this.f29226q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i11 = this.f29228v;
                this.f29226q = 1;
                obj = cameraViewModule.findCameraView(i11, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            o oVar = (o) obj;
            Promise promise = this.f29229w;
            try {
                w.i(oVar);
                promise.resolve(null);
            } catch (Throwable th) {
                th.printStackTrace();
                AbstractC1139c u0Var = th instanceof AbstractC1139c ? th : new u0(th);
                promise.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$takePhoto$1", f = "CameraViewModule.kt", l = {94, 96}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f29230q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29231u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f29233w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Promise f29234x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ ReadableMap f29235y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i10, Promise promise, ReadableMap readableMap, p352wc.d<? super i> dVar) {
            super(2, dVar);
            this.f29233w = i10;
            this.f29234x = promise;
            this.f29235y = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new i(this.f29233w, this.f29234x, this.f29235y, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((i) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0053  */
        /* JADX WARN: Code duplicated, block: B:29:0x0056  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            o oVar;
            Promise promise;
            ReadableMap readableMap;
            Promise promise2;
            AbstractC1139c u0Var;
            Object objE = p367xc.b.e();
            int i10 = this.f29231u;
            try {
                if (i10 == 0) {
                    p262qc.p.b(obj);
                    CameraViewModule cameraViewModule = CameraViewModule.this;
                    int i11 = this.f29233w;
                    this.f29231u = 1;
                    obj = cameraViewModule.findCameraView(i11, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        promise2 = (Promise) this.f29230q;
                        try {
                            p262qc.p.b(obj);
                            promise2.resolve(obj);
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (th instanceof AbstractC1139c) {
                                u0Var = th;
                            } else {
                                u0Var = new u0(th);
                            }
                            promise2.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
                        }
                        return E.f45250a;
                    }
                    p262qc.p.b(obj);
                }
                this.f29230q = promise;
                this.f29231u = 2;
                obj = x.a(oVar, readableMap, this);
                if (obj == objE) {
                    return objE;
                }
                promise2 = promise;
                promise2.resolve(obj);
                return E.f45250a;
            } catch (Throwable th2) {
                th = th2;
                promise2 = promise;
                th.printStackTrace();
                if (th instanceof AbstractC1139c) {
                    u0Var = th;
                } else {
                    u0Var = new u0(th);
                }
                promise2.reject(u0Var.getDomain() + "/" + u0Var.getId(), u0Var.getMessage(), u0Var.getCause());
            }
            oVar = (o) obj;
            promise = this.f29234x;
            readableMap = this.f29235y;
        }
    }

    /* JADX INFO: compiled from: CameraViewModule.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraViewModule$takeSnapshot$1", f = "CameraViewModule.kt", l = {104}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29236q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f29238v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ReadableMap f29239w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Promise f29240x;

        /* JADX INFO: compiled from: runOnUiThread.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ CameraViewModule f29241q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ ReadableMap f29242u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ o f29243v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ Promise f29244w;

            public a(CameraViewModule cameraViewModule, ReadableMap readableMap, o oVar, Promise promise) {
                this.f29241q = cameraViewModule;
                this.f29242u = readableMap;
                this.f29243v = oVar;
                this.f29244w = promise;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TakeSnapshotOptions.Companion companion = TakeSnapshotOptions.INSTANCE;
                    ReactApplicationContext reactApplicationContext = this.f29241q.getReactApplicationContext();
                    kotlin.jvm.internal.l.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                    this.f29244w.resolve(y.a(this.f29243v, companion.a(reactApplicationContext, this.f29242u)));
                } catch (Throwable th) {
                    this.f29244w.reject(th);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i10, ReadableMap readableMap, Promise promise, p352wc.d<? super j> dVar) {
            super(2, dVar);
            this.f29238v = i10;
            this.f29239w = readableMap;
            this.f29240x = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return CameraViewModule.this.new j(this.f29238v, this.f29239w, this.f29240x, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((j) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws x0 {
            Object objE = p367xc.b.e();
            int i10 = this.f29236q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i11 = this.f29238v;
                this.f29236q = 1;
                obj = cameraViewModule.findCameraView(i11, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            o oVar = (o) obj;
            CameraViewModule cameraViewModule2 = CameraViewModule.this;
            ReadableMap readableMap = this.f29239w;
            Promise promise = this.f29240x;
            if (UiThreadUtil.isOnUiThread()) {
                try {
                    TakeSnapshotOptions.Companion companion = TakeSnapshotOptions.INSTANCE;
                    ReactApplicationContext reactApplicationContext = cameraViewModule2.getReactApplicationContext();
                    kotlin.jvm.internal.l.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                    promise.resolve(y.a(oVar, companion.a(reactApplicationContext, readableMap)));
                } catch (Throwable th) {
                    promise.reject(th);
                }
            } else {
                UiThreadUtil.runOnUiThread(new a(cameraViewModule2, readableMap, oVar, promise));
            }
            return E.f45250a;
        }
    }

    static {
        try {
            System.loadLibrary("VisionCamera");
        } catch (UnsatisfiedLinkError e10) {
            Log.e("VisionCameraProxy", "Failed to load VisionCamera C++ library!", e10);
            throw e10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraViewModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.backgroundCoroutineScope = N.a(C1326p0.c(C1145i.INSTANCE.b()));
    }

    private final boolean canRequestPermission(String permission) {
        ComponentCallbacks2 currentActivity = getCurrentActivity();
        p331v6.f fVar = currentActivity instanceof p331v6.f ? (p331v6.f) currentActivity : null;
        if (fVar != null) {
            return fVar.shouldShowRequestPermissionRationale(permission);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findCameraView(int i10, p352wc.d<? super o> dVar) throws x0 {
        if (!UiThreadUtil.isOnUiThread()) {
            C1321n c1321n = new C1321n(p367xc.b.c(dVar), 1);
            c1321n.F();
            UiThreadUtil.runOnUiThread(new c(c1321n, i10, this));
            Object objZ = c1321n.z();
            if (objZ == p367xc.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objZ;
        }
        Log.d("CameraView", "Finding view " + i10 + "...");
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null) {
            throw new Error("React Context was null!");
        }
        UIManager uIManagerG = J0.g(reactApplicationContext, 1);
        if (uIManagerG == null) {
            throw new Error("UIManager not found!");
        }
        View viewResolveView = uIManagerG.resolveView(i10);
        o oVar = viewResolveView instanceof o ? (o) viewResolveView : null;
        if (oVar == null) {
            throw new x0(i10);
        }
        Log.d("CameraView", "Found view " + i10 + "!");
        return oVar;
    }

    private final X9.k getPermission(String permission) {
        X9.k kVarA = X9.k.INSTANCE.a(androidx.core.content.b.a(getReactApplicationContext(), permission));
        return (kVarA == X9.k.DENIED && canRequestPermission(permission)) ? X9.k.NOT_DETERMINED : kVarA;
    }

    private final void requestPermission(String permission, final Promise promise) {
        ComponentCallbacks2 currentActivity = getReactApplicationContext().getCurrentActivity();
        if (!(currentActivity instanceof p331v6.f)) {
            promise.reject("NO_ACTIVITY", "No PermissionAwareActivity was found! Make sure the app has launched before calling this function.");
            return;
        }
        final int i10 = sharedRequestCode;
        sharedRequestCode = i10 + 1;
        ((p331v6.f) currentActivity).l(new String[]{permission}, i10, new p331v6.g() { // from class: com.mrousavy.camera.react.q
            @Override // p331v6.g
            public final boolean onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
                return CameraViewModule.requestPermission$lambda$1(i10, promise, i11, strArr, iArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestPermission$lambda$1(int i10, Promise promise, int i11, String[] strArr, int[] grantResults) {
        kotlin.jvm.internal.l.g(strArr, "<unused var>");
        kotlin.jvm.internal.l.g(grantResults, "grantResults");
        if (i11 != i10) {
            return false;
        }
        promise.resolve(X9.k.INSTANCE.a(!(grantResults.length == 0) ? grantResults[0] : -1).getUnionValue());
        return true;
    }

    @ReactMethod
    public final void cancelRecording(int viewTag, Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new b(viewTag, promise, null), 3, null);
    }

    @ReactMethod
    public final void focus(int viewTag, ReadableMap point, Promise promise) {
        kotlin.jvm.internal.l.g(point, "point");
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new d(viewTag, promise, point, null), 3, null);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String getCameraPermissionStatus() {
        return getPermission("android.permission.CAMERA").getUnionValue();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String getLocationPermissionStatus() {
        X9.k permission = getPermission("android.permission.ACCESS_FINE_LOCATION");
        return permission == X9.k.GRANTED ? permission.getUnionValue() : getPermission("android.permission.ACCESS_COARSE_LOCATION").getUnionValue();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String getMicrophonePermissionStatus() {
        return getPermission("android.permission.RECORD_AUDIO").getUnionValue();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CameraView";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final boolean installFrameProcessorBindings() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.l.f(reactApplicationContext, "getReactApplicationContext(...)");
            VisionCameraInstaller.install(new VisionCameraProxy(reactApplicationContext));
            return true;
        } catch (Error e10) {
            Log.e("CameraView", "Failed to install Frame Processor JSI Bindings!", e10);
            return false;
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        if (N.f(this.backgroundCoroutineScope)) {
            N.d(this.backgroundCoroutineScope, "CameraViewModule has been destroyed.", null, 2, null);
        }
    }

    @ReactMethod
    public final void pauseRecording(int viewTag, Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new e(promise, this, viewTag, null), 3, null);
    }

    @ReactMethod
    public final void requestCameraPermission(Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        requestPermission("android.permission.CAMERA", promise);
    }

    @ReactMethod
    public final void requestLocationPermission(Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        requestPermission("android.permission.ACCESS_FINE_LOCATION", promise);
    }

    @ReactMethod
    public final void requestMicrophonePermission(Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        requestPermission("android.permission.RECORD_AUDIO", promise);
    }

    @ReactMethod
    public final void resumeRecording(int viewTag, Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new f(viewTag, promise, null), 3, null);
    }

    @ReactMethod
    public final void startRecording(int viewTag, ReadableMap jsOptions, Callback onRecordCallback) {
        kotlin.jvm.internal.l.g(jsOptions, "jsOptions");
        kotlin.jvm.internal.l.g(onRecordCallback, "onRecordCallback");
        C1311i.d(this.backgroundCoroutineScope, null, null, new g(viewTag, jsOptions, onRecordCallback, null), 3, null);
    }

    @ReactMethod
    public final void stopRecording(int viewTag, Promise promise) {
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new h(viewTag, promise, null), 3, null);
    }

    @ReactMethod
    public final void takePhoto(int viewTag, ReadableMap options, Promise promise) {
        kotlin.jvm.internal.l.g(options, "options");
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new i(viewTag, promise, options, null), 3, null);
    }

    @ReactMethod
    public final void takeSnapshot(int viewTag, ReadableMap jsOptions, Promise promise) {
        kotlin.jvm.internal.l.g(jsOptions, "jsOptions");
        kotlin.jvm.internal.l.g(promise, "promise");
        C1311i.d(this.backgroundCoroutineScope, null, null, new j(viewTag, jsOptions, promise, null), 3, null);
    }
}
