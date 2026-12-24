package F1;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p037c1.C1774a;
import p037c1.C1786m;

/* JADX INFO: compiled from: SphericalGLSurfaceView.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private SurfaceTexture f2220A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Surface f2221B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f2222C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f2223D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f2224E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f2225q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final SensorManager f2226u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Sensor f2227v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d f2228w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Handler f2229x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final m f2230y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final i f2231z;

    /* JADX INFO: compiled from: SphericalGLSurfaceView.java */
    final class a implements GLSurfaceView.Renderer, m.a, d.a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private float f2232A;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final i f2236q;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final float[] f2239w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float[] f2240x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float[] f2241y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private float f2242z;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final float[] f2237u = new float[16];

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final float[] f2238v = new float[16];

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final float[] f2233B = new float[16];

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final float[] f2234C = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f2239w = fArr;
            float[] fArr2 = new float[16];
            this.f2240x = fArr2;
            float[] fArr3 = new float[16];
            this.f2241y = fArr3;
            this.f2236q = iVar;
            C1786m.k(fArr);
            C1786m.k(fArr2);
            C1786m.k(fArr3);
            this.f2232A = 3.1415927f;
        }

        private float c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f2240x, 0, -this.f2242z, (float) Math.cos(this.f2232A), (float) Math.sin(this.f2232A), 0.0f);
        }

        @Override // F1.d.a
        public synchronized void a(float[] fArr, float f10) {
            float[] fArr2 = this.f2239w;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f2232A = -f10;
            d();
        }

        @Override // F1.m.a
        public synchronized void b(PointF pointF) {
            this.f2242z = pointF.y;
            d();
            Matrix.setRotateM(this.f2241y, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f2234C, 0, this.f2239w, 0, this.f2241y, 0);
                Matrix.multiplyMM(this.f2233B, 0, this.f2240x, 0, this.f2234C, 0);
            }
            Matrix.multiplyMM(this.f2238v, 0, this.f2237u, 0, this.f2233B, 0);
            this.f2236q.e(this.f2238v, false);
        }

        @Override // F1.m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f2237u, 0, c(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            l.this.g(this.f2236q.f());
        }
    }

    /* JADX INFO: compiled from: SphericalGLSurfaceView.java */
    public interface b {
        void D(Surface surface);

        void F(Surface surface);
    }

    public l(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        Surface surface = this.f2221B;
        if (surface != null) {
            Iterator<b> it = this.f2225q.iterator();
            while (it.hasNext()) {
                it.next().D(surface);
            }
        }
        h(this.f2220A, surface);
        this.f2220A = null;
        this.f2221B = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f2220A;
        Surface surface = this.f2221B;
        Surface surface2 = new Surface(surfaceTexture);
        this.f2220A = surfaceTexture;
        this.f2221B = surface2;
        Iterator<b> it = this.f2225q.iterator();
        while (it.hasNext()) {
            it.next().F(surface2);
        }
        h(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(final SurfaceTexture surfaceTexture) {
        this.f2229x.post(new Runnable() { // from class: F1.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f2218q.f(surfaceTexture);
            }
        });
    }

    private static void h(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void j() {
        boolean z10 = this.f2222C && this.f2223D;
        Sensor sensor = this.f2227v;
        if (sensor == null || z10 == this.f2224E) {
            return;
        }
        if (z10) {
            this.f2226u.registerListener(this.f2228w, sensor, 0);
        } else {
            this.f2226u.unregisterListener(this.f2228w);
        }
        this.f2224E = z10;
    }

    public void d(b bVar) {
        this.f2225q.add(bVar);
    }

    public F1.a getCameraMotionListener() {
        return this.f2231z;
    }

    public E1.m getVideoFrameMetadataListener() {
        return this.f2231z;
    }

    public Surface getVideoSurface() {
        return this.f2221B;
    }

    public void i(b bVar) {
        this.f2225q.remove(bVar);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2229x.post(new Runnable() { // from class: F1.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f2217q.e();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f2223D = false;
        j();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f2223D = true;
        j();
    }

    public void setDefaultStereoMode(int i10) {
        this.f2231z.h(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f2222C = z10;
        j();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2225q = new CopyOnWriteArrayList<>();
        this.f2229x = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C1774a.f(context.getSystemService("sensor"));
        this.f2226u = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f2227v = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f2231z = iVar;
        a aVar = new a(iVar);
        m mVar = new m(context, aVar, 25.0f);
        this.f2230y = mVar;
        this.f2228w = new d(((WindowManager) C1774a.f((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), mVar, aVar);
        this.f2222C = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(mVar);
    }
}
