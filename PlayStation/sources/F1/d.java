package F1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: compiled from: OrientationListener.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f2169a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f2170b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f2171c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f2172d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f2173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f2174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2175g;

    /* JADX INFO: compiled from: OrientationListener.java */
    public interface a {
        void a(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f2173e = display;
        this.f2174f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f2170b);
        SensorManager.getOrientation(this.f2170b, this.f2172d);
        return this.f2172d[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f2174f) {
            aVar.a(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f2175g) {
            c.a(this.f2171c, fArr);
            this.f2175g = true;
        }
        float[] fArr2 = this.f2170b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f2170b, 0, this.f2171c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f2170b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f2170b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f2169a, sensorEvent.values);
        d(this.f2169a, this.f2173e.getRotation());
        float fA = a(this.f2169a);
        e(this.f2169a);
        c(this.f2169a);
        b(this.f2169a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
