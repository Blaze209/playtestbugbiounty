package P;

import A.C0632o0;
import A.F;
import A.X;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p384z.InterfaceC3334l;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends C0632o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.a f6889c;

    q(F f10, h.a aVar) {
        super(f10);
        this.f6889c = aVar;
    }

    private int s(X x10) {
        Integer num = (Integer) x10.g().h(X.f87j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int t(X x10) {
        Integer num = (Integer) x10.g().h(X.f86i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q u(com.google.common.util.concurrent.q qVar, InterfaceC3334l interfaceC3334l) {
        return ((InterfaceC3334l) qVar.get()).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.q v(List list, Void r10) {
        return this.f6889c.a(s((X) list.get(0)), t((X) list.get(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q w(com.google.common.util.concurrent.q qVar, Void r10) {
        return ((InterfaceC3334l) qVar.get()).b();
    }

    @Override // A.C0632o0, A.F
    public com.google.common.util.concurrent.q<List<Void>> c(final List<X> list, int i10, int i11) {
        p340w0.f.b(list.size() == 1, "Only support one capture config.");
        final com.google.common.util.concurrent.q<InterfaceC3334l> qVarK = k(i10, i11);
        return F.n.k(Collections.singletonList(F.d.a(qVarK).f(new F.a() { // from class: P.n
            @Override // F.a
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return q.u(qVarK, (InterfaceC3334l) obj);
            }
        }, E.c.b()).f(new F.a() { // from class: P.o
            @Override // F.a
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return this.f6886a.v(list, (Void) obj);
            }
        }, E.c.b()).f(new F.a() { // from class: P.p
            @Override // F.a
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return q.w(qVarK, (Void) obj);
            }
        }, E.c.b())));
    }
}
