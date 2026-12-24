package p205n0;

import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f40490n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40491a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40492b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40493c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f40494d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f40495e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f40496f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f40497g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f40498h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f40499i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f40500j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f40501k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f40502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f40503m;

    j(b bVar, c cVar) {
        this.f40502l = bVar;
        this.f40503m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f40472c % this.f40493c;
        int[] iArr2 = this.f40494d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f40495e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f40495e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f40496f[i10] = iVar.f40472c;
        this.f40497g[i10] = f10;
        this.f40498h[i10] = -1;
        this.f40499i[i10] = -1;
        iVar.a(this.f40502l);
        iVar.f40482m++;
        this.f40500j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f40492b; i10++) {
            if (this.f40496f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f40492b * 2;
        this.f40496f = Arrays.copyOf(this.f40496f, i10);
        this.f40497g = Arrays.copyOf(this.f40497g, i10);
        this.f40498h = Arrays.copyOf(this.f40498h, i10);
        this.f40499i = Arrays.copyOf(this.f40499i, i10);
        this.f40495e = Arrays.copyOf(this.f40495e, i10);
        for (int i11 = this.f40492b; i11 < i10; i11++) {
            this.f40496f[i11] = -1;
            this.f40495e[i11] = -1;
        }
        this.f40492b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int iN = n();
        m(iN, iVar, f10);
        if (i10 != -1) {
            this.f40498h[iN] = i10;
            int[] iArr = this.f40499i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f40498h[iN] = -1;
            if (this.f40500j > 0) {
                this.f40499i[iN] = this.f40501k;
                this.f40501k = iN;
            } else {
                this.f40499i[iN] = -1;
            }
        }
        int i11 = this.f40499i[iN];
        if (i11 != -1) {
            this.f40498h[i11] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f40472c;
        int i12 = i11 % this.f40493c;
        int[] iArr2 = this.f40494d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f40496f[i13] == i11) {
            int[] iArr3 = this.f40495e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f40495e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f40496f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f40496f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // n0.b.a
    public void a(i iVar, float f10) {
        float f11 = f40490n;
        if (f10 > (-f11) && f10 < f11) {
            h(iVar, true);
            return;
        }
        if (this.f40500j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f40501k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f40497g[iP] = f10;
            return;
        }
        if (this.f40500j + 1 >= this.f40492b) {
            o();
        }
        int i10 = this.f40500j;
        int i11 = this.f40501k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f40496f[i11];
            int i15 = iVar.f40472c;
            if (i14 == i15) {
                this.f40497g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f40499i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // n0.b.a
    public float b(b bVar, boolean z10) {
        float fI = i(bVar.f40426a);
        h(bVar.f40426a, z10);
        j jVar = (j) bVar.f40430e;
        int iC = jVar.c();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iC) {
            int i12 = jVar.f40496f[i11];
            if (i12 != -1) {
                j(this.f40503m.f40435d[i12], jVar.f40497g[i11] * fI, z10);
                i10++;
            }
            i11++;
        }
        return fI;
    }

    @Override // n0.b.a
    public int c() {
        return this.f40500j;
    }

    @Override // n0.b.a
    public void clear() {
        int i10 = this.f40500j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarE = e(i11);
            if (iVarE != null) {
                iVarE.c(this.f40502l);
            }
        }
        for (int i12 = 0; i12 < this.f40492b; i12++) {
            this.f40496f[i12] = -1;
            this.f40495e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f40493c; i13++) {
            this.f40494d[i13] = -1;
        }
        this.f40500j = 0;
        this.f40501k = -1;
    }

    @Override // n0.b.a
    public boolean d(i iVar) {
        return p(iVar) != -1;
    }

    @Override // n0.b.a
    public i e(int i10) {
        int i11 = this.f40500j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f40501k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f40503m.f40435d[this.f40496f[i12]];
            }
            i12 = this.f40499i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // n0.b.a
    public void f() {
        int i10 = this.f40500j;
        int i11 = this.f40501k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f40497g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f40499i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // n0.b.a
    public float g(int i10) {
        int i11 = this.f40500j;
        int i12 = this.f40501k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f40497g[i12];
            }
            i12 = this.f40499i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // n0.b.a
    public float h(i iVar, boolean z10) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f40497g[iP];
        if (this.f40501k == iP) {
            this.f40501k = this.f40499i[iP];
        }
        this.f40496f[iP] = -1;
        int[] iArr = this.f40498h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f40499i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f40499i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f40500j--;
        iVar.f40482m--;
        if (z10) {
            iVar.c(this.f40502l);
        }
        return f10;
    }

    @Override // n0.b.a
    public float i(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f40497g[iP];
        }
        return 0.0f;
    }

    @Override // n0.b.a
    public void j(i iVar, float f10, boolean z10) {
        float f11 = f40490n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(iVar);
            if (iP == -1) {
                a(iVar, f10);
                return;
            }
            float[] fArr = this.f40497g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f40490n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            h(iVar, z10);
        }
    }

    @Override // n0.b.a
    public void k(float f10) {
        int i10 = this.f40500j;
        int i11 = this.f40501k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f40497g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f40499i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f40500j == 0) {
            return -1;
        }
        int i10 = iVar.f40472c;
        int i11 = this.f40494d[i10 % this.f40493c];
        if (i11 == -1) {
            return -1;
        }
        if (this.f40496f[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f40495e[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f40496f[i11] != i10);
        if (i11 != -1 && this.f40496f[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f40500j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarE = e(i11);
            if (iVarE != null) {
                String str2 = str + iVarE + " = " + g(i11) + " ";
                int iP = p(iVarE);
                String str3 = str2 + "[p: ";
                String str4 = (this.f40498h[iP] != -1 ? str3 + this.f40503m.f40435d[this.f40496f[this.f40498h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f40499i[iP] != -1 ? str4 + this.f40503m.f40435d[this.f40496f[this.f40499i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
