package p105g5;

import L4.i;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ScaleTypeDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u001b\u0012\u0004\b \u0010\n\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010%\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\t\u0010#\u0012\u0004\b$\u0010\nR\u001e\u0010*\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\nR\u001c\u0010/\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\nR\u001c\u00102\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b0\u0010-\u0012\u0004\b1\u0010\nR\u001e\u00106\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b3\u00104\u0012\u0004\b5\u0010\nR\u0014\u00108\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u001d\"\u0004\b3\u0010\u001fR(\u00109\u001a\u0004\u0018\u00010&2\b\u00109\u001a\u0004\u0018\u00010&8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010:\"\u0004\b0\u0010;¨\u0006<"}, d2 = {"Lg5/p;", "Lg5/g;", "Landroid/graphics/drawable/Drawable;", "drawable", "Lg5/r;", "scaleType", "<init>", "(Landroid/graphics/drawable/Drawable;Lg5/r;)V", "Lqc/E;", "y", "()V", "newDelegate", "v", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "x", "Landroid/graphics/Matrix;", "transform", "h", "(Landroid/graphics/Matrix;)V", "Lg5/r;", "getMScaleType", "()Lg5/r;", "setMScaleType", "(Lg5/r;)V", "getMScaleType$annotations", "mScaleType", "", "Ljava/lang/Object;", "getMScaleTypeState$annotations", "mScaleTypeState", "Landroid/graphics/PointF;", "z", "Landroid/graphics/PointF;", "getMFocusPoint$annotations", "mFocusPoint", "", "A", "I", "getMUnderlyingWidth$annotations", "mUnderlyingWidth", "B", "getMUnderlyingHeight$annotations", "mUnderlyingHeight", "C", "Landroid/graphics/Matrix;", "getMDrawMatrix$annotations", "mDrawMatrix", "D", "tempMatrix", "focusPoint", "()Landroid/graphics/PointF;", "(Landroid/graphics/PointF;)V", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends C2344g {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public int mUnderlyingWidth;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public int mUnderlyingHeight;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    public Matrix mDrawMatrix;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final Matrix tempMatrix;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private r mScaleType;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Object mScaleTypeState;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public PointF mFocusPoint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Drawable drawable, r scaleType) {
        super(drawable);
        l.g(scaleType, "scaleType");
        this.tempMatrix = new Matrix();
        this.mScaleType = scaleType;
    }

    private final void y() {
        boolean z10;
        r rVar = this.mScaleType;
        if (rVar instanceof D) {
            l.e(rVar, "null cannot be cast to non-null type com.facebook.drawee.drawable.ScalingUtils.StatefulScaleType");
            Object state = ((D) rVar).getState();
            l.f(state, "getState(...)");
            z10 = !l.c(state, this.mScaleTypeState);
            this.mScaleTypeState = state;
        } else {
            z10 = false;
        }
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.mUnderlyingWidth == current.getIntrinsicWidth() && this.mUnderlyingHeight == current.getIntrinsicHeight() && !z10) {
            return;
        }
        x();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final r getMScaleType() {
        return this.mScaleType;
    }

    public final void B(PointF pointF) {
        if (i.a(this.mFocusPoint, pointF)) {
            return;
        }
        if (pointF == null) {
            this.mFocusPoint = null;
        } else {
            if (this.mFocusPoint == null) {
                this.mFocusPoint = new PointF();
            }
            PointF pointF2 = this.mFocusPoint;
            l.d(pointF2);
            pointF2.set(pointF);
        }
        x();
        invalidateSelf();
    }

    public final void C(r scaleType) {
        l.g(scaleType, "scaleType");
        if (i.a(this.mScaleType, scaleType)) {
            return;
        }
        this.mScaleType = scaleType;
        this.mScaleTypeState = null;
        x();
        invalidateSelf();
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        y();
        if (this.mDrawMatrix == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.mDrawMatrix);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p105g5.C2344g, p105g5.F
    public void h(Matrix transform) {
        l.g(transform, "transform");
        u(transform);
        y();
        Matrix matrix = this.mDrawMatrix;
        if (matrix != null) {
            transform.preConcat(matrix);
        }
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        l.g(bounds, "bounds");
        x();
    }

    @Override // p105g5.C2344g
    public Drawable v(Drawable newDelegate) {
        Drawable drawableV = super.v(newDelegate);
        x();
        return drawableV;
    }

    public final void x() {
        float f10;
        float f11;
        Drawable current = getCurrent();
        if (current == null) {
            this.mUnderlyingHeight = 0;
            this.mUnderlyingWidth = 0;
            this.mDrawMatrix = null;
            return;
        }
        Rect bounds = getBounds();
        l.f(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.mUnderlyingWidth = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.mUnderlyingHeight = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        if (this.mScaleType == r.f34033a) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.tempMatrix.reset();
        r rVar = this.mScaleType;
        Matrix matrix = this.tempMatrix;
        PointF pointF = this.mFocusPoint;
        if (pointF != null) {
            l.d(pointF);
            f10 = pointF.x;
        } else {
            f10 = 0.5f;
        }
        PointF pointF2 = this.mFocusPoint;
        if (pointF2 != null) {
            l.d(pointF2);
            f11 = pointF2.y;
        } else {
            f11 = 0.5f;
        }
        rVar.a(matrix, bounds, intrinsicWidth, intrinsicHeight, f10, f11);
        this.mDrawMatrix = this.tempMatrix;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final PointF getMFocusPoint() {
        return this.mFocusPoint;
    }
}
