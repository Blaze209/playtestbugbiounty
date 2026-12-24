package com.facebook.react.uimanager.events;

import android.util.LongSparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EventDispatcherImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Comparator<com.facebook.react.uimanager.events.d> f25341J = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final d f25344C;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile ReactEventEmitter f25348G;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ReactApplicationContext f25353v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c f25356y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f25351q = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f25352u = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final LongSparseArray<Integer> f25354w = new LongSparseArray<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<String, Short> f25355x = p058d6.d.b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ArrayList<com.facebook.react.uimanager.events.d> f25357z = new ArrayList<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final CopyOnWriteArrayList<g> f25342A = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final CopyOnWriteArrayList<com.facebook.react.uimanager.events.a> f25343B = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AtomicInteger f25345D = new AtomicInteger();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private com.facebook.react.uimanager.events.d[] f25346E = new com.facebook.react.uimanager.events.d[16];

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f25347F = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private short f25349H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile boolean f25350I = false;

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    class a implements Comparator<com.facebook.react.uimanager.events.d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.facebook.react.uimanager.events.d dVar, com.facebook.react.uimanager.events.d dVar2) {
            if (dVar == null && dVar2 == null) {
                return 0;
            }
            if (dVar == null) {
                return -1;
            }
            if (dVar2 == null) {
                return 1;
            }
            long timestampMs = dVar.getTimestampMs() - dVar2.getTimestampMs();
            if (timestampMs == 0) {
                return 0;
            }
            return timestampMs < 0 ? -1 : 1;
        }
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.G();
        }
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    private class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            X6.a.c(0L, "DispatchEventsRunnable");
            try {
                X6.a.f(0L, "ScheduleDispatchFrameCallback", e.this.f25345D.getAndIncrement());
                e.this.f25350I = false;
                p009a6.a.c(e.this.f25348G);
                synchronized (e.this.f25352u) {
                    try {
                        if (e.this.f25347F > 0) {
                            if (e.this.f25347F > 1) {
                                Arrays.sort(e.this.f25346E, 0, e.this.f25347F, e.f25341J);
                            }
                            for (int i10 = 0; i10 < e.this.f25347F; i10++) {
                                com.facebook.react.uimanager.events.d dVar = e.this.f25346E[i10];
                                if (dVar != null) {
                                    X6.a.f(0L, dVar.getEventName(), dVar.getUniqueID());
                                    dVar.dispatchModern(e.this.f25348G);
                                    dVar.dispose();
                                }
                            }
                            e.this.B();
                            e.this.f25354w.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = e.this.f25343B.iterator();
                while (it.hasNext()) {
                    ((com.facebook.react.uimanager.events.a) it.next()).onBatchEventDispatched();
                }
                X6.a.i(0L);
            } catch (Throwable th2) {
                X6.a.i(0L);
                throw th2;
            }
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    private class d implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private volatile boolean f25360q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f25361u;

        /* JADX INFO: compiled from: EventDispatcherImpl.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.a();
            }
        }

        private void c() {
            if (p211n6.b.j()) {
                return;
            }
            com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, e.this.f25344C);
        }

        public void a() {
            if (this.f25360q) {
                return;
            }
            this.f25360q = true;
            c();
        }

        public void b() {
            if (this.f25360q) {
                return;
            }
            if (e.this.f25353v.isOnUiQueueThread()) {
                a();
            } else {
                e.this.f25353v.runOnUiQueueThread(new a());
            }
        }

        public void d() {
            this.f25361u = true;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            UiThreadUtil.assertOnUiThread();
            if (this.f25361u) {
                this.f25360q = false;
            } else {
                c();
            }
            X6.a.c(0L, "ScheduleDispatchFrameCallback");
            try {
                e.this.F();
                if (!e.this.f25350I) {
                    e.this.f25350I = true;
                    X6.a.l(0L, "ScheduleDispatchFrameCallback", e.this.f25345D.get());
                    e.this.f25353v.runOnJSQueueThread(e.this.f25356y);
                }
            } finally {
                X6.a.i(0L);
            }
        }

        private d() {
            this.f25360q = false;
            this.f25361u = false;
        }
    }

    public e(ReactApplicationContext reactApplicationContext) {
        this.f25356y = new c();
        this.f25344C = new d();
        this.f25353v = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
        this.f25348G = new ReactEventEmitter(reactApplicationContext);
    }

    private void A(com.facebook.react.uimanager.events.d dVar) {
        int i10 = this.f25347F;
        com.facebook.react.uimanager.events.d[] dVarArr = this.f25346E;
        if (i10 == dVarArr.length) {
            this.f25346E = (com.facebook.react.uimanager.events.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        com.facebook.react.uimanager.events.d[] dVarArr2 = this.f25346E;
        int i11 = this.f25347F;
        this.f25347F = i11 + 1;
        dVarArr2[i11] = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        Arrays.fill(this.f25346E, 0, this.f25347F, (Object) null);
        this.f25347F = 0;
    }

    private long C(int i10, String str, short s10) {
        short sShortValue;
        Short sh = this.f25355x.get(str);
        if (sh != null) {
            sShortValue = sh.shortValue();
        } else {
            short s11 = this.f25349H;
            this.f25349H = (short) (s11 + 1);
            this.f25355x.put(str, Short.valueOf(s11));
            sShortValue = s11;
        }
        return D(i10, sShortValue, s10);
    }

    private static long D(int i10, short s10, short s11) {
        return ((((long) s10) & 65535) << 32) | ((long) i10) | ((((long) s11) & 65535) << 48);
    }

    private void E() {
        if (this.f25348G != null) {
            this.f25344C.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        synchronized (this.f25351q) {
            synchronized (this.f25352u) {
                for (int i10 = 0; i10 < this.f25357z.size(); i10++) {
                    try {
                        com.facebook.react.uimanager.events.d dVar = this.f25357z.get(i10);
                        if (dVar.canCoalesce()) {
                            long jC = C(dVar.getViewTag(), dVar.getEventName(), dVar.getCoalescingKey());
                            Integer num = this.f25354w.get(jC);
                            com.facebook.react.uimanager.events.d dVar2 = null;
                            if (num == null) {
                                this.f25354w.put(jC, Integer.valueOf(this.f25347F));
                            } else {
                                com.facebook.react.uimanager.events.d dVar3 = this.f25346E[num.intValue()];
                                com.facebook.react.uimanager.events.d dVarCoalesce = dVar.coalesce(dVar3);
                                if (dVarCoalesce != dVar3) {
                                    this.f25354w.put(jC, Integer.valueOf(this.f25347F));
                                    this.f25346E[num.intValue()] = null;
                                    dVar2 = dVar3;
                                    dVar = dVarCoalesce;
                                } else {
                                    dVar2 = dVar;
                                    dVar = null;
                                }
                            }
                            if (dVar != null) {
                                A(dVar);
                            }
                            if (dVar2 != null) {
                                dVar2.dispose();
                            }
                        } else {
                            A(dVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f25357z.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        UiThreadUtil.assertOnUiThread();
        this.f25344C.d();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(int i10, RCTEventEmitter rCTEventEmitter) {
        this.f25348G.register(i10, rCTEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b(g gVar) {
        this.f25342A.add(gVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void c(com.facebook.react.uimanager.events.d dVar) {
        p009a6.a.b(dVar.isInitialized(), "Dispatched event hasn't been initialized");
        Iterator<g> it = this.f25342A.iterator();
        while (it.hasNext()) {
            it.next().onEventDispatch(dVar);
        }
        synchronized (this.f25351q) {
            this.f25357z.add(dVar);
            X6.a.l(0L, dVar.getEventName(), dVar.getUniqueID());
        }
        E();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d() {
        E();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void e(com.facebook.react.uimanager.events.a aVar) {
        this.f25343B.remove(aVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void f(com.facebook.react.uimanager.events.a aVar) {
        this.f25343B.add(aVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void g() {
        UiThreadUtil.runOnUiThread(new b());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void h(int i10, RCTModernEventEmitter rCTModernEventEmitter) {
        this.f25348G.register(i10, rCTModernEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void i(int i10) {
        this.f25348G.unregister(i10);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void j(g gVar) {
        this.f25342A.remove(gVar);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        G();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        G();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        E();
    }
}
