package B1;

import Z0.Y;
import Z0.a0;
import android.util.Pair;
import androidx.media3.exoplayer.v0;
import java.util.Arrays;
import p037c1.S;
import p356x1.m0;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class B extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f717c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m0[] f721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f723f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final m0 f724g;

        a(String[] strArr, int[] iArr, m0[] m0VarArr, int[] iArr2, int[][][] iArr3, m0 m0Var) {
            this.f719b = strArr;
            this.f720c = iArr;
            this.f721d = m0VarArr;
            this.f723f = iArr3;
            this.f722e = iArr2;
            this.f724g = m0Var;
            this.f718a = iArr.length;
        }

        public int a(int i10, int i11, boolean z10) {
            int i12 = this.f721d[i10].b(i11).f12075a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iG = g(i10, i11, i14);
                if (iG == 4 || (z10 && iG == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f721d[i10].b(i11).c(iArr[i12]).f12337n;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !S.f(str, str2);
                }
                iMin = Math.min(iMin, v0.A(this.f723f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f722e[i10]) : iMin;
        }

        public int c(int i10, int i11, int i12) {
            return this.f723f[i10][i11][i12];
        }

        public int d() {
            return this.f718a;
        }

        public int e(int i10) {
            return this.f720c[i10];
        }

        public m0 f(int i10) {
            return this.f721d[i10];
        }

        public int g(int i10, int i11, int i12) {
            return v0.Q(c(i10, i11, i12));
        }

        public m0 h() {
            return this.f724g;
        }
    }

    private static int n(v0[] v0VarArr, a0 a0Var, int[] iArr, boolean z10) {
        int length = v0VarArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < v0VarArr.length; i11++) {
            v0 v0Var = v0VarArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < a0Var.f12075a; i12++) {
                iMax = Math.max(iMax, v0.Q(v0Var.b(a0Var.c(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] p(v0 v0Var, a0 a0Var) {
        int[] iArr = new int[a0Var.f12075a];
        for (int i10 = 0; i10 < a0Var.f12075a; i10++) {
            iArr[i10] = v0Var.b(a0Var.c(i10));
        }
        return iArr;
    }

    private static int[] q(v0[] v0VarArr) {
        int length = v0VarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = v0VarArr[i10].F();
        }
        return iArr;
    }

    @Override // B1.F
    public final void i(Object obj) {
        this.f717c = (a) obj;
    }

    @Override // B1.F
    public final G k(v0[] v0VarArr, m0 m0Var, x1.D.b bVar, Y y10) {
        int[] iArr = new int[v0VarArr.length + 1];
        int length = v0VarArr.length + 1;
        a0[][] a0VarArr = new a0[length][];
        int[][][] iArr2 = new int[v0VarArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = m0Var.f49115a;
            a0VarArr[i10] = new a0[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrQ = q(v0VarArr);
        for (int i12 = 0; i12 < m0Var.f49115a; i12++) {
            a0 a0VarB = m0Var.b(i12);
            int iN = n(v0VarArr, a0VarB, iArr, a0VarB.f12077c == 5);
            int[] iArrP = iN == v0VarArr.length ? new int[a0VarB.f12075a] : p(v0VarArr[iN], a0VarB);
            int i13 = iArr[iN];
            a0VarArr[iN][i13] = a0VarB;
            iArr2[iN][i13] = iArrP;
            iArr[iN] = i13 + 1;
        }
        m0[] m0VarArr = new m0[v0VarArr.length];
        String[] strArr = new String[v0VarArr.length];
        int[] iArr3 = new int[v0VarArr.length];
        for (int i14 = 0; i14 < v0VarArr.length; i14++) {
            int i15 = iArr[i14];
            m0VarArr[i14] = new m0((a0[]) S.h1(a0VarArr[i14], i15));
            iArr2[i14] = (int[][]) S.h1(iArr2[i14], i15);
            strArr[i14] = v0VarArr[i14].getName();
            iArr3[i14] = v0VarArr[i14].a();
        }
        a aVar = new a(strArr, iArr3, m0VarArr, iArrQ, iArr2, new m0((a0[]) S.h1(a0VarArr[v0VarArr.length], iArr[v0VarArr.length])));
        Pair<p146j1.u[], z[]> pairR = r(aVar, iArr2, iArrQ, bVar, y10);
        return new G((p146j1.u[]) pairR.first, (z[]) pairR.second, E.a(aVar, (C[]) pairR.second), aVar);
    }

    public final a o() {
        return this.f717c;
    }

    protected abstract Pair<p146j1.u[], z[]> r(a aVar, int[][][] iArr, int[] iArr2, x1.D.b bVar, Y y10);
}
