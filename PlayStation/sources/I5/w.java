package I5;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: LruCountingMemoryCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class w<K, V> implements n<K, V>, x<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n.b<K> f3764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m<K, n.a<K, V>> f3765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final m<K, n.a<K, V>> f3766c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final D<V> f3768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x.a f3769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L4.n<y> f3770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected y f3771h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f3773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3774k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<Bitmap, Object> f3767d = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f3772i = SystemClock.uptimeMillis();

    /* JADX INFO: compiled from: LruCountingMemoryCache.java */
    class a implements D<n.a<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f3775a;

        a(D d10) {
            this.f3775a = d10;
        }

        @Override // I5.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(n.a<K, V> aVar) {
            return w.this.f3773j ? aVar.f3754g : this.f3775a.a(aVar.f3749b.m0());
        }
    }

    /* JADX INFO: compiled from: LruCountingMemoryCache.java */
    class b implements P4.h<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f3777a;

        b(n.a aVar) {
            this.f3777a = aVar;
        }

        @Override // P4.h
        public void a(V v10) {
            w.this.z(this.f3777a);
        }
    }

    public w(D<V> d10, x.a aVar, L4.n<y> nVar, n.b<K> bVar, boolean z10, boolean z11) {
        this.f3768e = d10;
        this.f3765b = new m<>(B(d10));
        this.f3766c = new m<>(B(d10));
        this.f3769f = aVar;
        this.f3770g = nVar;
        this.f3771h = (y) L4.k.h(nVar.get(), "mMemoryCacheParamsSupplier returned null");
        this.f3764a = bVar;
        this.f3773j = z10;
        this.f3774k = z11;
    }

    private synchronized ArrayList<n.a<K, V>> A(int i10, int i11) {
        int iMax = Math.max(i10, 0);
        int iMax2 = Math.max(i11, 0);
        if (this.f3765b.c() <= iMax && this.f3765b.f() <= iMax2) {
            return null;
        }
        ArrayList<n.a<K, V>> arrayList = new ArrayList<>();
        while (true) {
            if (this.f3765b.c() <= iMax && this.f3765b.f() <= iMax2) {
                break;
            }
            K kD = this.f3765b.d();
            if (kD == null) {
                if (!this.f3774k) {
                    throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f3765b.c()), Integer.valueOf(this.f3765b.f())));
                }
                this.f3765b.k();
                break;
            }
            this.f3765b.i(kD);
            arrayList.add(this.f3766c.i(kD));
        }
        return arrayList;
    }

    private D<n.a<K, V>> B(D<V> d10) {
        return new a(d10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    private synchronized boolean j(int i10) {
        boolean z10;
        if (i10 <= this.f3771h.maxCacheEntrySize) {
            z10 = l() <= this.f3771h.maxCacheEntries - 1 && m() <= this.f3771h.maxCacheSize - i10;
        }
        return z10;
    }

    private synchronized void k(n.a<K, V> aVar) {
        L4.k.g(aVar);
        L4.k.i(aVar.f3750c > 0);
        aVar.f3750c--;
    }

    private synchronized void n(n.a<K, V> aVar) {
        L4.k.g(aVar);
        L4.k.i(!aVar.f3751d);
        aVar.f3750c++;
    }

    private synchronized void o(n.a<K, V> aVar) {
        L4.k.g(aVar);
        L4.k.i(!aVar.f3751d);
        aVar.f3751d = true;
    }

    private synchronized void p(ArrayList<n.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<n.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                o(it.next());
            }
        }
    }

    private synchronized boolean q(n.a<K, V> aVar) {
        if (aVar.f3751d || aVar.f3750c != 0) {
            return false;
        }
        this.f3765b.h(aVar.f3748a, aVar);
        return true;
    }

    private void r(ArrayList<n.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<n.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                P4.a.i0(y(it.next()));
            }
        }
    }

    private static <K, V> void t(n.a<K, V> aVar) {
        n.b<K> bVar;
        if (aVar == null || (bVar = aVar.f3752e) == null) {
            return;
        }
        bVar.a(aVar.f3748a, true);
    }

    private static <K, V> void u(n.a<K, V> aVar) {
        n.b<K> bVar;
        if (aVar == null || (bVar = aVar.f3752e) == null) {
            return;
        }
        bVar.a(aVar.f3748a, false);
    }

    private void v(ArrayList<n.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<n.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                u(it.next());
            }
        }
    }

    private synchronized void w() {
        if (this.f3772i + this.f3771h.paramsCheckIntervalMs > SystemClock.uptimeMillis()) {
            return;
        }
        this.f3772i = SystemClock.uptimeMillis();
        this.f3771h = (y) L4.k.h(this.f3770g.get(), "mMemoryCacheParamsSupplier returned null");
    }

    private synchronized P4.a<V> x(n.a<K, V> aVar) {
        n(aVar);
        return P4.a.Y0(aVar.f3749b.m0(), new b(aVar));
    }

    private synchronized P4.a<V> y(n.a<K, V> aVar) {
        L4.k.g(aVar);
        return (aVar.f3751d && aVar.f3750c == 0) ? aVar.f3749b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(n.a<K, V> aVar) {
        boolean zQ;
        P4.a<V> aVarY;
        L4.k.g(aVar);
        synchronized (this) {
            k(aVar);
            zQ = q(aVar);
            aVarY = y(aVar);
        }
        P4.a.i0(aVarY);
        if (!zQ) {
            aVar = null;
        }
        t(aVar);
        w();
        s();
    }

    @Override // I5.x
    public synchronized boolean b(L4.l<K> lVar) {
        return !this.f3766c.e(lVar).isEmpty();
    }

    @Override // I5.x
    public void c(K k10) {
        L4.k.g(k10);
        synchronized (this) {
            try {
                n.a<K, V> aVarI = this.f3765b.i(k10);
                if (aVarI != null) {
                    this.f3765b.h(k10, aVarI);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // I5.x
    public synchronized boolean contains(K k10) {
        return this.f3766c.a(k10);
    }

    @Override // I5.n
    public P4.a<V> d(K k10) {
        n.a<K, V> aVarI;
        boolean z10;
        P4.a<V> aVar;
        L4.k.g(k10);
        synchronized (this) {
            try {
                aVarI = this.f3765b.i(k10);
                z10 = false;
                if (aVarI != null) {
                    n.a<K, V> aVarI2 = this.f3766c.i(k10);
                    L4.k.g(aVarI2);
                    L4.k.i(aVarI2.f3750c == 0);
                    aVar = aVarI2.f3749b;
                    z10 = true;
                } else {
                    aVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            u(aVarI);
        }
        return aVar;
    }

    @Override // I5.n
    public P4.a<V> e(K k10, P4.a<V> aVar, n.b<K> bVar) {
        n.a<K, V> aVarI;
        P4.a<V> aVarX;
        P4.a<V> aVarY;
        L4.k.g(k10);
        L4.k.g(aVar);
        w();
        synchronized (this) {
            try {
                aVarI = this.f3765b.i(k10);
                n.a<K, V> aVarI2 = this.f3766c.i(k10);
                aVarX = null;
                if (aVarI2 != null) {
                    o(aVarI2);
                    aVarY = y(aVarI2);
                } else {
                    aVarY = null;
                }
                int iA = this.f3768e.a(aVar.m0());
                if (j(iA)) {
                    n.a<K, V> aVarA = this.f3773j ? n.a.a(k10, aVar, iA, bVar) : n.a.b(k10, aVar, bVar);
                    this.f3766c.h(k10, aVarA);
                    aVarX = x(aVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        P4.a.i0(aVarY);
        u(aVarI);
        s();
        return aVarX;
    }

    @Override // I5.x
    public P4.a<V> f(K k10, P4.a<V> aVar) {
        return e(k10, aVar, this.f3764a);
    }

    @Override // I5.x
    public int g(L4.l<K> lVar) {
        ArrayList<n.a<K, V>> arrayListJ;
        ArrayList<n.a<K, V>> arrayListJ2;
        synchronized (this) {
            arrayListJ = this.f3765b.j(lVar);
            arrayListJ2 = this.f3766c.j(lVar);
            p(arrayListJ2);
        }
        r(arrayListJ2);
        v(arrayListJ);
        w();
        s();
        return arrayListJ2.size();
    }

    @Override // I5.x
    public P4.a<V> get(K k10) {
        n.a<K, V> aVarI;
        P4.a<V> aVarX;
        L4.k.g(k10);
        synchronized (this) {
            try {
                aVarI = this.f3765b.i(k10);
                n.a<K, V> aVarB = this.f3766c.b(k10);
                aVarX = aVarB != null ? x(aVarB) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        u(aVarI);
        w();
        s();
        return aVarX;
    }

    public synchronized int l() {
        return this.f3766c.c() - this.f3765b.c();
    }

    public synchronized int m() {
        return this.f3766c.f() - this.f3765b.f();
    }

    public void s() {
        ArrayList<n.a<K, V>> arrayListA;
        synchronized (this) {
            y yVar = this.f3771h;
            int iMin = Math.min(yVar.maxEvictionQueueEntries, yVar.maxCacheEntries - l());
            y yVar2 = this.f3771h;
            arrayListA = A(iMin, Math.min(yVar2.maxEvictionQueueSize, yVar2.maxCacheSize - m()));
            p(arrayListA);
        }
        r(arrayListA);
        v(arrayListA);
    }
}
