package A;

/* JADX INFO: compiled from: RestrictedCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class W0 extends C0632o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f84c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b1 f85d;

    public W0(F f10, b1 b1Var) {
        super(f10);
        this.f84c = f10;
        this.f85d = b1Var;
    }

    @Override // A.C0632o0, p354x.InterfaceC3241j
    public com.google.common.util.concurrent.q<Void> d(float f10) {
        return !D.q.b(this.f85d, 0) ? F.n.n(new IllegalStateException("Zoom is not supported")) : this.f84c.d(f10);
    }

    @Override // A.C0632o0, p354x.InterfaceC3241j
    public com.google.common.util.concurrent.q<Void> i(boolean z10) {
        return !D.q.b(this.f85d, 6) ? F.n.n(new IllegalStateException("Torch is not supported")) : this.f84c.i(z10);
    }

    @Override // A.C0632o0, p354x.InterfaceC3241j
    public com.google.common.util.concurrent.q<p354x.G> j(p354x.F f10) {
        p354x.F fA = D.q.a(this.f85d, f10);
        return fA == null ? F.n.n(new IllegalStateException("FocusMetering is not supported")) : this.f84c.j(fA);
    }

    @Override // A.C0632o0, p354x.InterfaceC3241j
    public com.google.common.util.concurrent.q<Integer> m(int i10) {
        return !D.q.b(this.f85d, 7) ? F.n.n(new IllegalStateException("ExposureCompensation is not supported")) : this.f84c.m(i10);
    }
}
