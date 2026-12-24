package E5;

import C5.e;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* JADX INFO: compiled from: AnimatedDrawableBackendImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements C5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F5.a f2040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f2041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5.c f2042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f2044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f2045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C5.b[] f2047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f2048i = new Rect();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Rect f2049j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f2050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f2051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f2052m;

    public a(F5.a aVar, e eVar, Rect rect, boolean z10) {
        this.f2040a = aVar;
        this.f2041b = eVar;
        C5.c cVarD = eVar.d();
        this.f2042c = cVarD;
        int[] iArrU = cVarD.u();
        this.f2044e = iArrU;
        aVar.a(iArrU);
        this.f2046g = aVar.c(iArrU);
        this.f2045f = aVar.b(iArrU);
        this.f2043d = m(cVarD, rect);
        this.f2050k = z10;
        this.f2047h = new C5.b[cVarD.a()];
        for (int i10 = 0; i10 < this.f2042c.a(); i10++) {
            this.f2047h[i10] = this.f2042c.c(i10);
        }
        Paint paint = new Paint();
        this.f2051l = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private synchronized void l() {
        Bitmap bitmap = this.f2052m;
        if (bitmap != null) {
            bitmap.recycle();
            this.f2052m = null;
        }
    }

    private static Rect m(C5.c cVar, Rect rect) {
        return rect == null ? new Rect(0, 0, cVar.getWidth(), cVar.getHeight()) : new Rect(0, 0, Math.min(rect.width(), cVar.getWidth()), Math.min(rect.height(), cVar.getHeight()));
    }

    private void n(Canvas canvas, float f10, float f11, C5.b bVar) {
        if (bVar.f1283g == C5.b.EnumC0019b.DISPOSE_TO_BACKGROUND) {
            int iCeil = (int) Math.ceil(bVar.f1280d * f10);
            int iCeil2 = (int) Math.ceil(bVar.f1281e * f11);
            int iCeil3 = (int) Math.ceil(bVar.f1278b * f10);
            int iCeil4 = (int) Math.ceil(bVar.f1279c * f11);
            canvas.drawRect(new Rect(iCeil3, iCeil4, iCeil + iCeil3, iCeil2 + iCeil4), this.f2051l);
        }
    }

    private synchronized Bitmap o(int i10, int i11) {
        try {
            Bitmap bitmap = this.f2052m;
            if (bitmap != null && (bitmap.getWidth() < i10 || this.f2052m.getHeight() < i11)) {
                l();
            }
            if (this.f2052m == null) {
                this.f2052m = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            }
            this.f2052m.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.f2052m;
    }

    private void p(Canvas canvas, C5.d dVar) {
        int width;
        int height;
        int iB;
        int iC;
        if (this.f2050k) {
            float fMax = Math.max(dVar.getWidth() / Math.min(dVar.getWidth(), canvas.getWidth()), dVar.getHeight() / Math.min(dVar.getHeight(), canvas.getHeight()));
            width = (int) (dVar.getWidth() / fMax);
            height = (int) (dVar.getHeight() / fMax);
            iB = (int) (dVar.b() / fMax);
            iC = (int) (dVar.c() / fMax);
        } else {
            width = dVar.getWidth();
            height = dVar.getHeight();
            iB = dVar.b();
            iC = dVar.c();
        }
        synchronized (this) {
            Bitmap bitmapO = o(width, height);
            this.f2052m = bitmapO;
            dVar.a(width, height, bitmapO);
            canvas.save();
            canvas.translate(iB, iC);
            canvas.drawBitmap(this.f2052m, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    private void q(Canvas canvas, C5.d dVar) {
        double dWidth = ((double) this.f2043d.width()) / ((double) this.f2042c.getWidth());
        double dHeight = ((double) this.f2043d.height()) / ((double) this.f2042c.getHeight());
        int iRound = (int) Math.round(((double) dVar.getWidth()) * dWidth);
        int iRound2 = (int) Math.round(((double) dVar.getHeight()) * dHeight);
        int iB = (int) (((double) dVar.b()) * dWidth);
        int iC = (int) (((double) dVar.c()) * dHeight);
        synchronized (this) {
            try {
                int iWidth = this.f2043d.width();
                int iHeight = this.f2043d.height();
                o(iWidth, iHeight);
                Bitmap bitmap = this.f2052m;
                if (bitmap != null) {
                    dVar.a(iRound, iRound2, bitmap);
                }
                this.f2048i.set(0, 0, iWidth, iHeight);
                this.f2049j.set(iB, iC, iWidth + iB, iHeight + iC);
                Bitmap bitmap2 = this.f2052m;
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, this.f2048i, this.f2049j, (Paint) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void r(Canvas canvas, C5.d dVar, C5.b bVar, C5.b bVar2) {
        Rect rect = this.f2043d;
        if (rect == null || rect.width() <= 0 || this.f2043d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.f2043d.width();
        if (bVar2 != null) {
            n(canvas, width, width, bVar2);
        }
        int width2 = dVar.getWidth();
        int height = dVar.getHeight();
        Rect rect2 = new Rect(0, 0, width2, height);
        int i10 = (int) (width2 * width);
        int i11 = (int) (height * width);
        int iB = (int) (dVar.b() * width);
        int iC = (int) (dVar.c() * width);
        Rect rect3 = new Rect(iB, iC, i10 + iB, i11 + iC);
        if (bVar.f1282f == C5.b.a.NO_BLEND) {
            canvas.drawRect(rect3, this.f2051l);
        }
        synchronized (this) {
            Bitmap bitmapO = o(width2, height);
            dVar.a(width2, height, bitmapO);
            canvas.drawBitmap(bitmapO, rect2, rect3, (Paint) null);
        }
    }

    private void s(Canvas canvas, C5.d dVar, C5.b bVar, C5.b bVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        int width = this.f2042c.getWidth();
        int height = this.f2042c.getHeight();
        float f14 = width;
        float f15 = height;
        int width2 = dVar.getWidth();
        int height2 = dVar.getHeight();
        int iB = dVar.b();
        int iC = dVar.c();
        if (f14 > canvas.getWidth() || f15 > canvas.getHeight()) {
            int iMin = Math.min(canvas.getWidth(), width);
            int iMin2 = Math.min(canvas.getHeight(), height);
            float f16 = f14 / f15;
            if (iMin > iMin2) {
                f11 = iMin;
                f10 = f11 / f16;
            } else {
                f10 = iMin2;
                f11 = f10 * f16;
            }
            f12 = f11 / f14;
            f13 = f10 / f15;
            width2 = (int) Math.ceil(dVar.getWidth() * f12);
            height2 = (int) Math.ceil(dVar.getHeight() * f13);
            iB = (int) Math.ceil(dVar.b() * f12);
            iC = (int) Math.ceil(dVar.c() * f13);
        } else {
            f12 = 1.0f;
            f13 = 1.0f;
        }
        Rect rect = new Rect(0, 0, width2, height2);
        Rect rect2 = new Rect(iB, iC, iB + width2, iC + height2);
        if (bVar2 != null) {
            n(canvas, f12, f13, bVar2);
        }
        if (bVar.f1282f == C5.b.a.NO_BLEND) {
            canvas.drawRect(rect2, this.f2051l);
        }
        synchronized (this) {
            Bitmap bitmapO = o(width2, height2);
            dVar.a(width2, height2, bitmapO);
            canvas.drawBitmap(bitmapO, rect, rect2, (Paint) null);
        }
    }

    @Override // C5.a
    public int a() {
        return this.f2042c.a();
    }

    @Override // C5.a
    public int b() {
        return this.f2042c.b();
    }

    @Override // C5.a
    public C5.b c(int i10) {
        return this.f2047h[i10];
    }

    @Override // C5.a
    public int d() {
        return this.f2046g;
    }

    @Override // C5.a
    public void e(int i10, Canvas canvas) {
        C5.d dVarS = this.f2042c.s(i10);
        try {
            if (dVarS.getWidth() > 0 && dVarS.getHeight() > 0) {
                if (this.f2042c.t()) {
                    q(canvas, dVarS);
                } else {
                    p(canvas, dVarS);
                }
            }
        } finally {
            dVarS.dispose();
        }
    }

    @Override // C5.a
    public int f(int i10) {
        return this.f2044e[i10];
    }

    @Override // C5.a
    public C5.a g(Rect rect) {
        return m(this.f2042c, rect).equals(this.f2043d) ? this : new a(this.f2040a, this.f2041b, rect, this.f2050k);
    }

    @Override // C5.a
    public int getHeight() {
        return this.f2042c.getHeight();
    }

    @Override // C5.a
    public int getWidth() {
        return this.f2042c.getWidth();
    }

    @Override // C5.a
    public int h() {
        return this.f2043d.height();
    }

    @Override // C5.a
    public void i(int i10, Canvas canvas) {
        C5.d dVarS = this.f2042c.s(i10);
        C5.b bVarC = this.f2042c.c(i10);
        C5.b bVarC2 = i10 == 0 ? null : this.f2042c.c(i10 - 1);
        try {
            if (dVarS.getWidth() > 0 && dVarS.getHeight() > 0) {
                if (this.f2042c.t()) {
                    s(canvas, dVarS, bVarC, bVarC2);
                } else {
                    r(canvas, dVarS, bVarC, bVarC2);
                }
            }
        } finally {
            dVarS.dispose();
        }
    }

    @Override // C5.a
    public int j() {
        return this.f2043d.width();
    }

    @Override // C5.a
    public e k() {
        return this.f2041b;
    }
}
