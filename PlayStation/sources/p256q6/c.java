package p256q6;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: HeadlessJsTaskContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final WeakHashMap<ReactContext, c> f45001g = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<ReactContext> f45002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<d> f45003b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f45004c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<Integer> f45005d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, p256q6.a> f45006e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray<Runnable> f45007f = new SparseArray<>();

    /* JADX INFO: compiled from: HeadlessJsTaskContext.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p256q6.a f45008q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f45009u;

        a(p256q6.a aVar, int i10) {
            this.f45008q = aVar;
            this.f45009u = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.o(this.f45008q, this.f45009u);
        }
    }

    /* JADX INFO: compiled from: HeadlessJsTaskContext.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f45011q;

        b(int i10) {
            this.f45011q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = c.this.f45003b.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onHeadlessJsTaskFinish(this.f45011q);
            }
        }
    }

    private c(ReactContext reactContext) {
        this.f45002a = new WeakReference<>(reactContext);
    }

    public static c f(ReactContext reactContext) {
        WeakHashMap<ReactContext, c> weakHashMap = f45001g;
        c cVar = weakHashMap.get(reactContext);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(reactContext);
        weakHashMap.put(reactContext, cVar2);
        return cVar2;
    }

    private void k(int i10) {
        Runnable runnable = this.f45007f.get(i10);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            this.f45007f.remove(i10);
        }
    }

    private void m(final int i10, long j10) {
        Runnable runnable = new Runnable() { // from class: q6.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f44999q.i(i10);
            }
        };
        this.f45007f.append(i10, runnable);
        UiThreadUtil.runOnUiThread(runnable, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(p256q6.a aVar, int i10) {
        try {
            UiThreadUtil.assertOnUiThread();
            ReactContext reactContext = (ReactContext) p009a6.a.d(this.f45002a.get(), "Tried to start a task on a react context that has already been destroyed");
            if (reactContext.getLifecycleState() == LifecycleState.RESUMED && !aVar.e()) {
                throw new IllegalStateException("Tried to start task " + aVar.c() + " while in foreground, but this is not allowed.");
            }
            this.f45005d.add(Integer.valueOf(i10));
            this.f45006e.put(Integer.valueOf(i10), new p256q6.a(aVar));
            if (reactContext.hasActiveReactInstance()) {
                ((AppRegistry) reactContext.getJSModule(AppRegistry.class)).startHeadlessTask(i10, aVar.c(), aVar.a());
            } else {
                ReactSoftExceptionLogger.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
            }
            if (aVar.d() > 0) {
                m(i10, aVar.d());
            }
            Iterator<d> it = this.f45003b.iterator();
            while (it.hasNext()) {
                it.next().onHeadlessJsTaskStart(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d(d dVar) {
        this.f45003b.add(dVar);
        Iterator<Integer> it = this.f45005d.iterator();
        while (it.hasNext()) {
            dVar.onHeadlessJsTaskStart(it.next().intValue());
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized void i(int i10) {
        boolean zRemove = this.f45005d.remove(Integer.valueOf(i10));
        this.f45006e.remove(Integer.valueOf(i10));
        k(i10);
        if (zRemove) {
            UiThreadUtil.runOnUiThread(new b(i10));
        }
    }

    public boolean g() {
        return this.f45005d.size() > 0;
    }

    public synchronized boolean h(int i10) {
        return this.f45005d.contains(Integer.valueOf(i10));
    }

    public void j(d dVar) {
        this.f45003b.remove(dVar);
    }

    public synchronized boolean l(int i10) {
        p256q6.a aVar = this.f45006e.get(Integer.valueOf(i10));
        p009a6.a.b(aVar != null, "Tried to retrieve non-existent task config with id " + i10 + ".");
        e eVarB = aVar.b();
        if (!eVarB.a()) {
            return false;
        }
        k(i10);
        UiThreadUtil.runOnUiThread(new a(new p256q6.a(aVar.c(), aVar.a(), aVar.d(), aVar.e(), eVarB.c()), i10), eVarB.b());
        return true;
    }

    public synchronized int n(p256q6.a aVar) {
        int iIncrementAndGet;
        iIncrementAndGet = this.f45004c.incrementAndGet();
        o(aVar, iIncrementAndGet);
        return iIncrementAndGet;
    }
}
