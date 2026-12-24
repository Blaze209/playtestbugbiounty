package com.facebook.react.uimanager;

import K6.BorderRadiusStyle;
import K6.BoxShadow;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: com.facebook.react.uimanager.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackgroundStyleApplicator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b'\u0010\nJ\u001f\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0014H\u0007¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b/\u0010*J%\u00102\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u000bH\u0007¢\u0006\u0004\b2\u0010\u000fJ!\u00104\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u000103H\u0007¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010D2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010FJ\u0019\u0010K\u001a\u0004\u0018\u00010G2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010IJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020O2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bP\u0010QJ#\u0010T\u001a\u00020\u00142\b\u0010R\u001a\u0004\u0018\u00010\u00142\b\u0010S\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bT\u0010UJ1\u0010[\u001a\u00020Z2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020@2\u0006\u0010X\u001a\u00020W2\b\u0010Y\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/facebook/react/uimanager/a;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "color", "Lqc/E;", "o", "(Landroid/view/View;Ljava/lang/Integer;)V", "", "LK6/a;", "backgroundImageLayers", "p", "(Landroid/view/View;Ljava/util/List;)V", "i", "(Landroid/view/View;)Ljava/lang/Integer;", "LK6/m;", "edge", "", Snapshot.WIDTH, "t", "(Landroid/view/View;LK6/m;Ljava/lang/Float;)V", "q", "(Landroid/view/View;LK6/m;Ljava/lang/Integer;)V", "LK6/d;", "corner", "Lcom/facebook/react/uimanager/V;", "radius", "r", "(Landroid/view/View;LK6/d;Lcom/facebook/react/uimanager/V;)V", "j", "(Landroid/view/View;LK6/d;)Lcom/facebook/react/uimanager/V;", "LK6/f;", "borderStyle", "s", "(Landroid/view/View;LK6/f;)V", "outlineColor", "x", "outlineOffset", "y", "(Landroid/view/View;F)V", "LK6/n;", "outlineStyle", "z", "(Landroid/view/View;LK6/n;)V", "A", "LK6/g;", "shadows", "v", "Lcom/facebook/react/bridge/ReadableArray;", "u", "(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "w", "(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "canvas", "a", "(Landroid/view/View;Landroid/graphics/Canvas;)V", "n", "(Landroid/view/View;)V", "LI6/f;", "f", "(Landroid/view/View;)LI6/f;", "l", "LI6/d;", "e", "(Landroid/view/View;)LI6/d;", "LI6/a;", "c", "(Landroid/view/View;)LI6/a;", "k", "h", "LI6/b;", "d", "(Landroid/view/View;)LI6/b;", "LI6/j;", "g", "(Landroid/view/View;)LI6/j;", "computedRadius", "borderWidth", "m", "(Ljava/lang/Float;Ljava/lang/Float;)F", "composite", "Landroid/graphics/RectF;", "paddingBoxRect", "computedBorderInsets", "Landroid/graphics/Path;", "b", "(Landroid/view/View;LI6/f;Landroid/graphics/RectF;Landroid/graphics/RectF;)Landroid/graphics/Path;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1941a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1941a f25295a = new C1941a();

    private C1941a() {
    }

    public static final void A(View view, float width) {
        kotlin.jvm.internal.l.g(view, "view");
        if (G6.a.c(view) != 2) {
            return;
        }
        f25295a.g(view).i(C1950e0.f25333a.b(width));
    }

    public static final void a(View view, Canvas canvas) {
        RectF rectFA;
        float fB;
        float fB2;
        float fB3;
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(canvas, "canvas");
        if (!p211n6.b.k()) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            I6.d dVarK = f25295a.k(view);
            if (dVarK == null) {
                canvas.clipRect(rect);
                return;
            }
            Path pathP = dVarK.p();
            if (pathP != null) {
                pathP.offset(rect.left, rect.top);
                canvas.clipPath(pathP);
                return;
            } else {
                RectF rectFQ = dVarK.q();
                kotlin.jvm.internal.l.f(rectFQ, "getPaddingBoxRect(...)");
                rectFQ.offset(rect.left, rect.top);
                canvas.clipRect(rectFQ);
                return;
            }
        }
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        C1941a c1941a = f25295a;
        I6.f fVarF = c1941a.f(view);
        RectF rectF = new RectF();
        K6.c cVarJ = fVarF.getBorderInsets();
        if (cVarJ != null) {
            int layoutDirection = fVarF.getLayoutDirection();
            Context context = view.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            rectFA = cVarJ.a(layoutDirection, context);
        } else {
            rectFA = null;
        }
        float f10 = fVarF.getBounds().left;
        float fB4 = 0.0f;
        if (rectFA != null) {
            fB = C1950e0.f25333a.b(rectFA.left);
        } else {
            fB = 0.0f;
        }
        rectF.left = f10 + fB;
        float f11 = fVarF.getBounds().top;
        if (rectFA != null) {
            fB2 = C1950e0.f25333a.b(rectFA.top);
        } else {
            fB2 = 0.0f;
        }
        rectF.top = f11 + fB2;
        float f12 = fVarF.getBounds().right;
        if (rectFA != null) {
            fB3 = C1950e0.f25333a.b(rectFA.right);
        } else {
            fB3 = 0.0f;
        }
        rectF.right = f12 - fB3;
        float f13 = fVarF.getBounds().bottom;
        if (rectFA != null) {
            fB4 = C1950e0.f25333a.b(rectFA.bottom);
        }
        rectF.bottom = f13 - fB4;
        BorderRadiusStyle eVarK = fVarF.getBorderRadius();
        if (eVarK == null || !eVarK.c()) {
            rectF.offset(rect2.left, rect2.top);
            canvas.clipRect(rectF);
        } else {
            Path pathB = c1941a.b(view, fVarF, rectF, rectFA);
            pathB.offset(rect2.left, rect2.top);
            canvas.clipPath(pathB);
        }
    }

    private final Path b(View view, I6.f composite, RectF paddingBoxRect, RectF computedBorderInsets) {
        ComputedBorderRadius computedBorderRadiusD;
        CornerRadii bottomLeft;
        CornerRadii bottomLeft2;
        CornerRadii bottomRight;
        CornerRadii bottomRight2;
        CornerRadii topRight;
        CornerRadii topRight2;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        BorderRadiusStyle eVarK = composite.getBorderRadius();
        if (eVarK != null) {
            int layoutDirection = composite.getLayoutDirection();
            Context context = view.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            computedBorderRadiusD = eVarK.d(layoutDirection, context, C1950e0.f(composite.getBounds().width()), C1950e0.f(composite.getBounds().height()));
        } else {
            computedBorderRadiusD = null;
        }
        Path path = new Path();
        path.addRoundRect(paddingBoxRect, new float[]{m((computedBorderRadiusD == null || (topLeft2 = computedBorderRadiusD.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.left)) : null), m((computedBorderRadiusD == null || (topLeft = computedBorderRadiusD.getTopLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topLeft.getVertical())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.top)) : null), m((computedBorderRadiusD == null || (topRight2 = computedBorderRadiusD.getTopRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topRight2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.right)) : null), m((computedBorderRadiusD == null || (topRight = computedBorderRadiusD.getTopRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(topRight.getVertical())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.top)) : null), m((computedBorderRadiusD == null || (bottomRight2 = computedBorderRadiusD.getBottomRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomRight2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.right)) : null), m((computedBorderRadiusD == null || (bottomRight = computedBorderRadiusD.getBottomRight()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomRight.getVertical())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.bottom)) : null), m((computedBorderRadiusD == null || (bottomLeft2 = computedBorderRadiusD.getBottomLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomLeft2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.left)) : null), m((computedBorderRadiusD == null || (bottomLeft = computedBorderRadiusD.getBottomLeft()) == null) ? null : Float.valueOf(C1950e0.f25333a.b(bottomLeft.getVertical())), computedBorderInsets != null ? Float.valueOf(C1950e0.f25333a.b(computedBorderInsets.bottom)) : null)}, Path.Direction.CW);
        return path;
    }

    private final I6.a c(View view) {
        I6.f fVarF = f(view);
        I6.a aVarH = fVarF.getBackground();
        if (aVarH != null) {
            return aVarH;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        I6.a aVar = new I6.a(context, fVarF.getBorderRadius(), fVarF.getBorderInsets());
        view.setBackground(fVarF.v(aVar));
        return aVar;
    }

    private final I6.b d(View view) {
        I6.f fVarF = f(view);
        I6.b bVarI = fVarF.getBorder();
        if (bVarI != null) {
            return bVarI;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        BorderRadiusStyle eVarK = fVarF.getBorderRadius();
        I6.b bVar = new I6.b(context, new B0(0.0f), eVarK, fVarF.getBorderInsets(), K6.f.SOLID);
        view.setBackground(fVarF.w(bVar));
        return bVar;
    }

    private final I6.d e(View view) {
        I6.f fVarF = f(view);
        I6.d dVarL = fVarF.getCssBackground();
        if (dVarL != null) {
            return dVarL;
        }
        I6.d dVar = new I6.d(view.getContext());
        view.setBackground(fVarF.x(dVar));
        return dVar;
    }

    private final I6.f f(View view) {
        if (view.getBackground() instanceof I6.f) {
            Drawable background = view.getBackground();
            kotlin.jvm.internal.l.e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            return (I6.f) background;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        I6.f fVar = new I6.f(context, view.getBackground(), null, null, null, null, null, null, null, 508, null);
        view.setBackground(fVar);
        return fVar;
    }

    private final I6.j g(View view) {
        I6.f fVarF = f(view);
        I6.j jVarQ = fVarF.getOutline();
        if (jVarQ != null) {
            return jVarQ;
        }
        BorderRadiusStyle eVarK = p211n6.b.k() ? fVarF.getBorderRadius() : e(view).h();
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        I6.j jVar = new I6.j(context, eVarK, -16777216, 0.0f, K6.n.SOLID, 0.0f);
        view.setBackground(fVarF.C(jVar));
        return jVar;
    }

    private final I6.a h(View view) {
        I6.f fVarL = l(view);
        if (fVarL != null) {
            return fVarL.getBackground();
        }
        return null;
    }

    public static final Integer i(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        if (p211n6.b.k()) {
            I6.a aVarH = f25295a.h(view);
            if (aVarH != null) {
                return Integer.valueOf(aVarH.getBackgroundColor());
            }
            return null;
        }
        I6.d dVarK = f25295a.k(view);
        if (dVarK != null) {
            return Integer.valueOf(dVarK.k());
        }
        return null;
    }

    public static final LengthPercentage j(View view, K6.d corner) {
        BorderRadiusStyle eVarH;
        BorderRadiusStyle eVarK;
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(corner, "corner");
        if (p211n6.b.k()) {
            I6.f fVarL = f25295a.l(view);
            if (fVarL == null || (eVarK = fVarL.getBorderRadius()) == null) {
                return null;
            }
            return eVarK.b(corner);
        }
        I6.d dVarK = f25295a.k(view);
        if (dVarK == null || (eVarH = dVarK.h()) == null) {
            return null;
        }
        return eVarH.b(corner);
    }

    private final I6.d k(View view) {
        I6.f fVarL = l(view);
        if (fVarL != null) {
            return fVarL.getCssBackground();
        }
        return null;
    }

    private final I6.f l(View view) {
        Drawable background = view.getBackground();
        if (background instanceof I6.f) {
            return (I6.f) background;
        }
        return null;
    }

    private final float m(Float computedRadius, Float borderWidth) {
        return Lc.g.c((computedRadius != null ? computedRadius.floatValue() : 0.0f) - (borderWidth != null ? borderWidth.floatValue() : 0.0f), 0.0f);
    }

    public static final void n(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        if (view.getBackground() instanceof I6.f) {
            Drawable background = view.getBackground();
            kotlin.jvm.internal.l.e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            view.setBackground(((I6.f) background).getOriginalBackground());
        }
    }

    public static final void o(View view, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        if ((color == null || color.intValue() == 0) && !(view.getBackground() instanceof I6.f)) {
            return;
        }
        if (p211n6.b.k()) {
            f25295a.c(view).e(color != null ? color.intValue() : 0);
        } else {
            f25295a.e(view).C(color != null ? color.intValue() : 0);
        }
    }

    public static final void p(View view, List<K6.a> backgroundImageLayers) {
        kotlin.jvm.internal.l.g(view, "view");
        if (p211n6.b.k()) {
            f25295a.c(view).f(backgroundImageLayers);
        } else {
            f25295a.e(view).v(backgroundImageLayers);
        }
    }

    public static final void q(View view, K6.m edge, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(edge, "edge");
        if (p211n6.b.k()) {
            f25295a.d(view).o(edge, color);
        } else {
            f25295a.e(view).x(edge.d(), color);
        }
    }

    public static final void r(View view, K6.d corner, LengthPercentage radius) {
        LayerDrawable layerDrawableN;
        LayerDrawable layerDrawableP;
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(corner, "corner");
        C1941a c1941a = f25295a;
        I6.f fVarF = c1941a.f(view);
        BorderRadiusStyle eVarK = fVarF.getBorderRadius();
        if (eVarK == null) {
            eVarK = new BorderRadiusStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }
        fVarF.t(eVarK);
        BorderRadiusStyle eVarK2 = fVarF.getBorderRadius();
        if (eVarK2 != null) {
            eVarK2.e(corner, radius);
        }
        if (p211n6.b.k()) {
            if (view instanceof ImageView) {
                c1941a.c(view);
            }
            I6.a aVarH = fVarF.getBackground();
            if (aVarH != null) {
                aVarH.h(fVarF.getBorderRadius());
            }
            I6.b bVarI = fVarF.getBorder();
            if (bVarI != null) {
                bVarI.q(fVarF.getBorderRadius());
            }
            I6.a aVarH2 = fVarF.getBackground();
            if (aVarH2 != null) {
                aVarH2.invalidateSelf();
            }
            I6.b bVarI2 = fVarF.getBorder();
            if (bVarI2 != null) {
                bVarI2.invalidateSelf();
            }
        } else {
            c1941a.e(view).z(corner, radius);
        }
        if (Build.VERSION.SDK_INT >= 28 && (layerDrawableP = fVarF.getOuterShadows()) != null) {
            int numberOfLayers = layerDrawableP.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = layerDrawableP.getDrawable(i10);
                if (drawable instanceof I6.k) {
                    I6.k kVar = (I6.k) drawable;
                    BorderRadiusStyle eVarC = kVar.getBorderRadius();
                    if (eVarC == null) {
                        eVarC = new BorderRadiusStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                    }
                    kVar.d(eVarC);
                    BorderRadiusStyle eVarC2 = kVar.getBorderRadius();
                    if (eVarC2 != null) {
                        eVarC2.e(corner, radius);
                    }
                    kVar.invalidateSelf();
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && (layerDrawableN = fVarF.getInnerShadows()) != null) {
            int numberOfLayers2 = layerDrawableN.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers2; i11++) {
                Drawable drawable2 = layerDrawableN.getDrawable(i11);
                if (drawable2 instanceof I6.h) {
                    I6.h hVar = (I6.h) drawable2;
                    BorderRadiusStyle eVarC3 = hVar.getBorderRadius();
                    if (eVarC3 == null) {
                        eVarC3 = new BorderRadiusStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                    }
                    hVar.f(eVarC3);
                    BorderRadiusStyle eVarC4 = hVar.getBorderRadius();
                    if (eVarC4 != null) {
                        eVarC4.e(corner, radius);
                    }
                    hVar.invalidateSelf();
                }
            }
        }
        I6.j jVarQ = fVarF.getOutline();
        if (jVarQ != null) {
            jVarQ.e(fVarF.getBorderRadius());
        }
        fVarF.invalidateSelf();
    }

    public static final void s(View view, K6.f borderStyle) {
        kotlin.jvm.internal.l.g(view, "view");
        if (p211n6.b.k()) {
            f25295a.d(view).r(borderStyle);
        } else {
            f25295a.e(view).A(borderStyle);
        }
    }

    public static final void t(View view, K6.m edge, Float width) {
        LayerDrawable layerDrawableN;
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(edge, "edge");
        C1941a c1941a = f25295a;
        I6.f fVarF = c1941a.f(view);
        K6.c cVarJ = fVarF.getBorderInsets();
        if (cVarJ == null) {
            cVarJ = new K6.c();
        }
        fVarF.s(cVarJ);
        K6.c cVarJ2 = fVarF.getBorderInsets();
        if (cVarJ2 != null) {
            cVarJ2.b(edge, width);
        }
        if (p211n6.b.k()) {
            c1941a.d(view).s(edge.d(), width != null ? C1950e0.f25333a.b(width.floatValue()) : Float.NaN);
            I6.a aVarH = fVarF.getBackground();
            if (aVarH != null) {
                aVarH.g(fVarF.getBorderInsets());
            }
            I6.b bVarI = fVarF.getBorder();
            if (bVarI != null) {
                bVarI.p(fVarF.getBorderInsets());
            }
            I6.a aVarH2 = fVarF.getBackground();
            if (aVarH2 != null) {
                aVarH2.invalidateSelf();
            }
            I6.b bVarI2 = fVarF.getBorder();
            if (bVarI2 != null) {
                bVarI2.invalidateSelf();
            }
        } else {
            c1941a.e(view).B(edge.d(), width != null ? C1950e0.f25333a.b(width.floatValue()) : Float.NaN);
        }
        K6.c cVarJ3 = fVarF.getBorderInsets();
        if (cVarJ3 == null) {
            cVarJ3 = new K6.c();
        }
        fVarF.s(cVarJ3);
        K6.c cVarJ4 = fVarF.getBorderInsets();
        if (cVarJ4 != null) {
            cVarJ4.b(edge, width);
        }
        if (Build.VERSION.SDK_INT < 29 || (layerDrawableN = fVarF.getInnerShadows()) == null) {
            return;
        }
        int numberOfLayers = layerDrawableN.getNumberOfLayers();
        for (int i10 = 0; i10 < numberOfLayers; i10++) {
            Drawable drawable = layerDrawableN.getDrawable(i10);
            kotlin.jvm.internal.l.e(drawable, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.InsetBoxShadowDrawable");
            I6.h hVar = (I6.h) drawable;
            hVar.e(fVarF.getBorderInsets());
            hVar.invalidateSelf();
        }
    }

    public static final void u(View view, ReadableArray shadows) {
        kotlin.jvm.internal.l.g(view, "view");
        if (shadows == null) {
            v(view, C3181o.l());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = shadows.size();
        for (int i10 = 0; i10 < size; i10++) {
            BoxShadow.Companion companion = BoxShadow.INSTANCE;
            ReadableMap map = shadows.getMap(i10);
            Context context = view.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            BoxShadow boxShadowA = companion.a(map, context);
            if (boxShadowA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(boxShadowA);
        }
        v(view, arrayList);
    }

    public static final void v(View view, List<BoxShadow> shadows) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(shadows, "shadows");
        if (G6.a.c(view) != 2) {
            return;
        }
        I6.f fVarF = f25295a.f(view);
        K6.c cVarJ = fVarF.getBorderInsets();
        BorderRadiusStyle eVarK = fVarF.getBorderRadius();
        LayerDrawable layerDrawable = null;
        LayerDrawable layerDrawable2 = null;
        for (BoxShadow boxShadow : C3181o.P(shadows)) {
            float offsetX = boxShadow.getOffsetX();
            float offsetY = boxShadow.getOffsetY();
            Integer color = boxShadow.getColor();
            int iIntValue = color != null ? color.intValue() : -16777216;
            Float blurRadius = boxShadow.getBlurRadius();
            float fFloatValue = blurRadius != null ? blurRadius.floatValue() : 0.0f;
            Float spreadDistance = boxShadow.getSpreadDistance();
            float fFloatValue2 = spreadDistance != null ? spreadDistance.floatValue() : 0.0f;
            Boolean inset = boxShadow.getInset();
            boolean zBooleanValue = inset != null ? inset.booleanValue() : false;
            if (zBooleanValue && Build.VERSION.SDK_INT >= 29) {
                LayerDrawable layerDrawable3 = layerDrawable == null ? new LayerDrawable(new Drawable[0]) : layerDrawable;
                Context context = view.getContext();
                kotlin.jvm.internal.l.f(context, "getContext(...)");
                layerDrawable3.addLayer(new I6.h(context, iIntValue, offsetX, offsetY, fFloatValue, fFloatValue2, cVarJ, eVarK));
                layerDrawable = layerDrawable3;
            } else if (!zBooleanValue && Build.VERSION.SDK_INT >= 28) {
                if (layerDrawable2 == null) {
                    layerDrawable2 = new LayerDrawable(new Drawable[0]);
                }
                Context context2 = view.getContext();
                kotlin.jvm.internal.l.f(context2, "getContext(...)");
                layerDrawable2.addLayer(new I6.k(context2, iIntValue, offsetX, offsetY, fFloatValue, fFloatValue2, eVarK));
            }
        }
        C1941a c1941a = f25295a;
        view.setBackground(c1941a.f(view).B(layerDrawable2));
        view.setBackground(c1941a.f(view).z(layerDrawable));
    }

    public static final void w(View view, Drawable drawable) {
        kotlin.jvm.internal.l.g(view, "view");
        if (p211n6.b.k()) {
            f25295a.f(view).y(drawable);
        } else {
            view.setBackground(f25295a.f(view).y(drawable));
        }
    }

    public static final void x(View view, Integer outlineColor) {
        kotlin.jvm.internal.l.g(view, "view");
        if (G6.a.c(view) != 2) {
            return;
        }
        I6.j jVarG = f25295a.g(view);
        if (outlineColor != null) {
            jVarG.f(outlineColor.intValue());
        }
    }

    public static final void y(View view, float outlineOffset) {
        kotlin.jvm.internal.l.g(view, "view");
        if (G6.a.c(view) != 2) {
            return;
        }
        f25295a.g(view).g(C1950e0.f25333a.b(outlineOffset));
    }

    public static final void z(View view, K6.n outlineStyle) {
        kotlin.jvm.internal.l.g(view, "view");
        if (G6.a.c(view) != 2) {
            return;
        }
        I6.j jVarG = f25295a.g(view);
        if (outlineStyle != null) {
            jVarG.h(outlineStyle);
        }
    }
}
