package p384z;

import A.C0639s0;
import A.InterfaceC0641t0;
import A.W;
import A.X;
import A.Y;
import A.Z0;
import D.s;
import D.t;
import E.c;
import J.b;
import L.C0843y;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.e;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p354x.A;
import p354x.AbstractC3243k;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f50205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f50206g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0639s0 f50207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X f50208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3345x f50209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final U f50210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C3345x.c f50211e;

    public D(C0639s0 c0639s0, Size size, CameraCharacteristics cameraCharacteristics, AbstractC3243k abstractC3243k, boolean z10, Size size2, int i10) {
        s.b();
        this.f50207a = c0639s0;
        this.f50208b = X.a.j(c0639s0).h();
        C3345x c3345x = new C3345x();
        this.f50209c = c3345x;
        Executor executorG0 = c0639s0.g0(c.d());
        Objects.requireNonNull(executorG0);
        U u10 = new U(executorG0, cameraCharacteristics, abstractC3243k != null ? new C0843y(abstractC3243k) : null);
        this.f50210d = u10;
        ArrayList arrayList = new ArrayList();
        if (c0639s0.H() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            arrayList.add(Integer.valueOf(i()));
        }
        C3345x.c cVarO = C3345x.c.o(size, c0639s0.s(), arrayList, z10, c0639s0.f0(), size2, i10);
        this.f50211e = cVarO;
        u10.z(c3345x.y(cVarO));
    }

    private C3335m b(int i10, W w10, l0 l0Var, a0 a0Var) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(w10.hashCode());
        List<Y> listA = w10.a();
        Objects.requireNonNull(listA);
        for (Y y10 : listA) {
            X.a aVar = new X.a();
            aVar.v(this.f50208b.k());
            aVar.e(this.f50208b.g());
            aVar.a(l0Var.q());
            aVar.f(this.f50211e.m());
            if (this.f50211e.e().size() > 1 && this.f50211e.k() != null) {
                aVar.f(this.f50211e.k());
            }
            aVar.t(l());
            if (K.b.j(this.f50211e.d()) || K.b.k(this.f50211e.d())) {
                if (f50206g.a()) {
                    aVar.d(X.f86i, Integer.valueOf(l0Var.n()));
                }
                aVar.d(X.f87j, Integer.valueOf(g(l0Var)));
            }
            aVar.e(y10.a().g());
            aVar.g(strValueOf, Integer.valueOf(y10.getId()));
            aVar.r(i10);
            aVar.c(this.f50211e.a());
            if (this.f50211e.e().size() > 1 && this.f50211e.j() != null) {
                aVar.c(this.f50211e.j());
            }
            arrayList.add(aVar.h());
        }
        return new C3335m(arrayList, a0Var);
    }

    private W c() {
        W wB0 = this.f50207a.b0(A.b());
        Objects.requireNonNull(wB0);
        return wB0;
    }

    private V d(int i10, W w10, l0 l0Var, a0 a0Var, q<Void> qVar) {
        return new V(w10, l0Var, a0Var, qVar, i10);
    }

    private int i() {
        Integer num = (Integer) this.f50207a.h(C0639s0.f352O, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f50207a.h(InterfaceC0641t0.f370h, null);
        if (num2 == null || num2.intValue() != 4101) {
            return (num2 == null || num2.intValue() != 32) ? 256 : 32;
        }
        return 4101;
    }

    private boolean l() {
        return this.f50211e.h() != null;
    }

    public void a() {
        s.b();
        this.f50209c.t();
        this.f50210d.v();
    }

    p340w0.c<C3335m, V> e(l0 l0Var, a0 a0Var, q<Void> qVar) {
        s.b();
        W wC = c();
        int i10 = f50205f;
        f50205f = i10 + 1;
        return new p340w0.c<>(b(i10, wC, l0Var, a0Var), d(i10, wC, l0Var, a0Var, qVar));
    }

    public Z0.b f(Size size) {
        Z0.b bVarQ = Z0.b.q(this.f50207a, size);
        bVarQ.h(this.f50211e.m());
        if (this.f50211e.e().size() > 1 && this.f50211e.k() != null) {
            bVarQ.h(this.f50211e.k());
        }
        if (this.f50211e.h() != null) {
            bVarQ.x(this.f50211e.h());
        }
        return bVarQ;
    }

    int g(l0 l0Var) {
        boolean z10 = l0Var.l() != null;
        boolean zH = t.h(l0Var.i(), this.f50211e.l());
        if (z10 && zH) {
            return l0Var.h() == 0 ? 100 : 95;
        }
        return l0Var.k();
    }

    public int h() {
        s.b();
        return this.f50209c.i();
    }

    void j(b0.a aVar) {
        s.b();
        this.f50211e.b().accept(aVar);
    }

    public void k(e.a aVar) {
        s.b();
        this.f50209c.x(aVar);
    }

    void m(V v10) {
        s.b();
        this.f50211e.i().accept(v10);
    }
}
