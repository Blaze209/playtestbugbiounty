package p205n0;

import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f40430e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f40426a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f40427b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f40428c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f40429d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f40431f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        void a(i iVar, float f10);

        float b(b bVar, boolean z10);

        int c();

        void clear();

        boolean d(i iVar);

        i e(int i10);

        void f();

        float g(int i10);

        float h(i iVar, boolean z10);

        float i(i iVar);

        void j(i iVar, float f10, boolean z10);

        void k(float f10);
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f40482m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int iC = this.f40430e.c();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iC; i10++) {
            float fG = this.f40430e.g(i10);
            if (fG < 0.0f) {
                i iVarE = this.f40430e.e(i10);
                if ((zArr == null || !zArr[iVarE.f40472c]) && iVarE != iVar && (((aVar = iVarE.f40479j) == i.a.SLACK || aVar == i.a.ERROR) && fG < f10)) {
                    f10 = fG;
                    iVar2 = iVarE;
                }
            }
        }
        return iVar2;
    }

    String A() {
        boolean z10;
        String str = (this.f40426a == null ? "0" : "" + this.f40426a) + " = ";
        if (this.f40427b != 0.0f) {
            str = str + this.f40427b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iC = this.f40430e.c();
        for (int i10 = 0; i10 < iC; i10++) {
            i iVarE = this.f40430e.e(i10);
            if (iVarE != null) {
                float fG = this.f40430e.g(i10);
                if (fG != 0.0f) {
                    String string = iVarE.toString();
                    if (z10) {
                        if (fG > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fG *= -1.0f;
                        }
                    } else if (fG < 0.0f) {
                        str = str + "- ";
                        fG *= -1.0f;
                    }
                    str = fG == 1.0f ? str + string : str + fG + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public void B(d dVar, i iVar, boolean z10) {
        if (iVar.f40476g) {
            this.f40427b += iVar.f40475f * this.f40430e.i(iVar);
            this.f40430e.h(iVar, z10);
            if (z10) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z10) {
        this.f40427b += bVar.f40427b * this.f40430e.b(bVar, z10);
        if (z10) {
            bVar.f40426a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f40445f.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iC = this.f40430e.c();
            for (int i10 = 0; i10 < iC; i10++) {
                i iVarE = this.f40430e.e(i10);
                if (iVarE.f40473d != -1 || iVarE.f40476g) {
                    this.f40429d.add(iVarE);
                }
            }
            if (this.f40429d.size() > 0) {
                for (i iVar : this.f40429d) {
                    if (iVar.f40476g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f40445f[iVar.f40473d], true);
                    }
                }
                this.f40429d.clear();
            } else {
                z10 = true;
            }
        }
    }

    @Override // n0.d.a
    public void a(i iVar) {
        int i10 = iVar.f40474e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f40430e.a(iVar, f10);
    }

    @Override // n0.d.a
    public i b(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // n0.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f40426a = null;
            this.f40430e.clear();
            for (int i10 = 0; i10 < bVar.f40430e.c(); i10++) {
                this.f40430e.j(bVar.f40430e.e(i10), bVar.f40430e.g(i10), true);
            }
        }
    }

    @Override // n0.d.a
    public void clear() {
        this.f40430e.clear();
        this.f40426a = null;
        this.f40427b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f40430e.a(dVar.o(i10, "ep"), 1.0f);
        this.f40430e.a(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f40430e.a(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z10 = true;
        } else {
            y(iVarG);
            z10 = false;
        }
        if (this.f40430e.c() == 0) {
            this.f40431f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int iC = this.f40430e.c();
        i iVar = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        i iVar2 = null;
        for (int i10 = 0; i10 < iC; i10++) {
            float fG = this.f40430e.g(i10);
            i iVarE = this.f40430e.e(i10);
            if (iVarE.f40479j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > fG) {
                    boolean zV = v(iVarE, dVar);
                    z10 = zV;
                    f10 = fG;
                    iVar = iVarE;
                } else if (!z10 && v(iVarE, dVar)) {
                    f10 = fG;
                    iVar = iVarE;
                    z10 = true;
                }
            } else if (iVar == null && fG < 0.0f) {
                if (iVar2 == null || f11 > fG) {
                    boolean zV2 = v(iVarE, dVar);
                    z11 = zV2;
                    f11 = fG;
                    iVar2 = iVarE;
                } else if (!z11 && v(iVarE, dVar)) {
                    f11 = fG;
                    iVar2 = iVarE;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // n0.d.a
    public i getKey() {
        return this.f40426a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar4, 1.0f);
            this.f40430e.a(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
            this.f40430e.a(iVar3, -1.0f);
            this.f40430e.a(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f40427b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            this.f40430e.a(iVar, -1.0f);
            this.f40430e.a(iVar2, 1.0f);
            this.f40427b = i10;
        } else if (f10 >= 1.0f) {
            this.f40430e.a(iVar4, -1.0f);
            this.f40430e.a(iVar3, 1.0f);
            this.f40427b = -i11;
        } else {
            float f11 = 1.0f - f10;
            this.f40430e.a(iVar, f11 * 1.0f);
            this.f40430e.a(iVar2, f11 * (-1.0f));
            this.f40430e.a(iVar3, (-1.0f) * f10);
            this.f40430e.a(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f40427b = ((-i10) * f11) + (i11 * f10);
            }
        }
        return this;
    }

    b i(i iVar, int i10) {
        this.f40426a = iVar;
        float f10 = i10;
        iVar.f40475f = f10;
        this.f40427b = f10;
        this.f40431f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f40430e.a(iVar, -1.0f);
        this.f40430e.a(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f40430e.a(iVar, -1.0f);
        this.f40430e.a(iVar2, 1.0f);
        this.f40430e.a(iVar3, f10);
        this.f40430e.a(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f40427b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
            this.f40430e.a(iVar4, 1.0f);
            this.f40430e.a(iVar3, -1.0f);
        } else if (f10 == 0.0f) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
        } else if (f12 == 0.0f) {
            this.f40430e.a(iVar3, 1.0f);
            this.f40430e.a(iVar4, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
            this.f40430e.a(iVar4, f13);
            this.f40430e.a(iVar3, -f13);
        }
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f40427b = i10 * (-1);
            this.f40430e.a(iVar, 1.0f);
        } else {
            this.f40427b = i10;
            this.f40430e.a(iVar, -1.0f);
        }
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f40427b = i10;
        }
        if (z10) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
        } else {
            this.f40430e.a(iVar, -1.0f);
            this.f40430e.a(iVar2, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f40427b = i10;
        }
        if (z10) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
            this.f40430e.a(iVar3, -1.0f);
        } else {
            this.f40430e.a(iVar, -1.0f);
            this.f40430e.a(iVar2, 1.0f);
            this.f40430e.a(iVar3, 1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f40427b = i10;
        }
        if (z10) {
            this.f40430e.a(iVar, 1.0f);
            this.f40430e.a(iVar2, -1.0f);
            this.f40430e.a(iVar3, 1.0f);
        } else {
            this.f40430e.a(iVar, -1.0f);
            this.f40430e.a(iVar2, 1.0f);
            this.f40430e.a(iVar3, -1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f40430e.a(iVar3, 0.5f);
        this.f40430e.a(iVar4, 0.5f);
        this.f40430e.a(iVar, -0.5f);
        this.f40430e.a(iVar2, -0.5f);
        this.f40427b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f40427b;
        if (f10 < 0.0f) {
            this.f40427b = f10 * (-1.0f);
            this.f40430e.f();
        }
    }

    boolean s() {
        i iVar = this.f40426a;
        return iVar != null && (iVar.f40479j == i.a.UNRESTRICTED || this.f40427b >= 0.0f);
    }

    boolean t(i iVar) {
        return this.f40430e.d(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f40426a == null && this.f40427b == 0.0f && this.f40430e.c() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f40426a;
        if (iVar2 != null) {
            this.f40430e.a(iVar2, -1.0f);
            this.f40426a = null;
        }
        float fH = this.f40430e.h(iVar, true) * (-1.0f);
        this.f40426a = iVar;
        if (fH == 1.0f) {
            return;
        }
        this.f40427b /= fH;
        this.f40430e.k(fH);
    }

    public void z() {
        this.f40426a = null;
        this.f40430e.clear();
        this.f40427b = 0.0f;
        this.f40431f = false;
    }

    public b(c cVar) {
        this.f40430e = new p205n0.a(this, cVar);
    }
}
