package Md;

/* JADX INFO: renamed from: Md.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0890k0 extends F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f6159a;

    public C0890k0(Sc.j kotlinBuiltIns) {
        kotlin.jvm.internal.l.g(kotlinBuiltIns, "kotlinBuiltIns");
        AbstractC0880f0 abstractC0880f0I = kotlinBuiltIns.I();
        kotlin.jvm.internal.l.f(abstractC0880f0I, "getNullableAnyType(...)");
        this.f6159a = abstractC0880f0I;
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
        return this.f6159a;
    }

    @Override // Md.E0
    public E0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
