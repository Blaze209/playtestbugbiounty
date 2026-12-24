package androidx.camera.core;

import A.AbstractC0633p;
import A.InterfaceC0645v0;
import A.InterfaceC0652z;
import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p354x.C3236g0;
import p354x.Z;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements InterfaceC0645v0, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC0633p f15153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC0645v0.a f15155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0645v0 f15157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    InterfaceC0645v0.a f15158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f15159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LongSparseArray<Z> f15160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LongSparseArray<n> f15161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<n> f15163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<n> f15164m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    class a extends AbstractC0633p {
        a() {
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            super.b(i10, interfaceC0652z);
            p.this.t(interfaceC0652z);
        }
    }

    public p(int i10, int i11, int i12, int i13) {
        this(k(i10, i11, i12, i13));
    }

    private static InterfaceC0645v0 k(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void l(n nVar) {
        synchronized (this.f15152a) {
            try {
                int iIndexOf = this.f15163l.indexOf(nVar);
                if (iIndexOf >= 0) {
                    this.f15163l.remove(iIndexOf);
                    int i10 = this.f15162k;
                    if (iIndexOf <= i10) {
                        this.f15162k = i10 - 1;
                    }
                }
                this.f15164m.remove(nVar);
                if (this.f15154c > 0) {
                    o(this.f15157f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void m(r rVar) {
        final InterfaceC0645v0.a aVar;
        Executor executor;
        synchronized (this.f15152a) {
            try {
                if (this.f15163l.size() < g()) {
                    rVar.b(this);
                    this.f15163l.add(rVar);
                    aVar = this.f15158g;
                    executor = this.f15159h;
                } else {
                    C3236g0.a("TAG", "Maximum image number reached.");
                    rVar.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: x.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48594q.p(aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(InterfaceC0645v0.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(InterfaceC0645v0 interfaceC0645v0) {
        synchronized (this.f15152a) {
            this.f15154c++;
        }
        o(interfaceC0645v0);
    }

    private void r() {
        synchronized (this.f15152a) {
            try {
                for (int size = this.f15160i.size() - 1; size >= 0; size--) {
                    Z zValueAt = this.f15160i.valueAt(size);
                    long jB = zValueAt.b();
                    n nVar = this.f15161j.get(jB);
                    if (nVar != null) {
                        this.f15161j.remove(jB);
                        this.f15160i.removeAt(size);
                        m(new r(nVar, zValueAt));
                    }
                }
                s();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void s() {
        synchronized (this.f15152a) {
            try {
                if (this.f15161j.size() != 0 && this.f15160i.size() != 0) {
                    long jKeyAt = this.f15161j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f15160i.keyAt(0);
                    p340w0.f.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f15161j.size() - 1; size >= 0; size--) {
                            if (this.f15161j.keyAt(size) < jKeyAt2) {
                                this.f15161j.valueAt(size).close();
                                this.f15161j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f15160i.size() - 1; size2 >= 0; size2--) {
                            if (this.f15160i.keyAt(size2) < jKeyAt) {
                                this.f15160i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.InterfaceC0645v0
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f15152a) {
            surfaceA = this.f15157f.a();
        }
        return surfaceA;
    }

    @Override // A.InterfaceC0645v0
    public n b() {
        synchronized (this.f15152a) {
            try {
                if (this.f15163l.isEmpty()) {
                    return null;
                }
                if (this.f15162k >= this.f15163l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f15163l.size() - 1; i10++) {
                    if (!this.f15164m.contains(this.f15163l.get(i10))) {
                        arrayList.add(this.f15163l.get(i10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                int size = this.f15163l.size();
                List<n> list = this.f15163l;
                this.f15162k = size;
                n nVar = list.get(size - 1);
                this.f15164m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.e.a
    public void c(n nVar) {
        synchronized (this.f15152a) {
            l(nVar);
        }
    }

    @Override // A.InterfaceC0645v0
    public void close() {
        synchronized (this.f15152a) {
            try {
                if (this.f15156e) {
                    return;
                }
                Iterator it = new ArrayList(this.f15163l).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                this.f15163l.clear();
                this.f15157f.close();
                this.f15156e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.InterfaceC0645v0
    public int d() {
        int iD;
        synchronized (this.f15152a) {
            iD = this.f15157f.d();
        }
        return iD;
    }

    @Override // A.InterfaceC0645v0
    public void e() {
        synchronized (this.f15152a) {
            this.f15157f.e();
            this.f15158g = null;
            this.f15159h = null;
            this.f15154c = 0;
        }
    }

    @Override // A.InterfaceC0645v0
    public void f(InterfaceC0645v0.a aVar, Executor executor) {
        synchronized (this.f15152a) {
            this.f15158g = (InterfaceC0645v0.a) p340w0.f.g(aVar);
            this.f15159h = (Executor) p340w0.f.g(executor);
            this.f15157f.f(this.f15155d, executor);
        }
    }

    @Override // A.InterfaceC0645v0
    public int g() {
        int iG;
        synchronized (this.f15152a) {
            iG = this.f15157f.g();
        }
        return iG;
    }

    @Override // A.InterfaceC0645v0
    public int getHeight() {
        int height;
        synchronized (this.f15152a) {
            height = this.f15157f.getHeight();
        }
        return height;
    }

    @Override // A.InterfaceC0645v0
    public int getWidth() {
        int width;
        synchronized (this.f15152a) {
            width = this.f15157f.getWidth();
        }
        return width;
    }

    @Override // A.InterfaceC0645v0
    public n h() {
        synchronized (this.f15152a) {
            try {
                if (this.f15163l.isEmpty()) {
                    return null;
                }
                if (this.f15162k >= this.f15163l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<n> list = this.f15163l;
                int i10 = this.f15162k;
                this.f15162k = i10 + 1;
                n nVar = list.get(i10);
                this.f15164m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC0633p n() {
        return this.f15153b;
    }

    void o(InterfaceC0645v0 interfaceC0645v0) {
        n nVarH;
        synchronized (this.f15152a) {
            try {
                if (this.f15156e) {
                    return;
                }
                int size = this.f15161j.size() + this.f15163l.size();
                if (size >= interfaceC0645v0.g()) {
                    C3236g0.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        nVarH = interfaceC0645v0.h();
                        if (nVarH != null) {
                            this.f15154c--;
                            size++;
                            this.f15161j.put(nVarH.l().b(), nVarH);
                            r();
                        }
                    } catch (IllegalStateException e10) {
                        C3236g0.b("MetadataImageReader", "Failed to acquire next image.", e10);
                        nVarH = null;
                    }
                    if (nVarH == null || this.f15154c <= 0) {
                        break;
                    }
                } while (size < interfaceC0645v0.g());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void t(InterfaceC0652z interfaceC0652z) {
        synchronized (this.f15152a) {
            try {
                if (this.f15156e) {
                    return;
                }
                this.f15160i.put(interfaceC0652z.b(), new G.c(interfaceC0652z));
                r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    p(InterfaceC0645v0 interfaceC0645v0) {
        this.f15152a = new Object();
        this.f15153b = new a();
        this.f15154c = 0;
        this.f15155d = new InterfaceC0645v0.a() { // from class: x.h0
            @Override // A.InterfaceC0645v0.a
            public final void a(InterfaceC0645v0 interfaceC0645v1) {
                this.f48593a.q(interfaceC0645v1);
            }
        };
        this.f15156e = false;
        this.f15160i = new LongSparseArray<>();
        this.f15161j = new LongSparseArray<>();
        this.f15164m = new ArrayList();
        this.f15157f = interfaceC0645v0;
        this.f15162k = 0;
        this.f15163l = new ArrayList(g());
    }
}
