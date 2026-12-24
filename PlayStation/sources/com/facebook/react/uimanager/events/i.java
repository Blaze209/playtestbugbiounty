package com.facebook.react.uimanager.events;

import android.os.Handler;
import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.J0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: FabricEventDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Handler f25364A = UiThreadUtil.getUiThreadHandler();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactEventEmitter f25365q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ReactApplicationContext f25366u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CopyOnWriteArrayList<g> f25367v = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CopyOnWriteArrayList<com.facebook.react.uimanager.events.a> f25368w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final c f25369x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25370y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Runnable f25371z = new a();

    /* JADX INFO: compiled from: FabricEventDispatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f25370y = false;
            X6.a.c(0L, "BatchEventDispatchedListeners");
            try {
                Iterator it = i.this.f25368w.iterator();
                while (it.hasNext()) {
                    ((com.facebook.react.uimanager.events.a) it.next()).onBatchEventDispatched();
                }
                X6.a.i(0L);
            } catch (Throwable th) {
                X6.a.i(0L);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: FabricEventDispatcher.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.p();
        }
    }

    /* JADX INFO: compiled from: FabricEventDispatcher.java */
    private class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private volatile boolean f25374q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f25375u;

        /* JADX INFO: compiled from: FabricEventDispatcher.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.b();
            }
        }

        private void a() {
            com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, i.this.f25369x);
        }

        public void b() {
            if (this.f25374q) {
                return;
            }
            this.f25374q = true;
            a();
        }

        public void c() {
            if (this.f25374q) {
                return;
            }
            if (i.this.f25366u.isOnUiQueueThread()) {
                b();
            } else {
                i.this.f25366u.runOnUiQueueThread(new a());
            }
        }

        public void d() {
            this.f25375u = false;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            UiThreadUtil.assertOnUiThread();
            if (this.f25375u) {
                this.f25374q = false;
            } else {
                a();
            }
            X6.a.c(0L, "BatchEventDispatchedListeners");
            try {
                Iterator it = i.this.f25368w.iterator();
                while (it.hasNext()) {
                    ((com.facebook.react.uimanager.events.a) it.next()).onBatchEventDispatched();
                }
                X6.a.i(0L);
            } catch (Throwable th) {
                X6.a.i(0L);
                throw th;
            }
        }

        public void e() {
            this.f25375u = true;
        }

        private c() {
            this.f25374q = false;
            this.f25375u = false;
        }
    }

    public i(ReactApplicationContext reactApplicationContext) {
        this.f25366u = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
        this.f25365q = new ReactEventEmitter(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        UiThreadUtil.assertOnUiThread();
        if (!p211n6.b.s()) {
            this.f25369x.e();
        } else {
            this.f25370y = false;
            f25364A.removeCallbacks(this.f25371z);
        }
    }

    private void q(d dVar) {
        X6.a.c(0L, "FabricEventDispatcher.dispatchSynchronous('" + dVar.getEventName() + "')");
        try {
            UIManager uIManagerG = J0.g(this.f25366u, 2);
            if (uIManagerG instanceof n) {
                ((n) uIManagerG).receiveEvent(dVar.getSurfaceId(), dVar.getViewTag(), dVar.getEventName(), dVar.canCoalesce(), dVar.getExtraData(), dVar.getEventCategory(), true);
            } else {
                ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new ReactNoCrashSoftException("Fabric UIManager expected to implement SynchronousEventReceiver."));
            }
        } finally {
            X6.a.i(0L);
        }
    }

    private void r() {
        if (!p211n6.b.s()) {
            this.f25369x.c();
        } else {
            if (this.f25370y) {
                return;
            }
            this.f25370y = true;
            f25364A.postAtFrontOfQueue(this.f25371z);
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(int i10, RCTEventEmitter rCTEventEmitter) {
        this.f25365q.register(i10, rCTEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b(g gVar) {
        this.f25367v.add(gVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void c(d dVar) {
        Iterator<g> it = this.f25367v.iterator();
        while (it.hasNext()) {
            it.next().onEventDispatch(dVar);
        }
        if (dVar.experimental_isSynchronous()) {
            q(dVar);
        } else {
            dVar.dispatchModern(this.f25365q);
        }
        dVar.dispose();
        r();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d() {
        r();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void e(com.facebook.react.uimanager.events.a aVar) {
        this.f25368w.remove(aVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void f(com.facebook.react.uimanager.events.a aVar) {
        this.f25368w.add(aVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void g() {
        UiThreadUtil.runOnUiThread(new b());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void h(int i10, RCTModernEventEmitter rCTModernEventEmitter) {
        this.f25365q.register(i10, rCTModernEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void i(int i10) {
        this.f25365q.unregister(i10);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void j(g gVar) {
        this.f25367v.remove(gVar);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        p();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        p();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        r();
        if (p211n6.b.s()) {
            return;
        }
        this.f25369x.d();
    }
}
