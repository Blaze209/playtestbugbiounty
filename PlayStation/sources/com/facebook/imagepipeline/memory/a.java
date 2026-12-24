package com.facebook.imagepipeline.memory;

import L4.k;
import L4.m;
import L4.p;
import R5.E;
import R5.F;
import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Set;

/* JADX INFO: compiled from: BasePool.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<V> implements O4.f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f23739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final O4.d f23740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final E f23741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final SparseArray<com.facebook.imagepipeline.memory.b<V>> f23742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<V> f23743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C0300a f23745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final C0300a f23746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F f23747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23748j;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasePool.java */
    static class C0300a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23750b;

        C0300a() {
        }

        public void a(int i10) {
            int i11;
            int i12 = this.f23750b;
            if (i12 < i10 || (i11 = this.f23749a) <= 0) {
                M4.a.P("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i10), Integer.valueOf(this.f23750b), Integer.valueOf(this.f23749a));
            } else {
                this.f23749a = i11 - 1;
                this.f23750b = i12 - i10;
            }
        }

        public void b(int i10) {
            this.f23749a++;
            this.f23750b += i10;
        }
    }

    /* JADX INFO: compiled from: BasePool.java */
    public static class b extends RuntimeException {
        public b(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    /* JADX INFO: compiled from: BasePool.java */
    public static class c extends RuntimeException {
        public c(int i10, int i11, int i12, int i13) {
            super("Pool hard cap violation? Hard cap = " + i10 + " Used size = " + i11 + " Free size = " + i12 + " Request size = " + i13);
        }
    }

    public a(O4.d dVar, E e10, F f10) {
        this.f23739a = getClass();
        this.f23740b = (O4.d) k.g(dVar);
        E e11 = (E) k.g(e10);
        this.f23741c = e11;
        this.f23747i = (F) k.g(f10);
        this.f23742d = new SparseArray<>();
        if (e11.f7759f) {
            s();
        } else {
            w(new SparseIntArray(0));
        }
        this.f23743e = m.b();
        this.f23746h = new C0300a();
        this.f23745g = new C0300a();
    }

    private synchronized void j() {
        try {
            k.i(!u() || this.f23746h.f23750b == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void k(SparseIntArray sparseIntArray) {
        this.f23742d.clear();
        for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
            int iKeyAt = sparseIntArray.keyAt(i10);
            this.f23742d.put(iKeyAt, new com.facebook.imagepipeline.memory.b<>(q(iKeyAt), sparseIntArray.valueAt(i10), 0, this.f23741c.f7759f));
        }
    }

    private synchronized com.facebook.imagepipeline.memory.b<V> n(int i10) {
        return this.f23742d.get(i10);
    }

    private synchronized void s() {
        try {
            SparseIntArray sparseIntArray = this.f23741c.f7756c;
            if (sparseIntArray != null) {
                k(sparseIntArray);
                this.f23744f = false;
            } else {
                this.f23744f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void w(SparseIntArray sparseIntArray) {
        try {
            k.g(sparseIntArray);
            this.f23742d.clear();
            SparseIntArray sparseIntArray2 = this.f23741c.f7756c;
            if (sparseIntArray2 != null) {
                for (int i10 = 0; i10 < sparseIntArray2.size(); i10++) {
                    int iKeyAt = sparseIntArray2.keyAt(i10);
                    this.f23742d.put(iKeyAt, new com.facebook.imagepipeline.memory.b<>(q(iKeyAt), sparseIntArray2.valueAt(i10), sparseIntArray.get(iKeyAt, 0), this.f23741c.f7759f));
                }
                this.f23744f = false;
            } else {
                this.f23744f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"InvalidAccessToGuardedField"})
    private void x() {
        if (M4.a.w(2)) {
            M4.a.B(this.f23739a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f23745g.f23749a), Integer.valueOf(this.f23745g.f23750b), Integer.valueOf(this.f23746h.f23749a), Integer.valueOf(this.f23746h.f23750b));
        }
    }

    synchronized void A() {
        if (u()) {
            z(this.f23741c.f7755b);
        }
    }

    @Override // O4.f, P4.h
    public void a(V v10) {
        k.g(v10);
        int iP = p(v10);
        int iQ = q(iP);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b<V> bVarN = n(iP);
                if (!this.f23743e.remove(v10)) {
                    M4.a.k(this.f23739a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v10)), Integer.valueOf(iP));
                    l(v10);
                    this.f23747i.e(iQ);
                } else if (bVarN == null || bVarN.f() || u() || !v(v10)) {
                    if (bVarN != null) {
                        bVarN.b();
                    }
                    if (M4.a.w(2)) {
                        M4.a.z(this.f23739a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v10)), Integer.valueOf(iP));
                    }
                    l(v10);
                    this.f23745g.a(iQ);
                    this.f23747i.e(iQ);
                } else {
                    bVarN.h(v10);
                    this.f23746h.b(iQ);
                    this.f23745g.a(iQ);
                    this.f23747i.g(iQ);
                    if (M4.a.w(2)) {
                        M4.a.z(this.f23739a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v10)), Integer.valueOf(iP));
                    }
                }
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // O4.f
    public V get(int i10) throws X {
        V vH;
        V vR;
        j();
        int iO = o(i10);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b<V> bVarM = m(iO);
                if (bVarM != null && (vR = r(bVarM)) != null) {
                    k.i(this.f23743e.add(vR));
                    int iP = p(vR);
                    int iQ = q(iP);
                    this.f23745g.b(iQ);
                    this.f23746h.a(iQ);
                    this.f23747i.b(iQ);
                    x();
                    if (M4.a.w(2)) {
                        M4.a.z(this.f23739a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vR)), Integer.valueOf(iP));
                    }
                    return vR;
                }
                int iQ2 = q(iO);
                if (!i(iQ2)) {
                    throw new c(this.f23741c.f7754a, this.f23745g.f23750b, this.f23746h.f23750b, iQ2);
                }
                this.f23745g.b(iQ2);
                if (bVarM != null) {
                    bVarM.e();
                }
                try {
                    vH = h(iO);
                } catch (Throwable th) {
                    synchronized (this) {
                        try {
                            this.f23745g.a(iQ2);
                            com.facebook.imagepipeline.memory.b<V> bVarM2 = m(iO);
                            if (bVarM2 != null) {
                                bVarM2.b();
                            }
                            p.c(th);
                            vH = null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    try {
                        k.i(this.f23743e.add(vH));
                        A();
                        this.f23747i.a(iQ2);
                        x();
                        if (M4.a.w(2)) {
                            M4.a.z(this.f23739a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vH)), Integer.valueOf(iO));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return vH;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    protected abstract V h(int i10);

    synchronized boolean i(int i10) {
        if (this.f23748j) {
            return true;
        }
        E e10 = this.f23741c;
        int i11 = e10.f7754a;
        int i12 = this.f23745g.f23750b;
        if (i10 > i11 - i12) {
            this.f23747i.f();
            return false;
        }
        int i13 = e10.f7755b;
        if (i10 > i13 - (i12 + this.f23746h.f23750b)) {
            z(i13 - i10);
        }
        if (i10 <= i11 - (this.f23745g.f23750b + this.f23746h.f23750b)) {
            return true;
        }
        this.f23747i.f();
        return false;
    }

    protected abstract void l(V v10);

    synchronized com.facebook.imagepipeline.memory.b<V> m(int i10) {
        try {
            com.facebook.imagepipeline.memory.b<V> bVar = this.f23742d.get(i10);
            if (bVar == null && this.f23744f) {
                if (M4.a.w(2)) {
                    M4.a.y(this.f23739a, "creating new bucket %s", Integer.valueOf(i10));
                }
                com.facebook.imagepipeline.memory.b<V> bVarY = y(i10);
                this.f23742d.put(i10, bVarY);
                return bVarY;
            }
            return bVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract int o(int i10);

    protected abstract int p(V v10);

    protected abstract int q(int i10);

    protected synchronized V r(com.facebook.imagepipeline.memory.b<V> bVar) {
        return bVar.c();
    }

    protected void t() {
        this.f23740b.a(this);
        this.f23747i.c(this);
    }

    synchronized boolean u() {
        boolean z10;
        z10 = this.f23745g.f23750b + this.f23746h.f23750b > this.f23741c.f7755b;
        if (z10) {
            this.f23747i.d();
        }
        return z10;
    }

    protected boolean v(V v10) {
        k.g(v10);
        return true;
    }

    com.facebook.imagepipeline.memory.b<V> y(int i10) {
        return new com.facebook.imagepipeline.memory.b<>(q(i10), Integer.MAX_VALUE, 0, this.f23741c.f7759f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized void z(int i10) {
        try {
            int i11 = this.f23745g.f23750b;
            int i12 = this.f23746h.f23750b;
            int iMin = Math.min((i11 + i12) - i10, i12);
            if (iMin <= 0) {
                return;
            }
            if (M4.a.w(2)) {
                M4.a.A(this.f23739a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i10), Integer.valueOf(this.f23745g.f23750b + this.f23746h.f23750b), Integer.valueOf(iMin));
            }
            x();
            for (int i13 = 0; i13 < this.f23742d.size() && iMin > 0; i13++) {
                com.facebook.imagepipeline.memory.b bVar = (com.facebook.imagepipeline.memory.b) k.g(this.f23742d.valueAt(i13));
                while (iMin > 0) {
                    Object objG = bVar.g();
                    if (objG == null) {
                        break;
                    }
                    l(objG);
                    int i14 = bVar.f23751a;
                    iMin -= i14;
                    this.f23746h.a(i14);
                }
            }
            x();
            if (M4.a.w(2)) {
                M4.a.z(this.f23739a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i10), Integer.valueOf(this.f23745g.f23750b + this.f23746h.f23750b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public a(O4.d dVar, E e10, F f10, boolean z10) {
        this(dVar, e10, f10);
        this.f23748j = z10;
    }
}
