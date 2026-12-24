package p105g5;

import L4.k;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: renamed from: g5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoRotateDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC2339b extends C2344g implements Runnable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f33914A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f33915x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33916y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f33917z;

    public RunnableC2339b(Drawable drawable, int i10) {
        this(drawable, i10, true);
    }

    private int x() {
        return (int) ((20.0f / this.f33915x) * 360.0f);
    }

    private void y() {
        if (this.f33914A) {
            return;
        }
        this.f33914A = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i10 = bounds.right;
        int i11 = bounds.left;
        int i12 = i10 - i11;
        int i13 = bounds.bottom;
        int i14 = bounds.top;
        int i15 = i13 - i14;
        float f10 = this.f33917z;
        if (!this.f33916y) {
            f10 = 360.0f - f10;
        }
        canvas.rotate(f10, i11 + (i12 / 2), i14 + (i15 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        y();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f33914A = false;
        this.f33917z += x();
        invalidateSelf();
    }

    public RunnableC2339b(Drawable drawable, int i10, boolean z10) {
        super((Drawable) k.g(drawable));
        this.f33917z = 0.0f;
        this.f33914A = false;
        this.f33915x = i10;
        this.f33916y = z10;
    }
}
