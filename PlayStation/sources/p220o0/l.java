package p220o0;

import p235p0.b;

/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends j {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f41504y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f41505z0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f41493A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f41494B0 = 0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f41495C0 = 0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f41496D0 = 0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f41497E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f41498F0 = 0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f41499G0 = false;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f41500H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f41501I0 = 0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    protected b.a f41502J0 = new b.a();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    b.InterfaceC0480b f41503K0 = null;

    public void K0(boolean z10) {
        int i10 = this.f41495C0;
        if (i10 > 0 || this.f41496D0 > 0) {
            if (z10) {
                this.f41497E0 = this.f41496D0;
                this.f41498F0 = i10;
            } else {
                this.f41497E0 = i10;
                this.f41498F0 = this.f41496D0;
            }
        }
    }

    public void L0() {
        for (int i10 = 0; i10 < this.f41491x0; i10++) {
            e eVar = this.f41490w0[i10];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.f41501I0;
    }

    public int N0() {
        return this.f41500H0;
    }

    public int O0() {
        return this.f41505z0;
    }

    public int P0() {
        return this.f41497E0;
    }

    public int Q0() {
        return this.f41498F0;
    }

    public int R0() {
        return this.f41504y0;
    }

    protected void T0(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.f41503K0 == null && G() != null) {
            this.f41503K0 = ((f) G()).U0();
        }
        b.a aVar = this.f41502J0;
        aVar.f42175a = bVar;
        aVar.f42176b = bVar2;
        aVar.f42177c = i10;
        aVar.f42178d = i11;
        this.f41503K0.b(eVar, aVar);
        eVar.E0(this.f41502J0.f42179e);
        eVar.h0(this.f41502J0.f42180f);
        eVar.g0(this.f41502J0.f42182h);
        eVar.b0(this.f41502J0.f42181g);
    }

    protected boolean U0() {
        e eVar = this.f41350N;
        b.InterfaceC0480b interfaceC0480bU0 = eVar != null ? ((f) eVar).U0() : null;
        if (interfaceC0480bU0 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f41491x0; i10++) {
            e eVar2 = this.f41490w0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarS = eVar2.s(0);
                e.b bVarS2 = eVar2.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar2.f41385l == 1 || bVarS2 != bVar || eVar2.f41387m == 1) {
                    if (bVarS == bVar) {
                        bVarS = e.b.WRAP_CONTENT;
                    }
                    if (bVarS2 == bVar) {
                        bVarS2 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.f41502J0;
                    aVar.f42175a = bVarS;
                    aVar.f42176b = bVarS2;
                    aVar.f42177c = eVar2.P();
                    this.f41502J0.f42178d = eVar2.v();
                    interfaceC0480bU0.b(eVar2, this.f41502J0);
                    eVar2.E0(this.f41502J0.f42179e);
                    eVar2.h0(this.f41502J0.f42180f);
                    eVar2.b0(this.f41502J0.f42181g);
                }
            }
        }
        return true;
    }

    public boolean V0() {
        return this.f41499G0;
    }

    protected void W0(boolean z10) {
        this.f41499G0 = z10;
    }

    public void X0(int i10, int i11) {
        this.f41500H0 = i10;
        this.f41501I0 = i11;
    }

    public void Y0(int i10) {
        this.f41493A0 = i10;
        this.f41504y0 = i10;
        this.f41494B0 = i10;
        this.f41505z0 = i10;
        this.f41495C0 = i10;
        this.f41496D0 = i10;
    }

    public void Z0(int i10) {
        this.f41505z0 = i10;
    }

    public void a1(int i10) {
        this.f41496D0 = i10;
    }

    public void b1(int i10) {
        this.f41493A0 = i10;
        this.f41497E0 = i10;
    }

    @Override // p220o0.j, p220o0.i
    public void c(f fVar) {
        L0();
    }

    public void c1(int i10) {
        this.f41494B0 = i10;
        this.f41498F0 = i10;
    }

    public void d1(int i10) {
        this.f41495C0 = i10;
        this.f41497E0 = i10;
        this.f41498F0 = i10;
    }

    public void e1(int i10) {
        this.f41504y0 = i10;
    }

    public void S0(int i10, int i11, int i12, int i13) {
    }
}
