package A;

import java.util.Collection;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3241j;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface J extends InterfaceC3239i, x.K0.b {

    /* JADX INFO: compiled from: CameraInternal.java */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f38q;

        a(boolean z10) {
            this.f38q = z10;
        }

        boolean d() {
            return this.f38q;
        }
    }

    @Override // p354x.InterfaceC3239i
    default InterfaceC3241j a() {
        return h();
    }

    J0<a> c();

    @Override // p354x.InterfaceC3239i
    default InterfaceC3250o d() {
        return q();
    }

    default boolean e() {
        return d().k() == 0;
    }

    F h();

    default B i() {
        return E.a();
    }

    void k(Collection<p354x.K0> collection);

    void l(Collection<p354x.K0> collection);

    default boolean m() {
        return true;
    }

    I q();

    com.google.common.util.concurrent.q<Void> release();

    default void j(boolean z10) {
    }

    default void o(boolean z10) {
    }

    default void r(B b10) {
    }
}
