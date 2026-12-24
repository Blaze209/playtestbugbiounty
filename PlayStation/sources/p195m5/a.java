package p195m5;

import H5.d;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p180l5.c;
import p225o5.b;

/* JADX INFO: compiled from: BitmapAnimationBackend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001/BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010(\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020 2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J7\u0010-\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0017H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020\u0017H\u0016¢\u0006\u0004\b4\u00100J\u000f\u00105\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b6\u00100J'\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u0002072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u001c2\b\b\u0001\u0010;\u001a\u00020\u0017H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\u001c2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u00100J\u000f\u0010G\u001a\u00020\u0017H\u0016¢\u0006\u0004\bG\u00100J\u000f\u0010H\u001a\u00020\u001cH\u0016¢\u0006\u0004\bH\u0010\u001eJ\u000f\u0010I\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010\u001eJ\u0019\u0010L\u001a\u00020\u001c2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010NR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010RR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010SR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010TR\u0019\u0010Y\u001a\u0004\u0018\u00010U8\u0006¢\u0006\f\n\u0004\b@\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010[R\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010^R\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010`R\u0016\u0010b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010aR\u0016\u0010c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010aR\u0014\u0010f\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010eR\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010hR\u0016\u0010j\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010aR\u0018\u0010l\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010k¨\u0006m"}, d2 = {"Lm5/a;", "Ll5/a;", "Ll5/c$b;", "LH5/d;", "platformBitmapFactory", "Lm5/b;", "bitmapFrameCache", "Ll5/d;", "animationInformation", "Lm5/c;", "bitmapFrameRenderer", "", "isNewRenderImplementation", "Lo5/a;", "bitmapFramePreparationStrategy", "Lo5/b;", "bitmapFramePreparer", "Ly5/d;", "roundingOptions", "<init>", "(LH5/d;Lm5/b;Ll5/d;Lm5/c;ZLo5/a;Lo5/b;Ly5/d;)V", "Landroid/graphics/Canvas;", "canvas", "", "frameNumber", "frameType", "q", "(Landroid/graphics/Canvas;II)Z", "Lqc/E;", "s", "()V", "LP4/a;", "Landroid/graphics/Bitmap;", "targetBitmap", "r", "(ILP4/a;)Z", "bitmap", "", "currentBoundsWidth", "currentBoundsHeight", "t", "(ILandroid/graphics/Bitmap;FF)Z", "o", "(ILandroid/graphics/Bitmap;Landroid/graphics/Canvas;)V", "bitmapReference", "p", "(ILP4/a;Landroid/graphics/Canvas;I)Z", "a", "()I", "k", "(I)I", "m", "i", "j", "b", "Landroid/graphics/drawable/Drawable;", "parent", "n", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;I)Z", "alpha", "l", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "h", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Rect;", "bounds", "d", "(Landroid/graphics/Rect;)V", "e", "c", "clear", "f", "Ll5/a$a;", "listener", "g", "(Ll5/a$a;)V", "LH5/d;", "Lm5/b;", "Ll5/d;", "Lm5/c;", "Z", "Lo5/a;", "Lo5/b;", "", "[F", "getCornerRadii", "()[F", "cornerRadii", "Landroid/graphics/Bitmap$Config;", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Rect;", "I", "bitmapWidth", "bitmapHeight", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "matrix", "pathFrameNumber", "Ll5/a$a;", "animationListener", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements p180l5.a, c.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Class<a> f40230s = a.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d platformBitmapFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b bitmapFrameCache;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p180l5.d animationInformation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c bitmapFrameRenderer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isNewRenderImplementation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p225o5.a bitmapFramePreparationStrategy;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b bitmapFramePreparer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float[] cornerRadii;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Paint paint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Rect bounds;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int bitmapWidth;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int bitmapHeight;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Path path;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Matrix matrix;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int pathFrameNumber;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private p180l5.a.InterfaceC0444a animationListener;

    public a(d platformBitmapFactory, b bitmapFrameCache, p180l5.d animationInformation, c bitmapFrameRenderer, boolean z10, p225o5.a aVar, b bVar, p375y5.d dVar) {
        l.g(platformBitmapFactory, "platformBitmapFactory");
        l.g(bitmapFrameCache, "bitmapFrameCache");
        l.g(animationInformation, "animationInformation");
        l.g(bitmapFrameRenderer, "bitmapFrameRenderer");
        this.platformBitmapFactory = platformBitmapFactory;
        this.bitmapFrameCache = bitmapFrameCache;
        this.animationInformation = animationInformation;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.isNewRenderImplementation = z10;
        this.bitmapFramePreparationStrategy = aVar;
        this.bitmapFramePreparer = bVar;
        this.cornerRadii = null;
        this.bitmapConfig = Bitmap.Config.ARGB_8888;
        this.paint = new Paint(6);
        this.path = new Path();
        this.matrix = new Matrix();
        this.pathFrameNumber = -1;
        s();
    }

    private final void o(int frameNumber, Bitmap bitmap, Canvas canvas) {
        Rect rect = this.bounds;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.paint);
        } else if (t(frameNumber, bitmap, rect.width(), rect.height())) {
            canvas.drawPath(this.path, this.paint);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.paint);
        }
    }

    private final boolean p(int frameNumber, P4.a<Bitmap> bitmapReference, Canvas canvas, int frameType) {
        if (bitmapReference == null || !P4.a.L0(bitmapReference)) {
            return false;
        }
        Bitmap bitmapM0 = bitmapReference.m0();
        l.f(bitmapM0, "get(...)");
        o(frameNumber, bitmapM0, canvas);
        if (frameType == 3 || this.isNewRenderImplementation) {
            return true;
        }
        this.bitmapFrameCache.c(frameNumber, bitmapReference, frameType);
        return true;
    }

    private final boolean q(Canvas canvas, int frameNumber, int frameType) throws Throwable {
        P4.a<Bitmap> aVarE;
        boolean zP;
        P4.a<Bitmap> aVar = null;
        try {
            boolean z10 = false;
            int i10 = 1;
            if (this.isNewRenderImplementation) {
                p225o5.a aVar2 = this.bitmapFramePreparationStrategy;
                P4.a<Bitmap> aVarB = aVar2 != null ? aVar2.b(frameNumber, canvas.getWidth(), canvas.getHeight()) : null;
                if (aVarB != null) {
                    try {
                        if (aVarB.B0()) {
                            Bitmap bitmapM0 = aVarB.m0();
                            l.f(bitmapM0, "get(...)");
                            o(frameNumber, bitmapM0, canvas);
                            P4.a.i0(aVarB);
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        aVar = aVarB;
                        P4.a.i0(aVar);
                        throw th;
                    }
                }
                p225o5.a aVar3 = this.bitmapFramePreparationStrategy;
                if (aVar3 != null) {
                    aVar3.a(canvas.getWidth(), canvas.getHeight(), null);
                }
                P4.a.i0(aVarB);
                return false;
            }
            if (frameType == 0) {
                aVarE = this.bitmapFrameCache.e(frameNumber);
                zP = p(frameNumber, aVarE, canvas, 0);
            } else if (frameType == 1) {
                aVarE = this.bitmapFrameCache.b(frameNumber, this.bitmapWidth, this.bitmapHeight);
                if (r(frameNumber, aVarE) && p(frameNumber, aVarE, canvas, 1)) {
                    z10 = true;
                }
                zP = z10;
                i10 = 2;
            } else if (frameType == 2) {
                try {
                    aVarE = this.platformBitmapFactory.b(this.bitmapWidth, this.bitmapHeight, this.bitmapConfig);
                    if (r(frameNumber, aVarE) && p(frameNumber, aVarE, canvas, 2)) {
                        z10 = true;
                    }
                    zP = z10;
                    i10 = 3;
                } catch (RuntimeException e10) {
                    M4.a.G(f40230s, "Failed to create frame bitmap", e10);
                    P4.a.i0(null);
                    return false;
                }
            } else {
                if (frameType != 3) {
                    P4.a.i0(null);
                    return false;
                }
                aVarE = this.bitmapFrameCache.f(frameNumber);
                zP = p(frameNumber, aVarE, canvas, 3);
                i10 = -1;
            }
            P4.a.i0(aVarE);
            return (zP || i10 == -1) ? zP : q(canvas, frameNumber, i10);
        } catch (Throwable th2) {
            th = th2;
            P4.a.i0(aVar);
            throw th;
        }
    }

    private final boolean r(int frameNumber, P4.a<Bitmap> targetBitmap) {
        if (targetBitmap == null || !targetBitmap.B0()) {
            return false;
        }
        c cVar = this.bitmapFrameRenderer;
        Bitmap bitmapM0 = targetBitmap.m0();
        l.f(bitmapM0, "get(...)");
        boolean zA = cVar.a(frameNumber, bitmapM0);
        if (!zA) {
            P4.a.i0(targetBitmap);
        }
        return zA;
    }

    private final void s() {
        int iE = this.bitmapFrameRenderer.e();
        this.bitmapWidth = iE;
        if (iE == -1) {
            Rect rect = this.bounds;
            this.bitmapWidth = rect != null ? rect.width() : -1;
        }
        int iC = this.bitmapFrameRenderer.c();
        this.bitmapHeight = iC;
        if (iC == -1) {
            Rect rect2 = this.bounds;
            this.bitmapHeight = rect2 != null ? rect2.height() : -1;
        }
    }

    private final boolean t(int frameNumber, Bitmap bitmap, float currentBoundsWidth, float currentBoundsHeight) {
        if (this.cornerRadii == null) {
            return false;
        }
        if (frameNumber == this.pathFrameNumber) {
            return true;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.matrix.setRectToRect(new RectF(0.0f, 0.0f, this.bitmapWidth, this.bitmapHeight), new RectF(0.0f, 0.0f, currentBoundsWidth, currentBoundsHeight), Matrix.ScaleToFit.FILL);
        bitmapShader.setLocalMatrix(this.matrix);
        this.paint.setShader(bitmapShader);
        this.path.addRoundRect(new RectF(0.0f, 0.0f, currentBoundsWidth, currentBoundsHeight), this.cornerRadii, Path.Direction.CW);
        this.pathFrameNumber = frameNumber;
        return true;
    }

    @Override // p180l5.d
    public int a() {
        return this.animationInformation.a();
    }

    @Override // p180l5.d
    public int b() {
        return this.animationInformation.b();
    }

    @Override // p180l5.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getBitmapHeight() {
        return this.bitmapHeight;
    }

    @Override // p180l5.a
    public void clear() {
        if (!this.isNewRenderImplementation) {
            this.bitmapFrameCache.clear();
            return;
        }
        p225o5.a aVar = this.bitmapFramePreparationStrategy;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // p180l5.a
    public void d(Rect bounds) {
        this.bounds = bounds;
        this.bitmapFrameRenderer.d(bounds);
        s();
    }

    @Override // p180l5.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getBitmapWidth() {
        return this.bitmapWidth;
    }

    @Override // l5.c.b
    public void f() {
        if (!this.isNewRenderImplementation) {
            clear();
            return;
        }
        p225o5.a aVar = this.bitmapFramePreparationStrategy;
        if (aVar != null) {
            aVar.onStop();
        }
    }

    @Override // p180l5.a
    public void g(p180l5.a.InterfaceC0444a listener) {
        this.animationListener = listener;
    }

    @Override // p180l5.a
    public void h(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    @Override // p180l5.d
    public int i() {
        return this.animationInformation.i();
    }

    @Override // p180l5.d
    public int j() {
        return this.animationInformation.j();
    }

    @Override // p180l5.d
    public int k(int frameNumber) {
        return this.animationInformation.k(frameNumber);
    }

    @Override // p180l5.a
    public void l(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // p180l5.d
    public int m() {
        return this.animationInformation.m();
    }

    @Override // p180l5.a
    public boolean n(Drawable parent, Canvas canvas, int frameNumber) throws Throwable {
        b bVar;
        p225o5.a aVar;
        l.g(parent, "parent");
        l.g(canvas, "canvas");
        boolean zQ = q(canvas, frameNumber, 0);
        if (!this.isNewRenderImplementation && (bVar = this.bitmapFramePreparer) != null && (aVar = this.bitmapFramePreparationStrategy) != null) {
            p225o5.a.C0472a.f(aVar, bVar, this.bitmapFrameCache, this, frameNumber, null, 16, null);
        }
        return zQ;
    }
}
