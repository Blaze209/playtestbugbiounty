package H8;

import J8.g;
import J8.k;
import J8.n;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: RippleDrawableCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f3520q;

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f3520q = new b(this.f3520q);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f3520q;
        if (bVar.f3522b) {
            bVar.f3521a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3520q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f3520q.f3521a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3520q.f3521a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f3520q.f3521a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zE = H8.b.e(iArr);
        b bVar = this.f3520q;
        if (bVar.f3522b == zE) {
            return zOnStateChange;
        }
        bVar.f3522b = zE;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f3520q.f3521a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3520q.f3521a.setColorFilter(colorFilter);
    }

    @Override // J8.n
    public void setShapeAppearanceModel(k kVar) {
        this.f3520q.f3521a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f3520q.f3521a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3520q.f3521a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3520q.f3521a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    /* JADX INFO: compiled from: RippleDrawableCompat.java */
    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f3521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3522b;

        public b(g gVar) {
            this.f3521a = gVar;
            this.f3522b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f3521a = (g) bVar.f3521a.getConstantState().newDrawable();
            this.f3522b = bVar.f3522b;
        }
    }

    private a(b bVar) {
        this.f3520q = bVar;
    }
}
