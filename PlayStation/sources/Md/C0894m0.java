package Md;

import kotlin.Lazy;

/* JADX INFO: renamed from: Md.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0894m0 extends F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vc.n0 f6163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f6164b;

    public C0894m0(Vc.n0 typeParameter) {
        kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
        this.f6163a = typeParameter;
        this.f6164b = p262qc.h.b(p262qc.k.PUBLICATION, new C0892l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U c(C0894m0 c0894m0) {
        return C0896n0.b(c0894m0.f6163a);
    }

    private final U e() {
        return (U) this.f6164b.getValue();
    }

    @Override // Md.E0
    public Q0 a() {
        return Q0.OUT_VARIANCE;
    }

    @Override // Md.E0
    public boolean b() {
        return true;
    }

    @Override // Md.E0
    public U getType() {
        return e();
    }

    @Override // Md.E0
    public E0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
