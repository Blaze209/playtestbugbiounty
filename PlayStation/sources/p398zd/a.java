package p398zd;

import Fd.k;
import Md.AbstractC0880f0;
import Md.E0;
import Md.u0;
import Nd.g;
import Od.h;
import Qd.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AbstractC0880f0 implements d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final E0 f50776u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f50777v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f50778w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final u0 f50779x;

    public /* synthetic */ a(E0 e10, b bVar, boolean z10, u0 u0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, (i10 & 2) != 0 ? new c(e10) : bVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? u0.f6192u.j() : u0Var);
    }

    @Override // Md.U
    public List<E0> L0() {
        return C3181o.l();
    }

    @Override // Md.U
    public u0 M0() {
        return this.f50779x;
    }

    @Override // Md.U
    public boolean O0() {
        return this.f50778w;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new a(this.f50776u, N0(), O0(), newAttributes);
    }

    @Override // Md.U
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public b N0() {
        return this.f50777v;
    }

    @Override // Md.AbstractC0880f0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public a R0(boolean z10) {
        return z10 == O0() ? this : new a(this.f50776u, N0(), z10, M0());
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public a X0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        E0 e0S = this.f50776u.s(kotlinTypeRefiner);
        l.f(e0S, "refine(...)");
        return new a(e0S, N0(), O0(), M0());
    }

    @Override // Md.U
    public k r() {
        return Od.l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // Md.AbstractC0880f0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f50776u);
        sb2.append(')');
        sb2.append(O0() ? "?" : "");
        return sb2.toString();
    }

    public a(E0 typeProjection, b constructor, boolean z10, u0 attributes) {
        l.g(typeProjection, "typeProjection");
        l.g(constructor, "constructor");
        l.g(attributes, "attributes");
        this.f50776u = typeProjection;
        this.f50777v = constructor;
        this.f50778w = z10;
        this.f50779x = attributes;
    }
}
