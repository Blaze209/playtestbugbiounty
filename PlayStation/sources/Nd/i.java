package Nd;

import Md.AbstractC0880f0;
import Md.E0;
import Md.P0;
import Md.u0;
import Vc.n0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC0880f0 implements Qd.d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Qd.b f6350u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final n f6351v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final P0 f6352w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final u0 f6353x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f6354y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f6355z;

    public /* synthetic */ i(Qd.b bVar, n nVar, P0 p10, u0 u0Var, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, nVar, p10, (i10 & 8) != 0 ? u0.f6192u.j() : u0Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    @Override // Md.U
    public List<E0> L0() {
        return C3181o.l();
    }

    @Override // Md.U
    public u0 M0() {
        return this.f6353x;
    }

    @Override // Md.U
    public boolean O0() {
        return this.f6354y;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new i(this.f6350u, N0(), this.f6352w, newAttributes, O0(), this.f6355z);
    }

    public final Qd.b W0() {
        return this.f6350u;
    }

    @Override // Md.U
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public n N0() {
        return this.f6351v;
    }

    public final P0 Y0() {
        return this.f6352w;
    }

    public final boolean Z0() {
        return this.f6355z;
    }

    @Override // Md.AbstractC0880f0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public i R0(boolean z10) {
        return new i(this.f6350u, N0(), this.f6352w, M0(), z10, false, 32, null);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public i X0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        Qd.b bVar = this.f6350u;
        n nVarS = N0().s(kotlinTypeRefiner);
        P0 p10 = this.f6352w;
        return new i(bVar, nVarS, p10 != null ? kotlinTypeRefiner.a(p10).Q0() : null, M0(), O0(), false, 32, null);
    }

    @Override // Md.U
    public Fd.k r() {
        return Od.l.a(Od.h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public i(Qd.b captureStatus, n constructor, P0 p10, u0 attributes, boolean z10, boolean z11) {
        kotlin.jvm.internal.l.g(captureStatus, "captureStatus");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(attributes, "attributes");
        this.f6350u = captureStatus;
        this.f6351v = constructor;
        this.f6352w = p10;
        this.f6353x = attributes;
        this.f6354y = z10;
        this.f6355z = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(Qd.b captureStatus, P0 p10, E0 projection, n0 typeParameter) {
        this(captureStatus, new n(projection, null, null, typeParameter, 6, null), p10, null, false, false, 56, null);
        kotlin.jvm.internal.l.g(captureStatus, "captureStatus");
        kotlin.jvm.internal.l.g(projection, "projection");
        kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
    }
}
