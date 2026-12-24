package I6;

import Ic.ObservableProperty;
import K6.BorderRadiusStyle;
import K6.ColorEdges;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import K6.m;
import Mc.l;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.B0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.K;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.r;
import p262qc.E;

/* JADX INFO: compiled from: BorderDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJO\u0010'\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010(J_\u00102\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001aH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b;\u0010<J!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b?\u0010@JW\u0010L\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010D\u001a\u00020A2\u0006\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020A2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u001aH\u0002¢\u0006\u0004\bN\u0010:J\u001f\u0010Q\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001e2\u0006\u0010P\u001a\u00020\u001eH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u001aH\u0016¢\u0006\u0004\bS\u0010:J\u0017\u0010V\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020TH\u0014¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\u001eH\u0016¢\u0006\u0004\bY\u0010<J\u0019\u0010\\\u001a\u00020\u001a2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u001eH\u0017¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b`\u0010\u001cJ\u001d\u0010c\u001a\u00020\u001a2\u0006\u0010a\u001a\u00020\u001e2\u0006\u0010b\u001a\u00020\u0014¢\u0006\u0004\bc\u0010dJ\u001f\u0010f\u001a\u00020\u001a2\u0006\u0010a\u001a\u00020e2\b\u0010O\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020e¢\u0006\u0004\bh\u0010iR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u0010l\u001a\u0004\bm\u0010nR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR/\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010y\u001a\u0004\u0018\u00010\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u0080\u0001R\u0019\u0010\u0084\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bh\u0010\u0083\u0001R\u001b\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u0086\u0001R\u0018\u0010\u0089\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0088\u0001R\u0016\u0010\u008b\u0001\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0007\n\u0005\b7\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010\u008d\u0001R\u0017\u0010\u0091\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010\u0090\u0001R\u0019\u0010\u0094\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010\u0093\u0001R\u001b\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bQ\u0010\u008d\u0001R\u001b\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bf\u0010\u008d\u0001R\u001b\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bw\u0010\u008d\u0001R\u001b\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\br\u0010\u008d\u0001R/\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u008c\u00012\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b}\u0010\u008d\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009e\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bc\u0010\u009d\u0001R\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bN\u0010\u009d\u0001R\u001a\u0010 \u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010\u009d\u0001R\u001a\u0010¡\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010\u009d\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010£\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010£\u0001¨\u0006©\u0001"}, d2 = {"LI6/b;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "Lcom/facebook/react/uimanager/B0;", "borderWidth", "LK6/e;", Snapshot.BORDER_RADIUS, "LK6/c;", "borderInsets", "LK6/f;", "borderStyle", "<init>", "(Landroid/content/Context;Lcom/facebook/react/uimanager/B0;LK6/e;LK6/c;LK6/f;)V", "T", "initialValue", "LIc/d;", "", "m", "(Ljava/lang/Object;)LIc/d;", "", "computedRadius", "k", "(FF)F", "Landroid/graphics/Canvas;", "canvas", "Lqc/E;", "d", "(Landroid/graphics/Canvas;)V", "e", "", "borderLeft", "borderTop", "borderRight", "borderBottom", "colorLeft", "colorTop", "colorRight", "colorBottom", "f", "(IIIIIIII)I", "fillColor", "x1", "y1", "x2", "y2", "x3", "y3", "x4", "y4", "c", "(Landroid/graphics/Canvas;IFFFFFFFF)V", "Landroid/graphics/RectF;", "b", "()Landroid/graphics/RectF;", "j", "()F", "u", "()V", "v", "(I)V", "style", "Landroid/graphics/PathEffect;", "l", "(LK6/f;F)Landroid/graphics/PathEffect;", "", "ellipseBoundsLeft", "ellipseBoundsTop", "ellipseBoundsRight", "ellipseBoundsBottom", "lineStartX", "lineStartY", "lineEndX", "lineEndY", "Landroid/graphics/PointF;", "result", "i", "(DDDDDDDDLandroid/graphics/PointF;)V", "t", "color", "rawAlpha", "n", "(II)I", "invalidateSelf", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "alpha", "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "draw", "position", Snapshot.WIDTH, "s", "(IF)V", "LK6/m;", "o", "(LK6/m;Ljava/lang/Integer;)V", "g", "(LK6/m;)I", "a", "Landroid/content/Context;", "Lcom/facebook/react/uimanager/B0;", "getBorderWidth", "()Lcom/facebook/react/uimanager/B0;", "LK6/e;", "getBorderRadius", "()LK6/e;", "q", "(LK6/e;)V", "LK6/c;", "getBorderInsets", "()LK6/c;", "p", "(LK6/c;)V", "<set-?>", "LIc/d;", "h", "()LK6/f;", "r", "(LK6/f;)V", "LK6/b;", "[Ljava/lang/Integer;", "borderColors", "LK6/h;", "LK6/h;", "computedBorderColors", "LK6/i;", "LK6/i;", "computedBorderRadius", "I", "borderAlpha", "F", "gapBetweenPaths", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "pathForBorder", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "borderPaint", "", "Z", "needUpdatePath", "pathForSingleBorder", "pathForOutline", "centerDrawPath", "outerClipPathForBorderRadius", "value", "getInnerClipPathForBorderRadius", "()Landroid/graphics/Path;", "innerClipPathForBorderRadius", "Landroid/graphics/PointF;", "innerBottomLeftCorner", "innerBottomRightCorner", "innerTopLeftCorner", "innerTopRightCorner", "w", "Landroid/graphics/RectF;", "innerClipTempRectForBorderRadius", "x", "outerClipTempRectForBorderRadius", "y", "tempRectForCenterDrawPath", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends Drawable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f3797z = {D.f(new r(b.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final B0 borderWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private K6.c borderInsets;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Ic.d borderStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer[] borderColors;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ColorEdges computedBorderColors;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ComputedBorderRadius computedBorderRadius;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int borderAlpha;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final float gapBetweenPaths;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Path pathForBorder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Paint borderPaint;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean needUpdatePath;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Path pathForSingleBorder;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Path pathForOutline;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Path centerDrawPath;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Path outerClipPathForBorderRadius;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Path innerClipPathForBorderRadius;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private PointF innerBottomLeftCorner;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private PointF innerBottomRightCorner;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private PointF innerTopLeftCorner;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private PointF innerTopRightCorner;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private RectF innerClipTempRectForBorderRadius;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private RectF outerClipTempRectForBorderRadius;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private RectF tempRectForCenterDrawPath;

    /* JADX INFO: compiled from: BorderDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3823a;

        static {
            int[] iArr = new int[K6.f.values().length];
            try {
                iArr[K6.f.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K6.f.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K6.f.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3823a = iArr;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: I6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BorderDrawable.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"I6/b$b", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0054b<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f3824b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0054b(T t10, b bVar) {
            super(t10);
            this.f3824b = bVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(l<?> property, T oldValue, T newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            if (kotlin.jvm.internal.l.c(oldValue, newValue)) {
                return;
            }
            this.f3824b.needUpdatePath = true;
            this.f3824b.invalidateSelf();
        }
    }

    public b(Context context, B0 b10, BorderRadiusStyle borderRadiusStyle, K6.c cVar, K6.f fVar) {
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
        this.borderWidth = b10;
        this.borderRadius = borderRadiusStyle;
        this.borderInsets = cVar;
        this.borderStyle = m(fVar);
        this.computedBorderColors = new ColorEdges(0, 0, 0, 0, 15, null);
        this.borderAlpha = 255;
        this.gapBetweenPaths = 0.8f;
        this.borderPaint = new Paint(1);
        this.needUpdatePath = true;
    }

    private final RectF b() {
        RectF rectFA;
        K6.c cVar = this.borderInsets;
        if (cVar == null || (rectFA = cVar.a(getLayoutDirection(), this.context)) == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return new RectF(Float.isNaN(rectFA.left) ? 0.0f : C1950e0.f25333a.b(rectFA.left), Float.isNaN(rectFA.top) ? 0.0f : C1950e0.f25333a.b(rectFA.top), Float.isNaN(rectFA.right) ? 0.0f : C1950e0.f25333a.b(rectFA.right), Float.isNaN(rectFA.bottom) ? 0.0f : C1950e0.f25333a.b(rectFA.bottom));
    }

    private final void c(Canvas canvas, int fillColor, float x10, float y10, float x11, float y11, float x12, float y12, float x13, float y13) {
        if (fillColor == 0) {
            return;
        }
        if (this.pathForBorder == null) {
            this.pathForBorder = new Path();
        }
        this.borderPaint.setColor(n(fillColor, this.borderAlpha));
        Path path = this.pathForBorder;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.pathForBorder;
        if (path2 != null) {
            path2.moveTo(x10, y10);
        }
        Path path3 = this.pathForBorder;
        if (path3 != null) {
            path3.lineTo(x11, y11);
        }
        Path path4 = this.pathForBorder;
        if (path4 != null) {
            path4.lineTo(x12, y12);
        }
        Path path5 = this.pathForBorder;
        if (path5 != null) {
            path5.lineTo(x13, y13);
        }
        Path path6 = this.pathForBorder;
        if (path6 != null) {
            path6.lineTo(x10, y10);
        }
        Path path7 = this.pathForBorder;
        if (path7 != null) {
            canvas.drawPath(path7, this.borderPaint);
        }
    }

    private final void d(Canvas canvas) {
        RectF rectFB = b();
        int iC = Hc.a.c(rectFB.left);
        int iC2 = Hc.a.c(rectFB.top);
        int iC3 = Hc.a.c(rectFB.right);
        int iC4 = Hc.a.c(rectFB.bottom);
        if (iC > 0 || iC3 > 0 || iC2 > 0 || iC4 > 0) {
            Rect bounds = getBounds();
            kotlin.jvm.internal.l.f(bounds, "getBounds(...)");
            int i10 = bounds.left;
            int i11 = bounds.top;
            int iF = f(iC, iC2, iC3, iC4, this.computedBorderColors.getLeft(), this.computedBorderColors.getTop(), this.computedBorderColors.getRight(), this.computedBorderColors.getBottom());
            if (iF == 0) {
                this.borderPaint.setAntiAlias(false);
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (iC > 0) {
                    float f10 = i10;
                    float f11 = i11;
                    float f12 = i10 + iC;
                    int i12 = i11 + iHeight;
                    c(canvas, this.computedBorderColors.getLeft(), f10, f11, f12, i11 + iC2, f12, i12 - iC4, f10, i12);
                }
                if (iC2 > 0) {
                    float f13 = i10;
                    float f14 = i11;
                    float f15 = i10 + iC;
                    float f16 = i11 + iC2;
                    int i13 = i10 + iWidth;
                    c(canvas, this.computedBorderColors.getTop(), f13, f14, f15, f16, i13 - iC3, f16, i13, f14);
                }
                if (iC3 > 0) {
                    int i14 = i10 + iWidth;
                    float f17 = i14;
                    float f18 = i11;
                    int i15 = i11 + iHeight;
                    float f19 = i14 - iC3;
                    c(canvas, this.computedBorderColors.getRight(), f17, f18, f17, i15, f19, i15 - iC4, f19, i11 + iC2);
                }
                if (iC4 > 0) {
                    float f20 = i10;
                    int i16 = i11 + iHeight;
                    float f21 = i16;
                    int i17 = i10 + iWidth;
                    float f22 = i16 - iC4;
                    c(canvas, this.computedBorderColors.getBottom(), f20, f21, i17, f21, i17 - iC3, f22, i10 + iC, f22);
                }
                this.borderPaint.setAntiAlias(true);
                return;
            }
            if (Color.alpha(iF) != 0) {
                int i18 = bounds.right;
                int i19 = bounds.bottom;
                this.borderPaint.setColor(n(iF, this.borderAlpha));
                this.borderPaint.setStyle(Paint.Style.STROKE);
                Path path = new Path();
                this.pathForSingleBorder = path;
                if (iC > 0) {
                    path.reset();
                    int iC5 = Hc.a.c(rectFB.left);
                    v(iC5);
                    this.borderPaint.setStrokeWidth(iC5);
                    Path path2 = this.pathForSingleBorder;
                    if (path2 != null) {
                        path2.moveTo(i10 + (iC5 / 2), i11);
                    }
                    Path path3 = this.pathForSingleBorder;
                    if (path3 != null) {
                        path3.lineTo(i10 + (iC5 / 2), i19);
                    }
                    Path path4 = this.pathForSingleBorder;
                    if (path4 != null) {
                        canvas.drawPath(path4, this.borderPaint);
                    }
                }
                if (iC2 > 0) {
                    Path path5 = this.pathForSingleBorder;
                    if (path5 != null) {
                        path5.reset();
                    }
                    int iC6 = Hc.a.c(rectFB.top);
                    v(iC6);
                    this.borderPaint.setStrokeWidth(iC6);
                    Path path6 = this.pathForSingleBorder;
                    if (path6 != null) {
                        path6.moveTo(i10, i11 + (iC6 / 2));
                    }
                    Path path7 = this.pathForSingleBorder;
                    if (path7 != null) {
                        path7.lineTo(i18, i11 + (iC6 / 2));
                    }
                    Path path8 = this.pathForSingleBorder;
                    if (path8 != null) {
                        canvas.drawPath(path8, this.borderPaint);
                    }
                }
                if (iC3 > 0) {
                    Path path9 = this.pathForSingleBorder;
                    if (path9 != null) {
                        path9.reset();
                    }
                    int iC7 = Hc.a.c(rectFB.right);
                    v(iC7);
                    this.borderPaint.setStrokeWidth(iC7);
                    Path path10 = this.pathForSingleBorder;
                    if (path10 != null) {
                        path10.moveTo(i18 - (iC7 / 2), i11);
                    }
                    Path path11 = this.pathForSingleBorder;
                    if (path11 != null) {
                        path11.lineTo(i18 - (iC7 / 2), i19);
                    }
                    Path path12 = this.pathForSingleBorder;
                    if (path12 != null) {
                        canvas.drawPath(path12, this.borderPaint);
                    }
                }
                if (iC4 > 0) {
                    Path path13 = this.pathForSingleBorder;
                    if (path13 != null) {
                        path13.reset();
                    }
                    int iC8 = Hc.a.c(rectFB.bottom);
                    v(iC8);
                    this.borderPaint.setStrokeWidth(iC8);
                    Path path14 = this.pathForSingleBorder;
                    if (path14 != null) {
                        path14.moveTo(i10, i19 - (iC8 / 2));
                    }
                    Path path15 = this.pathForSingleBorder;
                    if (path15 != null) {
                        path15.lineTo(i18, i19 - (iC8 / 2));
                    }
                    Path path16 = this.pathForSingleBorder;
                    if (path16 != null) {
                        canvas.drawPath(path16, this.borderPaint);
                    }
                }
            }
        }
    }

    private final void e(Canvas canvas) {
        PointF pointF;
        PointF pointF2;
        CornerRadii topLeft;
        CornerRadii cornerRadiiC;
        CornerRadii topLeft2;
        CornerRadii cornerRadiiC2;
        t();
        canvas.save();
        Path path = this.outerClipPathForBorderRadius;
        if (path == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.clipPath(path);
        RectF rectFB = b();
        float vertical = 0.0f;
        if (rectFB.top > 0.0f || rectFB.bottom > 0.0f || rectFB.left > 0.0f || rectFB.right > 0.0f) {
            float fJ = j();
            int iG = g(m.ALL);
            if (rectFB.top != fJ || rectFB.bottom != fJ || rectFB.left != fJ || rectFB.right != fJ || this.computedBorderColors.getLeft() != iG || this.computedBorderColors.getTop() != iG || this.computedBorderColors.getRight() != iG || this.computedBorderColors.getBottom() != iG) {
                this.borderPaint.setStyle(Paint.Style.FILL);
                Path path2 = this.innerClipPathForBorderRadius;
                if (path2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                canvas.clipOutPath(path2);
                RectF rectF = this.outerClipTempRectForBorderRadius;
                if (rectF == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                float f10 = rectF.left;
                float f11 = rectF.right;
                float f12 = rectF.top;
                float f13 = rectF.bottom;
                PointF pointF3 = this.innerTopLeftCorner;
                if (pointF3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF4 = this.innerTopRightCorner;
                if (pointF4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF5 = this.innerBottomLeftCorner;
                if (pointF5 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF6 = this.innerBottomRightCorner;
                if (pointF6 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (rectFB.left > 0.0f) {
                    float f14 = this.gapBetweenPaths;
                    c(canvas, this.computedBorderColors.getLeft(), f10, f12 - f14, pointF3.x, pointF3.y - f14, pointF5.x, pointF5.y + f14, f10, f13 + f14);
                }
                if (rectFB.top > 0.0f) {
                    float f15 = this.gapBetweenPaths;
                    pointF = pointF4;
                    c(canvas, this.computedBorderColors.getTop(), f10 - f15, f12, pointF3.x - f15, pointF3.y, pointF4.x + f15, pointF4.y, f11 + f15, f12);
                } else {
                    pointF = pointF4;
                }
                if (rectFB.right > 0.0f) {
                    float f16 = this.gapBetweenPaths;
                    PointF pointF7 = pointF;
                    pointF2 = pointF6;
                    c(canvas, this.computedBorderColors.getRight(), f11, f12 - f16, pointF7.x, pointF7.y - f16, pointF6.x, pointF6.y + f16, f11, f13 + f16);
                } else {
                    pointF2 = pointF6;
                }
                if (rectFB.bottom > 0.0f) {
                    float f17 = this.gapBetweenPaths;
                    PointF pointF8 = pointF2;
                    c(canvas, this.computedBorderColors.getBottom(), f10 - f17, f13, pointF5.x - f17, pointF5.y, pointF8.x + f17, pointF8.y, f11 + f17, f13);
                }
            } else if (fJ > 0.0f) {
                this.borderPaint.setColor(n(iG, this.borderAlpha));
                this.borderPaint.setStyle(Paint.Style.STROKE);
                this.borderPaint.setStrokeWidth(fJ);
                ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
                if (computedBorderRadius == null || !computedBorderRadius.f()) {
                    Path path3 = this.centerDrawPath;
                    if (path3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path3, this.borderPaint);
                } else {
                    RectF rectF2 = this.tempRectForCenterDrawPath;
                    if (rectF2 != null) {
                        ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
                        float horizontal = ((computedBorderRadius2 == null || (topLeft2 = computedBorderRadius2.getTopLeft()) == null || (cornerRadiiC2 = topLeft2.c()) == null) ? 0.0f : cornerRadiiC2.getHorizontal()) - (rectFB.left * 0.5f);
                        ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
                        if (computedBorderRadius3 != null && (topLeft = computedBorderRadius3.getTopLeft()) != null && (cornerRadiiC = topLeft.c()) != null) {
                            vertical = cornerRadiiC.getVertical();
                        }
                        canvas.drawRoundRect(rectF2, horizontal, vertical - (rectFB.top * 0.5f), this.borderPaint);
                    }
                }
            }
        }
        canvas.restore();
    }

    private final int f(int borderLeft, int borderTop, int borderRight, int borderBottom, int colorLeft, int colorTop, int colorRight, int colorBottom) {
        int i10 = (borderBottom > 0 ? colorBottom : -1) & (borderLeft > 0 ? colorLeft : -1) & (borderTop > 0 ? colorTop : -1) & (borderRight > 0 ? colorRight : -1);
        if (borderLeft <= 0) {
            colorLeft = 0;
        }
        if (borderTop <= 0) {
            colorTop = 0;
        }
        int i11 = colorLeft | colorTop;
        if (borderRight <= 0) {
            colorRight = 0;
        }
        int i12 = i11 | colorRight;
        if (borderBottom <= 0) {
            colorBottom = 0;
        }
        if (i10 == (i12 | colorBottom)) {
            return i10;
        }
        return 0;
    }

    private final void i(double ellipseBoundsLeft, double ellipseBoundsTop, double ellipseBoundsRight, double ellipseBoundsBottom, double lineStartX, double lineStartY, double lineEndX, double lineEndY, PointF result) {
        double d10 = 2;
        double d11 = (ellipseBoundsLeft + ellipseBoundsRight) / d10;
        double d12 = (ellipseBoundsTop + ellipseBoundsBottom) / d10;
        double d13 = lineStartX - d11;
        double d14 = lineStartY - d12;
        double dAbs = Math.abs(ellipseBoundsRight - ellipseBoundsLeft) / d10;
        double dAbs2 = Math.abs(ellipseBoundsBottom - ellipseBoundsTop) / d10;
        double d15 = ((lineEndY - d12) - d14) / ((lineEndX - d11) - d13);
        double d16 = d14 - (d13 * d15);
        double d17 = dAbs2 * dAbs2;
        double d18 = dAbs * dAbs;
        double d19 = d17 + (d18 * d15 * d15);
        double d20 = d10 * dAbs * dAbs * d16 * d15;
        double d21 = d10 * d19;
        double dSqrt = ((-d20) / d21) - Math.sqrt(((-(d18 * ((d16 * d16) - d17))) / d19) + Math.pow(d20 / d21, 2.0d));
        double d22 = (d15 * dSqrt) + d16;
        double d23 = dSqrt + d11;
        double d24 = d22 + d12;
        if (Double.isNaN(d23) || Double.isNaN(d24)) {
            return;
        }
        result.x = (float) d23;
        result.y = (float) d24;
    }

    private final float j() {
        B0 b10 = this.borderWidth;
        float fB = b10 != null ? b10.b(8) : Float.NaN;
        if (Float.isNaN(fB)) {
            return 0.0f;
        }
        return fB;
    }

    private final float k(float computedRadius, float borderWidth) {
        return Lc.g.c(computedRadius - borderWidth, 0.0f);
    }

    private final PathEffect l(K6.f style, float borderWidth) {
        int i10 = a.f3823a[style.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            float f10 = borderWidth * 3;
            return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
        }
        if (i10 == 3) {
            return new DashPathEffect(new float[]{borderWidth, borderWidth, borderWidth, borderWidth}, 0.0f);
        }
        throw new p262qc.l();
    }

    private final <T> Ic.d<Object, T> m(T initialValue) {
        return new C0054b(initialValue, this);
    }

    private final int n(int color, int rawAlpha) {
        if (rawAlpha == 255) {
            return color;
        }
        if (rawAlpha == 0) {
            return color & 16777215;
        }
        return (color & 16777215) | ((((color >>> 24) * ((rawAlpha + (rawAlpha >> 7)) >> 7)) >> 8) << 24);
    }

    private final void t() {
        ComputedBorderRadius computedBorderRadiusD;
        CornerRadii cornerRadii;
        CornerRadii cornerRadii2;
        CornerRadii cornerRadii3;
        CornerRadii cornerRadii4;
        Path path;
        Path path2;
        Path path3;
        CornerRadii bottomRight;
        CornerRadii bottomLeft;
        CornerRadii topRight;
        CornerRadii topLeft;
        if (this.needUpdatePath) {
            this.needUpdatePath = false;
            Path path4 = this.innerClipPathForBorderRadius;
            if (path4 == null) {
                path4 = new Path();
            }
            this.innerClipPathForBorderRadius = path4;
            Path path5 = this.outerClipPathForBorderRadius;
            if (path5 == null) {
                path5 = new Path();
            }
            this.outerClipPathForBorderRadius = path5;
            this.pathForOutline = new Path();
            RectF rectF = this.innerClipTempRectForBorderRadius;
            if (rectF == null) {
                rectF = new RectF();
            }
            this.innerClipTempRectForBorderRadius = rectF;
            RectF rectF2 = this.outerClipTempRectForBorderRadius;
            if (rectF2 == null) {
                rectF2 = new RectF();
            }
            this.outerClipTempRectForBorderRadius = rectF2;
            RectF rectF3 = this.tempRectForCenterDrawPath;
            if (rectF3 == null) {
                rectF3 = new RectF();
            }
            this.tempRectForCenterDrawPath = rectF3;
            Path path6 = this.innerClipPathForBorderRadius;
            if (path6 != null) {
                path6.reset();
                E e10 = E.f45250a;
            }
            Path path7 = this.outerClipPathForBorderRadius;
            if (path7 != null) {
                path7.reset();
                E e11 = E.f45250a;
            }
            RectF rectF4 = this.innerClipTempRectForBorderRadius;
            if (rectF4 != null) {
                rectF4.set(getBounds());
                E e12 = E.f45250a;
            }
            RectF rectF5 = this.outerClipTempRectForBorderRadius;
            if (rectF5 != null) {
                rectF5.set(getBounds());
                E e13 = E.f45250a;
            }
            RectF rectF6 = this.tempRectForCenterDrawPath;
            if (rectF6 != null) {
                rectF6.set(getBounds());
                E e14 = E.f45250a;
            }
            RectF rectFB = b();
            if (Color.alpha(this.computedBorderColors.getLeft()) != 0 && Color.alpha(this.computedBorderColors.getTop()) != 0 && Color.alpha(this.computedBorderColors.getRight()) != 0 && Color.alpha(this.computedBorderColors.getBottom()) != 0) {
                RectF rectF7 = this.innerClipTempRectForBorderRadius;
                if (rectF7 != null) {
                    rectF7.top = rectF7 != null ? rectF7.top + rectFB.top : 0.0f;
                    E e15 = E.f45250a;
                }
                if (rectF7 != null) {
                    rectF7.bottom = rectF7 != null ? rectF7.bottom - rectFB.bottom : 0.0f;
                    E e16 = E.f45250a;
                }
                if (rectF7 != null) {
                    rectF7.left = rectF7 != null ? rectF7.left + rectFB.left : 0.0f;
                    E e17 = E.f45250a;
                }
                if (rectF7 != null) {
                    rectF7.right = rectF7 != null ? rectF7.right - rectFB.right : 0.0f;
                    E e18 = E.f45250a;
                }
            }
            RectF rectF8 = this.tempRectForCenterDrawPath;
            if (rectF8 != null) {
                rectF8.top = rectF8 != null ? rectF8.top + (rectFB.top * 0.5f) : 0.0f;
                E e19 = E.f45250a;
            }
            if (rectF8 != null) {
                rectF8.bottom = rectF8 != null ? rectF8.bottom - (rectFB.bottom * 0.5f) : 0.0f;
                E e20 = E.f45250a;
            }
            if (rectF8 != null) {
                rectF8.left = rectF8 != null ? rectF8.left + (rectFB.left * 0.5f) : 0.0f;
                E e21 = E.f45250a;
            }
            if (rectF8 != null) {
                rectF8.right = rectF8 != null ? rectF8.right - (rectFB.right * 0.5f) : 0.0f;
                E e22 = E.f45250a;
            }
            BorderRadiusStyle borderRadiusStyle = this.borderRadius;
            if (borderRadiusStyle != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.context;
                RectF rectF9 = this.outerClipTempRectForBorderRadius;
                float fD = rectF9 != null ? C1950e0.f25333a.d(rectF9.width()) : 0.0f;
                RectF rectF10 = this.outerClipTempRectForBorderRadius;
                computedBorderRadiusD = borderRadiusStyle.d(layoutDirection, context, fD, rectF10 != null ? C1950e0.f25333a.d(rectF10.height()) : 0.0f);
            } else {
                computedBorderRadiusD = null;
            }
            this.computedBorderRadius = computedBorderRadiusD;
            if (computedBorderRadiusD == null || (topLeft = computedBorderRadiusD.getTopLeft()) == null || (cornerRadii = topLeft.c()) == null) {
                cornerRadii = new CornerRadii(0.0f, 0.0f);
            }
            ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
            if (computedBorderRadius == null || (topRight = computedBorderRadius.getTopRight()) == null || (cornerRadii2 = topRight.c()) == null) {
                cornerRadii2 = new CornerRadii(0.0f, 0.0f);
            }
            ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
            if (computedBorderRadius2 == null || (bottomLeft = computedBorderRadius2.getBottomLeft()) == null || (cornerRadii3 = bottomLeft.c()) == null) {
                cornerRadii3 = new CornerRadii(0.0f, 0.0f);
            }
            ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
            if (computedBorderRadius3 == null || (bottomRight = computedBorderRadius3.getBottomRight()) == null || (cornerRadii4 = bottomRight.c()) == null) {
                cornerRadii4 = new CornerRadii(0.0f, 0.0f);
            }
            float fK = k(cornerRadii.getHorizontal(), rectFB.left);
            float fK2 = k(cornerRadii.getVertical(), rectFB.top);
            float fK3 = k(cornerRadii2.getHorizontal(), rectFB.right);
            float fK4 = k(cornerRadii2.getVertical(), rectFB.top);
            float fK5 = k(cornerRadii4.getHorizontal(), rectFB.right);
            float fK6 = k(cornerRadii4.getVertical(), rectFB.bottom);
            float fK7 = k(cornerRadii3.getHorizontal(), rectFB.left);
            float fK8 = k(cornerRadii3.getVertical(), rectFB.bottom);
            RectF rectF11 = this.innerClipTempRectForBorderRadius;
            if (rectF11 != null && (path3 = this.innerClipPathForBorderRadius) != null) {
                path3.addRoundRect(rectF11, new float[]{fK, fK2, fK3, fK4, fK5, fK6, fK7, fK8}, Path.Direction.CW);
                E e23 = E.f45250a;
            }
            RectF rectF12 = this.outerClipTempRectForBorderRadius;
            if (rectF12 != null && (path2 = this.outerClipPathForBorderRadius) != null) {
                path2.addRoundRect(rectF12, new float[]{cornerRadii.getHorizontal(), cornerRadii.getVertical(), cornerRadii2.getHorizontal(), cornerRadii2.getVertical(), cornerRadii4.getHorizontal(), cornerRadii4.getVertical(), cornerRadii3.getHorizontal(), cornerRadii3.getVertical()}, Path.Direction.CW);
                E e24 = E.f45250a;
            }
            B0 b10 = this.borderWidth;
            float fA = b10 != null ? b10.a(8) / 2.0f : 0.0f;
            Path path8 = this.pathForOutline;
            if (path8 != null) {
                path8.addRoundRect(new RectF(getBounds()), new float[]{cornerRadii.getHorizontal() + fA, cornerRadii.getVertical() + fA, cornerRadii2.getHorizontal() + fA, cornerRadii2.getVertical() + fA, cornerRadii4.getHorizontal() + fA, cornerRadii4.getVertical() + fA, cornerRadii3.getHorizontal() + fA, cornerRadii3.getVertical() + fA}, Path.Direction.CW);
                E e25 = E.f45250a;
            }
            ComputedBorderRadius computedBorderRadius4 = this.computedBorderRadius;
            if (computedBorderRadius4 == null || !computedBorderRadius4.f()) {
                Path path9 = this.centerDrawPath;
                if (path9 == null) {
                    path9 = new Path();
                }
                this.centerDrawPath = path9;
                path9.reset();
                E e26 = E.f45250a;
                RectF rectF13 = this.tempRectForCenterDrawPath;
                if (rectF13 != null && (path = this.centerDrawPath) != null) {
                    path.addRoundRect(rectF13, new float[]{cornerRadii.getHorizontal() - (rectFB.left * 0.5f), cornerRadii.getVertical() - (rectFB.top * 0.5f), cornerRadii2.getHorizontal() - (rectFB.right * 0.5f), cornerRadii2.getVertical() - (rectFB.top * 0.5f), cornerRadii4.getHorizontal() - (rectFB.right * 0.5f), cornerRadii4.getVertical() - (rectFB.bottom * 0.5f), cornerRadii3.getHorizontal() - (rectFB.left * 0.5f), cornerRadii3.getVertical() - (rectFB.bottom * 0.5f)}, Path.Direction.CW);
                    E e27 = E.f45250a;
                }
            }
            RectF rectF14 = this.innerClipTempRectForBorderRadius;
            RectF rectF15 = this.outerClipTempRectForBorderRadius;
            if (rectF14 == null || rectF15 == null) {
                return;
            }
            PointF pointF = this.innerTopLeftCorner;
            if (pointF == null) {
                pointF = new PointF();
            }
            PointF pointF2 = pointF;
            this.innerTopLeftCorner = pointF2;
            pointF2.x = rectF14.left;
            E e28 = E.f45250a;
            pointF2.y = rectF14.top;
            E e29 = E.f45250a;
            float f10 = rectF14.left;
            float f11 = rectF14.top;
            float f12 = 2;
            i(f10, f11, (fK * f12) + f10, (f12 * fK2) + f11, rectF15.left, rectF15.top, f10, f11, pointF2);
            E e30 = E.f45250a;
            PointF pointF3 = this.innerBottomLeftCorner;
            if (pointF3 == null) {
                pointF3 = new PointF();
            }
            PointF pointF4 = pointF3;
            this.innerBottomLeftCorner = pointF4;
            pointF4.x = rectF14.left;
            E e31 = E.f45250a;
            pointF4.y = rectF14.bottom;
            E e32 = E.f45250a;
            float f13 = rectF14.left;
            float f14 = rectF14.bottom;
            float f15 = 2;
            i(f13, f14 - (fK8 * f15), (f15 * fK7) + f13, f14, rectF15.left, rectF15.bottom, f13, f14, pointF4);
            E e33 = E.f45250a;
            PointF pointF5 = this.innerTopRightCorner;
            if (pointF5 == null) {
                pointF5 = new PointF();
            }
            PointF pointF6 = pointF5;
            this.innerTopRightCorner = pointF6;
            pointF6.x = rectF14.right;
            E e34 = E.f45250a;
            pointF6.y = rectF14.top;
            E e35 = E.f45250a;
            float f16 = rectF14.right;
            float f17 = 2;
            float f18 = rectF14.top;
            i(f16 - (fK3 * f17), f18, f16, (f17 * fK4) + f18, rectF15.right, rectF15.top, f16, f18, pointF6);
            E e36 = E.f45250a;
            PointF pointF7 = this.innerBottomRightCorner;
            if (pointF7 == null) {
                pointF7 = new PointF();
            }
            PointF pointF8 = pointF7;
            this.innerBottomRightCorner = pointF8;
            pointF8.x = rectF14.right;
            E e37 = E.f45250a;
            pointF8.y = rectF14.bottom;
            E e38 = E.f45250a;
            float f19 = rectF14.right;
            float f20 = 2;
            float f21 = rectF14.bottom;
            i(f19 - (fK5 * f20), f21 - (f20 * fK6), f19, f21, rectF15.right, rectF15.bottom, f19, f21, pointF8);
            E e39 = E.f45250a;
        }
    }

    private final void u() {
        K6.f fVarH = h();
        if (fVarH != null) {
            this.borderPaint.setPathEffect(h() != null ? l(fVarH, j()) : null);
        }
    }

    private final void v(int borderWidth) {
        K6.f fVarH = h();
        if (fVarH != null) {
            this.borderPaint.setPathEffect(h() != null ? l(fVarH, borderWidth) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ColorEdges colorEdgesC;
        kotlin.jvm.internal.l.g(canvas, "canvas");
        u();
        Integer[] numArr = this.borderColors;
        if (numArr == null || (colorEdgesC = K6.b.c(numArr, getLayoutDirection(), this.context)) == null) {
            colorEdgesC = this.computedBorderColors;
        }
        this.computedBorderColors = colorEdgesC;
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        if (borderRadiusStyle == null || !borderRadiusStyle.c()) {
            d(canvas);
        } else {
            e(canvas);
        }
    }

    public final int g(m position) {
        Integer num;
        kotlin.jvm.internal.l.g(position, "position");
        Integer[] numArr = this.borderColors;
        if (numArr == null || (num = numArr[position.ordinal()]) == null) {
            return -16777216;
        }
        return num.intValue();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (p322uc.a.h(Color.alpha(n(this.computedBorderColors.getLeft(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getTop(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getRight(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getBottom(), this.borderAlpha))) == 0) {
            return -2;
        }
        return p322uc.a.h(Color.alpha(n(this.computedBorderColors.getLeft(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getTop(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getRight(), this.borderAlpha)), Color.alpha(n(this.computedBorderColors.getBottom(), this.borderAlpha))) == 255 ? -1 : -3;
    }

    public final K6.f h() {
        return (K6.f) this.borderStyle.a(this, f3797z[0]);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.needUpdatePath = true;
        super.invalidateSelf();
    }

    public final void o(m position, Integer color) {
        kotlin.jvm.internal.l.g(position, "position");
        Integer[] numArrB = this.borderColors;
        if (numArrB == null) {
            numArrB = K6.b.b(null, 1, null);
        }
        this.borderColors = numArrB;
        if (numArrB != null) {
            numArrB[position.ordinal()] = color;
        }
        this.needUpdatePath = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        kotlin.jvm.internal.l.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.needUpdatePath = true;
    }

    public final void p(K6.c cVar) {
        this.borderInsets = cVar;
    }

    public final void q(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public final void r(K6.f fVar) {
        this.borderStyle.b(this, f3797z[0], fVar);
    }

    public final void s(int position, float width) {
        B0 b10 = this.borderWidth;
        if (K.b(b10 != null ? Float.valueOf(b10.b(position)) : null, Float.valueOf(width))) {
            return;
        }
        B0 b11 = this.borderWidth;
        if (b11 != null) {
            b11.c(position, width);
        }
        if (position == 0 || position == 1 || position == 2 || position == 3 || position == 4 || position == 5 || position == 8) {
            this.needUpdatePath = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.borderAlpha = alpha;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
