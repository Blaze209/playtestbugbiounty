package Z3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeJob.java */
/* JADX INFO: loaded from: classes.dex */
class h<R> implements Z3.f.a, Runnable, Comparable<h<?>>, t4.a.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.bumptech.glide.e f12530A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private X3.f f12531B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.bumptech.glide.h f12532C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private n f12533D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f12534E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f12535F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private j f12536G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private X3.i f12537H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private b<R> f12538I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f12539J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private EnumC0173h f12540K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private g f12541L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f12542M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f12543N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Object f12544O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Thread f12545P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private X3.f f12546Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private X3.f f12547R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Object f12548S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private X3.a f12549T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private com.bumptech.glide.load.data.d<?> f12550U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private volatile Z3.f f12551V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private volatile boolean f12552W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private volatile boolean f12553X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f12554Y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final e f12558w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p340w0.d<h<?>> f12559x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Z3.g<R> f12555q = new Z3.g<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List<Throwable> f12556u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p299t4.c f12557v = p299t4.c.a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d<?> f12560y = new d<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f f12561z = new f();

    /* JADX INFO: compiled from: DecodeJob.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f12564c;

        static {
            int[] iArr = new int[X3.c.values().length];
            f12564c = iArr;
            try {
                iArr[X3.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12564c[X3.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0173h.values().length];
            f12563b = iArr2;
            try {
                iArr2[EnumC0173h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12563b[EnumC0173h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12563b[EnumC0173h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12563b[EnumC0173h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12563b[EnumC0173h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f12562a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12562a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12562a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface b<R> {
        void c(v<R> vVar, X3.a aVar, boolean z10);

        void d(q qVar);

        void e(h<?> hVar);
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private final class c<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X3.a f12565a;

        c(X3.a aVar) {
            this.f12565a = aVar;
        }

        @Override // Z3.i.a
        public v<Z> a(v<Z> vVar) {
            return h.this.B(this.f12565a, vVar);
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private X3.f f12567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private X3.l<Z> f12568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u<Z> f12569c;

        d() {
        }

        void a() {
            this.f12567a = null;
            this.f12568b = null;
            this.f12569c = null;
        }

        void b(e eVar, X3.i iVar) {
            p299t4.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f12567a, new Z3.e(this.f12568b, this.f12569c, iVar));
            } finally {
                this.f12569c.g();
                p299t4.b.d();
            }
        }

        boolean c() {
            return this.f12569c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(X3.f fVar, X3.l<X> lVar, u<X> uVar) {
            this.f12567a = fVar;
            this.f12568b = lVar;
            this.f12569c = uVar;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface e {
        p024b4.a a();
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12572c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f12572c || z10 || this.f12571b) && this.f12570a;
        }

        synchronized boolean b() {
            this.f12571b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f12572c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f12570a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f12571b = false;
            this.f12570a = false;
            this.f12572c = false;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: Z3.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DecodeJob.java */
    private enum EnumC0173h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, p340w0.d<h<?>> dVar) {
        this.f12558w = eVar;
        this.f12559x = dVar;
    }

    private void A() {
        if (this.f12561z.c()) {
            D();
        }
    }

    private void D() {
        this.f12561z.e();
        this.f12560y.a();
        this.f12555q.a();
        this.f12552W = false;
        this.f12530A = null;
        this.f12531B = null;
        this.f12537H = null;
        this.f12532C = null;
        this.f12533D = null;
        this.f12538I = null;
        this.f12540K = null;
        this.f12551V = null;
        this.f12545P = null;
        this.f12546Q = null;
        this.f12548S = null;
        this.f12549T = null;
        this.f12550U = null;
        this.f12542M = 0L;
        this.f12553X = false;
        this.f12544O = null;
        this.f12556u.clear();
        this.f12559x.a(this);
    }

    private void E() {
        this.f12545P = Thread.currentThread();
        this.f12542M = p284s4.f.b();
        boolean zA = false;
        while (!this.f12553X && this.f12551V != null && !(zA = this.f12551V.a())) {
            this.f12540K = o(this.f12540K);
            this.f12551V = n();
            if (this.f12540K == EnumC0173h.SOURCE) {
                d();
                return;
            }
        }
        if ((this.f12540K == EnumC0173h.FINISHED || this.f12553X) && !zA) {
            y();
        }
    }

    private <Data, ResourceType> v<R> F(Data data, X3.a aVar, t<Data, ResourceType, R> tVar) {
        X3.i iVarP = p(aVar);
        com.bumptech.glide.load.data.e<Data> eVarL = this.f12530A.i().l(data);
        try {
            return tVar.a(eVarL, iVarP, this.f12534E, this.f12535F, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void G() {
        int i10 = a.f12562a[this.f12541L.ordinal()];
        if (i10 == 1) {
            this.f12540K = o(EnumC0173h.INITIALIZE);
            this.f12551V = n();
            E();
        } else if (i10 == 2) {
            E();
        } else {
            if (i10 == 3) {
                m();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f12541L);
        }
    }

    private void H() {
        Throwable th;
        this.f12557v.c();
        if (!this.f12552W) {
            this.f12552W = true;
            return;
        }
        if (this.f12556u.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f12556u;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> v<R> k(com.bumptech.glide.load.data.d<?> dVar, Data data, X3.a aVar) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = p284s4.f.b();
            v<R> vVarL = l(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                u("Decoded result " + vVarL, jB);
            }
            return vVarL;
        } finally {
            dVar.b();
        }
    }

    private <Data> v<R> l(Data data, X3.a aVar) {
        return F(data, aVar, this.f12555q.h(data.getClass()));
    }

    private void m() {
        v<R> vVarK;
        if (Log.isLoggable("DecodeJob", 2)) {
            v("Retrieved data", this.f12542M, "data: " + this.f12548S + ", cache key: " + this.f12546Q + ", fetcher: " + this.f12550U);
        }
        try {
            vVarK = k(this.f12550U, this.f12548S, this.f12549T);
        } catch (q e10) {
            e10.i(this.f12547R, this.f12549T);
            this.f12556u.add(e10);
            vVarK = null;
        }
        if (vVarK != null) {
            x(vVarK, this.f12549T, this.f12554Y);
        } else {
            E();
        }
    }

    private Z3.f n() {
        int i10 = a.f12563b[this.f12540K.ordinal()];
        if (i10 == 1) {
            return new w(this.f12555q, this);
        }
        if (i10 == 2) {
            return new Z3.c(this.f12555q, this);
        }
        if (i10 == 3) {
            return new z(this.f12555q, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f12540K);
    }

    private EnumC0173h o(EnumC0173h enumC0173h) {
        int i10 = a.f12563b[enumC0173h.ordinal()];
        if (i10 == 1) {
            return this.f12536G.a() ? EnumC0173h.DATA_CACHE : o(EnumC0173h.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f12543N ? EnumC0173h.FINISHED : EnumC0173h.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC0173h.FINISHED;
        }
        if (i10 == 5) {
            return this.f12536G.b() ? EnumC0173h.RESOURCE_CACHE : o(EnumC0173h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0173h);
    }

    private X3.i p(X3.a aVar) {
        X3.i iVar = this.f12537H;
        boolean z10 = aVar == X3.a.RESOURCE_DISK_CACHE || this.f12555q.w();
        X3.h<Boolean> hVar = p104g4.n.f33854j;
        Boolean bool = (Boolean) iVar.c(hVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return iVar;
        }
        X3.i iVar2 = new X3.i();
        iVar2.d(this.f12537H);
        iVar2.e(hVar, Boolean.valueOf(z10));
        return iVar2;
    }

    private int q() {
        return this.f12532C.ordinal();
    }

    private void u(String str, long j10) {
        v(str, j10, null);
    }

    private void v(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(p284s4.f.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f12533D);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void w(v<R> vVar, X3.a aVar, boolean z10) {
        H();
        this.f12538I.c(vVar, aVar, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(v<R> vVar, X3.a aVar, boolean z10) {
        u uVar;
        if (vVar instanceof r) {
            ((r) vVar).initialize();
        }
        if (this.f12560y.c()) {
            vVar = u.d(vVar);
            uVar = vVar;
        } else {
            uVar = 0;
        }
        w(vVar, aVar, z10);
        this.f12540K = EnumC0173h.ENCODE;
        try {
            if (this.f12560y.c()) {
                this.f12560y.b(this.f12558w, this.f12537H);
            }
            if (uVar != 0) {
                uVar.g();
            }
            z();
        } catch (Throwable th) {
            if (uVar != 0) {
                uVar.g();
            }
            throw th;
        }
    }

    private void y() {
        H();
        this.f12538I.d(new q("Failed to load resource", new ArrayList(this.f12556u)));
        A();
    }

    private void z() {
        if (this.f12561z.b()) {
            D();
        }
    }

    <Z> v<Z> B(X3.a aVar, v<Z> vVar) {
        v<Z> vVarB;
        X3.m<Z> mVar;
        X3.c cVarA;
        X3.f dVar;
        Class<?> cls = vVar.get().getClass();
        X3.l<Z> lVarN = null;
        if (aVar != X3.a.RESOURCE_DISK_CACHE) {
            X3.m<Z> mVarR = this.f12555q.r(cls);
            mVar = mVarR;
            vVarB = mVarR.b(this.f12530A, vVar, this.f12534E, this.f12535F);
        } else {
            vVarB = vVar;
            mVar = null;
        }
        if (!vVar.equals(vVarB)) {
            vVar.recycle();
        }
        if (this.f12555q.v(vVarB)) {
            lVarN = this.f12555q.n(vVarB);
            cVarA = lVarN.a(this.f12537H);
        } else {
            cVarA = X3.c.NONE;
        }
        X3.l lVar = lVarN;
        if (!this.f12536G.d(!this.f12555q.x(this.f12546Q), aVar, cVarA)) {
            return vVarB;
        }
        if (lVar == null) {
            throw new com.bumptech.glide.j.d(vVarB.get().getClass());
        }
        int i10 = a.f12564c[cVarA.ordinal()];
        if (i10 == 1) {
            dVar = new Z3.d(this.f12546Q, this.f12531B);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarA);
            }
            dVar = new x(this.f12555q.b(), this.f12546Q, this.f12531B, this.f12534E, this.f12535F, mVar, cls, this.f12537H);
        }
        u uVarD = u.d(vVarB);
        this.f12560y.d(dVar, lVar, uVarD);
        return uVarD;
    }

    void C(boolean z10) {
        if (this.f12561z.d(z10)) {
            D();
        }
    }

    boolean I() {
        EnumC0173h enumC0173hO = o(EnumC0173h.INITIALIZE);
        return enumC0173hO == EnumC0173h.RESOURCE_CACHE || enumC0173hO == EnumC0173h.DATA_CACHE;
    }

    @Override // Z3.f.a
    public void b(X3.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, X3.a aVar, X3.f fVar2) {
        this.f12546Q = fVar;
        this.f12548S = obj;
        this.f12550U = dVar;
        this.f12549T = aVar;
        this.f12547R = fVar2;
        this.f12554Y = fVar != this.f12555q.c().get(0);
        if (Thread.currentThread() != this.f12545P) {
            this.f12541L = g.DECODE_DATA;
            this.f12538I.e(this);
        } else {
            p299t4.b.a("DecodeJob.decodeFromRetrievedData");
            try {
                m();
            } finally {
                p299t4.b.d();
            }
        }
    }

    @Override // Z3.f.a
    public void d() {
        this.f12541L = g.SWITCH_TO_SOURCE_SERVICE;
        this.f12538I.e(this);
    }

    @Override // Z3.f.a
    public void e(X3.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, X3.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.f12556u.add(qVar);
        if (Thread.currentThread() == this.f12545P) {
            E();
        } else {
            this.f12541L = g.SWITCH_TO_SOURCE_SERVICE;
            this.f12538I.e(this);
        }
    }

    @Override // t4.a.f
    public p299t4.c f() {
        return this.f12557v;
    }

    public void h() {
        this.f12553X = true;
        Z3.f fVar = this.f12551V;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(h<?> hVar) {
        int iQ = q() - hVar.q();
        return iQ == 0 ? this.f12539J - hVar.f12539J : iQ;
    }

    @Override // java.lang.Runnable
    public void run() {
        p299t4.b.b("DecodeJob#run(model=%s)", this.f12544O);
        com.bumptech.glide.load.data.d<?> dVar = this.f12550U;
        try {
            try {
                try {
                    if (this.f12553X) {
                        y();
                        if (dVar != null) {
                            dVar.b();
                        }
                        p299t4.b.d();
                        return;
                    }
                    G();
                    if (dVar != null) {
                        dVar.b();
                    }
                    p299t4.b.d();
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f12553X + ", stage: " + this.f12540K, th);
                    }
                    if (this.f12540K != EnumC0173h.ENCODE) {
                        this.f12556u.add(th);
                        y();
                    }
                    if (!this.f12553X) {
                        throw th;
                    }
                    throw th;
                }
            } catch (Z3.b e10) {
                throw e10;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            p299t4.b.d();
            throw th2;
        }
    }

    h<R> t(com.bumptech.glide.e eVar, Object obj, n nVar, X3.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, X3.m<?>> map, boolean z10, boolean z11, boolean z12, X3.i iVar, b<R> bVar, int i12) {
        this.f12555q.u(eVar, obj, fVar, i10, i11, jVar, cls, cls2, hVar, iVar, map, z10, z11, this.f12558w);
        this.f12530A = eVar;
        this.f12531B = fVar;
        this.f12532C = hVar;
        this.f12533D = nVar;
        this.f12534E = i10;
        this.f12535F = i11;
        this.f12536G = jVar;
        this.f12543N = z12;
        this.f12537H = iVar;
        this.f12538I = bVar;
        this.f12539J = i12;
        this.f12541L = g.INITIALIZE;
        this.f12544O = obj;
        return this;
    }
}
