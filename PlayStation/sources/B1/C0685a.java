package B1;

import T8.AbstractC1093y;
import T8.J;
import T8.K;
import Z0.C1276u;
import Z0.Y;
import Z0.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p037c1.InterfaceC1778e;
import p037c1.S;

/* JADX INFO: renamed from: B1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public class C0685a extends AbstractC0687c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1.d f735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f740m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f741n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f742o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC1093y<C0009a> f743p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1778e f744q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f745r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f746s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f747t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f748u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p386z1.m f749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f750w;

    /* JADX INFO: renamed from: B1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class C0009a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f752b;

        public C0009a(long j10, long j11) {
            this.f751a = j10;
            this.f752b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0009a)) {
                return false;
            }
            C0009a c0009a = (C0009a) obj;
            return this.f751a == c0009a.f751a && this.f752b == c0009a.f752b;
        }

        public int hashCode() {
            return (((int) this.f751a) * 31) + ((int) this.f752b);
        }
    }

    /* JADX INFO: renamed from: B1.a$b */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class b implements z.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC1778e f760h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B1.z.b
        public final z[] a(z.a[] aVarArr, C1.d dVar, x1.D.b bVar, Y y10) {
            AbstractC1093y abstractC1093yA = C0685a.A(aVarArr);
            z[] zVarArr = new z[aVarArr.length];
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                z.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f905b;
                    if (iArr.length != 0) {
                        zVarArr[i10] = iArr.length == 1 ? new A(aVar.f904a, iArr[0], aVar.f906c) : b(aVar.f904a, iArr, aVar.f906c, dVar, (AbstractC1093y) abstractC1093yA.get(i10));
                    }
                }
            }
            return zVarArr;
        }

        protected C0685a b(a0 a0Var, int[] iArr, int i10, C1.d dVar, AbstractC1093y<C0009a> abstractC1093y) {
            return new C0685a(a0Var, iArr, i10, dVar, this.f753a, this.f754b, this.f755c, this.f756d, this.f757e, this.f758f, this.f759g, abstractC1093y, this.f760h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC1778e.f22468a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC1778e interfaceC1778e) {
            this.f753a = i10;
            this.f754b = i11;
            this.f755c = i12;
            this.f756d = i13;
            this.f757e = i14;
            this.f758f = f10;
            this.f759g = f11;
            this.f760h = interfaceC1778e;
        }
    }

    protected C0685a(a0 a0Var, int[] iArr, int i10, C1.d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List<C0009a> list, InterfaceC1778e interfaceC1778e) {
        long j13;
        super(a0Var, iArr, i10);
        if (j12 < j10) {
            p037c1.r.i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f735h = dVar;
        this.f736i = j10 * 1000;
        this.f737j = j11 * 1000;
        this.f738k = j13 * 1000;
        this.f739l = i11;
        this.f740m = i12;
        this.f741n = f10;
        this.f742o = f11;
        this.f743p = AbstractC1093y.v(list);
        this.f744q = interfaceC1778e;
        this.f745r = 1.0f;
        this.f747t = 0;
        this.f748u = -9223372036854775807L;
        this.f750w = -2147483647L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1093y<AbstractC1093y<C0009a>> A(z.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (z.a aVar : aVarArr) {
            if (aVar == null || aVar.f905b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC1093y.a aVarS = AbstractC1093y.s();
                aVarS.a(new C0009a(0L, 0L));
                arrayList.add(aVarS);
            }
        }
        long[][] jArrF = F(aVarArr);
        int[] iArr = new int[jArrF.length];
        long[] jArr = new long[jArrF.length];
        for (int i10 = 0; i10 < jArrF.length; i10++) {
            long[] jArr2 = jArrF[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        x(arrayList, jArr);
        AbstractC1093y<Integer> abstractC1093yG = G(jArrF);
        for (int i11 = 0; i11 < abstractC1093yG.size(); i11++) {
            int iIntValue = abstractC1093yG.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrF[iIntValue][i12];
            x(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        x(arrayList, jArr);
        AbstractC1093y.a aVarS2 = AbstractC1093y.s();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC1093y.a aVar2 = (AbstractC1093y.a) arrayList.get(i14);
            aVarS2.a(aVar2 == null ? AbstractC1093y.z() : aVar2.k());
        }
        return aVarS2.k();
    }

    private long B(long j10) {
        long jH = H(j10);
        if (this.f743p.isEmpty()) {
            return jH;
        }
        int i10 = 1;
        while (i10 < this.f743p.size() - 1 && this.f743p.get(i10).f751a < jH) {
            i10++;
        }
        C0009a c0009a = this.f743p.get(i10 - 1);
        C0009a c0009a2 = this.f743p.get(i10);
        long j11 = c0009a.f751a;
        float f10 = (jH - j11) / (c0009a2.f751a - j11);
        long j12 = c0009a.f752b;
        return j12 + ((long) (f10 * (c0009a2.f752b - j12)));
    }

    private long C(List<? extends p386z1.m> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        p386z1.m mVar = (p386z1.m) T8.D.d(list);
        long j10 = mVar.f50410g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = mVar.f50411h;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private long E(p386z1.n[] nVarArr, List<? extends p386z1.m> list) {
        int i10 = this.f746s;
        if (i10 < nVarArr.length && nVarArr[i10].next()) {
            p386z1.n nVar = nVarArr[this.f746s];
            return nVar.b() - nVar.a();
        }
        for (p386z1.n nVar2 : nVarArr) {
            if (nVar2.next()) {
                return nVar2.b() - nVar2.a();
            }
        }
        return C(list);
    }

    private static long[][] F(z.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            z.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f905b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f905b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f904a.c(iArr[i11]).f12332i;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static AbstractC1093y<Integer> G(long[][] jArr) {
        J jE = K.c().a().e();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    jE.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return AbstractC1093y.v(jE.values());
    }

    private long H(long j10) {
        long jG = this.f735h.g();
        this.f750w = jG;
        long j11 = (long) (jG * this.f741n);
        long jB = this.f735h.b();
        if (jB == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (j11 / this.f745r);
        }
        float f10 = j10;
        return (long) ((j11 * Math.max((f10 / this.f745r) - jB, 0.0f)) / f10);
    }

    private long I(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f736i;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f742o), this.f736i);
    }

    private static void x(List<AbstractC1093y.a<C0009a>> list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC1093y.a<C0009a> aVar = list.get(i10);
            if (aVar != null) {
                aVar.a(new C0009a(j10, jArr[i10]));
            }
        }
    }

    private int z(long j10, long j11) {
        long jB = B(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f762b; i11++) {
            if (j10 == Long.MIN_VALUE || !b(i11, j10)) {
                C1276u c1276uH = h(i11);
                if (y(c1276uH, c1276uH.f12332i, jB)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    protected long D() {
        return this.f738k;
    }

    protected boolean J(long j10, List<? extends p386z1.m> list) {
        long j11 = this.f748u;
        return j11 == -9223372036854775807L || j10 - j11 >= 1000 || !(list.isEmpty() || ((p386z1.m) T8.D.d(list)).equals(this.f749v));
    }

    @Override // B1.z
    public long a() {
        return this.f750w;
    }

    @Override // B1.z
    public void c(long j10, long j11, long j12, List<? extends p386z1.m> list, p386z1.n[] nVarArr) {
        long jB = this.f744q.b();
        long jE = E(nVarArr, list);
        int i10 = this.f747t;
        if (i10 == 0) {
            this.f747t = 1;
            this.f746s = z(jB, jE);
            return;
        }
        int i11 = this.f746s;
        int iD = list.isEmpty() ? -1 : d(((p386z1.m) T8.D.d(list)).f50407d);
        if (iD != -1) {
            i10 = ((p386z1.m) T8.D.d(list)).f50408e;
            i11 = iD;
        }
        int iZ = z(jB, jE);
        if (iZ != i11 && !b(i11, jB)) {
            C1276u c1276uH = h(i11);
            C1276u c1276uH2 = h(iZ);
            long jI = I(j12, jE);
            int i12 = c1276uH2.f12332i;
            int i13 = c1276uH.f12332i;
            if ((i12 > i13 && j11 < jI) || (i12 < i13 && j11 >= this.f737j)) {
                iZ = i11;
            }
        }
        if (iZ != i11) {
            i10 = 3;
        }
        this.f747t = i10;
        this.f746s = iZ;
    }

    @Override // B1.AbstractC0687c, B1.z
    public void disable() {
        this.f749v = null;
    }

    @Override // B1.AbstractC0687c, B1.z
    public void enable() {
        this.f748u = -9223372036854775807L;
        this.f749v = null;
    }

    @Override // B1.z
    public int f() {
        return this.f746s;
    }

    @Override // B1.AbstractC0687c, B1.z
    public int j(long j10, List<? extends p386z1.m> list) {
        int i10;
        int i11;
        long jB = this.f744q.b();
        if (!J(jB, list)) {
            return list.size();
        }
        this.f748u = jB;
        this.f749v = list.isEmpty() ? null : (p386z1.m) T8.D.d(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jR0 = S.r0(list.get(size - 1).f50410g - j10, this.f745r);
        long jD = D();
        if (jR0 < jD) {
            return size;
        }
        C1276u c1276uH = h(z(jB, C(list)));
        for (int i12 = 0; i12 < size; i12++) {
            p386z1.m mVar = list.get(i12);
            C1276u c1276u = mVar.f50407d;
            if (S.r0(mVar.f50410g - j10, this.f745r) >= jD && c1276u.f12332i < c1276uH.f12332i && (i10 = c1276u.f12344u) != -1 && i10 <= this.f740m && (i11 = c1276u.f12343t) != -1 && i11 <= this.f739l && i10 < c1276uH.f12344u) {
                return i12;
            }
        }
        return size;
    }

    @Override // B1.z
    public int n() {
        return this.f747t;
    }

    @Override // B1.AbstractC0687c, B1.z
    public void p(float f10) {
        this.f745r = f10;
    }

    @Override // B1.z
    public Object q() {
        return null;
    }

    protected boolean y(C1276u c1276u, int i10, long j10) {
        return ((long) i10) <= j10;
    }
}
