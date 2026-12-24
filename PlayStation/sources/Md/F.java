package Md;

/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends K implements Qd.f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u0 f6057w;

    /* JADX WARN: Illegal instructions before constructor call */
    public F(Sc.j builtIns, u0 attributes) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        kotlin.jvm.internal.l.g(attributes, "attributes");
        AbstractC0880f0 abstractC0880f0H = builtIns.H();
        kotlin.jvm.internal.l.f(abstractC0880f0H, "getNothingType(...)");
        AbstractC0880f0 abstractC0880f0I = builtIns.I();
        kotlin.jvm.internal.l.f(abstractC0880f0I, "getNullableAnyType(...)");
        super(abstractC0880f0H, abstractC0880f0I);
        this.f6057w = attributes;
    }

    @Override // Md.K, Md.U
    public u0 M0() {
        return this.f6057w;
    }

    @Override // Md.K, Md.U
    public boolean O0() {
        return false;
    }

    @Override // Md.K
    public AbstractC0880f0 U0() {
        return W0();
    }

    @Override // Md.K
    public String X0(p368xd.n renderer, p368xd.w options) {
        kotlin.jvm.internal.l.g(renderer, "renderer");
        kotlin.jvm.internal.l.g(options, "options");
        return "dynamic";
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public F X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public F T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new F(Rd.d.n(U0()), newAttributes);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public F R0(boolean z10) {
        return this;
    }
}
