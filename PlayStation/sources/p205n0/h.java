package p205n0;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends p205n0.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f40460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f40461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f40463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f40464l;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f40472c - iVar2.f40472c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b implements Comparable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f40466q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        h f40467u;

        public b(h hVar) {
            this.f40467u = hVar;
        }

        public boolean b(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f40466q.f40470a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f40478i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f40466q.f40478i[i10] = f12;
                    } else {
                        this.f40466q.f40478i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f40466q.f40478i;
                float f13 = fArr[i11] + (iVar.f40478i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f40466q.f40478i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f40466q);
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f40466q.f40472c - ((i) obj).f40472c;
        }

        public void d(i iVar) {
            this.f40466q = iVar;
        }

        public final boolean e() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f40466q.f40478i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean f(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f40478i[i10];
                float f11 = this.f40466q.f40478i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void h() {
            Arrays.fill(this.f40466q.f40478i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f40466q != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f40466q.f40478i[i10] + " ";
                }
            }
            return str + "] " + this.f40466q;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f40459g = 128;
        this.f40460h = new i[128];
        this.f40461i = new i[128];
        this.f40462j = 0;
        this.f40463k = new b(this);
        this.f40464l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f40462j + 1;
        i[] iVarArr = this.f40460h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f40460h = iVarArr2;
            this.f40461i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f40460h;
        int i12 = this.f40462j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f40462j = i13;
        if (i13 > 1 && iVarArr3[i12].f40472c > iVar.f40472c) {
            int i14 = 0;
            while (true) {
                i10 = this.f40462j;
                if (i14 >= i10) {
                    break;
                }
                this.f40461i[i14] = this.f40460h[i14];
                i14++;
            }
            Arrays.sort(this.f40461i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f40462j; i15++) {
                this.f40460h[i15] = this.f40461i[i15];
            }
        }
        iVar.f40470a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f40462j) {
            if (this.f40460h[i10] == iVar) {
                while (true) {
                    int i11 = this.f40462j;
                    if (i10 >= i11 - 1) {
                        this.f40462j = i11 - 1;
                        iVar.f40470a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f40460h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // p205n0.b
    public void C(p205n0.b bVar, boolean z10) {
        i iVar = bVar.f40426a;
        if (iVar == null) {
            return;
        }
        n0.b.a aVar = bVar.f40430e;
        int iC = aVar.c();
        for (int i10 = 0; i10 < iC; i10++) {
            i iVarE = aVar.e(i10);
            float fG = aVar.g(i10);
            this.f40463k.d(iVarE);
            if (this.f40463k.b(iVar, fG)) {
                F(iVarE);
            }
            this.f40427b += bVar.f40427b * fG;
        }
        G(iVar);
    }

    @Override // p205n0.b, n0.d.a
    public void a(i iVar) {
        this.f40463k.d(iVar);
        this.f40463k.h();
        iVar.f40478i[iVar.f40474e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // p205n0.b, n0.d.a
    public i b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f40462j; i11++) {
            i iVar = this.f40460h[i11];
            if (!zArr[iVar.f40472c]) {
                this.f40463k.d(iVar);
                if (i10 == -1) {
                    if (this.f40463k.e()) {
                        i10 = i11;
                    }
                } else if (this.f40463k.f(this.f40460h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f40460h[i10];
    }

    @Override // p205n0.b, n0.d.a
    public void clear() {
        this.f40462j = 0;
        this.f40427b = 0.0f;
    }

    @Override // p205n0.b
    public String toString() {
        String str = " goal -> (" + this.f40427b + ") : ";
        for (int i10 = 0; i10 < this.f40462j; i10++) {
            this.f40463k.d(this.f40460h[i10]);
            str = str + this.f40463k + " ";
        }
        return str;
    }
}
