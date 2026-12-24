package U;

import A.C0606b0;
import A.j1;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: VideoOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface I0 {

    /* JADX INFO: compiled from: VideoOutput.java */
    public enum a {
        ACTIVE_STREAMING,
        ACTIVE_NON_STREAMING,
        INACTIVE
    }

    void a(p354x.J0 j10);

    default A.J0<AbstractC1124s> b() {
        return C0606b0.g(null);
    }

    default InterfaceC1117k0 c(InterfaceC3250o interfaceC3250o) {
        return InterfaceC1117k0.f9257a;
    }

    default A.J0<AbstractC1115j0> d() {
        return AbstractC1115j0.f9247c;
    }

    default A.J0<Boolean> e() {
        return C0606b0.g(Boolean.FALSE);
    }

    default void g(p354x.J0 j10, j1 j1Var) {
        a(j10);
    }

    default void f(a aVar) {
    }
}
