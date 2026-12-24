package p007a4;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p284s4.j;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p007a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<a, Object> f13350a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13351b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f13352c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, p007a4.a<?>> f13353d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13355f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f13356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f13358c;

        a(b bVar) {
            this.f13356a = bVar;
        }

        @Override // p007a4.l
        public void a() {
            this.f13356a.c(this);
        }

        void b(int i10, Class<?> cls) {
            this.f13357b = i10;
            this.f13358c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f13357b == aVar.f13357b && this.f13358c == aVar.f13358c;
        }

        public int hashCode() {
            int i10 = this.f13357b * 31;
            Class<?> cls = this.f13358c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f13357b + "array=" + this.f13358c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p007a4.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i10, cls);
            return aVarB;
        }
    }

    public i(int i10) {
        this.f13354e = i10;
    }

    private void f(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = navigableMapM.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void g() {
        h(this.f13354e);
    }

    private void h(int i10) {
        while (this.f13355f > i10) {
            Object objF = this.f13350a.f();
            j.d(objF);
            p007a4.a aVarI = i(objF);
            this.f13355f -= aVarI.q(objF) * aVarI.p();
            f(aVarI.q(objF), objF.getClass());
            if (Log.isLoggable(aVarI.o(), 2)) {
                Log.v(aVarI.o(), "evicted: " + aVarI.q(objF));
            }
        }
    }

    private <T> p007a4.a<T> i(T t10) {
        return j(t10.getClass());
    }

    private <T> p007a4.a<T> j(Class<T> cls) {
        p007a4.a<T> fVar = (p007a4.a) this.f13353d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                fVar = new f();
            }
            this.f13353d.put(cls, fVar);
        }
        return fVar;
    }

    private <T> T k(a aVar) {
        return (T) this.f13350a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        p007a4.a<T> aVarJ = j(cls);
        T t10 = (T) k(aVar);
        if (t10 != null) {
            this.f13355f -= aVarJ.q(t10) * aVarJ.p();
            f(aVarJ.q(t10), cls);
        }
        if (t10 != null) {
            return t10;
        }
        if (Log.isLoggable(aVarJ.o(), 2)) {
            Log.v(aVarJ.o(), "Allocated " + aVar.f13357b + " bytes");
        }
        return aVarJ.newArray(aVar.f13357b);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f13352c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13352c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i10 = this.f13355f;
        return i10 == 0 || this.f13354e / i10 >= 2;
    }

    private boolean o(int i10) {
        return i10 <= this.f13354e / 2;
    }

    private boolean p(int i10, Integer num) {
        return num != null && (n() || num.intValue() <= i10 * 8);
    }

    @Override // p007a4.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                h(this.f13354e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p007a4.b
    public synchronized void b() {
        h(0);
    }

    @Override // p007a4.b
    public synchronized <T> void c(T t10) {
        Class<?> cls = t10.getClass();
        p007a4.a<T> aVarJ = j(cls);
        int iQ = aVarJ.q(t10);
        int iP = aVarJ.p() * iQ;
        if (o(iP)) {
            a aVarE = this.f13351b.e(iQ, cls);
            this.f13350a.d(aVarE, t10);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = navigableMapM.get(Integer.valueOf(aVarE.f13357b));
            Integer numValueOf = Integer.valueOf(aVarE.f13357b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f13355f += iP;
            g();
        }
    }

    @Override // p007a4.b
    public synchronized <T> T d(int i10, Class<T> cls) {
        return (T) l(this.f13351b.e(i10, cls), cls);
    }

    @Override // p007a4.b
    public synchronized <T> T e(int i10, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return (T) l(p(i10, numCeilingKey) ? this.f13351b.e(numCeilingKey.intValue(), cls) : this.f13351b.e(i10, cls), cls);
    }
}
