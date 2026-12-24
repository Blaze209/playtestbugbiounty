package p073e5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p089f5.b;
import p105g5.r;

/* JADX INFO: compiled from: DebugControllerOverlayDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f31993B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f31994C;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f32000I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f32001J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f32002K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f32003L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f32004M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f32005N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private String f32006O;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f32009q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f32010u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f32011v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32012w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32013x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f32014y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private r f32015z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private HashMap<String, String> f31992A = new HashMap<>();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f31995D = 80;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Paint f31996E = new Paint(1);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Matrix f31997F = new Matrix();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Rect f31998G = new Rect();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final RectF f31999H = new RectF();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f32007P = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f32008Q = 0;

    public a() {
        i();
    }

    private void c(Canvas canvas, String str, Object obj) {
        e(canvas, str, String.valueOf(obj), -1);
    }

    private void d(Canvas canvas, String str, String str2) {
        e(canvas, str, str2, -1);
    }

    private void e(Canvas canvas, String str, String str2, int i10) {
        String str3 = str + ": ";
        float fMeasureText = this.f31996E.measureText(str3);
        float fMeasureText2 = this.f31996E.measureText(str2);
        this.f31996E.setColor(1711276032);
        int i11 = this.f32003L;
        int i12 = this.f32004M;
        canvas.drawRect(i11 - 4, i12 + 8, i11 + fMeasureText + fMeasureText2 + 4.0f, i12 + this.f32002K + 8, this.f31996E);
        this.f31996E.setColor(-1);
        canvas.drawText(str3, this.f32003L, this.f32004M, this.f31996E);
        this.f31996E.setColor(i10);
        canvas.drawText(str2, this.f32003L + fMeasureText, this.f32004M, this.f31996E);
        this.f32004M += this.f32002K;
    }

    private static String g(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    private void h(Rect rect, int i10, int i11) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i11, rect.height() / i10)));
        this.f31996E.setTextSize(iMin);
        int i12 = iMin + 8;
        this.f32002K = i12;
        int i13 = this.f31995D;
        if (i13 == 80) {
            this.f32002K = i12 * (-1);
        }
        this.f32000I = rect.left + 10;
        this.f32001J = i13 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // p089f5.b
    public void a(long j10) {
        this.f32005N = j10;
        invalidateSelf();
    }

    public void b(String str, String str2) {
        this.f31992A.put(str, str2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f31996E.setStyle(Paint.Style.STROKE);
        this.f31996E.setStrokeWidth(2.0f);
        this.f31996E.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f31996E);
        Paint paint = this.f31996E;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f31996E.setColor(this.f32008Q);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f31996E);
        this.f31996E.setStyle(style);
        this.f31996E.setStrokeWidth(0.0f);
        this.f31996E.setColor(-1);
        this.f32003L = this.f32000I;
        this.f32004M = this.f32001J;
        String str = this.f32010u;
        if (str != null) {
            d(canvas, "IDs", g("%s, %s", this.f32009q, str));
        } else {
            d(canvas, "ID", this.f32009q);
        }
        d(canvas, "D", g("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        if (bounds.height() > 0) {
            c(canvas, "DAR", Float.valueOf(bounds.width() / bounds.height()));
        }
        e(canvas, "I", g("%dx%d", Integer.valueOf(this.f32011v), Integer.valueOf(this.f32012w)), f(this.f32011v, this.f32012w, this.f32015z));
        int i10 = this.f32012w;
        if (i10 > 0) {
            c(canvas, "IAR", Float.valueOf(this.f32011v / i10));
        }
        d(canvas, "I", g("%d KiB", Integer.valueOf(this.f32013x / 1024)));
        String str2 = this.f32014y;
        if (str2 != null) {
            d(canvas, "i format", str2);
        }
        int i11 = this.f31993B;
        if (i11 > 0) {
            d(canvas, "anim", g("f %d, l %d", Integer.valueOf(i11), Integer.valueOf(this.f31994C)));
        }
        r rVar = this.f32015z;
        if (rVar != null) {
            c(canvas, "scale", rVar);
        }
        long j10 = this.f32005N;
        if (j10 >= 0) {
            d(canvas, "t", g("%d ms", Long.valueOf(j10)));
        }
        String str3 = this.f32006O;
        if (str3 != null) {
            e(canvas, "origin", str3, this.f32007P);
        }
        for (Map.Entry<String, String> entry : this.f31992A.entrySet()) {
            d(canvas, entry.getKey(), entry.getValue());
        }
    }

    int f(int i10, int i11, r rVar) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i10 > 0 && i11 > 0) {
            if (rVar != null) {
                Rect rect = this.f31998G;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.f31997F.reset();
                rVar.a(this.f31997F, this.f31998G, i10, i11, 0.0f, 0.0f);
                RectF rectF = this.f31999H;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i10;
                rectF.bottom = i11;
                this.f31997F.mapRect(rectF);
                int iWidth2 = (int) this.f31999H.width();
                int iHeight2 = (int) this.f31999H.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            }
            float f10 = iWidth;
            float f11 = f10 * 0.1f;
            float f12 = f10 * 0.5f;
            float f13 = iHeight;
            float f14 = 0.1f * f13;
            float f15 = f13 * 0.5f;
            int iAbs = Math.abs(i10 - iWidth);
            int iAbs2 = Math.abs(i11 - iHeight);
            float f16 = iAbs;
            if (f16 < f11 && iAbs2 < f14) {
                return -16711936;
            }
            if (f16 < f12 && iAbs2 < f15) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void i() {
        this.f32011v = -1;
        this.f32012w = -1;
        this.f32013x = -1;
        this.f31992A = new HashMap<>();
        this.f31993B = -1;
        this.f31994C = -1;
        this.f32014y = null;
        j(null);
        this.f32005N = -1L;
        this.f32006O = null;
        this.f32007P = -1;
        invalidateSelf();
    }

    public void j(String str) {
        if (str == null) {
            str = "none";
        }
        this.f32009q = str;
        invalidateSelf();
    }

    public void k(int i10, int i11) {
        this.f32011v = i10;
        this.f32012w = i11;
        invalidateSelf();
    }

    public void l(int i10) {
        this.f32013x = i10;
    }

    public void m(r rVar) {
        this.f32015z = rVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
