package p384z;

import A.W;
import A.Y;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.n;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p354x.X;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: classes.dex */
class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l0 f50247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X.g f50248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X.g f50249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f50250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f50251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f50252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f50253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0 f50254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f50255j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final q<Void> f50257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f50258m = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<Integer> f50256k = new ArrayList();

    V(W w10, l0 l0Var, a0 a0Var, q<Void> qVar, int i10) {
        this.f50246a = i10;
        this.f50247b = l0Var;
        this.f50248c = l0Var.m();
        this.f50249d = l0Var.o();
        this.f50252g = l0Var.k();
        this.f50251f = l0Var.n();
        this.f50250e = l0Var.i();
        this.f50253h = l0Var.p();
        this.f50254i = a0Var;
        this.f50255j = String.valueOf(w10.hashCode());
        List<Y> listA = w10.a();
        Objects.requireNonNull(listA);
        Iterator<Y> it = listA.iterator();
        while (it.hasNext()) {
            this.f50256k.add(Integer.valueOf(it.next().getId()));
        }
        this.f50257l = qVar;
    }

    q<Void> a() {
        return this.f50257l;
    }

    Rect b() {
        return this.f50250e;
    }

    int c() {
        return this.f50252g;
    }

    X.g d() {
        return this.f50248c;
    }

    public int e() {
        return this.f50246a;
    }

    int f() {
        return this.f50251f;
    }

    X.g g() {
        return this.f50249d;
    }

    Matrix h() {
        return this.f50253h;
    }

    List<Integer> i() {
        return this.f50256k;
    }

    String j() {
        return this.f50255j;
    }

    l0 k() {
        return this.f50247b;
    }

    boolean l() {
        return this.f50254i.c();
    }

    boolean m() {
        return d() == null && g() == null;
    }

    void n(p354x.Y y10) {
        this.f50254i.d(y10);
    }

    void o(int i10) {
        if (this.f50258m != i10) {
            this.f50258m = i10;
            this.f50254i.onCaptureProcessProgressed(i10);
        }
    }

    void p() {
        this.f50254i.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(n nVar) {
        this.f50254i.h(nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(X.h hVar) {
        this.f50254i.g(hVar);
    }

    void s() {
        if (this.f50258m != -1) {
            o(100);
        }
        this.f50254i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(Bitmap bitmap) {
        this.f50254i.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(p354x.Y y10) {
        this.f50254i.e(y10);
    }
}
