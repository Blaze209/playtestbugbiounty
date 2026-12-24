package Md;

/* JADX INFO: renamed from: Md.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0870a0 extends R0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Ld.n f6127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Fc.a<U> f6128v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Ld.i<U> f6129w;

    /* JADX WARN: Multi-variable type inference failed */
    public C0870a0(Ld.n storageManager, Fc.a<? extends U> computation) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(computation, "computation");
        this.f6127u = storageManager;
        this.f6128v = computation;
        this.f6129w = storageManager.f(computation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U V0(Nd.g gVar, C0870a0 c0870a0) {
        return gVar.a(c0870a0.f6128v.invoke());
    }

    @Override // Md.R0
    protected U R0() {
        return this.f6129w.invoke();
    }

    @Override // Md.R0
    public boolean S0() {
        return this.f6129w.e();
    }

    @Override // Md.U
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C0870a0 X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C0870a0(this.f6127u, new Z(kotlinTypeRefiner, this));
    }
}
