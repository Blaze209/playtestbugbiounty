package Md;

/* JADX INFO: renamed from: Md.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0898o0 extends AbstractC0877e implements Qd.j {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final y0 f6168y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Fd.k f6169z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0898o0(Nd.r originalTypeVariable, boolean z10, y0 constructor) {
        super(originalTypeVariable, z10);
        kotlin.jvm.internal.l.g(originalTypeVariable, "originalTypeVariable");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        this.f6168y = constructor;
        this.f6169z = originalTypeVariable.q().i().r();
    }

    @Override // Md.U
    public y0 N0() {
        return this.f6168y;
    }

    @Override // Md.AbstractC0877e
    public AbstractC0877e X0(boolean z10) {
        return new C0898o0(W0(), z10, N0());
    }

    @Override // Md.AbstractC0877e, Md.U
    public Fd.k r() {
        return this.f6169z;
    }

    @Override // Md.AbstractC0880f0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Stub (BI): ");
        sb2.append(W0());
        sb2.append(O0() ? "?" : "");
        return sb2.toString();
    }
}
