package androidx.media3.exoplayer;

import Z0.C1257a;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p356x1.AbstractC3282w;

/* JADX INFO: compiled from: PlaylistTimeline.java */
/* JADX INFO: loaded from: classes.dex */
final class t0 extends p146j1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f18180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f18181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Z0.Y[] f18182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f18183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap<Object, Integer> f18184n;

    /* JADX INFO: compiled from: PlaylistTimeline.java */
    class a extends AbstractC3282w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Z0.Y.d f18185f;

        a(Z0.Y y10) {
            super(y10);
            this.f18185f = new Z0.Y.d();
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Z0.Y.b k(int i10, Z0.Y.b bVar, boolean z10) {
            Z0.Y.b bVarK = super.k(i10, bVar, z10);
            if (super.r(bVarK.f12002c, this.f18185f).g()) {
                bVarK.w(bVar.f12000a, bVar.f12001b, bVar.f12002c, bVar.f12003d, bVar.f12004e, C1257a.f12043g, true);
            } else {
                bVarK.f12005f = true;
            }
            return bVarK;
        }
    }

    public t0(Collection<? extends c0> collection, p356x1.d0 d0Var) {
        this(L(collection), M(collection), d0Var);
    }

    private static Z0.Y[] L(Collection<? extends c0> collection) {
        Z0.Y[] yArr = new Z0.Y[collection.size()];
        Iterator<? extends c0> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            yArr[i10] = it.next().b();
            i10++;
        }
        return yArr;
    }

    private static Object[] M(Collection<? extends c0> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends c0> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = it.next().a();
            i10++;
        }
        return objArr;
    }

    @Override // p146j1.a
    protected Object C(int i10) {
        return this.f18183m[i10];
    }

    @Override // p146j1.a
    protected int E(int i10) {
        return this.f18180j[i10];
    }

    @Override // p146j1.a
    protected int F(int i10) {
        return this.f18181k[i10];
    }

    @Override // p146j1.a
    protected Z0.Y I(int i10) {
        return this.f18182l[i10];
    }

    public t0 J(p356x1.d0 d0Var) {
        Z0.Y[] yArr = new Z0.Y[this.f18182l.length];
        int i10 = 0;
        while (true) {
            Z0.Y[] yArr2 = this.f18182l;
            if (i10 >= yArr2.length) {
                return new t0(yArr, this.f18183m, d0Var);
            }
            yArr[i10] = new a(yArr2[i10]);
            i10++;
        }
    }

    List<Z0.Y> K() {
        return Arrays.asList(this.f18182l);
    }

    @Override // Z0.Y
    public int m() {
        return this.f18179i;
    }

    @Override // Z0.Y
    public int t() {
        return this.f18178h;
    }

    @Override // p146j1.a
    protected int x(Object obj) {
        Integer num = this.f18184n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p146j1.a
    protected int y(int i10) {
        return p037c1.S.j(this.f18180j, i10 + 1, false, false);
    }

    @Override // p146j1.a
    protected int z(int i10) {
        return p037c1.S.j(this.f18181k, i10 + 1, false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private t0(Z0.Y[] yArr, Object[] objArr, p356x1.d0 d0Var) {
        super(false, d0Var);
        int i10 = 0;
        int length = yArr.length;
        this.f18182l = yArr;
        this.f18180j = new int[length];
        this.f18181k = new int[length];
        this.f18183m = objArr;
        this.f18184n = new HashMap<>();
        int length2 = yArr.length;
        int iT = 0;
        int iM = 0;
        int i11 = 0;
        while (i10 < length2) {
            Z0.Y y10 = yArr[i10];
            this.f18182l[i11] = y10;
            this.f18181k[i11] = iT;
            this.f18180j[i11] = iM;
            iT += y10.t();
            iM += this.f18182l[i11].m();
            this.f18184n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f18178h = iT;
        this.f18179i = iM;
    }
}
