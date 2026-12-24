package p249q;

import A.C0639s0;
import A.X;
import A.q1;
import p234p.a;
import p309u.j;

/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class F1 extends C3062a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final F1 f43990c = new F1(new j());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f43991b;

    private F1(j jVar) {
        this.f43991b = jVar;
    }

    @Override // p249q.C3062a0, A.X.b
    public void a(q1<?> q1Var, X.a aVar) {
        super.a(q1Var, aVar);
        if (!(q1Var instanceof C0639s0)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C0639s0 c0639s0 = (C0639s0) q1Var;
        a.C0479a c0479a = new a.C0479a();
        if (c0639s0.j0()) {
            this.f43991b.a(c0639s0.c0(), c0479a);
        }
        aVar.e(c0479a.a());
    }
}
