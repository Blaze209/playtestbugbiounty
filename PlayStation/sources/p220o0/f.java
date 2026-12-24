package p220o0;

import java.util.ArrayList;
import java.util.Arrays;
import p205n0.d;
import p235p0.b;
import p235p0.e;

/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends m {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    int f41419C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    int f41420D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    int f41421E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    int f41422F0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    b f41437x0 = new b(this);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public e f41438y0 = new e(this);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    protected b.InterfaceC0480b f41439z0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f41417A0 = false;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    protected d f41418B0 = new d();

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    int f41423G0 = 0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    int f41424H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    c[] f41425I0 = new c[4];

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    c[] f41426J0 = new c[4];

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f41427K0 = false;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f41428L0 = false;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f41429M0 = false;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f41430N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f41431O0 = 0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f41432P0 = 263;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f41433Q0 = false;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f41434R0 = false;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f41435S0 = false;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    int f41436T0 = 0;

    private void P0(e eVar) {
        int i10 = this.f41423G0 + 1;
        c[] cVarArr = this.f41426J0;
        if (i10 >= cVarArr.length) {
            this.f41426J0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f41426J0[this.f41423G0] = new c(eVar, 0, a1());
        this.f41423G0++;
    }

    private void Q0(e eVar) {
        int i10 = this.f41424H0 + 1;
        c[] cVarArr = this.f41425I0;
        if (i10 >= cVarArr.length) {
            this.f41425I0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f41425I0[this.f41424H0] = new c(eVar, 1, a1());
        this.f41424H0++;
    }

    private void e1() {
        this.f41423G0 = 0;
        this.f41424H0 = 0;
    }

    @Override // p220o0.e
    public void I0(boolean z10, boolean z11) {
        super.I0(z10, z11);
        int size = this.f41506w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f41506w0.get(i10).I0(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c8 A[PHI: r0 r5
      0x01c8: PHI (r0v26 ??) = (r0v25 ??), (r0v28 ??), (r0v28 ??), (r0v28 ??) binds: [B:70:0x018d, B:78:0x01b0, B:79:0x01b2, B:81:0x01b8] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r5v11 boolean) = (r5v10 boolean), (r5v13 boolean), (r5v13 boolean), (r5v13 boolean) binds: [B:70:0x018d, B:78:0x01b0, B:79:0x01b2, B:81:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean] */
    @Override // p220o0.m
    public void K0() {
        ?? r11;
        boolean z10;
        ?? r12;
        boolean z11;
        ?? r10;
        ?? r13;
        boolean z12;
        boolean zO0;
        this.f41355S = 0;
        this.f41356T = 0;
        int iMax = Math.max(0, P());
        int iMax2 = Math.max(0, v());
        this.f41434R0 = false;
        this.f41435S0 = false;
        boolean z13 = d1(64) || d1(128);
        d dVar = this.f41418B0;
        dVar.f40446g = false;
        dVar.f40447h = false;
        if (this.f41432P0 != 0 && z13) {
            dVar.f40447h = true;
        }
        e.b[] bVarArr = this.f41349M;
        e.b bVar = bVarArr[1];
        e.b bVar2 = bVarArr[0];
        ArrayList<e> arrayList = this.f41506w0;
        e.b bVarY = y();
        e.b bVar3 = e.b.WRAP_CONTENT;
        boolean z14 = bVarY == bVar3 || M() == bVar3;
        e1();
        int size = this.f41506w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f41506w0.get(i10);
            if (eVar instanceof m) {
                ((m) eVar).K0();
            }
        }
        int i11 = 0;
        boolean z15 = false;
        ?? r14 = 1;
        while (r14 != 0) {
            int i12 = i11 + 1;
            try {
                this.f41418B0.D();
                e1();
                l(this.f41418B0);
                for (int i13 = 0; i13 < size; i13++) {
                    this.f41506w0.get(i13).l(this.f41418B0);
                }
                zO0 = O0(this.f41418B0);
                r11 = zO0;
                if (zO0) {
                    this.f41418B0.z();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                System.out.println("EXCEPTION : " + e10);
                r11 = r14;
            }
            if (r11 != 0) {
                i1(this.f41418B0, k.f41492a);
            } else {
                J0(this.f41418B0);
                for (int i14 = 0; i14 < size; i14++) {
                    r11 = zO0;
                    this.f41506w0.get(i14).J0(this.f41418B0);
                }
            }
            if (z14) {
                r11 = zO0;
                if (i12 >= 8 || !k.f41492a[2]) {
                    r11 = zO0;
                    r11 = zO0;
                    r11 = zO0;
                    r11 = zO0;
                    z10 = false;
                } else {
                    int iMax3 = 0;
                    int iMax4 = 0;
                    for (int i15 = 0; i15 < size; i15++) {
                        r11 = zO0;
                        e eVar2 = this.f41506w0.get(i15);
                        iMax3 = Math.max(iMax3, eVar2.f41355S + eVar2.P());
                        iMax4 = Math.max(iMax4, eVar2.f41356T + eVar2.v());
                    }
                    r11 = zO0;
                    int iMax5 = Math.max(this.f41362Z, iMax3);
                    int iMax6 = Math.max(this.f41364a0, iMax4);
                    e.b bVar4 = e.b.WRAP_CONTENT;
                    if (bVar2 != bVar4 || P() >= iMax5) {
                        z10 = false;
                        z15 = z15;
                    } else {
                        E0(iMax5);
                        this.f41349M[0] = bVar4;
                        z10 = true;
                        z15 = true;
                    }
                    if (bVar == bVar4 && v() < iMax6) {
                        h0(iMax6);
                        this.f41349M[1] = bVar4;
                        z10 = true;
                        z15 = true;
                    }
                }
            } else {
                r11 = zO0;
                r11 = zO0;
                r11 = zO0;
                r11 = zO0;
                z10 = false;
            }
            int iMax7 = Math.max(this.f41362Z, P());
            boolean z16 = z10;
            boolean z17 = z15;
            if (iMax7 > P()) {
                E0(iMax7);
                this.f41349M[0] = e.b.FIXED;
                z16 = true;
                z17 = true;
            }
            int iMax8 = Math.max(this.f41364a0, v());
            if (iMax8 > v()) {
                h0(iMax8);
                r12 = 1;
                this.f41349M[1] = e.b.FIXED;
                r10 = 1;
                z11 = true;
            } else {
                r12 = 1;
                z11 = z17;
            }
            if (z11) {
                r10 = z16;
                r13 = r10;
                z12 = z11;
            } else {
                r10 = z16;
                e.b bVar5 = this.f41349M[0];
                e.b bVar6 = e.b.WRAP_CONTENT;
                if (bVar5 == bVar6 && iMax > 0) {
                    r10 = r10;
                    z11 = z11;
                    if (P() > iMax) {
                        this.f41434R0 = r12;
                        this.f41349M[0] = e.b.FIXED;
                        E0(iMax);
                        ?? r15 = r12;
                        z11 = r15 == true ? 1 : 0;
                        r10 = r15;
                    }
                }
                r10 = r10;
                r10 = r10;
                z11 = z11;
                z11 = z11;
                if (this.f41349M[r12] != bVar6 || iMax2 <= 0 || v() <= iMax2) {
                    r10 = z16;
                    r13 = r10;
                    z12 = z11;
                } else {
                    this.f41435S0 = r12;
                    this.f41349M[r12] = e.b.FIXED;
                    h0(iMax2);
                    r13 = 1;
                    z12 = true;
                }
            }
            i11 = i12;
            r14 = r13;
            z15 = z12;
        }
        this.f41506w0 = arrayList;
        if (z15) {
            e.b[] bVarArr2 = this.f41349M;
            bVarArr2[0] = bVar2;
            bVarArr2[1] = bVar;
        }
        a0(this.f41418B0.v());
    }

    void N0(e eVar, int i10) {
        if (i10 == 0) {
            P0(eVar);
        } else if (i10 == 1) {
            Q0(eVar);
        }
    }

    public boolean O0(d dVar) {
        f(dVar);
        int size = this.f41506w0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f41506w0.get(i10);
            eVar.o0(0, false);
            eVar.o0(1, false);
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = this.f41506w0.get(i11);
                if (eVar2 instanceof a) {
                    ((a) eVar2).N0();
                }
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            e eVar3 = this.f41506w0.get(i12);
            if (eVar3.e()) {
                eVar3.f(dVar);
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = this.f41506w0.get(i13);
            if (eVar4 instanceof f) {
                e.b[] bVarArr = eVar4.f41349M;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    eVar4.l0(e.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(e.b.FIXED);
                }
                eVar4.f(dVar);
                if (bVar == bVar3) {
                    eVar4.l0(bVar);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(bVar2);
                }
            } else {
                k.a(this, dVar, eVar4);
                if (!eVar4.e()) {
                    eVar4.f(dVar);
                }
            }
        }
        if (this.f41423G0 > 0) {
            b.a(this, dVar, 0);
        }
        if (this.f41424H0 > 0) {
            b.a(this, dVar, 1);
        }
        return true;
    }

    public boolean R0(boolean z10) {
        return this.f41438y0.f(z10);
    }

    public boolean S0(boolean z10) {
        return this.f41438y0.g(z10);
    }

    public boolean T0(boolean z10, int i10) {
        return this.f41438y0.h(z10, i10);
    }

    public b.InterfaceC0480b U0() {
        return this.f41439z0;
    }

    public int V0() {
        return this.f41432P0;
    }

    public boolean W0() {
        return false;
    }

    public void X0() {
        this.f41438y0.j();
    }

    @Override // p220o0.m, p220o0.e
    public void Y() {
        this.f41418B0.D();
        this.f41419C0 = 0;
        this.f41421E0 = 0;
        this.f41420D0 = 0;
        this.f41422F0 = 0;
        this.f41433Q0 = false;
        super.Y();
    }

    public void Y0() {
        this.f41438y0.k();
    }

    public boolean Z0() {
        return this.f41435S0;
    }

    public boolean a1() {
        return this.f41417A0;
    }

    public boolean b1() {
        return this.f41434R0;
    }

    public long c1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f41419C0 = i17;
        this.f41420D0 = i18;
        return this.f41437x0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean d1(int i10) {
        return (this.f41432P0 & i10) == i10;
    }

    public void f1(b.InterfaceC0480b interfaceC0480b) {
        this.f41439z0 = interfaceC0480b;
        this.f41438y0.n(interfaceC0480b);
    }

    public void g1(int i10) {
        this.f41432P0 = i10;
        d.f40437r = k.b(i10, 256);
    }

    public void h1(boolean z10) {
        this.f41417A0 = z10;
    }

    public void i1(d dVar, boolean[] zArr) {
        zArr[2] = false;
        J0(dVar);
        int size = this.f41506w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f41506w0.get(i10).J0(dVar);
        }
    }

    public void j1() {
        this.f41437x0.e(this);
    }
}
