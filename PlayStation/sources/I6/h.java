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
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: InsetBoxShadowDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b-\u00103R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b+\u00106\"\u0004\b.\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"LI6/h;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "", "shadowColor", "", "offsetX", "offsetY", "blurRadius", "spread", "LK6/c;", "borderInsets", "LK6/e;", Snapshot.BORDER_RADIUS, "<init>", "(Landroid/content/Context;IFFFFLK6/c;LK6/e;)V", "LK6/i;", "b", "()LK6/i;", "Landroid/graphics/RectF;", "a", "()Landroid/graphics/RectF;", "radius", "borderInset", "d", "(FLjava/lang/Float;)F", "alpha", "Lqc/E;", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/content/Context;", "I", "c", "F", "e", "f", "g", "LK6/c;", "getBorderInsets", "()LK6/c;", "(LK6/c;)V", "h", "LK6/e;", "()LK6/e;", "(LK6/e;)V", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "shadowPaint", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h extends Drawable {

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
    private K6.c borderInsets;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint shadowPaint;

    public h(Context context, int i10, float f10, float f11, float f12, float f13, K6.c cVar, BorderRadiusStyle borderRadiusStyle) {
        l.g(context, "context");
        this.context = context;
        this.shadowColor = i10;
        this.offsetX = f10;
        this.offsetY = f11;
        this.blurRadius = f12;
        this.spread = f13;
        this.borderInsets = cVar;
        this.borderRadius = borderRadiusStyle;
        Paint paint = new Paint();
        paint.setColor(i10);
        if (f12 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(J.f25130a.x(f12 * 0.5f), BlurMaskFilter.Blur.NORMAL));
        }
        this.shadowPaint = paint;
    }

    private final RectF a() {
        RectF rectFA;
        K6.c cVar = this.borderInsets;
        if (cVar == null || (rectFA = cVar.a(getLayoutDirection(), this.context)) == null) {
            return null;
        }
        C1950e0 c1950e0 = C1950e0.f25333a;
        return new RectF(c1950e0.b(rectFA.left), c1950e0.b(rectFA.top), c1950e0.b(rectFA.right), c1950e0.b(rectFA.bottom));
    }

    private final ComputedBorderRadius b() {
        ComputedBorderRadius computedBorderRadiusD;
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        if (borderRadiusStyle != null) {
            int layoutDirection = getLayoutDirection();
            Context context = this.context;
            C1950e0 c1950e0 = C1950e0.f25333a;
            computedBorderRadiusD = borderRadiusStyle.d(layoutDirection, context, c1950e0.d(getBounds().width()), c1950e0.d(getBounds().height()));
        } else {
            computedBorderRadiusD = null;
        }
        if (computedBorderRadiusD == null || !computedBorderRadiusD.e()) {
            return null;
        }
        C1950e0 c1950e1 = C1950e0.f25333a;
        return new ComputedBorderRadius(new CornerRadii(c1950e1.b(computedBorderRadiusD.getTopLeft().getHorizontal()), c1950e1.b(computedBorderRadiusD.getTopLeft().getVertical())), new CornerRadii(c1950e1.b(computedBorderRadiusD.getTopRight().getHorizontal()), c1950e1.b(computedBorderRadiusD.getTopRight().getVertical())), new CornerRadii(c1950e1.b(computedBorderRadiusD.getBottomLeft().getHorizontal()), c1950e1.b(computedBorderRadiusD.getBottomLeft().getVertical())), new CornerRadii(c1950e1.b(computedBorderRadiusD.getBottomRight().getHorizontal()), c1950e1.b(computedBorderRadiusD.getBottomRight().getVertical())));
    }

    private final float d(float radius, Float borderInset) {
        return Lc.g.c(radius - (borderInset != null ? borderInset.floatValue() : 0.0f), 0.0f);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        ComputedBorderRadius computedBorderRadiusB = b();
        RectF rectFA = a();
        RectF rectF = new RectF(getBounds().left + (rectFA != null ? rectFA.left : 0.0f), getBounds().top + (rectFA != null ? rectFA.top : 0.0f), getBounds().right - (rectFA != null ? rectFA.right : 0.0f), getBounds().bottom - (rectFA != null ? rectFA.bottom : 0.0f));
        float[] fArr = computedBorderRadiusB != null ? new float[]{d(computedBorderRadiusB.getTopLeft().getHorizontal(), rectFA != null ? Float.valueOf(rectFA.left) : null), d(computedBorderRadiusB.getTopLeft().getVertical(), rectFA != null ? Float.valueOf(rectFA.top) : null), d(computedBorderRadiusB.getTopRight().getHorizontal(), rectFA != null ? Float.valueOf(rectFA.right) : null), d(computedBorderRadiusB.getTopRight().getVertical(), rectFA != null ? Float.valueOf(rectFA.top) : null), d(computedBorderRadiusB.getBottomRight().getHorizontal(), rectFA != null ? Float.valueOf(rectFA.right) : null), d(computedBorderRadiusB.getBottomRight().getVertical(), rectFA != null ? Float.valueOf(rectFA.bottom) : null), d(computedBorderRadiusB.getBottomLeft().getHorizontal(), rectFA != null ? Float.valueOf(rectFA.left) : null), d(computedBorderRadiusB.getBottomLeft().getVertical(), rectFA != null ? Float.valueOf(rectFA.bottom) : null)} : null;
        C1950e0 c1950e0 = C1950e0.f25333a;
        float fB = c1950e0.b(this.offsetX);
        float fB2 = c1950e0.b(this.offsetY);
        float fB3 = c1950e0.b(this.spread);
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fB3, fB3);
        rectF2.offset(fB, fB2);
        float fX = J.f25130a.x(this.blurRadius);
        RectF rectF3 = new RectF(rectF2);
        float f10 = -fX;
        rectF3.inset(f10, f10);
        if (fB3 < 0.0f) {
            rectF3.inset(fB3, fB3);
        }
        RectF rectF4 = new RectF(rectF3);
        rectF4.offset(-fB, -fB2);
        rectF3.union(rectF4);
        int iSave = canvas.save();
        if (fArr != null) {
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f11 : fArr) {
                arrayList.add(Float.valueOf(c.a(f11, -fB3)));
            }
            canvas.drawDoubleRoundRect(rectF3, i.f3876a, rectF2, C3181o.N0(arrayList), this.shadowPaint);
        } else {
            canvas.clipRect(rectF);
            canvas.drawDoubleRoundRect(rectF3, i.f3876a, rectF2, i.f3876a, this.shadowPaint);
        }
        canvas.restoreToCount(iSave);
    }

    public final void e(K6.c cVar) {
        this.borderInsets = cVar;
    }

    public final void f(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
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
