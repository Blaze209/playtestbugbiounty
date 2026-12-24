package androidx.media3.exoplayer;

import Z0.C1276u;
import p037c1.InterfaceC1778e;
import p161k1.B1;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: classes.dex */
public interface u0 extends s0.b {

    /* JADX INFO: compiled from: Renderer.java */
    public interface a {
        void a();

        void b();
    }

    void C(C1276u[] c1276uArr, p356x1.b0 b0Var, long j10, long j11, x1.D.b bVar);

    void D(int i10, B1 b10, InterfaceC1778e interfaceC1778e);

    p356x1.b0 H();

    void I();

    long J();

    void M(long j10);

    boolean N();

    p146j1.t O();

    void P(Z0.Y y10);

    int a();

    void disable();

    boolean f();

    boolean g();

    String getName();

    int getState();

    boolean h();

    void k(long j10, long j11);

    default long n(long j10, long j11) {
        return 10000L;
    }

    void p();

    void r(p146j1.u uVar, C1276u[] c1276uArr, p356x1.b0 b0Var, long j10, boolean z10, boolean z11, long j11, long j12, x1.D.b bVar);

    void reset();

    void start();

    void stop();

    v0 v();

    default void j() {
    }

    default void release() {
    }

    default void y(float f10, float f11) {
    }
}
