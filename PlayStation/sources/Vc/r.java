package Vc;

/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r extends AbstractC1181u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f10131a;

    public r(y0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f10131a = delegate;
    }

    @Override // Vc.AbstractC1181u
    public y0 b() {
        return this.f10131a;
    }

    @Override // Vc.AbstractC1181u
    public String c() {
        return b().b();
    }

    @Override // Vc.AbstractC1181u
    public AbstractC1181u f() {
        AbstractC1181u abstractC1181uJ = C1180t.j(b().d());
        kotlin.jvm.internal.l.f(abstractC1181uJ, "toDescriptorVisibility(...)");
        return abstractC1181uJ;
    }
}
