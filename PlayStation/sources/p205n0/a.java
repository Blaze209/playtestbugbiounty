package p205n0;

import java.util.Arrays;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f40414l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f40416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f40417c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40415a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40418d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f40419e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f40420f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f40421g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f40422h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40423i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40424j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f40425k = false;

    a(b bVar, c cVar) {
        this.f40416b = bVar;
        this.f40417c = cVar;
    }

    @Override // n0.b.a
    public final void a(i iVar, float f10) {
        if (f10 == 0.0f) {
            h(iVar, true);
            return;
        }
        int i10 = this.f40423i;
        if (i10 == -1) {
            this.f40423i = 0;
            this.f40422h[0] = f10;
            this.f40420f[0] = iVar.f40472c;
            this.f40421g[0] = -1;
            iVar.f40482m++;
            iVar.a(this.f40416b);
            this.f40415a++;
            if (this.f40425k) {
                return;
            }
            int i11 = this.f40424j + 1;
            this.f40424j = i11;
            int[] iArr = this.f40420f;
            if (i11 >= iArr.length) {
                this.f40425k = true;
                this.f40424j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f40415a; i13++) {
            int i14 = this.f40420f[i10];
            int i15 = iVar.f40472c;
            if (i14 == i15) {
                this.f40422h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f40421g[i10];
        }
        int length = this.f40424j;
        int i16 = length + 1;
        if (this.f40425k) {
            int[] iArr2 = this.f40420f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f40420f;
        if (length >= iArr3.length && this.f40415a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f40420f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f40420f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f40418d * 2;
            this.f40418d = i18;
            this.f40425k = false;
            this.f40424j = length - 1;
            this.f40422h = Arrays.copyOf(this.f40422h, i18);
            this.f40420f = Arrays.copyOf(this.f40420f, this.f40418d);
            this.f40421g = Arrays.copyOf(this.f40421g, this.f40418d);
        }
        this.f40420f[length] = iVar.f40472c;
        this.f40422h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f40421g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f40421g[length] = this.f40423i;
            this.f40423i = length;
        }
        iVar.f40482m++;
        iVar.a(this.f40416b);
        int i19 = this.f40415a + 1;
        this.f40415a = i19;
        if (!this.f40425k) {
            this.f40424j++;
        }
        int[] iArr7 = this.f40420f;
        if (i19 >= iArr7.length) {
            this.f40425k = true;
        }
        if (this.f40424j >= iArr7.length) {
            this.f40425k = true;
            this.f40424j = iArr7.length - 1;
        }
    }

    @Override // n0.b.a
    public float b(b bVar, boolean z10) {
        float fI = i(bVar.f40426a);
        h(bVar.f40426a, z10);
        b.a aVar = bVar.f40430e;
        int iC = aVar.c();
        for (int i10 = 0; i10 < iC; i10++) {
            i iVarE = aVar.e(i10);
            j(iVarE, aVar.i(iVarE) * fI, z10);
        }
        return fI;
    }

    @Override // n0.b.a
    public int c() {
        return this.f40415a;
    }

    @Override // n0.b.a
    public final void clear() {
        int i10 = this.f40423i;
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            i iVar = this.f40417c.f40435d[this.f40420f[i10]];
            if (iVar != null) {
                iVar.c(this.f40416b);
            }
            i10 = this.f40421g[i10];
        }
        this.f40423i = -1;
        this.f40424j = -1;
        this.f40425k = false;
        this.f40415a = 0;
    }

    @Override // n0.b.a
    public boolean d(i iVar) {
        int i10 = this.f40423i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            if (this.f40420f[i10] == iVar.f40472c) {
                return true;
            }
            i10 = this.f40421g[i10];
        }
        return false;
    }

    @Override // n0.b.a
    public i e(int i10) {
        int i11 = this.f40423i;
        for (int i12 = 0; i11 != -1 && i12 < this.f40415a; i12++) {
            if (i12 == i10) {
                return this.f40417c.f40435d[this.f40420f[i11]];
            }
            i11 = this.f40421g[i11];
        }
        return null;
    }

    @Override // n0.b.a
    public void f() {
        int i10 = this.f40423i;
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            float[] fArr = this.f40422h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f40421g[i10];
        }
    }

    @Override // n0.b.a
    public float g(int i10) {
        int i11 = this.f40423i;
        for (int i12 = 0; i11 != -1 && i12 < this.f40415a; i12++) {
            if (i12 == i10) {
                return this.f40422h[i11];
            }
            i11 = this.f40421g[i11];
        }
        return 0.0f;
    }

    @Override // n0.b.a
    public final float h(i iVar, boolean z10) {
        if (this.f40419e == iVar) {
            this.f40419e = null;
        }
        int i10 = this.f40423i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f40415a) {
            if (this.f40420f[i10] == iVar.f40472c) {
                if (i10 == this.f40423i) {
                    this.f40423i = this.f40421g[i10];
                } else {
                    int[] iArr = this.f40421g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.c(this.f40416b);
                }
                iVar.f40482m--;
                this.f40415a--;
                this.f40420f[i10] = -1;
                if (this.f40425k) {
                    this.f40424j = i10;
                }
                return this.f40422h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f40421g[i10];
        }
        return 0.0f;
    }

    @Override // n0.b.a
    public final float i(i iVar) {
        int i10 = this.f40423i;
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            if (this.f40420f[i10] == iVar.f40472c) {
                return this.f40422h[i10];
            }
            i10 = this.f40421g[i10];
        }
        return 0.0f;
    }

    @Override // n0.b.a
    public void j(i iVar, float f10, boolean z10) {
        float f11 = f40414l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f40423i;
            if (i10 == -1) {
                this.f40423i = 0;
                this.f40422h[0] = f10;
                this.f40420f[0] = iVar.f40472c;
                this.f40421g[0] = -1;
                iVar.f40482m++;
                iVar.a(this.f40416b);
                this.f40415a++;
                if (this.f40425k) {
                    return;
                }
                int i11 = this.f40424j + 1;
                this.f40424j = i11;
                int[] iArr = this.f40420f;
                if (i11 >= iArr.length) {
                    this.f40425k = true;
                    this.f40424j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f40415a; i13++) {
                int i14 = this.f40420f[i10];
                int i15 = iVar.f40472c;
                if (i14 == i15) {
                    float[] fArr = this.f40422h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f40414l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f40423i) {
                            this.f40423i = this.f40421g[i10];
                        } else {
                            int[] iArr2 = this.f40421g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.c(this.f40416b);
                        }
                        if (this.f40425k) {
                            this.f40424j = i10;
                        }
                        iVar.f40482m--;
                        this.f40415a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f40421g[i10];
            }
            int length = this.f40424j;
            int i16 = length + 1;
            if (this.f40425k) {
                int[] iArr3 = this.f40420f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f40420f;
            if (length >= iArr4.length && this.f40415a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f40420f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f40420f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f40418d * 2;
                this.f40418d = i18;
                this.f40425k = false;
                this.f40424j = length - 1;
                this.f40422h = Arrays.copyOf(this.f40422h, i18);
                this.f40420f = Arrays.copyOf(this.f40420f, this.f40418d);
                this.f40421g = Arrays.copyOf(this.f40421g, this.f40418d);
            }
            this.f40420f[length] = iVar.f40472c;
            this.f40422h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f40421g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f40421g[length] = this.f40423i;
                this.f40423i = length;
            }
            iVar.f40482m++;
            iVar.a(this.f40416b);
            this.f40415a++;
            if (!this.f40425k) {
                this.f40424j++;
            }
            int i19 = this.f40424j;
            int[] iArr8 = this.f40420f;
            if (i19 >= iArr8.length) {
                this.f40425k = true;
                this.f40424j = iArr8.length - 1;
            }
        }
    }

    @Override // n0.b.a
    public void k(float f10) {
        int i10 = this.f40423i;
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            float[] fArr = this.f40422h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f40421g[i10];
        }
    }

    public String toString() {
        int i10 = this.f40423i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f40415a; i11++) {
            str = ((str + " -> ") + this.f40422h[i10] + " : ") + this.f40417c.f40435d[this.f40420f[i10]];
            i10 = this.f40421g[i10];
        }
        return str;
    }
}
