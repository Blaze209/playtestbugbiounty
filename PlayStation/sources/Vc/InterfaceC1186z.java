package Vc;

import Md.H0;
import Md.J0;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: Vc.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1186z extends InterfaceC1163b {

    /* JADX INFO: renamed from: Vc.z$a */
    /* JADX INFO: compiled from: FunctionDescriptor.java */
    public interface a<D extends InterfaceC1186z> {
        D b();

        a<D> c();

        a<D> d(InterfaceC1163b.a aVar);

        a<D> e(InterfaceC1174m interfaceC1174m);

        a<D> f(List<u0> list);

        a<D> g(AbstractC1181u abstractC1181u);

        a<D> h();

        a<D> i();

        a<D> j(boolean z10);

        a<D> k(InterfaceC1163b interfaceC1163b);

        a<D> l(Wc.h hVar);

        a<D> m(F f10);

        <V> a<D> n(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a, V v10);

        a<D> o(List<n0> list);

        a<D> p(p323ud.f fVar);

        a<D> q(d0 d0Var);

        a<D> r(Md.U u10);

        a<D> s();

        a<D> t(d0 d0Var);

        a<D> u(H0 h10);

        a<D> v();
    }

    boolean C0();

    boolean M();

    @Override // Vc.InterfaceC1163b, Vc.InterfaceC1162a, Vc.InterfaceC1174m
    InterfaceC1186z a();

    InterfaceC1186z a0();

    @Override // Vc.InterfaceC1175n, Vc.InterfaceC1174m
    InterfaceC1174m b();

    InterfaceC1186z c(J0 j10);

    @Override // Vc.InterfaceC1163b, Vc.InterfaceC1162a
    Collection<? extends InterfaceC1186z> e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    a<? extends InterfaceC1186z> u();

    boolean w0();
}
