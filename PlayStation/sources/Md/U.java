package Md;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class U implements Wc.a, Qd.i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6108q;

    public /* synthetic */ U(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int K0() {
        return Y.a(this) ? super.hashCode() : (((N0().hashCode() * 31) + L0().hashCode()) * 31) + (O0() ? 1 : 0);
    }

    public abstract List<E0> L0();

    public abstract u0 M0();

    public abstract y0 N0();

    public abstract boolean O0();

    public abstract U P0(Nd.g gVar);

    public abstract P0 Q0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u10 = (U) obj;
        return O0() == u10.O0() && Nd.v.f6375a.a(Q0(), u10.Q0());
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        return C0906u.a(M0());
    }

    public final int hashCode() {
        int i10 = this.f6108q;
        if (i10 != 0) {
            return i10;
        }
        int iK0 = K0();
        this.f6108q = iK0;
        return iK0;
    }

    public abstract Fd.k r();

    private U() {
    }
}
