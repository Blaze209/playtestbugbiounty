package I8;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.core.graphics.c;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f3900i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f3901j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f3902k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f3903l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f3904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f3905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f3906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f3910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f3911h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        boolean z10 = f11 < 0.0f;
        Path path = this.f3910g;
        if (z10) {
            int[] iArr = f3902k;
            iArr[0] = 0;
            iArr[1] = this.f3909f;
            iArr[2] = this.f3908e;
            iArr[3] = this.f3907d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i10;
            rectF.inset(f12, f12);
            int[] iArr2 = f3902k;
            iArr2[0] = 0;
            iArr2[1] = this.f3907d;
            iArr2[2] = this.f3908e;
            iArr2[3] = this.f3909f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f13 = 1.0f - (i10 / fWidth);
        float[] fArr = f3903l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        this.f3905b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f3902k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f3911h);
        }
        canvas.drawArc(rectF, f10, f11, true, this.f3905b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f3900i;
        iArr[0] = this.f3909f;
        iArr[1] = this.f3908e;
        iArr[2] = this.f3907d;
        Paint paint = this.f3906c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f3901j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f3906c);
        canvas.restore();
    }

    public Paint c() {
        return this.f3904a;
    }

    public void d(int i10) {
        this.f3907d = c.k(i10, 68);
        this.f3908e = c.k(i10, 20);
        this.f3909f = c.k(i10, 0);
        this.f3904a.setColor(this.f3907d);
    }

    public a(int i10) {
        this.f3910g = new Path();
        Paint paint = new Paint();
        this.f3911h = paint;
        this.f3904a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f3905b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f3906c = new Paint(paint2);
    }
}
