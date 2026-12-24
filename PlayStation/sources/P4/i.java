package P4;

import L4.k;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: SharedReference.java */
/* JADX INFO: loaded from: classes.dex */
public class i<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Object, Integer> f7121d = new IdentityHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f7122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7123b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h<T> f7124c;

    /* JADX INFO: compiled from: SharedReference.java */
    public static class a extends RuntimeException {
        public a() {
            super("Null shared reference");
        }
    }

    public i(T t10, h<T> hVar, boolean z10) {
        this.f7122a = (T) k.g(t10);
        this.f7124c = hVar;
        if (z10) {
            a(t10);
        }
    }

    private static void a(Object obj) {
        Map<Object, Integer> map = f7121d;
        synchronized (map) {
            try {
                Integer num = map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized int c() {
        int i10;
        e();
        k.b(Boolean.valueOf(this.f7123b > 0));
        i10 = this.f7123b - 1;
        this.f7123b = i10;
        return i10;
    }

    private void e() {
        if (!h(this)) {
            throw new a();
        }
    }

    public static boolean h(i<?> iVar) {
        return iVar != null && iVar.g();
    }

    private static void i(Object obj) {
        Map<Object, Integer> map = f7121d;
        synchronized (map) {
            try {
                Integer num = map.get(obj);
                if (num == null) {
                    M4.a.P("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                } else if (num.intValue() == 1) {
                    map.remove(obj);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void b() {
        e();
        this.f7123b++;
    }

    public void d() {
        T t10;
        if (c() == 0) {
            synchronized (this) {
                t10 = this.f7122a;
                this.f7122a = null;
            }
            if (t10 != null) {
                h<T> hVar = this.f7124c;
                if (hVar != null) {
                    hVar.a(t10);
                }
                i(t10);
            }
        }
    }

    public synchronized T f() {
        return this.f7122a;
    }

    public synchronized boolean g() {
        return this.f7123b > 0;
    }
}
