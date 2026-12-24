package Md;

import java.util.List;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class R0 extends U {
    public R0() {
        super(null);
    }

    @Override // Md.U
    public List<E0> L0() {
        return R0().L0();
    }

    @Override // Md.U
    public u0 M0() {
        return R0().M0();
    }

    @Override // Md.U
    public y0 N0() {
        return R0().N0();
    }

    @Override // Md.U
    public boolean O0() {
        return R0().O0();
    }

    @Override // Md.U
    public final P0 Q0() {
        U uR0 = R0();
        while (uR0 instanceof R0) {
            uR0 = ((R0) uR0).R0();
        }
        kotlin.jvm.internal.l.e(uR0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (P0) uR0;
    }

    protected abstract U R0();

    public boolean S0() {
        return true;
    }

    @Override // Md.U
    public Fd.k r() {
        return R0().r();
    }

    public String toString() {
        return S0() ? R0().toString() : "<Not computed yet>";
    }
}
