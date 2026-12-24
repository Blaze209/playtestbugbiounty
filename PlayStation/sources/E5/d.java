package E5;

import C5.e;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* JADX INFO: compiled from: AnimatedImageCompositor.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C5.a f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f2062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2063d;

    /* JADX INFO: compiled from: AnimatedImageCompositor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2064a;

        static {
            int[] iArr = new int[c.values().length];
            f2064a = iArr;
            try {
                iArr[c.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2064a[c.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2064a[c.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2064a[c.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: AnimatedImageCompositor.java */
    public interface b {
        void a(int i10, Bitmap bitmap);

        P4.a<Bitmap> b(int i10);
    }

    /* JADX INFO: compiled from: AnimatedImageCompositor.java */
    private enum c {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public d(C5.a aVar, boolean z10, b bVar) {
        this.f2060a = aVar;
        this.f2061b = bVar;
        this.f2063d = z10;
        Paint paint = new Paint();
        this.f2062c = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    private void a(Canvas canvas, C5.b bVar) {
        int i10 = bVar.f1278b;
        int i11 = bVar.f1279c;
        canvas.drawRect(i10, i11, i10 + bVar.f1280d, i11 + bVar.f1281e, this.f2062c);
    }

    private c b(int i10) {
        C5.b bVarC = this.f2060a.c(i10);
        C5.b.EnumC0019b enumC0019b = bVarC.f1283g;
        if (enumC0019b == C5.b.EnumC0019b.DISPOSE_DO_NOT) {
            return c.REQUIRED;
        }
        if (enumC0019b == C5.b.EnumC0019b.DISPOSE_TO_BACKGROUND) {
            return c(bVarC) ? c.NOT_REQUIRED : c.REQUIRED;
        }
        return enumC0019b == C5.b.EnumC0019b.DISPOSE_TO_PREVIOUS ? c.SKIP : c.ABORT;
    }

    private boolean c(C5.b bVar) {
        return bVar.f1278b == 0 && bVar.f1279c == 0 && bVar.f1280d == this.f2060a.j() && bVar.f1281e == this.f2060a.h();
    }

    private boolean d(int i10) {
        if (i10 == 0) {
            return true;
        }
        C5.b bVarC = this.f2060a.c(i10);
        C5.b bVarC2 = this.f2060a.c(i10 - 1);
        if (bVarC.f1282f == C5.b.a.NO_BLEND && c(bVarC)) {
            return true;
        }
        return bVarC2.f1283g == C5.b.EnumC0019b.DISPOSE_TO_BACKGROUND && c(bVarC2);
    }

    private void e(Bitmap bitmap) {
        e eVarK = this.f2060a.k();
        if (eVarK == null) {
            return;
        }
        eVarK.c();
    }

    private int f(int i10, Canvas canvas) {
        while (i10 >= 0) {
            int i11 = a.f2064a[b(i10).ordinal()];
            if (i11 == 1) {
                C5.b bVarC = this.f2060a.c(i10);
                P4.a<Bitmap> aVarB = this.f2061b.b(i10);
                if (aVarB != null) {
                    try {
                        canvas.drawBitmap(aVarB.m0(), 0.0f, 0.0f, (Paint) null);
                        if (bVarC.f1283g == C5.b.EnumC0019b.DISPOSE_TO_BACKGROUND) {
                            a(canvas, bVarC);
                        }
                        return i10 + 1;
                    } finally {
                        if (!this.f2063d) {
                            aVarB.close();
                        }
                    }
                }
                if (d(i10)) {
                    return i10;
                }
            } else {
                if (i11 == 2) {
                    return i10 + 1;
                }
                if (i11 == 3) {
                    return i10;
                }
            }
            i10--;
        }
        return 0;
    }

    public void g(int i10, Bitmap bitmap) {
        this.f2060a.i(i10, new Canvas(bitmap));
    }

    public void h(int i10, Bitmap bitmap) {
        if (this.f2063d) {
            g(i10, bitmap);
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        for (int iF = !d(i10) ? f(i10 - 1, canvas) : i10; iF < i10; iF++) {
            C5.b bVarC = this.f2060a.c(iF);
            C5.b.EnumC0019b enumC0019b = bVarC.f1283g;
            if (enumC0019b != C5.b.EnumC0019b.DISPOSE_TO_PREVIOUS) {
                if (bVarC.f1282f == C5.b.a.NO_BLEND) {
                    a(canvas, bVarC);
                }
                this.f2060a.e(iF, canvas);
                this.f2061b.a(iF, bitmap);
                if (enumC0019b == C5.b.EnumC0019b.DISPOSE_TO_BACKGROUND) {
                    a(canvas, bVarC);
                }
            }
        }
        C5.b bVarC2 = this.f2060a.c(i10);
        if (bVarC2.f1282f == C5.b.a.NO_BLEND) {
            a(canvas, bVarC2);
        }
        this.f2060a.e(i10, canvas);
        e(bitmap);
    }
}
