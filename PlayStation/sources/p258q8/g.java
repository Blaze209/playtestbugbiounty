package p258q8;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f45184a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f45185b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f45186c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f45184a);
        matrix2.getValues(this.f45185b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f45185b;
            float f11 = fArr[i10];
            float f12 = this.f45184a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f45186c.setValues(this.f45185b);
        return this.f45186c;
    }
}
