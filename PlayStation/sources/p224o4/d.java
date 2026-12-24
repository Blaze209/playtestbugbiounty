package p224o4;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p145j0.a;
import p284s4.i;

/* JADX INFO: compiled from: ModelToResourceClassCache.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<i> f41655a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<i, List<Class<?>>> f41656b = new a<>();

    public List<Class<?>> a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        i andSet = this.f41655a.getAndSet(null);
        if (andSet == null) {
            andSet = new i(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f41656b) {
            list = this.f41656b.get(andSet);
        }
        this.f41655a.set(andSet);
        return list;
    }

    public void b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f41656b) {
            this.f41656b.put(new i(cls, cls2, cls3), list);
        }
    }
}
