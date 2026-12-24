package p205n0;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f40469o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f40470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40471b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f40475f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f40479j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40472c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f40473d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40474e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f40476g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f40477h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f40478i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f40480k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f40481l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f40482m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    HashSet<b> f40483n = null;

    /* JADX INFO: compiled from: SolverVariable.java */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f40479j = aVar;
    }

    static void b() {
        f40469o++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f40481l;
            if (i10 >= i11) {
                b[] bVarArr = this.f40480k;
                if (i11 >= bVarArr.length) {
                    this.f40480k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f40480k;
                int i12 = this.f40481l;
                bVarArr2[i12] = bVar;
                this.f40481l = i12 + 1;
                return;
            }
            if (this.f40480k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(b bVar) {
        int i10 = this.f40481l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f40480k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f40480k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f40481l--;
                return;
            }
            i11++;
        }
    }

    public void d() {
        this.f40471b = null;
        this.f40479j = a.UNKNOWN;
        this.f40474e = 0;
        this.f40472c = -1;
        this.f40473d = -1;
        this.f40475f = 0.0f;
        this.f40476g = false;
        int i10 = this.f40481l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f40480k[i11] = null;
        }
        this.f40481l = 0;
        this.f40482m = 0;
        this.f40470a = false;
        Arrays.fill(this.f40478i, 0.0f);
    }

    public void e(d dVar, float f10) {
        this.f40475f = f10;
        this.f40476g = true;
        int i10 = this.f40481l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f40480k[i11].B(dVar, this, false);
        }
        this.f40481l = 0;
    }

    public void f(a aVar, String str) {
        this.f40479j = aVar;
    }

    public final void g(b bVar) {
        int i10 = this.f40481l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f40480k[i11].C(bVar, false);
        }
        this.f40481l = 0;
    }

    public String toString() {
        if (this.f40471b != null) {
            return "" + this.f40471b;
        }
        return "" + this.f40472c;
    }
}
