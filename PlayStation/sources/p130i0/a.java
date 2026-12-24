package p130i0;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: CardView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f36779y = {R.attr.colorBackground};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final d f36780z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f36781q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f36782u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f36783v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f36784w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final Rect f36785x;

    static {
        b bVar = new b();
        f36780z = bVar;
        bVar.j();
    }

    public ColorStateList getCardBackgroundColor() {
        return f36780z.a(null);
    }

    public float getCardElevation() {
        return f36780z.h(null);
    }

    public int getContentPaddingBottom() {
        return this.f36785x.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f36785x.left;
    }

    public int getContentPaddingRight() {
        return this.f36785x.right;
    }

    public int getContentPaddingTop() {
        return this.f36785x.top;
    }

    public float getMaxCardElevation() {
        return f36780z.c(null);
    }

    public boolean getPreventCornerOverlap() {
        return this.f36782u;
    }

    public float getRadius() {
        return f36780z.m(null);
    }

    public boolean getUseCompatPadding() {
        return this.f36781q;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        d dVar = f36780z;
        if (dVar instanceof b) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(dVar.f(null)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(dVar.e(null)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f36780z.l(null, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        f36780z.g(null, f10);
    }

    public void setMaxCardElevation(float f10) {
        f36780z.d(null, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f36784w = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f36783v = i10;
        super.setMinimumWidth(i10);
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f36782u) {
            this.f36782u = z10;
            f36780z.i(null);
        }
    }

    public void setRadius(float f10) {
        f36780z.b(null, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f36781q != z10) {
            this.f36781q = z10;
            f36780z.k(null);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f36780z.l(null, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
