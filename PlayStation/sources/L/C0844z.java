package L;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;

/* JADX INFO: renamed from: L.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class C0844z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Thread f5364c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected EGLConfig f5368g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Surface f5370i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f5362a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<Surface, N.g> f5363b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected EGLDisplay f5365d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected EGLContext f5366e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f5367f = N.d.f6243a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected EGLSurface f5369h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Map<N.d.e, N.d.f> f5371j = Collections.emptyMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected N.d.f f5372k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected N.d.e f5373l = N.d.e.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5374m = -1;

    private void a(int i10) {
        GLES20.glActiveTexture(33984);
        N.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        N.d.g("glBindTexture");
    }

    private void b(p354x.C c10, N.e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f5365d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f5365d, iArr, 0, iArr, 1)) {
            this.f5365d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.c(iArr[0] + "." + iArr[1]);
        }
        int i10 = c10.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f5365d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, c10.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, c10.d() ? 64 : 4, 12610, c10.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f5365d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, c10.d() ? 3 : 2, 12344}, 0);
        N.d.f("eglCreateContext");
        this.f5368g = eGLConfig;
        this.f5366e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f5365d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f5365d;
        EGLConfig eGLConfig = this.f5368g;
        Objects.requireNonNull(eGLConfig);
        this.f5369h = N.d.n(eGLDisplay, eGLConfig, 1, 1);
    }

    private p340w0.c<String, String> e(p354x.C c10) {
        N.d.i(this.f5362a, false);
        try {
            b(c10, null);
            d();
            i(this.f5369h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f5365d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new p340w0.c<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            C3236g0.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new p340w0.c<>("", "");
        } finally {
            l();
        }
    }

    private void l() {
        Iterator<N.d.f> it = this.f5371j.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f5371j = Collections.emptyMap();
        this.f5372k = null;
        if (!Objects.equals(this.f5365d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f5365d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (N.g gVar : this.f5363b.values()) {
                if (!Objects.equals(gVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f5365d, gVar.a())) {
                    N.d.e("eglDestroySurface");
                }
            }
            this.f5363b.clear();
            if (!Objects.equals(this.f5369h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f5365d, this.f5369h);
                this.f5369h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f5366e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f5365d, this.f5366e);
                this.f5366e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f5365d);
            this.f5365d = EGL14.EGL_NO_DISPLAY;
        }
        this.f5368g = null;
        this.f5374m = -1;
        this.f5373l = N.d.e.UNKNOWN;
        this.f5370i = null;
        this.f5364c = null;
    }

    private void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        p340w0.f.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        p340w0.f.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iU = N.d.u();
        GLES20.glActiveTexture(33985);
        N.d.g("glActiveTexture");
        GLES20.glBindTexture(3553, iU);
        N.d.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        N.d.g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iT = N.d.t();
        GLES20.glBindFramebuffer(36160, iT);
        N.d.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iU, 0);
        N.d.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        N.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f5374m);
        N.d.g("glBindTexture");
        this.f5370i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        N.d.f fVar = (N.d.f) p340w0.f.g(this.f5372k);
        if (fVar instanceof N.d.g) {
            ((N.d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        N.d.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        N.d.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        N.d.s(iU);
        N.d.r(iT);
        a(this.f5374m);
    }

    protected N.g c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f5365d;
            EGLConfig eGLConfig = this.f5368g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = N.d.q(eGLDisplay, eGLConfig, surface, this.f5367f);
            Size sizeX = N.d.x(this.f5365d, eGLSurfaceQ);
            return N.g.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            C3236g0.m("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    protected N.g f(Surface surface) {
        p340w0.f.j(this.f5363b.containsKey(surface), "The surface is not registered.");
        N.g gVar = this.f5363b.get(surface);
        Objects.requireNonNull(gVar);
        return gVar;
    }

    public int g() {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        return this.f5374m;
    }

    public N.e h(p354x.C c10, Map<N.d.e, C> map) throws Throwable {
        N.d.i(this.f5362a, false);
        N.e.a aVarA = N.e.a();
        try {
            if (c10.d()) {
                p340w0.c<String, String> cVarE = e(c10);
                String str = (String) p340w0.f.g(cVarE.f47942a);
                String str2 = (String) p340w0.f.g(cVarE.f47943b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    C3236g0.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    c10 = p354x.C.f48430d;
                }
                this.f5367f = N.d.k(str2, c10);
                aVarA.d(str);
                aVarA.b(str2);
            }
            b(c10, aVarA);
            d();
            i(this.f5369h);
            aVarA.e(N.d.w());
            this.f5371j = N.d.o(c10, map);
            int iP = N.d.p();
            this.f5374m = iP;
            s(iP);
            this.f5364c = Thread.currentThread();
            this.f5362a.set(true);
            return aVarA.a();
        } catch (IllegalArgumentException e10) {
            e = e10;
            l();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            l();
            throw e;
        }
    }

    protected void i(EGLSurface eGLSurface) {
        p340w0.f.g(this.f5365d);
        p340w0.f.g(this.f5366e);
        if (!EGL14.eglMakeCurrent(this.f5365d, eGLSurface, eGLSurface, this.f5366e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void j(Surface surface) {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        if (this.f5363b.containsKey(surface)) {
            return;
        }
        this.f5363b.put(surface, N.d.f6254l);
    }

    public void k() {
        if (this.f5362a.getAndSet(false)) {
            N.d.h(this.f5364c);
            l();
        }
    }

    protected void m(Surface surface, boolean z10) {
        if (this.f5370i == surface) {
            this.f5370i = null;
            i(this.f5369h);
        }
        N.g gVarRemove = z10 ? this.f5363b.remove(surface) : this.f5363b.put(surface, N.d.f6254l);
        if (gVarRemove == null || gVarRemove == N.d.f6254l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f5365d, gVarRemove.a());
        } catch (RuntimeException e10) {
            C3236g0.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public void n(long j10, float[] fArr, Surface surface) {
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
            GLES20.glViewport(0, 0, gVarF.c(), gVarF.b());
            GLES20.glScissor(0, 0, gVarF.c(), gVarF.b());
        }
        N.d.f fVar = (N.d.f) p340w0.f.g(this.f5372k);
        if (fVar instanceof N.d.g) {
            ((N.d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        N.d.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f5365d, gVarF.a(), j10);
        if (EGL14.eglSwapBuffers(this.f5365d, gVarF.a())) {
            return;
        }
        C3236g0.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public void o(N.d.e eVar) {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        if (this.f5373l != eVar) {
            this.f5373l = eVar;
            s(this.f5374m);
        }
    }

    public Bitmap p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public void r(Surface surface) {
        N.d.i(this.f5362a, true);
        N.d.h(this.f5364c);
        m(surface, true);
    }

    protected void s(int i10) {
        N.d.f fVar = this.f5371j.get(this.f5373l);
        if (fVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f5373l);
        }
        if (this.f5372k != fVar) {
            this.f5372k = fVar;
            fVar.f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f5373l + ": " + this.f5372k);
        }
        a(i10);
    }
}
