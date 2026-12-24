package V;

import A.InterfaceC0643u0;
import A.L0;
import A.Z;
import A.q1;
import G.n;
import U.I0;
import U.x0;
import java.util.Objects;
import p020b0.p0;
import p020b0.r0;
import p340w0.f;

/* JADX INFO: compiled from: VideoCaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T extends I0> implements q1<x0<T>>, InterfaceC0643u0, n {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Z.a<I0> f9661L = Z.a.a("camerax.video.VideoCapture.videoOutput", I0.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Z.a<p189m.a<p0, r0>> f9662M = Z.a.a("camerax.video.VideoCapture.videoEncoderInfoFinder", p189m.a.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Z.a<Boolean> f9663N = Z.a.a("camerax.video.VideoCapture.forceEnableSurfaceProcessing", Boolean.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L0 f9664K;

    public a(L0 l10) {
        f.a(l10.b(f9661L));
        this.f9664K = l10;
    }

    public p189m.a<p0, r0> b0() {
        p189m.a<p0, r0> aVar = (p189m.a) f(f9662M);
        Objects.requireNonNull(aVar);
        return aVar;
    }

    public T c0() {
        I0 i10 = (I0) f(f9661L);
        Objects.requireNonNull(i10);
        return (T) i10;
    }

    public boolean d0() {
        Boolean bool = (Boolean) h(f9663N, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    @Override // A.U0
    public Z p() {
        return this.f9664K;
    }

    @Override // A.InterfaceC0641t0
    public int s() {
        return 34;
    }
}
