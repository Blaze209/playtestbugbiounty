package p020b0;

import android.media.MediaCodecInfo;
import android.util.Range;
import java.util.Objects;
import p052d0.e;
import p189m.a;
import p354x.C3236g0;

/* JADX INFO: compiled from: VideoEncoderInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 extends g0 implements r0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a<p0, r0> f21715d = new a() { // from class: b0.s0
        @Override // p189m.a
        public final Object apply(Object obj) {
            return t0.m((p0) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaCodecInfo.VideoCapabilities f21716c;

    t0(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.f21684b.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.f21716c = videoCapabilities;
    }

    public static t0 l(p0 p0Var) {
        return new t0(p036c0.a.c(p0Var), p0Var.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r0 m(p0 p0Var) {
        try {
            return e.l(l(p0Var), null);
        } catch (k0 e10) {
            C3236g0.m("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e10);
            return null;
        }
    }

    private static IllegalArgumentException n(Throwable th) {
        return th instanceof IllegalArgumentException ? (IllegalArgumentException) th : new IllegalArgumentException(th);
    }

    @Override // p020b0.r0
    public int b() {
        return this.f21716c.getWidthAlignment();
    }

    @Override // p020b0.r0
    public Range<Integer> c() {
        return this.f21716c.getBitrateRange();
    }

    @Override // p020b0.r0
    public boolean d() {
        return true;
    }

    @Override // p020b0.r0
    public Range<Integer> e(int i10) {
        try {
            return this.f21716c.getSupportedWidthsFor(i10);
        } catch (Throwable th) {
            throw n(th);
        }
    }

    @Override // p020b0.r0
    public Range<Integer> f(int i10) {
        try {
            return this.f21716c.getSupportedHeightsFor(i10);
        } catch (Throwable th) {
            throw n(th);
        }
    }

    @Override // p020b0.r0
    public int g() {
        return this.f21716c.getHeightAlignment();
    }

    @Override // p020b0.r0
    public Range<Integer> h() {
        return this.f21716c.getSupportedWidths();
    }

    @Override // p020b0.r0
    public boolean i(int i10, int i11) {
        return this.f21716c.isSizeSupported(i10, i11);
    }

    @Override // p020b0.r0
    public Range<Integer> j() {
        return this.f21716c.getSupportedHeights();
    }
}
