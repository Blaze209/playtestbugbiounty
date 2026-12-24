package p329v4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ShadowView.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f47794A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f47795B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    double f47796C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    Paint f47797D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    Paint f47798E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    Bitmap f47799F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f47800q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f47801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f47802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f47803w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f47804x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f47805y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f47806z;

    public b(Context context) {
        super(context);
        this.f47800q = 0;
        this.f47801u = (int) (Resources.getSystem().getDisplayMetrics().density * (-2.0f));
        this.f47802v = 0;
        this.f47803w = 0;
        this.f47797D = new Paint();
        this.f47798E = new Paint();
        this.f47799F = null;
        c();
    }

    private void a() {
        int iRed = Color.red(this.f47804x);
        int iGreen = Color.green(this.f47804x);
        int iBlue = Color.blue(this.f47804x);
        int iAlpha = Color.alpha(this.f47804x);
        int iAlpha2 = Color.alpha(this.f47798E.getColor());
        int i10 = this.f47794A;
        this.f47805y = Color.argb((int) (((double) i10) * (((double) iAlpha) / 255.0d)), iRed, iGreen, iBlue);
        this.f47806z = Color.argb((int) (((double) i10) * (((double) iAlpha2) / 255.0d)), iRed, iGreen, iBlue);
    }

    private void c() {
        setLayerType(0, this.f47797D);
        this.f47797D.setAntiAlias(true);
        this.f47798E.setAntiAlias(true);
        this.f47798E.setStyle(Paint.Style.STROKE);
        this.f47798E.setColor(-16777216);
        this.f47804x = -16777216;
        this.f47805y = -16777216;
        a();
        invalidate();
    }

    public Bitmap b() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth() + (this.f47795B * 2), getHeight() + (this.f47795B * 2), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f47805y);
        int i10 = this.f47795B;
        RectF rectF = new RectF(i10, i10, bitmapCreateBitmap.getWidth() - this.f47795B, bitmapCreateBitmap.getHeight() - this.f47795B);
        int i11 = this.f47803w;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        return a.a(getContext(), bitmapCreateBitmap, this.f47802v);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (getWidth() == 0) {
            return;
        }
        Rect rect = new Rect(0, 0, this.f47799F.getWidth(), this.f47799F.getHeight());
        int i10 = this.f47800q;
        int i11 = this.f47795B;
        canvas.drawBitmap(this.f47799F, rect, new Rect(i10 - i11, this.f47801u - i11, getWidth() + this.f47795B + this.f47800q, getHeight() + this.f47795B + this.f47801u), (Paint) null);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        int i12 = this.f47803w;
        canvas.drawRoundRect(rectF, i12, i12, this.f47797D);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            this.f47799F = b();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(0);
        this.f47797D.setColor(i10);
        a();
        invalidate();
    }

    public void setBorderColor(int i10) {
        this.f47798E.setColor(i10);
        a();
        invalidate();
    }

    public void setBorderRadius(double d10) {
        this.f47803w = (int) (d10 * ((double) Resources.getSystem().getDisplayMetrics().density));
        invalidate();
    }

    public void setBorderWidth(double d10) {
        this.f47796C = d10 * ((double) Resources.getSystem().getDisplayMetrics().density) * 1.1d;
        invalidate();
    }

    public void setShadowColor(int i10) {
        this.f47804x = i10;
        a();
        invalidate();
    }

    public void setShadowOffsetX(double d10) {
        this.f47800q = (int) (d10 * ((double) Resources.getSystem().getDisplayMetrics().density));
        invalidate();
    }

    public void setShadowOffsetY(double d10) {
        this.f47801u = (int) (d10 * ((double) Resources.getSystem().getDisplayMetrics().density));
        invalidate();
    }

    public void setShadowOpacity(double d10) {
        this.f47794A = (int) (Math.min(Math.max(0.0d, d10), 1.0d) * 255.0d);
        a();
        invalidate();
    }

    public void setShadowRadius(double d10) {
        int iMax = (int) Math.max(0.2d, d10);
        this.f47802v = iMax;
        this.f47795B = (int) (((double) iMax) * 6.2d);
        invalidate();
    }
}
