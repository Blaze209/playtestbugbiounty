package p284s4;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f46120a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f46121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f46122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f46123d;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f46124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f46125b;

        a(Y y10, int i10) {
            this.f46124a = y10;
            this.f46125b = i10;
        }
    }

    public g(long j10) {
        this.f46121b = j10;
        this.f46122c = j10;
    }

    private void f() {
        m(this.f46122c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t10) {
        a<Y> aVar;
        aVar = this.f46120a.get(t10);
        return aVar != null ? aVar.f46124a : null;
    }

    public synchronized long h() {
        return this.f46122c;
    }

    protected int i(Y y10) {
        return 1;
    }

    public synchronized Y k(T t10, Y y10) {
        int i10 = i(y10);
        long j10 = i10;
        if (j10 >= this.f46122c) {
            j(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f46123d += j10;
        }
        a<Y> aVarPut = this.f46120a.put(t10, y10 == null ? null : new a<>(y10, i10));
        if (aVarPut != null) {
            this.f46123d -= (long) aVarPut.f46125b;
            if (!aVarPut.f46124a.equals(y10)) {
                j(t10, aVarPut.f46124a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f46124a : null;
    }

    public synchronized Y l(T t10) {
        a<Y> aVarRemove = this.f46120a.remove(t10);
        if (aVarRemove == null) {
            return null;
        }
        this.f46123d -= (long) aVarRemove.f46125b;
        return aVarRemove.f46124a;
    }

    protected synchronized void m(long j10) {
        while (this.f46123d > j10) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f46120a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f46123d -= (long) value.f46125b;
            T key = next.getKey();
            it.remove();
            j(key, value.f46124a);
        }
    }

    protected void j(T t10, Y y10) {
    }
}
