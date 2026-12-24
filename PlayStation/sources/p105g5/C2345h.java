package p105g5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: g5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MatrixDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class C2345h extends C2344g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f33945A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Matrix f33946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Matrix f33947y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f33948z;

    private void x() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        Rect bounds = getBounds();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f33948z = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f33945A = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f33947y = null;
        } else {
            current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            this.f33947y = this.f33946x;
        }
    }

    private void y() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.f33948z == current.getIntrinsicWidth() && this.f33945A == current.getIntrinsicHeight()) {
            return;
        }
        x();
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        y();
        if (this.f33947y == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f33947y);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p105g5.C2344g, p105g5.F
    public void h(Matrix matrix) {
        super.h(matrix);
        Matrix matrix2 = this.f33947y;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        x();
    }

    @Override // p105g5.C2344g
    public Drawable v(Drawable drawable) {
        Drawable drawableV = super.v(drawable);
        x();
        return drawableV;
    }
}
