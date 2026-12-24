package p203md;

import Md.AbstractC0880f0;
import Md.B;
import Md.InterfaceC0874c0;
import Md.K;
import Md.M0;
import Md.O0;
import Md.P0;
import Md.U;
import Md.X;
import Md.u0;
import Rd.d;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: md.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2995j extends B implements InterfaceC0874c0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f40381u;

    public C2995j(AbstractC0880f0 delegate) {
        l.g(delegate, "delegate");
        this.f40381u = delegate;
    }

    private final AbstractC0880f0 Z0(AbstractC0880f0 abstractC0880f0) {
        AbstractC0880f0 abstractC0880f0R0 = abstractC0880f0.R0(false);
        return !d.y(abstractC0880f0) ? abstractC0880f0R0 : new C2995j(abstractC0880f0R0);
    }

    @Override // Md.InterfaceC0909x
    public boolean A0() {
        return true;
    }

    @Override // Md.B, Md.U
    public boolean O0() {
        return false;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        return z10 ? W0().R0(true) : this;
    }

    @Override // Md.B
    protected AbstractC0880f0 W0() {
        return this.f40381u;
    }

    @Override // Md.InterfaceC0909x
    public U Y(U replacement) {
        l.g(replacement, "replacement");
        P0 p0Q0 = replacement.Q0();
        if (!d.y(p0Q0) && !M0.l(p0Q0)) {
            return p0Q0;
        }
        if (p0Q0 instanceof AbstractC0880f0) {
            return Z0((AbstractC0880f0) p0Q0);
        }
        if (p0Q0 instanceof K) {
            K k10 = (K) p0Q0;
            return O0.d(X.e(Z0(k10.V0()), Z0(k10.W0())), O0.a(p0Q0));
        }
        throw new IllegalStateException(("Incorrect type: " + p0Q0).toString());
    }

    @Override // Md.AbstractC0880f0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C2995j T0(u0 newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new C2995j(W0().T0(newAttributes));
    }

    @Override // Md.B
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public C2995j Y0(AbstractC0880f0 delegate) {
        l.g(delegate, "delegate");
        return new C2995j(delegate);
    }
}
