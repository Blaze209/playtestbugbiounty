package Z3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes.dex */
class l<R> implements h.b<R>, t4.a.f {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final c f12620S = new c();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p040c4.a f12621A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p040c4.a f12622B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p040c4.a f12623C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AtomicInteger f12624D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private X3.f f12625E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f12626F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f12627G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f12628H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f12629I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private v<?> f12630J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    X3.a f12631K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f12632L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    q f12633M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f12634N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    p<?> f12635O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private h<R> f12636P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private volatile boolean f12637Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f12638R;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f12639q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p299t4.c f12640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p.a f12641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p340w0.d<l<?>> f12642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final c f12643x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final m f12644y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p040c4.a f12645z;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final com.bumptech.glide.request.i f12646q;

        a(com.bumptech.glide.request.i iVar) {
            this.f12646q = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f12646q.h()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f12639q.c(this.f12646q)) {
                            l.this.b(this.f12646q);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final com.bumptech.glide.request.i f12648q;

        b(com.bumptech.glide.request.i iVar) {
            this.f12648q = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f12648q.h()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f12639q.c(this.f12648q)) {
                            l.this.f12635O.c();
                            l.this.g(this.f12648q);
                            l.this.r(this.f12648q);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static class c {
        c() {
        }

        public <R> p<R> a(v<R> vVar, boolean z10, X3.f fVar, p.a aVar) {
            return new p<>(vVar, z10, true, fVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.request.i f12650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f12651b;

        d(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f12650a = iVar;
            this.f12651b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f12650a.equals(((d) obj).f12650a);
            }
            return false;
        }

        public int hashCode() {
            return this.f12650a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List<d> f12652q;

        e() {
            this(new ArrayList(2));
        }

        private static d m(com.bumptech.glide.request.i iVar) {
            return new d(iVar, p284s4.e.a());
        }

        void b(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f12652q.add(new d(iVar, executor));
        }

        boolean c(com.bumptech.glide.request.i iVar) {
            return this.f12652q.contains(m(iVar));
        }

        void clear() {
            this.f12652q.clear();
        }

        e f() {
            return new e(new ArrayList(this.f12652q));
        }

        boolean isEmpty() {
            return this.f12652q.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f12652q.iterator();
        }

        void n(com.bumptech.glide.request.i iVar) {
            this.f12652q.remove(m(iVar));
        }

        int size() {
            return this.f12652q.size();
        }

        e(List<d> list) {
            this.f12652q = list;
        }
    }

    l(p040c4.a aVar, p040c4.a aVar2, p040c4.a aVar3, p040c4.a aVar4, m mVar, p.a aVar5, p340w0.d<l<?>> dVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, dVar, f12620S);
    }

    private p040c4.a j() {
        if (this.f12627G) {
            return this.f12622B;
        }
        return this.f12628H ? this.f12623C : this.f12621A;
    }

    private boolean m() {
        return this.f12634N || this.f12632L || this.f12637Q;
    }

    private synchronized void q() {
        if (this.f12625E == null) {
            throw new IllegalArgumentException();
        }
        this.f12639q.clear();
        this.f12625E = null;
        this.f12635O = null;
        this.f12630J = null;
        this.f12634N = false;
        this.f12637Q = false;
        this.f12632L = false;
        this.f12638R = false;
        this.f12636P.C(false);
        this.f12636P = null;
        this.f12633M = null;
        this.f12631K = null;
        this.f12642w.a(this);
    }

    synchronized void a(com.bumptech.glide.request.i iVar, Executor executor) {
        try {
            this.f12640u.c();
            this.f12639q.b(iVar, executor);
            if (this.f12632L) {
                k(1);
                executor.execute(new b(iVar));
            } else if (this.f12634N) {
                k(1);
                executor.execute(new a(iVar));
            } else {
                p284s4.j.a(!this.f12637Q, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void b(com.bumptech.glide.request.i iVar) {
        try {
            iVar.d(this.f12633M);
        } catch (Throwable th) {
            throw new Z3.b(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z3.h.b
    public void c(v<R> vVar, X3.a aVar, boolean z10) {
        synchronized (this) {
            this.f12630J = vVar;
            this.f12631K = aVar;
            this.f12638R = z10;
        }
        o();
    }

    @Override // Z3.h.b
    public void d(q qVar) {
        synchronized (this) {
            this.f12633M = qVar;
        }
        n();
    }

    @Override // Z3.h.b
    public void e(h<?> hVar) {
        j().execute(hVar);
    }

    @Override // t4.a.f
    public p299t4.c f() {
        return this.f12640u;
    }

    void g(com.bumptech.glide.request.i iVar) {
        try {
            iVar.c(this.f12635O, this.f12631K, this.f12638R);
        } catch (Throwable th) {
            throw new Z3.b(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.f12637Q = true;
        this.f12636P.h();
        this.f12644y.b(this, this.f12625E);
    }

    void i() {
        p<?> pVar;
        synchronized (this) {
            try {
                this.f12640u.c();
                p284s4.j.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.f12624D.decrementAndGet();
                p284s4.j.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    pVar = this.f12635O;
                    q();
                } else {
                    pVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i10) {
        p<?> pVar;
        p284s4.j.a(m(), "Not yet complete!");
        if (this.f12624D.getAndAdd(i10) == 0 && (pVar = this.f12635O) != null) {
            pVar.c();
        }
    }

    synchronized l<R> l(X3.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f12625E = fVar;
        this.f12626F = z10;
        this.f12627G = z11;
        this.f12628H = z12;
        this.f12629I = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f12640u.c();
                if (this.f12637Q) {
                    q();
                    return;
                }
                if (this.f12639q.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f12634N) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f12634N = true;
                X3.f fVar = this.f12625E;
                e eVarF = this.f12639q.f();
                k(eVarF.size() + 1);
                this.f12644y.d(this, fVar, null);
                for (d dVar : eVarF) {
                    dVar.f12651b.execute(new a(dVar.f12650a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            try {
                this.f12640u.c();
                if (this.f12637Q) {
                    this.f12630J.recycle();
                    q();
                    return;
                }
                if (this.f12639q.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f12632L) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f12635O = this.f12643x.a(this.f12630J, this.f12626F, this.f12625E, this.f12641v);
                this.f12632L = true;
                e eVarF = this.f12639q.f();
                k(eVarF.size() + 1);
                this.f12644y.d(this, this.f12625E, this.f12635O);
                for (d dVar : eVarF) {
                    dVar.f12651b.execute(new b(dVar.f12650a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f12629I;
    }

    synchronized void r(com.bumptech.glide.request.i iVar) {
        try {
            this.f12640u.c();
            this.f12639q.n(iVar);
            if (this.f12639q.isEmpty()) {
                h();
                if (this.f12632L || this.f12634N) {
                    if (this.f12624D.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(h<R> hVar) {
        try {
            this.f12636P = hVar;
            (hVar.I() ? this.f12645z : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    l(p040c4.a aVar, p040c4.a aVar2, p040c4.a aVar3, p040c4.a aVar4, m mVar, p.a aVar5, p340w0.d<l<?>> dVar, c cVar) {
        this.f12639q = new e();
        this.f12640u = p299t4.c.a();
        this.f12624D = new AtomicInteger();
        this.f12645z = aVar;
        this.f12621A = aVar2;
        this.f12622B = aVar3;
        this.f12623C = aVar4;
        this.f12644y = mVar;
        this.f12641v = aVar5;
        this.f12642w = dVar;
        this.f12643x = cVar;
    }
}
