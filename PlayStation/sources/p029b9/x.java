package p029b9;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p199m9.b;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes2.dex */
class x<T> implements b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f22030b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<b<T>> f22029a = Collections.newSetFromMap(new ConcurrentHashMap());

    x(Collection<b<T>> collection) {
        this.f22029a.addAll(collection);
    }

    static x<?> b(Collection<b<?>> collection) {
        return new x<>((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator<b<T>> it = this.f22029a.iterator();
            while (it.hasNext()) {
                this.f22030b.add(it.next().get());
            }
            this.f22029a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(b<T> bVar) {
        try {
            if (this.f22030b == null) {
                this.f22029a.add(bVar);
            } else {
                this.f22030b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p199m9.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f22030b == null) {
            synchronized (this) {
                try {
                    if (this.f22030b == null) {
                        this.f22030b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f22030b);
    }
}
