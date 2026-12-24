package androidx.media3.exoplayer;

import p161k1.B1;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: classes.dex */
public interface W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final x1.D.b f17508a = new x1.D.b(new Object());

    /* JADX INFO: compiled from: LoadControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B1 f17509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z0.Y f17510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final x1.D.b f17511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f17512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f17513e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f17514f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f17515g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f17516h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f17517i;

        public a(B1 b10, Z0.Y y10, x1.D.b bVar, long j10, long j11, float f10, boolean z10, boolean z11, long j12) {
            this.f17509a = b10;
            this.f17510b = y10;
            this.f17511c = bVar;
            this.f17512d = j10;
            this.f17513e = j11;
            this.f17514f = f10;
            this.f17515g = z10;
            this.f17516h = z11;
            this.f17517i = j12;
        }
    }

    @Deprecated
    default void d() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    default void e() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default boolean f(a aVar) {
        return g(aVar.f17510b, aVar.f17511c, aVar.f17513e, aVar.f17514f, aVar.f17516h, aVar.f17517i);
    }

    @Deprecated
    default boolean g(Z0.Y y10, x1.D.b bVar, long j10, float f10, boolean z10, long j11) {
        return r(j10, f10, z10, j11);
    }

    @Deprecated
    default boolean h() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    default void i(Z0.Y y10, x1.D.b bVar, u0[] u0VarArr, p356x1.m0 m0Var, B1.z[] zVarArr) {
        n(u0VarArr, m0Var, zVarArr);
    }

    default long j(B1 b10) {
        return p();
    }

    default void k(B1 b10, Z0.Y y10, x1.D.b bVar, u0[] u0VarArr, p356x1.m0 m0Var, B1.z[] zVarArr) {
        i(y10, bVar, u0VarArr, m0Var, zVarArr);
    }

    default boolean l(a aVar) {
        return t(aVar.f17512d, aVar.f17513e, aVar.f17514f);
    }

    default void m(B1 b10) {
        e();
    }

    @Deprecated
    default void n(u0[] u0VarArr, p356x1.m0 m0Var, B1.z[] zVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default boolean o(B1 b10) {
        return h();
    }

    @Deprecated
    default long p() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default void q() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default boolean r(long j10, float f10, boolean z10, long j11) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    default void s(B1 b10) {
        q();
    }

    @Deprecated
    default boolean t(long j10, long j11, float f10) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    C1.b u();

    default void v(B1 b10) {
        d();
    }
}
