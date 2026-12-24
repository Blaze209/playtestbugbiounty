package I6;

import K6.BorderRadiusStyle;
import K6.ComputedBorderRadius;
import K6.CornerRadii;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.B0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.LengthPercentage;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: CSSBackgroundDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Context f3826B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private B0 f3828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private B0 f3829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B0 f3830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private K6.f f3831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Path f3832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Path f3833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Path f3834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Path f3835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Path f3836i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f3838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private RectF f3839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f3840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RectF f3841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RectF f3842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PointF f3843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PointF f3844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PointF f3845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PointF f3846s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f3837j = new Path();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3847t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Paint f3848u = new Paint(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3849v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<K6.a> f3850w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3851x = 255;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f3852y = 0.8f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BorderRadiusStyle f3853z = new BorderRadiusStyle();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ComputedBorderRadius f3825A = new ComputedBorderRadius();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f3827C = -1;

    /* JADX INFO: compiled from: CSSBackgroundDrawable.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3854a;

        static {
            int[] iArr = new int[K6.f.values().length];
            f3854a = iArr;
            try {
                iArr[K6.f.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3854a[K6.f.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3854a[K6.f.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(Context context) {
        this.f3826B = context;
    }

    private void D() {
        float f10;
        if (this.f3847t) {
            this.f3847t = false;
            if (this.f3832e == null) {
                this.f3832e = new Path();
            }
            if (this.f3833f == null) {
                this.f3833f = new Path();
            }
            if (this.f3834g == null) {
                this.f3834g = new Path();
            }
            if (this.f3835h == null) {
                this.f3835h = new Path();
            }
            if (this.f3838k == null) {
                this.f3838k = new Path();
            }
            if (this.f3839l == null) {
                this.f3839l = new RectF();
            }
            if (this.f3840m == null) {
                this.f3840m = new RectF();
            }
            if (this.f3841n == null) {
                this.f3841n = new RectF();
            }
            if (this.f3842o == null) {
                this.f3842o = new RectF();
            }
            this.f3832e.reset();
            this.f3833f.reset();
            this.f3834g.reset();
            this.f3835h.reset();
            this.f3838k.reset();
            this.f3839l.set(getBounds());
            this.f3840m.set(getBounds());
            this.f3841n.set(getBounds());
            this.f3842o.set(getBounds());
            RectF rectFL = l();
            int iG = g(0);
            int iG2 = g(1);
            int iG3 = g(2);
            int iG4 = g(3);
            int iG5 = g(8);
            int iG6 = g(9);
            int iG7 = g(11);
            int iG8 = g(10);
            if (t(9)) {
                iG2 = iG6;
                iG4 = iG2;
            }
            if (!t(10)) {
                iG8 = iG4;
            }
            if (!t(11)) {
                iG7 = iG2;
            }
            if (Color.alpha(iG) == 0 || Color.alpha(iG7) == 0 || Color.alpha(iG3) == 0 || Color.alpha(iG8) == 0 || Color.alpha(iG5) == 0) {
                f10 = 0.0f;
            } else {
                RectF rectF = this.f3839l;
                rectF.top += rectFL.top;
                rectF.bottom -= rectFL.bottom;
                rectF.left += rectFL.left;
                rectF.right -= rectFL.right;
                f10 = 0.8f;
            }
            RectF rectF2 = this.f3842o;
            rectF2.top += rectFL.top * 0.5f;
            rectF2.bottom -= rectFL.bottom * 0.5f;
            rectF2.left += rectFL.left * 0.5f;
            rectF2.right -= rectFL.right * 0.5f;
            ComputedBorderRadius computedBorderRadiusD = this.f3853z.d(getLayoutDirection(), this.f3826B, C1950e0.f(this.f3840m.width()), C1950e0.f(this.f3840m.height()));
            this.f3825A = computedBorderRadiusD;
            CornerRadii cornerRadiiC = computedBorderRadiusD.getTopLeft().c();
            CornerRadii cornerRadiiC2 = this.f3825A.getTopRight().c();
            CornerRadii cornerRadiiC3 = this.f3825A.getBottomLeft().c();
            CornerRadii cornerRadiiC4 = this.f3825A.getBottomRight().c();
            float fO = o(cornerRadiiC.getHorizontal(), rectFL.left);
            float fO2 = o(cornerRadiiC.getVertical(), rectFL.top);
            float fO3 = o(cornerRadiiC2.getHorizontal(), rectFL.right);
            float fO4 = o(cornerRadiiC2.getVertical(), rectFL.top);
            float fO5 = o(cornerRadiiC4.getHorizontal(), rectFL.right);
            float fO6 = o(cornerRadiiC4.getVertical(), rectFL.bottom);
            float fO7 = o(cornerRadiiC3.getHorizontal(), rectFL.left);
            float fO8 = o(cornerRadiiC3.getVertical(), rectFL.bottom);
            Path.Direction direction = Path.Direction.CW;
            this.f3832e.addRoundRect(this.f3839l, new float[]{fO, fO2, fO3, fO4, fO5, fO6, fO7, fO8}, direction);
            Path path = this.f3833f;
            RectF rectF3 = this.f3839l;
            path.addRoundRect(rectF3.left - f10, rectF3.top - f10, rectF3.right + f10, rectF3.bottom + f10, new float[]{fO, fO2, fO3, fO4, fO5, fO6, fO7, fO8}, direction);
            this.f3834g.addRoundRect(this.f3840m, new float[]{cornerRadiiC.getHorizontal(), cornerRadiiC.getVertical(), cornerRadiiC2.getHorizontal(), cornerRadiiC2.getVertical(), cornerRadiiC4.getHorizontal(), cornerRadiiC4.getVertical(), cornerRadiiC3.getHorizontal(), cornerRadiiC3.getVertical()}, direction);
            B0 b10 = this.f3828a;
            float fA = b10 != null ? b10.a(8) / 2.0f : 0.0f;
            this.f3835h.addRoundRect(this.f3841n, new float[]{cornerRadiiC.getHorizontal() + fA, cornerRadiiC.getVertical() + fA, cornerRadiiC2.getHorizontal() + fA, cornerRadiiC2.getVertical() + fA, cornerRadiiC4.getHorizontal() + fA, cornerRadiiC4.getVertical() + fA, cornerRadiiC3.getHorizontal() + fA, cornerRadiiC3.getVertical() + fA}, direction);
            this.f3838k.addRoundRect(this.f3842o, new float[]{cornerRadiiC.getHorizontal() - (rectFL.left * 0.5f), cornerRadiiC.getVertical() - (rectFL.top * 0.5f), cornerRadiiC2.getHorizontal() - (rectFL.right * 0.5f), cornerRadiiC2.getVertical() - (rectFL.top * 0.5f), cornerRadiiC4.getHorizontal() - (rectFL.right * 0.5f), cornerRadiiC4.getVertical() - (rectFL.bottom * 0.5f), cornerRadiiC3.getHorizontal() - (rectFL.left * 0.5f), cornerRadiiC3.getVertical() - (rectFL.bottom * 0.5f)}, direction);
            if (this.f3843p == null) {
                this.f3843p = new PointF();
            }
            PointF pointF = this.f3843p;
            RectF rectF4 = this.f3839l;
            float f11 = rectF4.left;
            pointF.x = f11;
            float f12 = rectF4.top;
            pointF.y = f12;
            RectF rectF5 = this.f3840m;
            m(f11, f12, (fO * 2.0f) + f11, (fO2 * 2.0f) + f12, rectF5.left, rectF5.top, f11, f12, pointF);
            if (this.f3846s == null) {
                this.f3846s = new PointF();
            }
            PointF pointF2 = this.f3846s;
            RectF rectF6 = this.f3839l;
            float f13 = rectF6.left;
            pointF2.x = f13;
            float f14 = rectF6.bottom;
            pointF2.y = f14;
            RectF rectF7 = this.f3840m;
            m(f13, f14 - (fO8 * 2.0f), (fO7 * 2.0f) + f13, f14, rectF7.left, rectF7.bottom, f13, f14, pointF2);
            if (this.f3844q == null) {
                this.f3844q = new PointF();
            }
            PointF pointF3 = this.f3844q;
            RectF rectF8 = this.f3839l;
            float f15 = rectF8.right;
            pointF3.x = f15;
            float f16 = rectF8.top;
            pointF3.y = f16;
            RectF rectF9 = this.f3840m;
            m(f15 - (fO3 * 2.0f), f16, f15, (fO4 * 2.0f) + f16, rectF9.right, rectF9.top, f15, f16, pointF3);
            if (this.f3845r == null) {
                this.f3845r = new PointF();
            }
            PointF pointF4 = this.f3845r;
            RectF rectF10 = this.f3839l;
            float f17 = rectF10.right;
            pointF4.x = f17;
            float f18 = rectF10.bottom;
            pointF4.y = f18;
            RectF rectF11 = this.f3840m;
            m(f17 - (fO5 * 2.0f), f18 - (fO6 * 2.0f), f17, f18, rectF11.right, rectF11.bottom, f17, f18, pointF4);
        }
    }

    private void E() {
        K6.f fVar = this.f3831d;
        this.f3848u.setPathEffect(fVar != null ? r(fVar, n()) : null);
    }

    private void F(int i10) {
        K6.f fVar = this.f3831d;
        this.f3848u.setPathEffect(fVar != null ? r(fVar, i10) : null);
    }

    private static int a(float f10, float f11) {
        return ((((int) f10) << 24) & (-16777216)) | (((int) f11) & 16777215);
    }

    private void b(Canvas canvas, int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (i10 == 0) {
            return;
        }
        if (this.f3836i == null) {
            this.f3836i = new Path();
        }
        this.f3848u.setColor(i10);
        this.f3836i.reset();
        this.f3836i.moveTo(f10, f11);
        this.f3836i.lineTo(f12, f13);
        this.f3836i.lineTo(f14, f15);
        this.f3836i.lineTo(f16, f17);
        this.f3836i.lineTo(f10, f11);
        canvas.drawPath(this.f3836i, this.f3848u);
    }

    private void c(Canvas canvas) {
        int i10;
        int i11;
        this.f3848u.setStyle(Paint.Style.FILL);
        int iU = u(this.f3849v, this.f3851x);
        if (Color.alpha(iU) != 0) {
            this.f3848u.setColor(iU);
            canvas.drawRect(getBounds(), this.f3848u);
        }
        List<K6.a> list = this.f3850w;
        if (list != null && !list.isEmpty()) {
            this.f3848u.setShader(f());
            canvas.drawRect(getBounds(), this.f3848u);
            this.f3848u.setShader(null);
        }
        RectF rectFL = l();
        int iRound = Math.round(rectFL.left);
        int iRound2 = Math.round(rectFL.top);
        int iRound3 = Math.round(rectFL.right);
        int iRound4 = Math.round(rectFL.bottom);
        if (iRound > 0 || iRound3 > 0 || iRound2 > 0 || iRound4 > 0) {
            Rect bounds = getBounds();
            int iG = g(0);
            int iG2 = g(1);
            int iG3 = g(2);
            int iG4 = g(3);
            int iG5 = g(9);
            int iG6 = g(11);
            int iG7 = g(10);
            if (t(9)) {
                iG2 = iG5;
                iG4 = iG2;
            }
            if (!t(10)) {
                iG7 = iG4;
            }
            if (!t(11)) {
                iG6 = iG2;
            }
            boolean z10 = getLayoutDirection() == 1;
            int iG8 = g(4);
            int iG9 = g(5);
            if (com.facebook.react.modules.i18nmanager.a.f().d(this.f3826B)) {
                if (t(4)) {
                    iG = iG8;
                }
                if (t(5)) {
                    iG3 = iG9;
                }
                int i12 = z10 ? iG3 : iG;
                if (!z10) {
                    iG = iG3;
                }
                i11 = iG;
                i10 = i12;
            } else {
                int i13 = z10 ? iG9 : iG8;
                if (!z10) {
                    iG8 = iG9;
                }
                boolean zT = t(4);
                boolean zT2 = t(5);
                boolean z11 = z10 ? zT2 : zT;
                if (!z10) {
                    zT = zT2;
                }
                if (z11) {
                    iG = i13;
                }
                i10 = iG;
                i11 = zT ? iG8 : iG3;
            }
            int i14 = bounds.left;
            int i15 = bounds.top;
            int i16 = i10;
            int iE = e(iRound, iRound2, iRound3, iRound4, i10, iG6, i11, iG7);
            if (iE == 0) {
                this.f3848u.setAntiAlias(false);
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (iRound > 0) {
                    float f10 = i14;
                    float f11 = i15;
                    float f12 = i14 + iRound;
                    float f13 = i15 + iRound2;
                    int i17 = i15 + iHeight;
                    b(canvas, i16, f10, f11, f12, f13, f12, i17 - iRound4, f10, i17);
                }
                if (iRound2 > 0) {
                    float f14 = i14;
                    float f15 = r10;
                    float f16 = i14 + iRound;
                    float f17 = i15 + iRound2;
                    int i18 = i14 + iWidth;
                    b(canvas, iG6, f14, f15, f16, f17, i18 - iRound3, f17, i18, f15);
                }
                if (iRound3 > 0) {
                    int i19 = i14 + iWidth;
                    float f18 = i19;
                    int i20 = r10 + iHeight;
                    float f19 = i19 - iRound3;
                    b(canvas, i11, f18, r10, f18, i20, f19, i20 - iRound4, f19, r10 + iRound2);
                }
                if (iRound4 > 0) {
                    float f20 = i14;
                    int i21 = r10 + iHeight;
                    float f21 = i21;
                    int i22 = i14 + iWidth;
                    float f22 = i21 - iRound4;
                    b(canvas, iG7, f20, f21, i22, f21, i22 - iRound3, f22, i14 + iRound, f22);
                }
                this.f3848u.setAntiAlias(true);
                return;
            }
            if (Color.alpha(iE) != 0) {
                int i23 = bounds.right;
                int i24 = bounds.bottom;
                this.f3848u.setColor(iE);
                this.f3848u.setStyle(Paint.Style.STROKE);
                if (iRound > 0) {
                    this.f3837j.reset();
                    int iRound5 = Math.round(rectFL.left);
                    F(iRound5);
                    this.f3848u.setStrokeWidth(iRound5);
                    float f23 = i14 + (iRound5 / 2);
                    this.f3837j.moveTo(f23, i15);
                    this.f3837j.lineTo(f23, i24);
                    canvas.drawPath(this.f3837j, this.f3848u);
                }
                if (iRound2 > 0) {
                    this.f3837j.reset();
                    int iRound6 = Math.round(rectFL.top);
                    F(iRound6);
                    this.f3848u.setStrokeWidth(iRound6);
                    float f24 = i15 + (iRound6 / 2);
                    this.f3837j.moveTo(i14, f24);
                    this.f3837j.lineTo(i23, f24);
                    canvas.drawPath(this.f3837j, this.f3848u);
                }
                if (iRound3 > 0) {
                    this.f3837j.reset();
                    int iRound7 = Math.round(rectFL.right);
                    F(iRound7);
                    this.f3848u.setStrokeWidth(iRound7);
                    float f25 = i23 - (iRound7 / 2);
                    this.f3837j.moveTo(f25, i15);
                    this.f3837j.lineTo(f25, i24);
                    canvas.drawPath(this.f3837j, this.f3848u);
                }
                if (iRound4 > 0) {
                    this.f3837j.reset();
                    int iRound8 = Math.round(rectFL.bottom);
                    F(iRound8);
                    this.f3848u.setStrokeWidth(iRound8);
                    float f26 = i24 - (iRound8 / 2);
                    this.f3837j.moveTo(i14, f26);
                    this.f3837j.lineTo(i23, f26);
                    canvas.drawPath(this.f3837j, this.f3848u);
                }
            }
        }
    }

    private void d(Canvas canvas) {
        int i10;
        int i11;
        PointF pointF;
        D();
        canvas.save();
        canvas.clipPath((Path) p340w0.f.g(this.f3834g), Region.Op.INTERSECT);
        int i12 = this.f3849v;
        int iK = androidx.core.graphics.c.k(i12, (Color.alpha(i12) * this.f3851x) >> 8);
        if (Color.alpha(iK) != 0) {
            this.f3848u.setColor(iK);
            this.f3848u.setStyle(Paint.Style.FILL);
            canvas.drawPath((Path) p340w0.f.g(this.f3833f), this.f3848u);
        }
        List<K6.a> list = this.f3850w;
        if (list != null && !list.isEmpty()) {
            this.f3848u.setShader(f());
            this.f3848u.setStyle(Paint.Style.FILL);
            canvas.drawPath((Path) p340w0.f.g(this.f3833f), this.f3848u);
            this.f3848u.setShader(null);
        }
        RectF rectFL = l();
        int iG = g(0);
        int iG2 = g(1);
        int iG3 = g(2);
        int iG4 = g(3);
        int iG5 = g(9);
        int iG6 = g(11);
        int iG7 = g(10);
        if (t(9)) {
            iG2 = iG5;
            iG4 = iG2;
        }
        if (!t(10)) {
            iG7 = iG4;
        }
        int i13 = t(11) ? iG6 : iG2;
        if (rectFL.top > 0.0f || rectFL.bottom > 0.0f || rectFL.left > 0.0f || rectFL.right > 0.0f) {
            float fN = n();
            int iG8 = g(8);
            if (rectFL.top != fN || rectFL.bottom != fN || rectFL.left != fN || rectFL.right != fN || iG != iG8 || i13 != iG8 || iG3 != iG8 || iG7 != iG8) {
                this.f3848u.setStyle(Paint.Style.FILL);
                canvas.clipPath((Path) p340w0.f.g(this.f3832e), Region.Op.DIFFERENCE);
                boolean z10 = getLayoutDirection() == 1;
                int iG9 = g(4);
                int iG10 = g(5);
                if (com.facebook.react.modules.i18nmanager.a.f().d(this.f3826B)) {
                    if (t(4)) {
                        iG = iG9;
                    }
                    if (t(5)) {
                        iG3 = iG10;
                    }
                    i10 = z10 ? iG3 : iG;
                    if (!z10) {
                        iG = iG3;
                    }
                    i11 = iG;
                } else {
                    int i14 = z10 ? iG10 : iG9;
                    if (!z10) {
                        iG9 = iG10;
                    }
                    boolean zT = t(4);
                    boolean zT2 = t(5);
                    boolean z11 = z10 ? zT2 : zT;
                    if (!z10) {
                        zT = zT2;
                    }
                    if (z11) {
                        iG = i14;
                    }
                    if (zT) {
                        i10 = iG;
                        i11 = iG9;
                    } else {
                        i10 = iG;
                        i11 = iG3;
                    }
                }
                RectF rectF = (RectF) p340w0.f.g(this.f3840m);
                float f10 = rectF.left;
                float f11 = rectF.right;
                float f12 = rectF.top;
                float f13 = rectF.bottom;
                PointF pointF2 = (PointF) p340w0.f.g(this.f3843p);
                PointF pointF3 = (PointF) p340w0.f.g(this.f3844q);
                PointF pointF4 = (PointF) p340w0.f.g(this.f3846s);
                PointF pointF5 = (PointF) p340w0.f.g(this.f3845r);
                if (rectFL.left > 0.0f) {
                    pointF = pointF4;
                    b(canvas, i10, f10, f12 - 0.8f, pointF2.x, pointF2.y - 0.8f, pointF4.x, pointF4.y + 0.8f, f10, f13 + 0.8f);
                } else {
                    pointF = pointF4;
                }
                if (rectFL.top > 0.0f) {
                    b(canvas, i13, f10 - 0.8f, f12, pointF2.x - 0.8f, pointF2.y, pointF3.x + 0.8f, pointF3.y, f11 + 0.8f, f12);
                }
                if (rectFL.right > 0.0f) {
                    b(canvas, i11, f11, f12 - 0.8f, pointF3.x, pointF3.y - 0.8f, pointF5.x, pointF5.y + 0.8f, f11, f13 + 0.8f);
                }
                if (rectFL.bottom > 0.0f) {
                    PointF pointF6 = pointF;
                    b(canvas, iG7, f10 - 0.8f, f13, pointF6.x - 0.8f, pointF6.y, pointF5.x + 0.8f, pointF5.y, f11 + 0.8f, f13);
                }
            } else if (fN > 0.0f) {
                this.f3848u.setColor(u(iG8, this.f3851x));
                this.f3848u.setStyle(Paint.Style.STROKE);
                this.f3848u.setStrokeWidth(fN);
                canvas.drawPath((Path) p340w0.f.g(this.f3838k), this.f3848u);
            }
        }
        canvas.restore();
    }

    private static int e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = (i13 > 0 ? i17 : -1) & (i10 > 0 ? i14 : -1) & (i11 > 0 ? i15 : -1) & (i12 > 0 ? i16 : -1);
        if (i10 <= 0) {
            i14 = 0;
        }
        if (i11 <= 0) {
            i15 = 0;
        }
        int i19 = i14 | i15;
        if (i12 <= 0) {
            i16 = 0;
        }
        int i20 = i19 | i16;
        if (i13 <= 0) {
            i17 = 0;
        }
        if (i18 == (i20 | i17)) {
            return i18;
        }
        return 0;
    }

    private Shader f() {
        List<K6.a> list = this.f3850w;
        Shader composeShader = null;
        if (list == null) {
            return null;
        }
        Iterator<K6.a> it = list.iterator();
        while (it.hasNext()) {
            Shader shaderA = it.next().a(getBounds());
            if (shaderA != null) {
                composeShader = composeShader == null ? shaderA : new ComposeShader(shaderA, composeShader, PorterDuff.Mode.SRC_OVER);
            }
        }
        return composeShader;
    }

    private static void m(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, PointF pointF) {
        double d18 = (d10 + d12) / 2.0d;
        double d19 = (d11 + d13) / 2.0d;
        double d20 = d14 - d18;
        double d21 = d15 - d19;
        double dAbs = Math.abs(d12 - d10) / 2.0d;
        double dAbs2 = Math.abs(d13 - d11) / 2.0d;
        double d22 = ((d17 - d19) - d21) / ((d16 - d18) - d20);
        double d23 = d21 - (d20 * d22);
        double d24 = dAbs2 * dAbs2;
        double d25 = dAbs * dAbs;
        double d26 = d24 + (d25 * d22 * d22);
        double d27 = dAbs * 2.0d * dAbs * d23 * d22;
        double d28 = (-(d25 * ((d23 * d23) - d24))) / d26;
        double d29 = d26 * 2.0d;
        double dSqrt = ((-d27) / d29) - Math.sqrt(d28 + Math.pow(d27 / d29, 2.0d));
        double d30 = (d22 * dSqrt) + d23;
        double d31 = dSqrt + d18;
        double d32 = d30 + d19;
        if (Double.isNaN(d31) || Double.isNaN(d32)) {
            return;
        }
        pointF.x = (float) d31;
        pointF.y = (float) d32;
    }

    private static PathEffect r(K6.f fVar, float f10) {
        int i10 = a.f3854a[fVar.ordinal()];
        if (i10 == 2) {
            float f11 = f10 * 3.0f;
            return new DashPathEffect(new float[]{f11, f11, f11, f11}, 0.0f);
        }
        if (i10 != 3) {
            return null;
        }
        return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
    }

    private boolean t(int i10) {
        B0 b10 = this.f3829b;
        float fA = b10 != null ? b10.a(i10) : Float.NaN;
        B0 b11 = this.f3830c;
        return (Float.isNaN(fA) || Float.isNaN(b11 != null ? b11.a(i10) : Float.NaN)) ? false : true;
    }

    private static int u(int i10, int i11) {
        if (i11 == 255) {
            return i10;
        }
        if (i11 == 0) {
            return i10 & 16777215;
        }
        return (i10 & 16777215) | ((((i10 >>> 24) * (i11 + (i11 >> 7))) >> 8) << 24);
    }

    private void w(int i10, float f10) {
        if (this.f3830c == null) {
            this.f3830c = new B0(255.0f);
        }
        if (K.a(this.f3830c.b(i10), f10)) {
            return;
        }
        this.f3830c.c(i10, f10);
        invalidateSelf();
    }

    private void y(int i10, float f10) {
        if (this.f3829b == null) {
            this.f3829b = new B0(0.0f);
        }
        if (K.a(this.f3829b.b(i10), f10)) {
            return;
        }
        this.f3829b.c(i10, f10);
        invalidateSelf();
    }

    public void A(K6.f fVar) {
        if (this.f3831d != fVar) {
            this.f3831d = fVar;
            this.f3847t = true;
            invalidateSelf();
        }
    }

    public void B(int i10, float f10) {
        if (this.f3828a == null) {
            this.f3828a = new B0();
        }
        if (K.a(this.f3828a.b(i10), f10)) {
            return;
        }
        this.f3828a.c(i10, f10);
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) {
            this.f3847t = true;
        }
        invalidateSelf();
    }

    public void C(int i10) {
        this.f3849v = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        E();
        if (s()) {
            d(canvas);
        } else {
            c(canvas);
        }
    }

    public int g(int i10) {
        B0 b10 = this.f3829b;
        float fA = b10 != null ? b10.a(i10) : 0.0f;
        B0 b11 = this.f3830c;
        return a(b11 != null ? b11.a(i10) : 255.0f, fA);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3851x;
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"WrongConstant"})
    public int getLayoutDirection() {
        int i10 = this.f3827C;
        return i10 == -1 ? super.getLayoutDirection() : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int iAlpha = (Color.alpha(this.f3849v) * this.f3851x) >> 8;
        if (iAlpha != 0) {
            return iAlpha != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (!s()) {
            outline.setRect(getBounds());
        } else {
            D();
            outline.setConvexPath((Path) p340w0.f.g(this.f3835h));
        }
    }

    public BorderRadiusStyle h() {
        return this.f3853z;
    }

    public Float i(int i10) {
        B0 b10 = this.f3828a;
        if (b10 == null) {
            return null;
        }
        float fB = b10.b(i10);
        if (Float.isNaN(fB)) {
            return null;
        }
        return Float.valueOf(fB);
    }

    public float j(float f10, int i10) {
        Float fI = i(i10);
        return fI == null ? f10 : fI.floatValue();
    }

    public int k() {
        return this.f3849v;
    }

    public RectF l() {
        float fJ = j(0.0f, 8);
        float fJ2 = j(fJ, 1);
        float fJ3 = j(fJ, 3);
        float fJ4 = j(fJ, 0);
        float fJ5 = j(fJ, 2);
        if (this.f3828a != null) {
            boolean z10 = getLayoutDirection() == 1;
            float fB = this.f3828a.b(4);
            float fB2 = this.f3828a.b(5);
            if (com.facebook.react.modules.i18nmanager.a.f().d(this.f3826B)) {
                if (!Float.isNaN(fB)) {
                    fJ4 = fB;
                }
                if (!Float.isNaN(fB2)) {
                    fJ5 = fB2;
                }
                float f10 = z10 ? fJ5 : fJ4;
                if (z10) {
                    fJ5 = fJ4;
                }
                fJ4 = f10;
            } else {
                float f11 = z10 ? fB2 : fB;
                if (!z10) {
                    fB = fB2;
                }
                if (!Float.isNaN(f11)) {
                    fJ4 = f11;
                }
                if (!Float.isNaN(fB)) {
                    fJ5 = fB;
                }
            }
        }
        return new RectF(fJ4, fJ2, fJ5, fJ3);
    }

    public float n() {
        B0 b10 = this.f3828a;
        if (b10 == null || Float.isNaN(b10.b(8))) {
            return 0.0f;
        }
        return this.f3828a.b(8);
    }

    public float o(float f10, float f11) {
        return Math.max(f10 - f11, 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3847t = true;
    }

    public Path p() {
        if (!s()) {
            return null;
        }
        D();
        return new Path((Path) p340w0.f.g(this.f3832e));
    }

    public RectF q() {
        RectF rectFL = l();
        return rectFL == null ? new RectF(0.0f, 0.0f, getBounds().width(), getBounds().height()) : new RectF(rectFL.left, rectFL.top, getBounds().width() - rectFL.right, getBounds().height() - rectFL.bottom);
    }

    public boolean s() {
        return this.f3853z.c();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f3851x) {
            this.f3851x = i10;
            invalidateSelf();
        }
    }

    public void v(List<K6.a> list) {
        this.f3850w = list;
        invalidateSelf();
    }

    public void x(int i10, Integer num) {
        float fIntValue = num == null ? Float.NaN : num.intValue() & 16777215;
        float fIntValue2 = num != null ? num.intValue() >>> 24 : Float.NaN;
        y(i10, fIntValue);
        w(i10, fIntValue2);
        this.f3847t = true;
    }

    public void z(K6.d dVar, LengthPercentage lengthPercentage) {
        if (Objects.equals(lengthPercentage, this.f3853z.b(dVar))) {
            return;
        }
        this.f3853z.e(dVar, lengthPercentage);
        this.f3847t = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
