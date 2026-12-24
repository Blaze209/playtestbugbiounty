package J8;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final String f4314Q = "g";

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Paint f4315R;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Path f4316A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final RectF f4317B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RectF f4318C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Region f4319D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Region f4320E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private k f4321F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Paint f4322G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Paint f4323H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final I8.a f4324I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final l.b f4325J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final l f4326K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private PorterDuffColorFilter f4327L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private PorterDuffColorFilter f4328M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f4329N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final RectF f4330O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f4331P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f4332q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final m.g[] f4333u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final m.g[] f4334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final BitSet f4335w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f4336x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Matrix f4337y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Path f4338z;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements l.b {
        a() {
        }

        @Override // J8.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f4335w.set(i10 + 4, mVar.e());
            g.this.f4334v[i10] = mVar.f(matrix);
        }

        @Override // J8.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f4335w.set(i10, mVar.e());
            g.this.f4333u[i10] = mVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f4340a;

        b(float f10) {
            this.f4340a = f10;
        }

        @Override // J8.k.c
        public J8.c a(J8.c cVar) {
            return cVar instanceof i ? cVar : new J8.b(this.f4340a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f4315R = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float E() {
        if (N()) {
            return this.f4323H.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean L() {
        c cVar = this.f4332q;
        int i10 = cVar.f4358q;
        return i10 != 1 && cVar.f4359r > 0 && (i10 == 2 || V());
    }

    private boolean M() {
        Paint.Style style = this.f4332q.f4363v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean N() {
        Paint.Style style = this.f4332q.f4363v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f4323H.getStrokeWidth() > 0.0f;
    }

    private void P() {
        super.invalidateSelf();
    }

    private void S(Canvas canvas) {
        if (L()) {
            canvas.save();
            U(canvas);
            if (!this.f4331P) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f4330O.width() - getBounds().width());
            int iHeight = (int) (this.f4330O.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f4330O.width()) + (this.f4332q.f4359r * 2) + iWidth, ((int) this.f4330O.height()) + (this.f4332q.f4359r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f4332q.f4359r) - iWidth;
            float f11 = (getBounds().top - this.f4332q.f4359r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int T(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void U(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.f4329N = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f4332q.f4351j != 1.0f) {
            this.f4337y.reset();
            Matrix matrix = this.f4337y;
            float f10 = this.f4332q.f4351j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f4337y);
        }
        path.computeBounds(this.f4330O, true);
    }

    private boolean h0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f4332q.f4345d == null || color2 == (colorForState2 = this.f4332q.f4345d.getColorForState(iArr, (color2 = this.f4322G.getColor())))) {
            z10 = false;
        } else {
            this.f4322G.setColor(colorForState2);
            z10 = true;
        }
        if (this.f4332q.f4346e == null || color == (colorForState = this.f4332q.f4346e.getColorForState(iArr, (color = this.f4323H.getColor())))) {
            return z10;
        }
        this.f4323H.setColor(colorForState);
        return true;
    }

    private void i() {
        k kVarY = C().y(new b(-E()));
        this.f4321F = kVarY;
        this.f4326K.e(kVarY, this.f4332q.f4352k, t(), this.f4316A);
    }

    private boolean i0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f4327L;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f4328M;
        c cVar = this.f4332q;
        this.f4327L = k(cVar.f4348g, cVar.f4349h, this.f4322G, true);
        c cVar2 = this.f4332q;
        this.f4328M = k(cVar2.f4347f, cVar2.f4349h, this.f4323H, false);
        c cVar3 = this.f4332q;
        if (cVar3.f4362u) {
            this.f4324I.d(cVar3.f4348g.getColorForState(getState(), 0));
        }
        return (p340w0.b.a(porterDuffColorFilter, this.f4327L) && p340w0.b.a(porterDuffColorFilter2, this.f4328M)) ? false : true;
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f4329N = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private void j0() {
        float fK = K();
        this.f4332q.f4359r = (int) Math.ceil(0.75f * fK);
        this.f4332q.f4360s = (int) Math.ceil(fK * 0.25f);
        i0();
        P();
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    public static g m(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(p393z8.a.c(context, p243p8.b.f42525s, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.O(context);
        gVar.Z(colorStateList);
        gVar.Y(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f4335w.cardinality() > 0) {
            Log.w(f4314Q, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f4332q.f4360s != 0) {
            canvas.drawPath(this.f4338z, this.f4324I.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f4333u[i10].a(this.f4324I, this.f4332q.f4359r, canvas);
            this.f4334v[i10].a(this.f4324I, this.f4332q.f4359r, canvas);
        }
        if (this.f4331P) {
            int iZ = z();
            int iA = A();
            canvas.translate(-iZ, -iA);
            canvas.drawPath(this.f4338z, f4315R);
            canvas.translate(iZ, iA);
        }
    }

    private void o(Canvas canvas) {
        p(canvas, this.f4322G, this.f4338z, this.f4332q.f4342a, s());
    }

    private void p(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f4332q.f4352k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private RectF t() {
        this.f4318C.set(s());
        float fE = E();
        this.f4318C.inset(fE, fE);
        return this.f4318C;
    }

    public int A() {
        c cVar = this.f4332q;
        return (int) (((double) cVar.f4360s) * Math.cos(Math.toRadians(cVar.f4361t)));
    }

    public int B() {
        return this.f4332q.f4359r;
    }

    public k C() {
        return this.f4332q.f4342a;
    }

    public ColorStateList D() {
        return this.f4332q.f4346e;
    }

    public float F() {
        return this.f4332q.f4353l;
    }

    public ColorStateList G() {
        return this.f4332q.f4348g;
    }

    public float H() {
        return this.f4332q.f4342a.r().a(s());
    }

    public float I() {
        return this.f4332q.f4342a.t().a(s());
    }

    public float J() {
        return this.f4332q.f4357p;
    }

    public float K() {
        return u() + J();
    }

    public void O(Context context) {
        this.f4332q.f4343b = new B8.a(context);
        j0();
    }

    public boolean Q() {
        B8.a aVar = this.f4332q.f4343b;
        return aVar != null && aVar.d();
    }

    public boolean R() {
        return this.f4332q.f4342a.u(s());
    }

    public boolean V() {
        return (R() || this.f4338z.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void W(float f10) {
        setShapeAppearanceModel(this.f4332q.f4342a.w(f10));
    }

    public void X(J8.c cVar) {
        setShapeAppearanceModel(this.f4332q.f4342a.x(cVar));
    }

    public void Y(float f10) {
        c cVar = this.f4332q;
        if (cVar.f4356o != f10) {
            cVar.f4356o = f10;
            j0();
        }
    }

    public void Z(ColorStateList colorStateList) {
        c cVar = this.f4332q;
        if (cVar.f4345d != colorStateList) {
            cVar.f4345d = colorStateList;
            onStateChange(getState());
        }
    }

    public void a0(float f10) {
        c cVar = this.f4332q;
        if (cVar.f4352k != f10) {
            cVar.f4352k = f10;
            this.f4336x = true;
            invalidateSelf();
        }
    }

    public void b0(int i10, int i11, int i12, int i13) {
        c cVar = this.f4332q;
        if (cVar.f4350i == null) {
            cVar.f4350i = new Rect();
        }
        this.f4332q.f4350i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void c0(float f10) {
        c cVar = this.f4332q;
        if (cVar.f4355n != f10) {
            cVar.f4355n = f10;
            j0();
        }
    }

    public void d0(float f10, int i10) {
        g0(f10);
        f0(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f4322G.setColorFilter(this.f4327L);
        int alpha = this.f4322G.getAlpha();
        this.f4322G.setAlpha(T(alpha, this.f4332q.f4354m));
        this.f4323H.setColorFilter(this.f4328M);
        this.f4323H.setStrokeWidth(this.f4332q.f4353l);
        int alpha2 = this.f4323H.getAlpha();
        this.f4323H.setAlpha(T(alpha2, this.f4332q.f4354m));
        if (this.f4336x) {
            i();
            g(s(), this.f4338z);
            this.f4336x = false;
        }
        S(canvas);
        if (M()) {
            o(canvas);
        }
        if (N()) {
            r(canvas);
        }
        this.f4322G.setAlpha(alpha);
        this.f4323H.setAlpha(alpha2);
    }

    public void e0(float f10, ColorStateList colorStateList) {
        g0(f10);
        f0(colorStateList);
    }

    public void f0(ColorStateList colorStateList) {
        c cVar = this.f4332q;
        if (cVar.f4346e != colorStateList) {
            cVar.f4346e = colorStateList;
            onStateChange(getState());
        }
    }

    public void g0(float f10) {
        this.f4332q.f4353l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4332q.f4354m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4332q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f4332q.f4358q == 2) {
            return;
        }
        if (R()) {
            outline.setRoundRect(getBounds(), H() * this.f4332q.f4352k);
        } else {
            g(s(), this.f4338z);
            com.google.android.material.drawable.d.j(outline, this.f4338z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f4332q.f4350i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f4319D.set(getBounds());
        g(s(), this.f4338z);
        this.f4320E.setPath(this.f4338z, this.f4319D);
        this.f4319D.op(this.f4320E, Region.Op.DIFFERENCE);
        return this.f4319D;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f4326K;
        c cVar = this.f4332q;
        lVar.d(cVar.f4342a, cVar.f4352k, rectF, this.f4325J, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f4336x = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f4332q.f4348g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f4332q.f4347f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f4332q.f4346e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f4332q.f4345d) != null && colorStateList4.isStateful())));
    }

    protected int l(int i10) {
        float fK = K() + x();
        B8.a aVar = this.f4332q.f4343b;
        return aVar != null ? aVar.c(i10, fK) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f4332q = new c(this.f4332q);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f4336x = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = h0(iArr) || i0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    protected void q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.f4332q.f4342a, rectF);
    }

    protected void r(Canvas canvas) {
        p(canvas, this.f4323H, this.f4316A, this.f4321F, t());
    }

    protected RectF s() {
        this.f4317B.set(getBounds());
        return this.f4317B;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f4332q;
        if (cVar.f4354m != i10) {
            cVar.f4354m = i10;
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4332q.f4344c = colorFilter;
        P();
    }

    @Override // J8.n
    public void setShapeAppearanceModel(k kVar) {
        this.f4332q.f4342a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4332q.f4348g = colorStateList;
        i0();
        P();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f4332q;
        if (cVar.f4349h != mode) {
            cVar.f4349h = mode;
            i0();
            P();
        }
    }

    public float u() {
        return this.f4332q.f4356o;
    }

    public ColorStateList v() {
        return this.f4332q.f4345d;
    }

    public float w() {
        return this.f4332q.f4352k;
    }

    public float x() {
        return this.f4332q.f4355n;
    }

    public int y() {
        return this.f4329N;
    }

    public int z() {
        c cVar = this.f4332q;
        return (int) (((double) cVar.f4360s) * Math.sin(Math.toRadians(cVar.f4361t)));
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    protected g(c cVar) {
        l lVar;
        this.f4333u = new m.g[4];
        this.f4334v = new m.g[4];
        this.f4335w = new BitSet(8);
        this.f4337y = new Matrix();
        this.f4338z = new Path();
        this.f4316A = new Path();
        this.f4317B = new RectF();
        this.f4318C = new RectF();
        this.f4319D = new Region();
        this.f4320E = new Region();
        Paint paint = new Paint(1);
        this.f4322G = paint;
        Paint paint2 = new Paint(1);
        this.f4323H = paint2;
        this.f4324I = new I8.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f4326K = lVar;
        this.f4330O = new RectF();
        this.f4331P = true;
        this.f4332q = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        i0();
        h0(getState());
        this.f4325J = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f4342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        B8.a f4343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorFilter f4344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorStateList f4345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f4346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f4347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f4348g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f4349h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Rect f4350i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f4351j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f4352k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f4353l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f4354m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f4355n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f4356o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f4357p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f4358q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4359r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f4360s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f4361t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f4362u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Paint.Style f4363v;

        public c(k kVar, B8.a aVar) {
            this.f4345d = null;
            this.f4346e = null;
            this.f4347f = null;
            this.f4348g = null;
            this.f4349h = PorterDuff.Mode.SRC_IN;
            this.f4350i = null;
            this.f4351j = 1.0f;
            this.f4352k = 1.0f;
            this.f4354m = 255;
            this.f4355n = 0.0f;
            this.f4356o = 0.0f;
            this.f4357p = 0.0f;
            this.f4358q = 0;
            this.f4359r = 0;
            this.f4360s = 0;
            this.f4361t = 0;
            this.f4362u = false;
            this.f4363v = Paint.Style.FILL_AND_STROKE;
            this.f4342a = kVar;
            this.f4343b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f4336x = true;
            return gVar;
        }

        public c(c cVar) {
            this.f4345d = null;
            this.f4346e = null;
            this.f4347f = null;
            this.f4348g = null;
            this.f4349h = PorterDuff.Mode.SRC_IN;
            this.f4350i = null;
            this.f4351j = 1.0f;
            this.f4352k = 1.0f;
            this.f4354m = 255;
            this.f4355n = 0.0f;
            this.f4356o = 0.0f;
            this.f4357p = 0.0f;
            this.f4358q = 0;
            this.f4359r = 0;
            this.f4360s = 0;
            this.f4361t = 0;
            this.f4362u = false;
            this.f4363v = Paint.Style.FILL_AND_STROKE;
            this.f4342a = cVar.f4342a;
            this.f4343b = cVar.f4343b;
            this.f4353l = cVar.f4353l;
            this.f4344c = cVar.f4344c;
            this.f4345d = cVar.f4345d;
            this.f4346e = cVar.f4346e;
            this.f4349h = cVar.f4349h;
            this.f4348g = cVar.f4348g;
            this.f4354m = cVar.f4354m;
            this.f4351j = cVar.f4351j;
            this.f4360s = cVar.f4360s;
            this.f4358q = cVar.f4358q;
            this.f4362u = cVar.f4362u;
            this.f4352k = cVar.f4352k;
            this.f4355n = cVar.f4355n;
            this.f4356o = cVar.f4356o;
            this.f4357p = cVar.f4357p;
            this.f4359r = cVar.f4359r;
            this.f4361t = cVar.f4361t;
            this.f4347f = cVar.f4347f;
            this.f4363v = cVar.f4363v;
            if (cVar.f4350i != null) {
                this.f4350i = new Rect(cVar.f4350i);
            }
        }
    }
}
