package androidx.p018lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LiveData.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1449t<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f17226k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f17227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p174l.b<x<? super T>, AbstractC1449t<T>.d> f17228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f17229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f17231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f17232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f17236j;

    /* JADX INFO: renamed from: androidx.lifecycle.t$a */
    /* JADX INFO: compiled from: LiveData.java */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC1449t.this.f17227a) {
                obj = AbstractC1449t.this.f17232f;
                AbstractC1449t.this.f17232f = AbstractC1449t.f17226k;
            }
            AbstractC1449t.this.o(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.t$b */
    /* JADX INFO: compiled from: LiveData.java */
    private class b extends AbstractC1449t<T>.d {
        b(x<? super T> xVar) {
            super(xVar);
        }

        @Override // androidx.p018lifecycle.AbstractC1449t.d
        boolean e() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.t$c */
    /* JADX INFO: compiled from: LiveData.java */
    class c extends AbstractC1449t<T>.d implements InterfaceC1442l {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final InterfaceC1444n f17239x;

        c(InterfaceC1444n interfaceC1444n, x<? super T> xVar) {
            super(xVar);
            this.f17239x = interfaceC1444n;
        }

        @Override // androidx.p018lifecycle.AbstractC1449t.d
        void c() {
            this.f17239x.p().c(this);
        }

        @Override // androidx.p018lifecycle.AbstractC1449t.d
        boolean d(InterfaceC1444n interfaceC1444n) {
            return this.f17239x == interfaceC1444n;
        }

        @Override // androidx.p018lifecycle.AbstractC1449t.d
        boolean e() {
            return this.f17239x.p().b().d(AbstractC1440j.b.STARTED);
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
            AbstractC1440j.b bVarB = this.f17239x.p().b();
            if (bVarB == AbstractC1440j.b.DESTROYED) {
                AbstractC1449t.this.n(this.f17241q);
                return;
            }
            AbstractC1440j.b bVar = null;
            while (bVar != bVarB) {
                a(e());
                bVar = bVarB;
                bVarB = this.f17239x.p().b();
            }
        }
    }

    public AbstractC1449t(T t10) {
        this.f17227a = new Object();
        this.f17228b = new p174l.b<>();
        this.f17229c = 0;
        this.f17232f = f17226k;
        this.f17236j = new a();
        this.f17231e = t10;
        this.f17233g = 0;
    }

    static void b(String str) {
        if (p159k.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(AbstractC1449t<T>.d dVar) {
        if (dVar.f17242u) {
            if (!dVar.e()) {
                dVar.a(false);
                return;
            }
            int i10 = dVar.f17243v;
            int i11 = this.f17233g;
            if (i10 >= i11) {
                return;
            }
            dVar.f17243v = i11;
            dVar.f17241q.b((Object) this.f17231e);
        }
    }

    void c(int i10) {
        int i11 = this.f17229c;
        this.f17229c = i10 + i11;
        if (this.f17230d) {
            return;
        }
        this.f17230d = true;
        while (true) {
            try {
                int i12 = this.f17229c;
                if (i11 == i12) {
                    this.f17230d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    k();
                } else if (z11) {
                    l();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f17230d = false;
                throw th;
            }
        }
    }

    void e(AbstractC1449t<T>.d dVar) {
        if (this.f17234h) {
            this.f17235i = true;
            return;
        }
        this.f17234h = true;
        do {
            this.f17235i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                p174l.b<x<? super T>, AbstractC1449t<T>.d>.d dVarF = this.f17228b.f();
                while (dVarF.hasNext()) {
                    d((d) dVarF.next().getValue());
                    if (this.f17235i) {
                        break;
                    }
                }
            }
        } while (this.f17235i);
        this.f17234h = false;
    }

    public T f() {
        T t10 = (T) this.f17231e;
        if (t10 != f17226k) {
            return t10;
        }
        return null;
    }

    int g() {
        return this.f17233g;
    }

    public boolean h() {
        return this.f17229c > 0;
    }

    public void i(InterfaceC1444n interfaceC1444n, x<? super T> xVar) {
        b("observe");
        if (interfaceC1444n.p().b() == AbstractC1440j.b.DESTROYED) {
            return;
        }
        c cVar = new c(interfaceC1444n, xVar);
        AbstractC1449t<T>.d dVarO = this.f17228b.o(xVar, cVar);
        if (dVarO != null && !dVarO.d(interfaceC1444n)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarO != null) {
            return;
        }
        interfaceC1444n.p().a(cVar);
    }

    public void j(x<? super T> xVar) {
        b("observeForever");
        b bVar = new b(xVar);
        AbstractC1449t<T>.d dVarO = this.f17228b.o(xVar, bVar);
        if (dVarO instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarO != null) {
            return;
        }
        bVar.a(true);
    }

    protected void m(T t10) {
        boolean z10;
        synchronized (this.f17227a) {
            z10 = this.f17232f == f17226k;
            this.f17232f = t10;
        }
        if (z10) {
            p159k.c.g().c(this.f17236j);
        }
    }

    public void n(x<? super T> xVar) {
        b("removeObserver");
        AbstractC1449t<T>.d dVarP = this.f17228b.p(xVar);
        if (dVarP == null) {
            return;
        }
        dVarP.c();
        dVarP.a(false);
    }

    protected void o(T t10) {
        b("setValue");
        this.f17233g++;
        this.f17231e = t10;
        e(null);
    }

    public AbstractC1449t() {
        this.f17227a = new Object();
        this.f17228b = new p174l.b<>();
        this.f17229c = 0;
        Object obj = f17226k;
        this.f17232f = obj;
        this.f17236j = new a();
        this.f17231e = obj;
        this.f17233g = -1;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.t$d */
    /* JADX INFO: compiled from: LiveData.java */
    private abstract class d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final x<? super T> f17241q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f17242u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17243v = -1;

        d(x<? super T> xVar) {
            this.f17241q = xVar;
        }

        void a(boolean z10) {
            if (z10 == this.f17242u) {
                return;
            }
            this.f17242u = z10;
            AbstractC1449t.this.c(z10 ? 1 : -1);
            if (this.f17242u) {
                AbstractC1449t.this.e(this);
            }
        }

        boolean d(InterfaceC1444n interfaceC1444n) {
            return false;
        }

        abstract boolean e();

        void c() {
        }
    }

    protected void k() {
    }

    protected void l() {
    }
}
