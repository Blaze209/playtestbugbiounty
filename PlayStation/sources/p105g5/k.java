package p105g5;

import V5.b;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: RoundedBitmapDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends n {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static boolean f33954c0 = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Paint f33955W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final Paint f33956X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final Bitmap f33957Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private WeakReference<Bitmap> f33958Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f33959a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private RectF f33960b0;

    public k(Resources resources, Bitmap bitmap, Paint paint, boolean z10) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f33955W = paint2;
        Paint paint3 = new Paint(1);
        this.f33956X = paint3;
        this.f33960b0 = null;
        this.f33957Y = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f33959a0 = z10;
    }

    public static boolean m() {
        return f33954c0;
    }

    private void n() {
        Shader shader;
        WeakReference<Bitmap> weakReference = this.f33958Z;
        if (weakReference == null || weakReference.get() != this.f33957Y) {
            this.f33958Z = new WeakReference<>(this.f33957Y);
            if (this.f33957Y != null) {
                Paint paint = this.f33955W;
                Bitmap bitmap = this.f33957Y;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f34024y = true;
            }
        }
        if (this.f34024y && (shader = this.f33955W.getShader()) != null) {
            shader.setLocalMatrix(this.f34013Q);
            this.f34024y = false;
        }
        this.f33955W.setFilterBitmap(b());
    }

    @Override // p105g5.n, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (b.d()) {
            b.a("RoundedBitmapDrawable#draw");
        }
        if (!g()) {
            super.draw(canvas);
            if (b.d()) {
                b.b();
                return;
            }
            return;
        }
        k();
        h();
        n();
        int iSave = canvas.save();
        canvas.concat(this.f34010N);
        if (this.f33959a0 || this.f33960b0 == null) {
            canvas.drawPath(this.f34023x, this.f33955W);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f33960b0);
            canvas.drawPath(this.f34023x, this.f33955W);
            canvas.restoreToCount(iSave2);
        }
        float f10 = this.f34022w;
        if (f10 > 0.0f) {
            this.f33956X.setStrokeWidth(f10);
            this.f33956X.setColor(C2342e.c(this.f34025z, this.f33955W.getAlpha()));
            canvas.drawPath(this.f33997A, this.f33956X);
        }
        canvas.restoreToCount(iSave);
        if (b.d()) {
            b.b();
        }
    }

    @Override // p105g5.n, p105g5.j
    public void e(boolean z10) {
        this.f33959a0 = z10;
    }

    @Override // p105g5.n
    boolean g() {
        return super.g() && this.f33957Y != null;
    }

    @Override // p105g5.n
    protected void k() {
        super.k();
        if (this.f33959a0) {
            return;
        }
        if (this.f33960b0 == null) {
            this.f33960b0 = new RectF();
        }
        this.f34013Q.mapRect(this.f33960b0, this.f34003G);
    }

    @Override // p105g5.n, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        super.setAlpha(i10);
        if (i10 != this.f33955W.getAlpha()) {
            this.f33955W.setAlpha(i10);
            super.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // p105g5.n, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f33955W.setColorFilter(colorFilter);
    }
}
