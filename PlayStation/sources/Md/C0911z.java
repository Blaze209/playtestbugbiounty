package Md;

import Vc.InterfaceC1169h;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Md.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0911z extends B implements InterfaceC0909x, Qd.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f6218w = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f6219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f6220v;

    /* JADX INFO: renamed from: Md.z$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(P0 p10) {
            return (p10.N0() instanceof Nd.r) || (p10.N0().t() instanceof Vc.n0) || (p10 instanceof Nd.i) || (p10 instanceof C0898o0);
        }

        public static /* synthetic */ C0911z c(a aVar, P0 p10, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.b(p10, z10, z11);
        }

        private final boolean d(P0 p10, boolean z10) {
            if (!a(p10)) {
                return false;
            }
            if (p10 instanceof C0898o0) {
                return M0.l(p10);
            }
            InterfaceC1169h interfaceC1169hT = p10.N0().t();
            Yc.U u10 = interfaceC1169hT instanceof Yc.U ? (Yc.U) interfaceC1169hT : null;
            if (u10 == null || u10.T0()) {
                return (z10 && (p10.N0().t() instanceof Vc.n0)) ? M0.l(p10) : !Nd.s.f6372a.a(p10);
            }
            return true;
        }

        public final C0911z b(P0 type, boolean z10, boolean z11) {
            kotlin.jvm.internal.l.g(type, "type");
            if (type instanceof C0911z) {
                return (C0911z) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z11 && !d(type, z10)) {
                return null;
            }
            if (type instanceof K) {
                K k10 = (K) type;
                kotlin.jvm.internal.l.c(k10.V0().N0(), k10.W0().N0());
            }
            return new C0911z(N.c(type).R0(false), z10, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C0911z(AbstractC0880f0 abstractC0880f0, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0880f0, z10);
    }

    @Override // Md.InterfaceC0909x
    public boolean A0() {
        return (W0().N0() instanceof Nd.r) || (W0().N0().t() instanceof Vc.n0);
    }

    @Override // Md.B, Md.U
    public boolean O0() {
        return false;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        return z10 ? W0().R0(z10) : this;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new C0911z(W0().T0(newAttributes), this.f6220v);
    }

    @Override // Md.B
    protected AbstractC0880f0 W0() {
        return this.f6219u;
    }

    @Override // Md.InterfaceC0909x
    public U Y(U replacement) {
        kotlin.jvm.internal.l.g(replacement, "replacement");
        return C0888j0.e(replacement.Q0(), this.f6220v);
    }

    public final AbstractC0880f0 Z0() {
        return this.f6219u;
    }

    @Override // Md.B
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C0911z Y0(AbstractC0880f0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        return new C0911z(delegate, this.f6220v);
    }

    @Override // Md.AbstractC0880f0
    public String toString() {
        return W0() + " & Any";
    }

    private C0911z(AbstractC0880f0 abstractC0880f0, boolean z10) {
        this.f6219u = abstractC0880f0;
        this.f6220v = z10;
    }
}
