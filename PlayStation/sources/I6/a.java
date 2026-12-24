package I6;

import K6.BorderRadiusStyle;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C1950e0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: BackgroundDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0017¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010AR*\u0010E\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010D\u001a\u0004\b,\u0010&\"\u0004\b9\u0010 R\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010:R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR:\u0010R\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010K2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\b=\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, d2 = {"LI6/a;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "LK6/e;", Snapshot.BORDER_RADIUS, "LK6/c;", "borderInsets", "<init>", "(Landroid/content/Context;LK6/e;LK6/c;)V", "Landroid/graphics/RectF;", "a", "()Landroid/graphics/RectF;", "Landroid/graphics/Shader;", "c", "()Landroid/graphics/Shader;", "", "computedRadius", "borderWidth", "d", "(Ljava/lang/Float;Ljava/lang/Float;)F", "Lqc/E;", "i", "()V", "invalidateSelf", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/content/Context;", "b", "LK6/e;", "getBorderRadius", "()LK6/e;", "h", "(LK6/e;)V", "LK6/c;", "getBorderInsets", "()LK6/c;", "g", "(LK6/c;)V", "F", "gapBetweenPaths", "e", "Landroid/graphics/RectF;", "computedBorderInsets", "LK6/i;", "f", "LK6/i;", "computedBorderRadius", "", "Z", "needUpdatePath", "value", "I", "backgroundColor", "paddingBoxRect", "Landroid/graphics/Path;", "j", "Landroid/graphics/Path;", "paddingBoxRenderPath", "", "LK6/a;", "k", "Ljava/util/List;", "getBackgroundImageLayers", "()Ljava/util/List;", "(Ljava/util/List;)V", "backgroundImageLayers", "Landroid/graphics/Paint;", "l", "Landroid/graphics/Paint;", "backgroundPaint", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private K6.c borderInsets;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float gapBetweenPaths;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RectF computedBorderInsets;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ComputedBorderRadius computedBorderRadius;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean needUpdatePath;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int backgroundColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RectF paddingBoxRect;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Path paddingBoxRenderPath;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<K6.a> backgroundImageLayers;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Paint backgroundPaint;

    public a(Context context, BorderRadiusStyle borderRadiusStyle, K6.c cVar) {
        l.g(context, "context");
        this.context = context;
        this.borderRadius = borderRadiusStyle;
        this.borderInsets = cVar;
        this.gapBetweenPaths = 0.8f;
        this.needUpdatePath = true;
        this.paddingBoxRect = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.backgroundColor);
        this.backgroundPaint = paint;
    }

    private final RectF a() {
        float fB;
        float fB2;
        float fB3;
        K6.c cVar = this.borderInsets;
        RectF rectFA = cVar != null ? cVar.a(getLayoutDirection(), this.context) : null;
        float fB4 = 0.0f;
        if (rectFA != null) {
            fB = C1950e0.f25333a.b(rectFA.left);
        } else {
            fB = 0.0f;
        }
        if (rectFA != null) {
            fB2 = C1950e0.f25333a.b(rectFA.top);
        } else {
            fB2 = 0.0f;
        }
        if (rectFA != null) {
            fB3 = C1950e0.f25333a.b(rectFA.right);
        } else {
            fB3 = 0.0f;
        }
        if (rectFA != null) {
            fB4 = C1950e0.f25333a.b(rectFA.bottom);
        }
        return new RectF(fB, fB2, fB3, fB4);
    }

    private final Shader c() {
        List<K6.a> list = this.backgroundImageLayers;
        Shader composeShader = null;
        if (list != null) {
            for (K6.a aVar : list) {
                Rect bounds = getBounds();
                l.f(bounds, "getBounds(...)");
                Shader shaderA = aVar.a(bounds);
                if (shaderA != null) {
                    composeShader = composeShader == null ? shaderA : new ComposeShader(shaderA, composeShader, PorterDuff.Mode.SRC_OVER);
                }
            }
        }
        return composeShader;
    }

    private final float d(Float computedRadius, Float borderWidth) {
        return Lc.g.c((computedRadius != null ? computedRadius.floatValue() : 0.0f) - (borderWidth != null ? borderWidth.floatValue() : 0.0f), 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    private final void i() {
        ComputedBorderRadius computedBorderRadiusD;
        float f10;
        CornerRadii bottomLeft;
        CornerRadii bottomLeft2;
        CornerRadii bottomRight;
        CornerRadii bottomRight2;
        CornerRadii topRight;
        CornerRadii topRight2;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        ComputedBorderRadius computedBorderRadius;
        if (this.needUpdatePath) {
            this.needUpdatePath = false;
            this.computedBorderInsets = a();
            BorderRadiusStyle borderRadiusStyle = this.borderRadius;
            if (borderRadiusStyle != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.context;
                C1950e0 c1950e0 = C1950e0.f25333a;
                computedBorderRadiusD = borderRadiusStyle.d(layoutDirection, context, c1950e0.e(getBounds().width()), c1950e0.e(getBounds().height()));
            } else {
                computedBorderRadiusD = null;
            }
            this.computedBorderRadius = computedBorderRadiusD;
            if (computedBorderRadiusD != null && computedBorderRadiusD.e() && (computedBorderRadius = this.computedBorderRadius) != null && !computedBorderRadius.f()) {
                Path path = this.paddingBoxRenderPath;
                if (path == null) {
                    path = new Path();
                }
                this.paddingBoxRenderPath = path;
                path.reset();
            }
            RectF rectF = this.computedBorderInsets;
            if (rectF == null) {
                f10 = 0.0f;
            } else {
                if (l.b(rectF != null ? Float.valueOf(rectF.left) : null, 0.0f)) {
                    RectF rectF2 = this.computedBorderInsets;
                    if (l.b(rectF2 != null ? Float.valueOf(rectF2.top) : null, 0.0f)) {
                        RectF rectF3 = this.computedBorderInsets;
                        if (l.b(rectF3 != null ? Float.valueOf(rectF3.right) : null, 0.0f)) {
                            RectF rectF4 = this.computedBorderInsets;
                            if (l.b(rectF4 != null ? Float.valueOf(rectF4.bottom) : null, 0.0f)) {
                                f10 = 0.0f;
                            }
                        }
                    }
                }
                f10 = this.gapBetweenPaths;
            }
            RectF rectF5 = this.paddingBoxRect;
            float f11 = getBounds().left;
            RectF rectF6 = this.computedBorderInsets;
            rectF5.left = (f11 + (rectF6 != null ? rectF6.left : 0.0f)) - f10;
            RectF rectF7 = this.paddingBoxRect;
            float f12 = getBounds().top;
            RectF rectF8 = this.computedBorderInsets;
            rectF7.top = (f12 + (rectF8 != null ? rectF8.top : 0.0f)) - f10;
            RectF rectF9 = this.paddingBoxRect;
            float f13 = getBounds().right;
            RectF rectF10 = this.computedBorderInsets;
            rectF9.right = (f13 - (rectF10 != null ? rectF10.right : 0.0f)) + f10;
            RectF rectF11 = this.paddingBoxRect;
            float f14 = getBounds().bottom;
            RectF rectF12 = this.computedBorderInsets;
            rectF11.bottom = (f14 - (rectF12 != null ? rectF12.bottom : 0.0f)) + f10;
            BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
            if (borderRadiusStyle2 == null || !borderRadiusStyle2.c()) {
                return;
            }
            ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
            if (computedBorderRadius2 == null || !computedBorderRadius2.f()) {
                ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
                Float fValueOf = (computedBorderRadius3 == null || (topLeft2 = computedBorderRadius3.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft2.getHorizontal()));
                RectF rectF13 = this.computedBorderInsets;
                float fD = d(fValueOf, rectF13 != null ? Float.valueOf(rectF13.left) : null);
                ComputedBorderRadius computedBorderRadius4 = this.computedBorderRadius;
                Float fValueOf2 = (computedBorderRadius4 == null || (topLeft = computedBorderRadius4.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft.getVertical()));
                RectF rectF14 = this.computedBorderInsets;
                float fD2 = d(fValueOf2, rectF14 != null ? Float.valueOf(rectF14.top) : null);
                ComputedBorderRadius computedBorderRadius5 = this.computedBorderRadius;
                Float fValueOf3 = (computedBorderRadius5 == null || (topRight2 = computedBorderRadius5.getTopRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topRight2.getHorizontal()));
                RectF rectF15 = this.computedBorderInsets;
                float fD3 = d(fValueOf3, rectF15 != null ? Float.valueOf(rectF15.right) : null);
                ComputedBorderRadius computedBorderRadius6 = this.computedBorderRadius;
                Float fValueOf4 = (computedBorderRadius6 == null || (topRight = computedBorderRadius6.getTopRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topRight.getVertical()));
                RectF rectF16 = this.computedBorderInsets;
                float fD4 = d(fValueOf4, rectF16 != null ? Float.valueOf(rectF16.top) : null);
                ComputedBorderRadius computedBorderRadius7 = this.computedBorderRadius;
                Float fValueOf5 = (computedBorderRadius7 == null || (bottomRight2 = computedBorderRadius7.getBottomRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomRight2.getHorizontal()));
                RectF rectF17 = this.computedBorderInsets;
                float fD5 = d(fValueOf5, rectF17 != null ? Float.valueOf(rectF17.right) : null);
                ComputedBorderRadius computedBorderRadius8 = this.computedBorderRadius;
                Float fValueOf6 = (computedBorderRadius8 == null || (bottomRight = computedBorderRadius8.getBottomRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomRight.getVertical()));
                RectF rectF18 = this.computedBorderInsets;
                float fD6 = d(fValueOf6, rectF18 != null ? Float.valueOf(rectF18.bottom) : null);
                ComputedBorderRadius computedBorderRadius9 = this.computedBorderRadius;
                Float fValueOf7 = (computedBorderRadius9 == null || (bottomLeft2 = computedBorderRadius9.getBottomLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomLeft2.getHorizontal()));
                RectF rectF19 = this.computedBorderInsets;
                float fD7 = d(fValueOf7, rectF19 != null ? Float.valueOf(rectF19.left) : null);
                ComputedBorderRadius computedBorderRadius10 = this.computedBorderRadius;
                Float fValueOf8 = (computedBorderRadius10 == null || (bottomLeft = computedBorderRadius10.getBottomLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomLeft.getVertical()));
                RectF rectF20 = this.computedBorderInsets;
                float fD8 = d(fValueOf8, rectF20 != null ? Float.valueOf(rectF20.bottom) : null);
                Path path2 = this.paddingBoxRenderPath;
                if (path2 != null) {
                    path2.addRoundRect(this.paddingBoxRect, new float[]{fD, fD2, fD3, fD4, fD5, fD6, fD7, fD8}, Path.Direction.CW);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fD;
        float fD2;
        BorderRadiusStyle borderRadiusStyle;
        BorderRadiusStyle borderRadiusStyle2;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        l.g(canvas, "canvas");
        i();
        canvas.save();
        if (this.backgroundPaint.getAlpha() == 0) {
            fD = 0.0f;
            fD2 = 0.0f;
        } else {
            ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
            if (computedBorderRadius == null || !computedBorderRadius.f() || (borderRadiusStyle2 = this.borderRadius) == null || !borderRadiusStyle2.c()) {
                BorderRadiusStyle borderRadiusStyle3 = this.borderRadius;
                if (borderRadiusStyle3 == null || !borderRadiusStyle3.c()) {
                    canvas.drawRect(getBounds(), this.backgroundPaint);
                } else {
                    Path path = this.paddingBoxRenderPath;
                    if (path == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path, this.backgroundPaint);
                }
                fD = 0.0f;
                fD2 = 0.0f;
            } else {
                ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
                Float fValueOf = (computedBorderRadius2 == null || (topLeft2 = computedBorderRadius2.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft2.getHorizontal()));
                RectF rectF = this.computedBorderInsets;
                fD = d(fValueOf, rectF != null ? Float.valueOf(rectF.left) : null);
                ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
                Float fValueOf2 = (computedBorderRadius3 == null || (topLeft = computedBorderRadius3.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft.getVertical()));
                RectF rectF2 = this.computedBorderInsets;
                fD2 = d(fValueOf2, rectF2 != null ? Float.valueOf(rectF2.top) : null);
                canvas.drawRoundRect(this.paddingBoxRect, fD, fD2, this.backgroundPaint);
            }
        }
        List<K6.a> list = this.backgroundImageLayers;
        if (list != null && list != null && (!list.isEmpty())) {
            this.backgroundPaint.setShader(c());
            ComputedBorderRadius computedBorderRadius4 = this.computedBorderRadius;
            if (computedBorderRadius4 == null || !computedBorderRadius4.f() || (borderRadiusStyle = this.borderRadius) == null || !borderRadiusStyle.c()) {
                BorderRadiusStyle borderRadiusStyle4 = this.borderRadius;
                if (borderRadiusStyle4 == null || !borderRadiusStyle4.c()) {
                    canvas.drawRect(this.paddingBoxRect, this.backgroundPaint);
                } else {
                    Path path2 = this.paddingBoxRenderPath;
                    if (path2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path2, this.backgroundPaint);
                }
            } else {
                canvas.drawRoundRect(this.paddingBoxRect, fD, fD2, this.backgroundPaint);
            }
            this.backgroundPaint.setShader(null);
        }
        canvas.restore();
    }

    public final void e(int i10) {
        if (this.backgroundColor != i10) {
            this.backgroundColor = i10;
            this.backgroundPaint.setColor(i10);
            invalidateSelf();
        }
    }

    public final void f(List<K6.a> list) {
        if (l.c(this.backgroundImageLayers, list)) {
            return;
        }
        this.backgroundImageLayers = list;
        invalidateSelf();
    }

    public final void g(K6.c cVar) {
        this.borderInsets = cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.backgroundPaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    public final void h(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.needUpdatePath = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        l.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.needUpdatePath = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.backgroundPaint.setAlpha(Hc.a.c((alpha / 255.0f) * (Color.alpha(this.backgroundColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
