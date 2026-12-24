package Md;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C0882g0 extends AbstractC0880f0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final y0 f6144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List<E0> f6145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f6146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Fd.k f6147x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Function1<Nd.g, AbstractC0880f0> f6148y;

    /* JADX WARN: Multi-variable type inference failed */
    public C0882g0(y0 constructor, List<? extends E0> arguments, boolean z10, Fd.k memberScope, Function1<? super Nd.g, ? extends AbstractC0880f0> refinedTypeFactory) {
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        kotlin.jvm.internal.l.g(refinedTypeFactory, "refinedTypeFactory");
        this.f6144u = constructor;
        this.f6145v = arguments;
        this.f6146w = z10;
        this.f6147x = memberScope;
        this.f6148y = refinedTypeFactory;
        if (!(r() instanceof Od.g) || (r() instanceof Od.m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + r() + '\n' + N0());
    }

    @Override // Md.U
    public List<E0> L0() {
        return this.f6145v;
    }

    @Override // Md.U
    public u0 M0() {
        return u0.f6192u.j();
    }

    @Override // Md.U
    public y0 N0() {
        return this.f6144u;
    }

    @Override // Md.U
    public boolean O0() {
        return this.f6146w;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        if (z10 == O0()) {
            return this;
        }
        return z10 ? new C0876d0(this) : new C0872b0(this);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C0884h0(this, newAttributes);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0880f0 abstractC0880f0Invoke = this.f6148y.invoke(kotlinTypeRefiner);
        return abstractC0880f0Invoke == null ? this : abstractC0880f0Invoke;
    }

    @Override // Md.U
    public Fd.k r() {
        return this.f6147x;
    }
}
