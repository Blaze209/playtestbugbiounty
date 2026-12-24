package I6;

import K6.BorderRadiusStyle;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.J;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OutsetBoxShadowDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b(\u0010/\"\u0004\b*\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"LI6/k;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "", "shadowColor", "", "offsetX", "offsetY", "blurRadius", "spread", "LK6/e;", Snapshot.BORDER_RADIUS, "<init>", "(Landroid/content/Context;IFFFFLK6/e;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "shadowRect", "spreadExtent", "LK6/i;", "computedBorderRadii", "Lqc/E;", "b", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;FLK6/i;)V", "a", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/content/Context;", "I", "c", "F", "d", "e", "f", "g", "LK6/e;", "()LK6/e;", "(LK6/e;)V", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "shadowPaint", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int shadowColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float offsetX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float offsetY;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float blurRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float spread;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint shadowPaint;

    public k(Context context, int i10, float f10, float f11, float f12, float f13, BorderRadiusStyle borderRadiusStyle) {
        l.g(context, "context");
        this.context = context;
        this.shadowColor = i10;
        this.offsetX = f10;
        this.offsetY = f11;
        this.blurRadius = f12;
        this.spread = f13;
        this.borderRadius = borderRadiusStyle;
        Paint paint = new Paint();
        paint.setColor(i10);
        if (f12 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(J.f25130a.x(f12 * 0.5f), BlurMaskFilter.Blur.NORMAL));
        }
        this.shadowPaint = paint;
    }

    private final void a(Canvas canvas, RectF shadowRect) {
        canvas.clipOutRect(getBounds());
        canvas.drawRect(shadowRect, this.shadowPaint);
    }

    private final void b(Canvas canvas, RectF shadowRect, float spreadExtent, ComputedBorderRadius computedBorderRadii) {
        RectF rectF = new RectF(getBounds());
        rectF.inset(0.4f, 0.4f);
        Path path = new Path();
        float[] fArr = {computedBorderRadii.getTopLeft().getHorizontal(), computedBorderRadii.getTopLeft().getVertical(), computedBorderRadii.getTopRight().getHorizontal(), computedBorderRadii.getTopRight().getVertical(), computedBorderRadii.getBottomRight().getHorizontal(), computedBorderRadii.getBottomRight().getVertical(), computedBorderRadii.getBottomLeft().getHorizontal(), computedBorderRadii.getBottomLeft().getVertical()};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArr, direction);
        canvas.clipOutPath(path);
        Path path2 = new Path();
        path2.addRoundRect(shadowRect, new float[]{c.a(computedBorderRadii.getTopLeft().getHorizontal(), spreadExtent), c.a(computedBorderRadii.getTopLeft().getVertical(), spreadExtent), c.a(computedBorderRadii.getTopRight().getHorizontal(), spreadExtent), c.a(computedBorderRadii.getTopRight().getVertical(), spreadExtent), c.a(computedBorderRadii.getBottomRight().getHorizontal(), spreadExtent), c.a(computedBorderRadii.getBottomRight().getVertical(), spreadExtent), c.a(computedBorderRadii.getBottomLeft().getHorizontal(), spreadExtent), c.a(computedBorderRadii.getBottomLeft().getVertical(), spreadExtent)}, direction);
        canvas.drawPath(path2, this.shadowPaint);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    public final void d(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ComputedBorderRadius computedBorderRadiusD;
        l.g(canvas, "canvas");
        C1950e0 c1950e0 = C1950e0.f25333a;
        float fD = c1950e0.d(getBounds().width());
        float fD2 = c1950e0.d(getBounds().height());
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        ComputedBorderRadius computedBorderRadius = (borderRadiusStyle == null || (computedBorderRadiusD = borderRadiusStyle.d(getLayoutDirection(), this.context, fD, fD2)) == null) ? null : new ComputedBorderRadius(new CornerRadii(c1950e0.b(computedBorderRadiusD.getTopLeft().getHorizontal()), c1950e0.b(computedBorderRadiusD.getTopLeft().getVertical())), new CornerRadii(c1950e0.b(computedBorderRadiusD.getTopRight().getHorizontal()), c1950e0.b(computedBorderRadiusD.getTopRight().getVertical())), new CornerRadii(c1950e0.b(computedBorderRadiusD.getBottomLeft().getHorizontal()), c1950e0.b(computedBorderRadiusD.getBottomLeft().getVertical())), new CornerRadii(c1950e0.b(computedBorderRadiusD.getBottomRight().getHorizontal()), c1950e0.b(computedBorderRadiusD.getBottomRight().getVertical())));
        float fB = c1950e0.b(this.spread);
        RectF rectF = new RectF(getBounds());
        float f10 = -fB;
        rectF.inset(f10, f10);
        rectF.offset(c1950e0.b(this.offsetX), c1950e0.b(this.offsetY));
        int iSave = canvas.save();
        if (computedBorderRadius == null || !computedBorderRadius.e()) {
            a(canvas, rectF);
        } else {
            b(canvas, rectF, fB, computedBorderRadius);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.shadowPaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.shadowPaint.setAlpha(Hc.a.c((alpha / 255.0f) * (Color.alpha(this.shadowColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.shadowPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
