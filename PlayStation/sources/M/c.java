package M;

import L.C0844z;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Map;
import p354x.B;
import p354x.C;
import p354x.C3236g0;
import p354x.y0;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends C0844z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5707n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5708o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final B f5709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final B f5710q;

    public c(B b10, B b11) {
        this.f5709p = b10;
        this.f5710q = b11;
    }

    private static float[] u(Size size, Size size2, B b10) {
        float[] fArrL = N.d.l();
        float[] fArrL2 = N.d.l();
        float[] fArrL3 = N.d.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (b10.c().f47942a.floatValue() != 0.0f || b10.c().f47943b.floatValue() != 0.0f) {
            Matrix.translateM(fArrL2, 0, b10.b().f47942a.floatValue() / b10.c().f47942a.floatValue(), b10.b().f47943b.floatValue() / b10.c().f47943b.floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    private void w(N.g gVar, y0 y0Var, SurfaceTexture surfaceTexture, B b10, int i10, boolean z10) {
        s(i10);
        GLES20.glViewport(0, 0, gVar.c(), gVar.b());
        GLES20.glScissor(0, 0, gVar.c(), gVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        y0Var.H(fArr2, fArr, z10);
        N.d.f fVar = (N.d.f) p340w0.f.g(this.f5372k);
        if (fVar instanceof N.d.g) {
            ((N.d.g) fVar).h(fArr2);
        }
        fVar.e(u(new Size((int) (gVar.c() * b10.c().f47942a.floatValue()), (int) (gVar.b() * b10.c().f47943b.floatValue())), new Size(gVar.c(), gVar.b()), b10));
        fVar.d(b10.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        N.d.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // L.C0844z
    public N.e h(C c10, Map<N.d.e, L.C> map) throws Throwable {
        N.e eVarH = super.h(c10, map);
        this.f5707n = N.d.p();
        this.f5708o = N.d.p();
        return eVarH;
    }

    @Override // L.C0844z
    public void k() {
        super.k();
        this.f5707n = -1;
        this.f5708o = -1;
    }

    public int t(boolean z10) {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        return z10 ? this.f5707n : this.f5708o;
    }

    public void v(long j10, Surface surface, y0 y0Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        N.g gVarF = f(surface);
        if (gVarF == N.d.f6254l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f5363b.put(surface, gVarF);
            }
        }
        if (surface != this.f5370i) {
            i(gVarF.a());
            this.f5370i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        N.g gVar = gVarF;
        w(gVar, y0Var, surfaceTexture, this.f5709p, this.f5707n, true);
        w(gVar, y0Var, surfaceTexture2, this.f5710q, this.f5708o, true);
        EGLExt.eglPresentationTimeANDROID(this.f5365d, gVarF.a(), j10);
        if (EGL14.eglSwapBuffers(this.f5365d, gVarF.a())) {
            return;
        }
        C3236g0.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }
}
