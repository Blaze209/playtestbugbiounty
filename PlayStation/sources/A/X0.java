package A;

import android.util.Range;
import androidx.p018lifecycle.AbstractC1449t;

/* JADX INFO: compiled from: RestrictedCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class X0 extends C0634p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b1 f106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final B f109f;

    /* JADX INFO: compiled from: RestrictedCameraInfo.java */
    class a implements p354x.D {
        a() {
        }

        @Override // p354x.D
        public int a() {
            return 0;
        }

        @Override // p354x.D
        public Range<Integer> b() {
            return new Range<>(0, 0);
        }
    }

    public X0(I i10, B b10) {
        super(i10);
        this.f107d = false;
        this.f108e = false;
        this.f105b = i10;
        this.f109f = b10;
        this.f106c = b10.T(null);
        A(b10.y());
        z(b10.R());
    }

    public void A(boolean z10) {
        this.f107d = z10;
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public AbstractC1449t<Integer> f() {
        return !D.q.b(this.f106c, 6) ? new androidx.p018lifecycle.w(0) : this.f105b.f();
    }

    @Override // A.C0634p0, A.I
    public I h() {
        return this.f105b;
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public p354x.D j() {
        return !D.q.b(this.f106c, 7) ? new a() : this.f105b.j();
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public boolean r() {
        if (D.q.b(this.f106c, 5)) {
            return this.f105b.r();
        }
        return false;
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public AbstractC1449t<p354x.M0> v() {
        return !D.q.b(this.f106c, 0) ? new androidx.p018lifecycle.w(G.g.e(1.0f, 1.0f, 1.0f, 0.0f)) : this.f105b.v();
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public boolean w(p354x.F f10) {
        p354x.F fA = D.q.a(this.f106c, f10);
        if (fA == null) {
            return false;
        }
        return this.f105b.w(fA);
    }

    public B y() {
        return this.f109f;
    }

    public void z(boolean z10) {
        this.f108e = z10;
    }
}
