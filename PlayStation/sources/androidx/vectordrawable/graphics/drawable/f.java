package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends androidx.vectordrawable.graphics.drawable.e {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final PorterDuff.Mode f21060D = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final float[] f21061A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Matrix f21062B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f21063C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private h f21064u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private PorterDuffColorFilter f21065v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorFilter f21066w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f21067x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21068y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable.ConstantState f21069z;

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class b extends AbstractC0262f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f21096b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f21095a = androidx.core.graphics.f.d(string2);
            }
            this.f21097c = k.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.AbstractC0262f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.p(xmlPullParser, "pathData")) {
                TypedArray typedArrayQ = k.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f21033d);
                f(typedArrayQ, xmlPullParser);
                typedArrayQ.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f21117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f21118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f21119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f21120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f21121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f21122g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f21123h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f21124i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f21125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f21126k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f21127l;

        public h(h hVar) {
            this.f21118c = null;
            this.f21119d = f.f21060D;
            if (hVar != null) {
                this.f21116a = hVar.f21116a;
                g gVar = new g(hVar.f21117b);
                this.f21117b = gVar;
                if (hVar.f21117b.f21104e != null) {
                    gVar.f21104e = new Paint(hVar.f21117b.f21104e);
                }
                if (hVar.f21117b.f21103d != null) {
                    this.f21117b.f21103d = new Paint(hVar.f21117b.f21103d);
                }
                this.f21118c = hVar.f21118c;
                this.f21119d = hVar.f21119d;
                this.f21120e = hVar.f21120e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f21121f.getWidth() && i11 == this.f21121f.getHeight();
        }

        public boolean b() {
            return !this.f21126k && this.f21122g == this.f21118c && this.f21123h == this.f21119d && this.f21125j == this.f21120e && this.f21124i == this.f21117b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f21121f == null || !a(i10, i11)) {
                this.f21121f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f21126k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f21121f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f21127l == null) {
                Paint paint = new Paint();
                this.f21127l = paint;
                paint.setFilterBitmap(true);
            }
            this.f21127l.setAlpha(this.f21117b.getRootAlpha());
            this.f21127l.setColorFilter(colorFilter);
            return this.f21127l;
        }

        public boolean f() {
            return this.f21117b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f21117b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f21116a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f21117b.g(iArr);
            this.f21126k |= zG;
            return zG;
        }

        public void i() {
            this.f21122g = this.f21118c;
            this.f21123h = this.f21119d;
            this.f21124i = this.f21117b.getRootAlpha();
            this.f21125j = this.f21120e;
            this.f21126k = false;
        }

        public void j(int i10, int i11) {
            this.f21121f.eraseColor(0);
            this.f21117b.b(new Canvas(this.f21121f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }

        public h() {
            this.f21118c = null;
            this.f21119d = f.f21060D;
            this.f21117b = new g();
        }
    }

    f() {
        this.f21068y = true;
        this.f21061A = new float[9];
        this.f21062B = new Matrix();
        this.f21063C = new Rect();
        this.f21064u = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static f b(Resources resources, int i10, Resources.Theme theme) {
        f fVar = new f();
        fVar.f21059q = androidx.core.content.res.h.f(resources, i10, theme);
        fVar.f21069z = new i(fVar.f21059q.getConstantState());
        return fVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f21064u;
        g gVar = hVar.f21117b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f21107h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f21083b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f21115p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f21116a = cVar.f21098d | hVar.f21116a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f21083b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f21115p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f21116a = bVar.f21098d | hVar.f21116a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f21083b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f21115p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f21116a = dVar2.f21092k | hVar.f21116a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean e() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    private static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f21064u;
        g gVar = hVar.f21117b;
        hVar.f21119d = f(k.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListG = k.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListG != null) {
            hVar.f21118c = colorStateListG;
        }
        hVar.f21120e = k.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f21120e);
        gVar.f21110k = k.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f21110k);
        float fJ = k.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f21111l);
        gVar.f21111l = fJ;
        if (gVar.f21110k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fJ <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f21108i = typedArray.getDimension(3, gVar.f21108i);
        float dimension = typedArray.getDimension(2, gVar.f21109j);
        gVar.f21109j = dimension;
        if (gVar.f21108i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f21113n = string;
            gVar.f21115p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f21064u.f21117b.f21115p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f21059q;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f21063C);
        if (this.f21063C.width() <= 0 || this.f21063C.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f21066w;
        if (colorFilter == null) {
            colorFilter = this.f21065v;
        }
        canvas.getMatrix(this.f21062B);
        this.f21062B.getValues(this.f21061A);
        float fAbs = Math.abs(this.f21061A[0]);
        float fAbs2 = Math.abs(this.f21061A[4]);
        float fAbs3 = Math.abs(this.f21061A[1]);
        float fAbs4 = Math.abs(this.f21061A[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f21063C.width() * fAbs);
        int iHeight = (int) (this.f21063C.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f21063C;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f21063C.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f21063C.offsetTo(0, 0);
        this.f21064u.c(iMin, iMin2);
        if (!this.f21068y) {
            this.f21064u.j(iMin, iMin2);
        } else if (!this.f21064u.b()) {
            this.f21064u.j(iMin, iMin2);
            this.f21064u.i();
        }
        this.f21064u.d(canvas, colorFilter, this.f21063C);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z10) {
        this.f21068y = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f21059q;
        return drawable != null ? androidx.core.graphics.drawable.a.d(drawable) : this.f21064u.f21117b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f21059q;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f21064u.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f21059q;
        return drawable != null ? androidx.core.graphics.drawable.a.e(drawable) : this.f21066w;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f21059q != null) {
            return new i(this.f21059q.getConstantState());
        }
        this.f21064u.f21116a = getChangingConfigurations();
        return this.f21064u;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f21059q;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f21064u.f21117b.f21109j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f21059q;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f21064u.f21117b.f21108i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f21059q;
        return drawable != null ? androidx.core.graphics.drawable.a.h(drawable) : this.f21064u.f21120e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((hVar = this.f21064u) != null && (hVar.g() || ((colorStateList = this.f21064u.f21118c) != null && colorStateList.isStateful())));
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f21067x && super.mutate() == this) {
            this.f21064u = new h(this.f21064u);
            this.f21067x = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f21064u;
        ColorStateList colorStateList = hVar.f21118c;
        if (colorStateList == null || (mode = hVar.f21119d) == null) {
            z10 = false;
        } else {
            this.f21065v = i(this.f21065v, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f21064u.f21117b.getRootAlpha() != i10) {
            this.f21064u.f21117b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z10);
        } else {
            this.f21064u.f21120e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f21064u;
        if (hVar.f21118c != colorStateList) {
            hVar.f21118c = colorStateList;
            this.f21065v = i(this.f21065v, colorStateList, hVar.f21119d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.f21064u;
        if (hVar.f21119d != mode) {
            hVar.f21119d = mode;
            this.f21065v = i(this.f21065v, hVar.f21118c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f21059q;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f21128a;

        public i(Drawable.ConstantState constantState) {
            this.f21128a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f21128a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f21128a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f21059q = (VectorDrawable) this.f21128a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f21059q = (VectorDrawable) this.f21128a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f21059q = (VectorDrawable) this.f21128a.newDrawable(resources, theme);
            return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f21066w = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class AbstractC0262f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected androidx.core.graphics.f.b[] f21095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f21096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21098d;

        public AbstractC0262f() {
            super();
            this.f21095a = null;
            this.f21097c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            androidx.core.graphics.f.b[] bVarArr = this.f21095a;
            if (bVarArr != null) {
                androidx.core.graphics.f.b.h(bVarArr, path);
            }
        }

        public androidx.core.graphics.f.b[] getPathData() {
            return this.f21095a;
        }

        public String getPathName() {
            return this.f21096b;
        }

        public void setPathData(androidx.core.graphics.f.b[] bVarArr) {
            if (androidx.core.graphics.f.b(this.f21095a, bVarArr)) {
                androidx.core.graphics.f.k(this.f21095a, bVarArr);
            } else {
                this.f21095a = androidx.core.graphics.f.f(bVarArr);
            }
        }

        public AbstractC0262f(AbstractC0262f abstractC0262f) {
            super();
            this.f21095a = null;
            this.f21097c = 0;
            this.f21096b = abstractC0262f.f21096b;
            this.f21098d = abstractC0262f.f21098d;
            this.f21095a = androidx.core.graphics.f.f(abstractC0262f.f21095a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f21059q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f21064u;
        hVar.f21117b = new g();
        TypedArray typedArrayQ = k.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f21030a);
        h(typedArrayQ, xmlPullParser, theme);
        typedArrayQ.recycle();
        hVar.f21116a = getChangingConfigurations();
        hVar.f21126k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f21065v = i(this.f21065v, hVar.f21118c, hVar.f21119d);
    }

    f(h hVar) {
        this.f21068y = true;
        this.f21061A = new float[9];
        this.f21062B = new Matrix();
        this.f21063C = new Rect();
        this.f21064u = hVar;
        this.f21065v = i(this.f21065v, hVar.f21118c, hVar.f21119d);
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class c extends AbstractC0262f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f21070e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.core.content.res.d f21071f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f21072g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.core.content.res.d f21073h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f21074i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f21075j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f21076k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f21077l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f21078m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f21079n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f21080o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f21081p;

        c() {
            this.f21072g = 0.0f;
            this.f21074i = 1.0f;
            this.f21075j = 1.0f;
            this.f21076k = 0.0f;
            this.f21077l = 1.0f;
            this.f21078m = 0.0f;
            this.f21079n = Paint.Cap.BUTT;
            this.f21080o = Paint.Join.MITER;
            this.f21081p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f21070e = null;
            if (k.p(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f21096b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f21095a = androidx.core.graphics.f.d(string2);
                }
                this.f21073h = k.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f21075j = k.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f21075j);
                this.f21079n = e(k.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f21079n);
                this.f21080o = f(k.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f21080o);
                this.f21081p = k.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f21081p);
                this.f21071f = k.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f21074i = k.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f21074i);
                this.f21072g = k.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f21072g);
                this.f21077l = k.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f21077l);
                this.f21078m = k.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f21078m);
                this.f21076k = k.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f21076k);
                this.f21097c = k.k(typedArray, xmlPullParser, "fillType", 13, this.f21097c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            return this.f21073h.i() || this.f21071f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            return this.f21071f.j(iArr) | this.f21073h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayQ = k.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f21032c);
            h(typedArrayQ, xmlPullParser, theme);
            typedArrayQ.recycle();
        }

        float getFillAlpha() {
            return this.f21075j;
        }

        int getFillColor() {
            return this.f21073h.e();
        }

        float getStrokeAlpha() {
            return this.f21074i;
        }

        int getStrokeColor() {
            return this.f21071f.e();
        }

        float getStrokeWidth() {
            return this.f21072g;
        }

        float getTrimPathEnd() {
            return this.f21077l;
        }

        float getTrimPathOffset() {
            return this.f21078m;
        }

        float getTrimPathStart() {
            return this.f21076k;
        }

        void setFillAlpha(float f10) {
            this.f21075j = f10;
        }

        void setFillColor(int i10) {
            this.f21073h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f21074i = f10;
        }

        void setStrokeColor(int i10) {
            this.f21071f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f21072g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f21077l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f21078m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f21076k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f21072g = 0.0f;
            this.f21074i = 1.0f;
            this.f21075j = 1.0f;
            this.f21076k = 0.0f;
            this.f21077l = 1.0f;
            this.f21078m = 0.0f;
            this.f21079n = Paint.Cap.BUTT;
            this.f21080o = Paint.Join.MITER;
            this.f21081p = 4.0f;
            this.f21070e = cVar.f21070e;
            this.f21071f = cVar.f21071f;
            this.f21072g = cVar.f21072g;
            this.f21074i = cVar.f21074i;
            this.f21073h = cVar.f21073h;
            this.f21097c = cVar.f21097c;
            this.f21075j = cVar.f21075j;
            this.f21076k = cVar.f21076k;
            this.f21077l = cVar.f21077l;
            this.f21078m = cVar.f21078m;
            this.f21079n = cVar.f21079n;
            this.f21080o = cVar.f21080o;
            this.f21081p = cVar.f21081p;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f21099q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f21100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f21101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f21102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f21103d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f21104e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f21105f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f21106g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f21107h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f21108i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f21109j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f21110k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f21111l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f21112m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f21113n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f21114o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final p145j0.a<String, Object> f21115p;

        public g() {
            this.f21102c = new Matrix();
            this.f21108i = 0.0f;
            this.f21109j = 0.0f;
            this.f21110k = 0.0f;
            this.f21111l = 0.0f;
            this.f21112m = 255;
            this.f21113n = null;
            this.f21114o = null;
            this.f21115p = new p145j0.a<>();
            this.f21107h = new d();
            this.f21100a = new Path();
            this.f21101b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f21082a.set(matrix);
            dVar.f21082a.preConcat(dVar.f21091j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f21083b.size(); i12++) {
                e eVar = dVar.f21083b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f21082a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof AbstractC0262f) {
                    d(dVar, (AbstractC0262f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, AbstractC0262f abstractC0262f, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f21110k;
            float f11 = i11 / this.f21111l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f21082a;
            this.f21102c.set(matrix);
            this.f21102c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            abstractC0262f.d(this.f21100a);
            Path path = this.f21100a;
            this.f21101b.reset();
            if (abstractC0262f.c()) {
                this.f21101b.setFillType(abstractC0262f.f21097c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f21101b.addPath(path, this.f21102c);
                canvas.clipPath(this.f21101b);
                return;
            }
            c cVar = (c) abstractC0262f;
            float f12 = cVar.f21076k;
            if (f12 != 0.0f || cVar.f21077l != 1.0f) {
                float f13 = cVar.f21078m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f21077l + f13) % 1.0f;
                if (this.f21105f == null) {
                    this.f21105f = new PathMeasure();
                }
                this.f21105f.setPath(this.f21100a, false);
                float length = this.f21105f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f21105f.getSegment(f16, length, path, true);
                    this.f21105f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f21105f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f21101b.addPath(path, this.f21102c);
            if (cVar.f21073h.l()) {
                androidx.core.content.res.d dVar2 = cVar.f21073h;
                if (this.f21104e == null) {
                    Paint paint = new Paint(1);
                    this.f21104e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f21104e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f21102c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f21075j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(f.a(dVar2.e(), cVar.f21075j));
                }
                paint2.setColorFilter(colorFilter);
                this.f21101b.setFillType(cVar.f21097c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f21101b, paint2);
            }
            if (cVar.f21071f.l()) {
                androidx.core.content.res.d dVar3 = cVar.f21071f;
                if (this.f21103d == null) {
                    Paint paint3 = new Paint(1);
                    this.f21103d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f21103d;
                Paint.Join join = cVar.f21080o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f21079n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f21081p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f21102c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f21074i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(f.a(dVar3.e(), cVar.f21074i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f21072g * fMin * fE);
                canvas.drawPath(this.f21101b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f21107h, f21099q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f21114o == null) {
                this.f21114o = Boolean.valueOf(this.f21107h.a());
            }
            return this.f21114o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f21107h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f21112m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f21112m = i10;
        }

        public g(g gVar) {
            this.f21102c = new Matrix();
            this.f21108i = 0.0f;
            this.f21109j = 0.0f;
            this.f21110k = 0.0f;
            this.f21111l = 0.0f;
            this.f21112m = 255;
            this.f21113n = null;
            this.f21114o = null;
            p145j0.a<String, Object> aVar = new p145j0.a<>();
            this.f21115p = aVar;
            this.f21107h = new d(gVar.f21107h, aVar);
            this.f21100a = new Path(gVar.f21100a);
            this.f21101b = new Path(gVar.f21101b);
            this.f21108i = gVar.f21108i;
            this.f21109j = gVar.f21109j;
            this.f21110k = gVar.f21110k;
            this.f21111l = gVar.f21111l;
            this.f21106g = gVar.f21106g;
            this.f21112m = gVar.f21112m;
            this.f21113n = gVar.f21113n;
            String str = gVar.f21113n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f21114o = gVar.f21114o;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f21082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<e> f21083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f21084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f21085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f21086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f21087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f21088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f21089h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f21090i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f21091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f21092k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f21093l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f21094m;

        public d(d dVar, p145j0.a<String, Object> aVar) {
            AbstractC0262f bVar;
            super();
            this.f21082a = new Matrix();
            this.f21083b = new ArrayList<>();
            this.f21084c = 0.0f;
            this.f21085d = 0.0f;
            this.f21086e = 0.0f;
            this.f21087f = 1.0f;
            this.f21088g = 1.0f;
            this.f21089h = 0.0f;
            this.f21090i = 0.0f;
            Matrix matrix = new Matrix();
            this.f21091j = matrix;
            this.f21094m = null;
            this.f21084c = dVar.f21084c;
            this.f21085d = dVar.f21085d;
            this.f21086e = dVar.f21086e;
            this.f21087f = dVar.f21087f;
            this.f21088g = dVar.f21088g;
            this.f21089h = dVar.f21089h;
            this.f21090i = dVar.f21090i;
            this.f21093l = dVar.f21093l;
            String str = dVar.f21094m;
            this.f21094m = str;
            this.f21092k = dVar.f21092k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f21091j);
            ArrayList<e> arrayList = dVar.f21083b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f21083b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f21083b.add(bVar);
                    String str2 = bVar.f21096b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f21091j.reset();
            this.f21091j.postTranslate(-this.f21085d, -this.f21086e);
            this.f21091j.postScale(this.f21087f, this.f21088g);
            this.f21091j.postRotate(this.f21084c, 0.0f, 0.0f);
            this.f21091j.postTranslate(this.f21089h + this.f21085d, this.f21090i + this.f21086e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f21093l = null;
            this.f21084c = k.j(typedArray, xmlPullParser, "rotation", 5, this.f21084c);
            this.f21085d = typedArray.getFloat(1, this.f21085d);
            this.f21086e = typedArray.getFloat(2, this.f21086e);
            this.f21087f = k.j(typedArray, xmlPullParser, "scaleX", 3, this.f21087f);
            this.f21088g = k.j(typedArray, xmlPullParser, "scaleY", 4, this.f21088g);
            this.f21089h = k.j(typedArray, xmlPullParser, "translateX", 6, this.f21089h);
            this.f21090i = k.j(typedArray, xmlPullParser, "translateY", 7, this.f21090i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f21094m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f21083b.size(); i10++) {
                if (this.f21083b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f21083b.size(); i10++) {
                zB |= this.f21083b.get(i10).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayQ = k.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f21031b);
            e(typedArrayQ, xmlPullParser);
            typedArrayQ.recycle();
        }

        public String getGroupName() {
            return this.f21094m;
        }

        public Matrix getLocalMatrix() {
            return this.f21091j;
        }

        public float getPivotX() {
            return this.f21085d;
        }

        public float getPivotY() {
            return this.f21086e;
        }

        public float getRotation() {
            return this.f21084c;
        }

        public float getScaleX() {
            return this.f21087f;
        }

        public float getScaleY() {
            return this.f21088g;
        }

        public float getTranslateX() {
            return this.f21089h;
        }

        public float getTranslateY() {
            return this.f21090i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f21085d) {
                this.f21085d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f21086e) {
                this.f21086e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f21084c) {
                this.f21084c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f21087f) {
                this.f21087f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f21088g) {
                this.f21088g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f21089h) {
                this.f21089h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f21090i) {
                this.f21090i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f21082a = new Matrix();
            this.f21083b = new ArrayList<>();
            this.f21084c = 0.0f;
            this.f21085d = 0.0f;
            this.f21086e = 0.0f;
            this.f21087f = 1.0f;
            this.f21088g = 1.0f;
            this.f21089h = 0.0f;
            this.f21090i = 0.0f;
            this.f21091j = new Matrix();
            this.f21094m = null;
        }
    }
}
