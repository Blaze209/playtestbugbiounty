package com.rnlineargradient;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C1950e0;

/* JADX INFO: compiled from: LinearGradientView.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int[] f29916A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f29917B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float[] f29918C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f29919D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int[] f29920E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float[] f29921F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f29922q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Path f29923u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RectF f29924v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinearGradient f29925w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f29926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f29927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f29928z;

    public b(Context context) {
        super(context);
        this.f29922q = new Paint(1);
        this.f29927y = new float[]{0.0f, 0.0f};
        this.f29928z = new float[]{0.0f, 1.0f};
        this.f29917B = false;
        this.f29918C = new float[]{0.5f, 0.5f};
        this.f29919D = 45.0f;
        this.f29920E = new int[]{0, 0};
        this.f29921F = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    private void a() {
        float[] fArr;
        float[] fArr2;
        int[] iArr = this.f29916A;
        if (iArr != null) {
            float[] fArr3 = this.f29926x;
            if (fArr3 == null || iArr.length == fArr3.length) {
                if (!this.f29917B || this.f29918C == null) {
                    float[] fArr4 = this.f29927y;
                    float f10 = fArr4[0];
                    int[] iArr2 = this.f29920E;
                    int i10 = iArr2[0];
                    float f11 = fArr4[1];
                    int i11 = iArr2[1];
                    fArr = new float[]{f10 * i10, f11 * i11};
                    float[] fArr5 = this.f29928z;
                    fArr2 = new float[]{fArr5[0] * i10, fArr5[1] * i11};
                } else {
                    float[] fArrB = b(90.0f - this.f29919D, this.f29920E);
                    float[] fArr6 = this.f29918C;
                    float f12 = fArr6[0];
                    int[] iArr3 = this.f29920E;
                    float[] fArr7 = {f12 * iArr3[0], fArr6[1] * iArr3[1]};
                    fArr = new float[]{fArr7[0] + fArrB[0], fArr7[1] - fArrB[1]};
                    fArr2 = new float[]{fArr7[0] - fArrB[0], fArr7[1] + fArrB[1]};
                }
                LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], this.f29916A, this.f29926x, Shader.TileMode.CLAMP);
                this.f29925w = linearGradient;
                this.f29922q.setShader(linearGradient);
                invalidate();
            }
        }
    }

    private static float[] b(float f10, int[] iArr) {
        float f11 = f10 % 360.0f;
        if (f11 < 0.0f) {
            f11 += 360.0f;
        }
        if (f11 % 90.0f == 0.0f) {
            return c(f11, iArr);
        }
        float fTan = (float) Math.tan((((double) f11) * 3.141592653589793d) / 180.0d);
        float f12 = (-1.0f) / fTan;
        float[] fArrD = d(f11, iArr);
        float f13 = (fArrD[1] - (fArrD[0] * f12)) / (fTan - f12);
        return new float[]{f13, fTan * f13};
    }

    private static float[] c(float f10, int[] iArr) {
        float f11 = iArr[0] / 2.0f;
        float f12 = iArr[1] / 2.0f;
        if (f10 == 0.0f) {
            return new float[]{-f11, 0.0f};
        }
        if (f10 == 90.0f) {
            return new float[]{0.0f, -f12};
        }
        return f10 == 180.0f ? new float[]{f11, 0.0f} : new float[]{0.0f, f12};
    }

    private static float[] d(float f10, int[] iArr) {
        float f11 = iArr[0] / 2.0f;
        float f12 = iArr[1] / 2.0f;
        if (f10 < 90.0f) {
            return new float[]{-f11, -f12};
        }
        if (f10 < 180.0f) {
            return new float[]{f11, -f12};
        }
        return f10 < 270.0f ? new float[]{f11, f12} : new float[]{-f11, f12};
    }

    private void e() {
        if (this.f29923u == null) {
            this.f29923u = new Path();
            this.f29924v = new RectF();
        }
        this.f29923u.reset();
        RectF rectF = this.f29924v;
        int[] iArr = this.f29920E;
        rectF.set(0.0f, 0.0f, iArr[0], iArr[1]);
        this.f29923u.addRoundRect(this.f29924v, this.f29921F, Path.Direction.CW);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f29923u;
        if (path == null) {
            canvas.drawPaint(this.f29922q);
        } else {
            canvas.drawPath(path, this.f29922q);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f29920E = new int[]{i10, i11};
        e();
        a();
    }

    public void setAngle(float f10) {
        this.f29919D = f10;
        a();
    }

    public void setAngleCenter(ReadableMap readableMap) {
        this.f29918C = new float[]{(float) readableMap.getDouble("x"), (float) readableMap.getDouble("y")};
        a();
    }

    public void setBorderRadii(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = C1950e0.h((float) readableArray.getDouble(i10));
        }
        this.f29921F = fArr;
        e();
        a();
    }

    public void setColors(ReadableArray readableArray) {
        int size = readableArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = readableArray.getType(i10) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(i10), getContext()).intValue() : readableArray.getInt(i10);
        }
        this.f29916A = iArr;
        a();
    }

    public void setEndPoint(ReadableMap readableMap) {
        this.f29928z = new float[]{(float) readableMap.getDouble("x"), (float) readableMap.getDouble("y")};
        a();
    }

    public void setLocations(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = (float) readableArray.getDouble(i10);
        }
        this.f29926x = fArr;
        a();
    }

    public void setStartPoint(ReadableMap readableMap) {
        this.f29927y = new float[]{(float) readableMap.getDouble("x"), (float) readableMap.getDouble("y")};
        a();
    }

    public void setUseAngle(boolean z10) {
        this.f29917B = z10;
        a();
    }
}
