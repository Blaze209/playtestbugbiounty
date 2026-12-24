package p029b9;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p154j9.a;
import p154j9.b;
import p154j9.c;
import p154j9.d;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes2.dex */
class u implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<b<Object>, Executor>> f22023a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<a<?>> f22024b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f22025c;

    u(Executor executor) {
        this.f22025c = executor;
    }

    private synchronized Set<Map.Entry<b<Object>, Executor>> f(a<?> aVar) {
        ConcurrentHashMap<b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f22023a.get(aVar.a());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Map.Entry entry, a aVar) {
        ((b) entry.getKey()).a(aVar);
    }

    @Override // p154j9.d
    public synchronized <T> void a(Class<T> cls, b<? super T> bVar) {
        C.b(cls);
        C.b(bVar);
        if (this.f22023a.containsKey(cls)) {
            ConcurrentHashMap<b<Object>, Executor> concurrentHashMap = this.f22023a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f22023a.remove(cls);
            }
        }
    }

    @Override // p154j9.c
    public void b(final a<?> aVar) {
        C.b(aVar);
        synchronized (this) {
            try {
                Queue<a<?>> queue = this.f22024b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<b<Object>, Executor> entry : f(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: b9.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            u.g(entry, aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p154j9.d
    public <T> void c(Class<T> cls, b<? super T> bVar) {
        h(cls, this.f22025c, bVar);
    }

    void e() {
        Queue<a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f22024b;
                if (queue != null) {
                    this.f22024b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<a<?>> it = queue.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
    }

    public synchronized <T> void h(Class<T> cls, Executor executor, b<? super T> bVar) {
        try {
            C.b(cls);
            C.b(bVar);
            C.b(executor);
            if (!this.f22023a.containsKey(cls)) {
                this.f22023a.put(cls, new ConcurrentHashMap<>());
            }
            this.f22023a.get(cls).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
