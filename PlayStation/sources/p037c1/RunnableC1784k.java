package p037c1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: renamed from: c1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EGLSurfaceTexture.java */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1784k implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f22481z = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f22482q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f22483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private EGLDisplay f22484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private EGLContext f22485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private EGLSurface f22486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SurfaceTexture f22487y;

    /* JADX INFO: renamed from: c1.k$a */
    /* JADX INFO: compiled from: EGLSurfaceTexture.java */
    public interface a {
    }

    public RunnableC1784k(Handler handler) {
        this(handler, null);
    }

    private static EGLConfig a(EGLDisplay eGLDisplay) throws C1786m.a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f22481z, 0, eGLConfigArr, 0, 1, iArr, 0);
        C1786m.c(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, S.K("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    private static EGLContext b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) throws C1786m.a {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        C1786m.c(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    private static EGLSurface c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) throws C1786m.a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            C1786m.c(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        C1786m.c(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    private static void e(int[] iArr) throws C1786m.a {
        GLES20.glGenTextures(1, iArr, 0);
        C1786m.b();
    }

    private static EGLDisplay f() throws C1786m.a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        C1786m.c(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        C1786m.c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    public SurfaceTexture g() {
        return (SurfaceTexture) C1774a.f(this.f22487y);
    }

    public void h(int i10) throws C1786m.a {
        EGLDisplay eGLDisplayF = f();
        this.f22484v = eGLDisplayF;
        EGLConfig eGLConfigA = a(eGLDisplayF);
        EGLContext eGLContextB = b(this.f22484v, eGLConfigA, i10);
        this.f22485w = eGLContextB;
        this.f22486x = c(this.f22484v, eGLConfigA, eGLContextB, i10);
        e(this.f22483u);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f22483u[0]);
        this.f22487y = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        this.f22482q.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f22487y;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f22483u, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f22484v;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f22484v;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f22486x;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f22484v, this.f22486x);
            }
            EGLContext eGLContext = this.f22485w;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f22484v, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f22484v;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f22484v);
            }
            this.f22484v = null;
            this.f22485w = null;
            this.f22486x = null;
            this.f22487y = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f22482q.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        d();
        SurfaceTexture surfaceTexture = this.f22487y;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public RunnableC1784k(Handler handler, a aVar) {
        this.f22482q = handler;
        this.f22483u = new int[1];
    }

    private void d() {
    }
}
