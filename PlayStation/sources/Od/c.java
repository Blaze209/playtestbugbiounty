package Od;

import Md.H0;
import Md.U;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.h0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Yc.AbstractC1250s;
import Yc.O;
import java.util.Collection;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends O {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1166e containingDeclaration) {
        super(containingDeclaration, null, Wc.h.f10353d.b(), p323ud.f.m(b.ERROR_FUNCTION.d()), InterfaceC1163b.a.DECLARATION, i0.f10124a);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        R0(null, null, C3181o.l(), C3181o.l(), C3181o.l(), l.d(k.f6742D, new String[0]), F.OPEN, C1180t.f10136e);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1162a
    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> key) {
        kotlin.jvm.internal.l.g(key, "key");
        return null;
    }

    @Override // Yc.O, Yc.AbstractC1250s
    /* JADX INFO: renamed from: L0 */
    protected AbstractC1250s o1(InterfaceC1174m newOwner, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a kind, p323ud.f fVar, Wc.h annotations, i0 source) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(source, "source");
        return this;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean isSuspend() {
        return false;
    }

    @Override // Yc.O, Yc.AbstractC1250s, Vc.InterfaceC1163b
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public h0 u0(InterfaceC1174m newOwner, F modality, AbstractC1181u visibility, InterfaceC1163b.a kind, boolean z10) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(modality, "modality");
        kotlin.jvm.internal.l.g(visibility, "visibility");
        kotlin.jvm.internal.l.g(kind, "kind");
        return this;
    }

    @Override // Yc.O, Yc.AbstractC1250s, Vc.InterfaceC1186z, Vc.h0
    public InterfaceC1186z.a<h0> u() {
        return new a();
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1163b
    public void x0(Collection<? extends InterfaceC1163b> overriddenDescriptors) {
        kotlin.jvm.internal.l.g(overriddenDescriptors, "overriddenDescriptors");
    }

    /* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
    public static final class a implements InterfaceC1186z.a<h0> {
        a() {
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h0 b() {
            return c.this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> d(InterfaceC1163b.a kind) {
            kotlin.jvm.internal.l.g(kind, "kind");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> e(InterfaceC1174m owner) {
            kotlin.jvm.internal.l.g(owner, "owner");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> f(List<? extends u0> parameters) {
            kotlin.jvm.internal.l.g(parameters, "parameters");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> g(AbstractC1181u visibility) {
            kotlin.jvm.internal.l.g(visibility, "visibility");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> l(Wc.h additionalAnnotations) {
            kotlin.jvm.internal.l.g(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> m(F modality) {
            kotlin.jvm.internal.l.g(modality, "modality");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public <V> InterfaceC1186z.a<h0> n(InterfaceC1162a.InterfaceC0146a<V> userDataKey, V v10) {
            kotlin.jvm.internal.l.g(userDataKey, "userDataKey");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> o(List<? extends n0> parameters) {
            kotlin.jvm.internal.l.g(parameters, "parameters");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> p(p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> r(U type) {
            kotlin.jvm.internal.l.g(type, "type");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> u(H0 substitution) {
            kotlin.jvm.internal.l.g(substitution, "substitution");
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> c() {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> h() {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> i() {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> s() {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> v() {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> j(boolean z10) {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> k(InterfaceC1163b interfaceC1163b) {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> q(d0 d0Var) {
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z.a<h0> t(d0 d0Var) {
            return this;
        }
    }
}
