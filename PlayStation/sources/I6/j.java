package I6;

import K6.BorderRadiusStyle;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import K6.n;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C1950e0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OutlineDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0017¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010.R*\u0010\t\u001a\u00020\b2\u0006\u00100\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010.\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u000b\u001a\u00020\n2\u0006\u00100\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010&\"\u0004\b:\u0010 R*\u0010\f\u001a\u00020\b2\u0006\u00100\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b=\u00102\"\u0004\b>\u00104R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"LI6/j;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "LK6/e;", Snapshot.BORDER_RADIUS, "", "outlineColor", "", "outlineOffset", "LK6/n;", "outlineStyle", "outlineWidth", "<init>", "(Landroid/content/Context;LK6/e;IFLK6/n;F)V", "Lqc/E;", "j", "()V", "style", "Landroid/graphics/PathEffect;", "d", "(LK6/n;F)Landroid/graphics/PathEffect;", "radius", "a", "(FF)F", "Landroid/graphics/Canvas;", "canvas", "b", "(Landroid/graphics/Canvas;)V", "c", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "draw", "Landroid/content/Context;", "LK6/e;", "getBorderRadius", "()LK6/e;", "e", "(LK6/e;)V", "F", "gapBetweenPaths", "value", "getOutlineOffset", "()F", "g", "(F)V", "LK6/n;", "getOutlineStyle", "()LK6/n;", "h", "(LK6/n;)V", "f", "I", "getOutlineColor", "getOutlineWidth", "i", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "outlinePaint", "LK6/i;", "LK6/i;", "computedBorderRadius", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "tempRectForOutline", "Landroid/graphics/Path;", "k", "Landroid/graphics/Path;", "pathForOutline", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float gapBetweenPaths;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float outlineOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private n outlineStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int outlineColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float outlineWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint outlinePaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ComputedBorderRadius computedBorderRadius;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private RectF tempRectForOutline;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Path pathForOutline;

    /* JADX INFO: compiled from: OutlineDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3888a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3888a = iArr;
        }
    }

    public j(Context context, BorderRadiusStyle borderRadiusStyle, int i10, float f10, n outlineStyle, float f11) {
        l.g(context, "context");
        l.g(outlineStyle, "outlineStyle");
        this.context = context;
        this.borderRadius = borderRadiusStyle;
        this.gapBetweenPaths = 0.8f;
        this.outlineOffset = f10;
        this.outlineStyle = outlineStyle;
        this.outlineColor = i10;
        this.outlineWidth = f11;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i10);
        paint.setStrokeWidth(f11);
        paint.setPathEffect(d(outlineStyle, f11));
        this.outlinePaint = paint;
        this.tempRectForOutline = new RectF();
        this.pathForOutline = new Path();
    }

    private final float a(float radius, float outlineWidth) {
        if (radius == 0.0f) {
            return 0.0f;
        }
        return radius + (outlineWidth * 0.5f);
    }

    private final void b(Canvas canvas) {
        this.pathForOutline.addRect(this.tempRectForOutline, Path.Direction.CW);
        canvas.drawPath(this.pathForOutline, this.outlinePaint);
    }

    private final void c(Canvas canvas) {
        CornerRadii cornerRadii;
        CornerRadii cornerRadii2;
        CornerRadii cornerRadii3;
        CornerRadii cornerRadii4;
        CornerRadii bottomRight;
        CornerRadii bottomLeft;
        CornerRadii topRight;
        CornerRadii topLeft;
        ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
        if (computedBorderRadius == null || (topLeft = computedBorderRadius.getTopLeft()) == null || (cornerRadii = topLeft.c()) == null) {
            cornerRadii = new CornerRadii(0.0f, 0.0f);
        }
        ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
        if (computedBorderRadius2 == null || (topRight = computedBorderRadius2.getTopRight()) == null || (cornerRadii2 = topRight.c()) == null) {
            cornerRadii2 = new CornerRadii(0.0f, 0.0f);
        }
        ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
        if (computedBorderRadius3 == null || (bottomLeft = computedBorderRadius3.getBottomLeft()) == null || (cornerRadii3 = bottomLeft.c()) == null) {
            cornerRadii3 = new CornerRadii(0.0f, 0.0f);
        }
        ComputedBorderRadius computedBorderRadius4 = this.computedBorderRadius;
        if (computedBorderRadius4 == null || (bottomRight = computedBorderRadius4.getBottomRight()) == null || (cornerRadii4 = bottomRight.c()) == null) {
            cornerRadii4 = new CornerRadii(0.0f, 0.0f);
        }
        this.pathForOutline.addRoundRect(this.tempRectForOutline, new float[]{a(cornerRadii.getHorizontal(), this.outlineWidth), a(cornerRadii.getVertical(), this.outlineWidth), a(cornerRadii2.getHorizontal(), this.outlineWidth), a(cornerRadii2.getVertical(), this.outlineWidth), a(cornerRadii4.getHorizontal(), this.outlineWidth), a(cornerRadii4.getVertical(), this.outlineWidth), a(cornerRadii3.getHorizontal(), this.outlineWidth), a(cornerRadii3.getVertical(), this.outlineWidth)}, Path.Direction.CW);
        canvas.drawPath(this.pathForOutline, this.outlinePaint);
    }

    private final PathEffect d(n style, float outlineWidth) {
        int i10 = a.f3888a[style.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            float f10 = outlineWidth * 3;
            return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
        }
        if (i10 == 3) {
            return new DashPathEffect(new float[]{outlineWidth, outlineWidth, outlineWidth, outlineWidth}, 0.0f);
        }
        throw new p262qc.l();
    }

    private final void j() {
        this.tempRectForOutline.set(getBounds());
        RectF rectF = this.tempRectForOutline;
        float f10 = rectF.top;
        float f11 = this.outlineWidth;
        float f12 = this.outlineOffset;
        float f13 = this.gapBetweenPaths;
        rectF.top = f10 - (((f11 * 0.5f) + f12) - f13);
        rectF.bottom += ((f11 * 0.5f) + f12) - f13;
        rectF.left -= ((f11 * 0.5f) + f12) - f13;
        rectF.right += ((f11 * 0.5f) + f12) - f13;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ComputedBorderRadius computedBorderRadiusD;
        l.g(canvas, "canvas");
        if (this.outlineWidth == 0.0f) {
            return;
        }
        this.pathForOutline.reset();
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
        j();
        ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
        if (computedBorderRadius == null || computedBorderRadius == null || !computedBorderRadius.e()) {
            b(canvas);
        } else {
            c(canvas);
        }
    }

    public final void e(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public final void f(int i10) {
        if (i10 != this.outlineColor) {
            this.outlineColor = i10;
            this.outlinePaint.setColor(i10);
            invalidateSelf();
        }
    }

    public final void g(float f10) {
        if (f10 == this.outlineOffset) {
            return;
        }
        this.outlineOffset = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.outlinePaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    public final void h(n value) {
        l.g(value, "value");
        if (value != this.outlineStyle) {
            this.outlineStyle = value;
            this.outlinePaint.setPathEffect(d(value, this.outlineWidth));
            invalidateSelf();
        }
    }

    public final void i(float f10) {
        if (f10 == this.outlineWidth) {
            return;
        }
        this.outlineWidth = f10;
        this.outlinePaint.setStrokeWidth(f10);
        this.outlinePaint.setPathEffect(d(this.outlineStyle, f10));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.outlinePaint.setAlpha(Hc.a.c((alpha / 255.0f) * (Color.alpha(this.outlineColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.outlinePaint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
