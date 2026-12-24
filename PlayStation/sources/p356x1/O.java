package p356x1;

import T8.J;
import T8.K;
import Z0.A;
import Z0.Y;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p037c1.C1774a;
import p085f1.H;

/* JADX INFO: compiled from: MergingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class O extends AbstractC3268h<Integer> {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final A f48843O = new A.c().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f48844D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f48845E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final D[] f48846F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Y[] f48847G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ArrayList<D> f48848H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final InterfaceC3270j f48849I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Map<Object, Long> f48850J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final J<Object, C3265e> f48851K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f48852L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long[][] f48853M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private b f48854N;

    /* JADX INFO: compiled from: MergingMediaSource.java */
    private static final class a extends AbstractC3282w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f48855f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f48856g;

        public a(Y y10, Map<Object, Long> map) {
            super(y10);
            int iT = y10.t();
            this.f48856g = new long[y10.t()];
            Y.d dVar = new Y.d();
            for (int i10 = 0; i10 < iT; i10++) {
                this.f48856g[i10] = y10.r(i10, dVar).f12039m;
            }
            int iM = y10.m();
            this.f48855f = new long[iM];
            Y.b bVar = new Y.b();
            for (int i11 = 0; i11 < iM; i11++) {
                y10.k(i11, bVar, true);
                long jLongValue = ((Long) C1774a.f(map.get(bVar.f12001b))).longValue();
                long[] jArr = this.f48855f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f12003d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f12003d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f48856g;
                    int i12 = bVar.f12002c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            super.k(i10, bVar, z10);
            bVar.f12003d = this.f48855f[i10];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            long jMin;
            super.s(i10, dVar, j10);
            long j11 = this.f48856g[i10];
            dVar.f12039m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = dVar.f12038l;
                if (j12 == -9223372036854775807L) {
                    jMin = dVar.f12038l;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = dVar.f12038l;
            }
            dVar.f12038l = jMin;
            return dVar;
        }
    }

    /* JADX INFO: compiled from: MergingMediaSource.java */
    public static final class b extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f48857q;

        public b(int i10) {
            this.f48857q = i10;
        }
    }

    public O(D... dArr) {
        this(false, dArr);
    }

    private void N() {
        Y.b bVar = new Y.b();
        for (int i10 = 0; i10 < this.f48852L; i10++) {
            long j10 = -this.f48847G[0].j(i10, bVar).q();
            int i11 = 1;
            while (true) {
                Y[] yArr = this.f48847G;
                if (i11 < yArr.length) {
                    this.f48853M[i10][i11] = j10 - (-yArr[i11].j(i10, bVar).q());
                    i11++;
                }
            }
        }
    }

    private void Q() {
        Y[] yArr;
        Y.b bVar = new Y.b();
        for (int i10 = 0; i10 < this.f48852L; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                yArr = this.f48847G;
                if (i11 >= yArr.length) {
                    break;
                }
                long jM = yArr[i11].j(i10, bVar).m();
                if (jM != -9223372036854775807L) {
                    long j11 = jM + this.f48853M[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object objQ = yArr[0].q(i10);
            this.f48850J.put(objQ, Long.valueOf(j10));
            Iterator<C3265e> it = this.f48851K.get(objQ).iterator();
            while (it.hasNext()) {
                it.next().w(0L, j10);
            }
        }
    }

    @Override // p356x1.AbstractC3268h, p356x1.AbstractC3261a
    protected void D(H h10) {
        super.D(h10);
        for (int i10 = 0; i10 < this.f48846F.length; i10++) {
            M(Integer.valueOf(i10), this.f48846F[i10]);
        }
    }

    @Override // p356x1.AbstractC3268h, p356x1.AbstractC3261a
    protected void F() {
        super.F();
        Arrays.fill(this.f48847G, (Object) null);
        this.f48852L = -1;
        this.f48854N = null;
        this.f48848H.clear();
        Collections.addAll(this.f48848H, this.f48846F);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public D.b H(Integer num, D.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void K(Integer num, D d10, Y y10) {
        if (this.f48854N != null) {
            return;
        }
        if (this.f48852L == -1) {
            this.f48852L = y10.m();
        } else if (y10.m() != this.f48852L) {
            this.f48854N = new b(0);
            return;
        }
        if (this.f48853M.length == 0) {
            this.f48853M = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f48852L, this.f48847G.length);
        }
        this.f48848H.remove(d10);
        this.f48847G[num.intValue()] = y10;
        if (this.f48848H.isEmpty()) {
            if (this.f48844D) {
                N();
            }
            Y aVar = this.f48847G[0];
            if (this.f48845E) {
                Q();
                aVar = new a(aVar, this.f48850J);
            }
            E(aVar);
        }
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        int length = this.f48846F.length;
        C[] cArr = new C[length];
        int iF = this.f48847G[0].f(bVar.f48796a);
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = this.f48846F[i10].b(bVar.a(this.f48847G[i10].q(iF)), bVar2, j10 - this.f48853M[iF][i10]);
        }
        N n10 = new N(this.f48849I, this.f48853M[iF], cArr);
        if (!this.f48845E) {
            return n10;
        }
        C3265e c3265e = new C3265e(n10, true, 0L, ((Long) C1774a.f(this.f48850J.get(bVar.f48796a))).longValue());
        this.f48851K.put(bVar.f48796a, c3265e);
        return c3265e;
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        D[] dArr = this.f48846F;
        return dArr.length > 0 && dArr[0].c(a10);
    }

    @Override // p356x1.D
    public void e(C c10) {
        if (this.f48845E) {
            C3265e c3265e = (C3265e) c10;
            for (Map.Entry<Object, C3265e> entry : this.f48851K.a()) {
                if (entry.getValue().equals(c3265e)) {
                    this.f48851K.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            c10 = c3265e.f49008q;
        }
        N n10 = (N) c10;
        int i10 = 0;
        while (true) {
            D[] dArr = this.f48846F;
            if (i10 >= dArr.length) {
                return;
            }
            dArr[i10].e(n10.o(i10));
            i10++;
        }
    }

    @Override // p356x1.D
    public A l() {
        D[] dArr = this.f48846F;
        return dArr.length > 0 ? dArr[0].l() : f48843O;
    }

    @Override // p356x1.AbstractC3268h, p356x1.D
    public void m() throws b {
        b bVar = this.f48854N;
        if (bVar != null) {
            throw bVar;
        }
        super.m();
    }

    @Override // p356x1.D
    public void u(A a10) {
        this.f48846F[0].u(a10);
    }

    public O(boolean z10, D... dArr) {
        this(z10, false, dArr);
    }

    public O(boolean z10, boolean z11, D... dArr) {
        this(z10, z11, new C3271k(), dArr);
    }

    public O(boolean z10, boolean z11, InterfaceC3270j interfaceC3270j, D... dArr) {
        this.f48844D = z10;
        this.f48845E = z11;
        this.f48846F = dArr;
        this.f48849I = interfaceC3270j;
        this.f48848H = new ArrayList<>(Arrays.asList(dArr));
        this.f48852L = -1;
        this.f48847G = new Y[dArr.length];
        this.f48853M = new long[0][];
        this.f48850J = new HashMap();
        this.f48851K = K.a().a().e();
    }
}
