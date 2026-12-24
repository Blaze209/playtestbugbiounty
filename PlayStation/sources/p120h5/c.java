package p120h5;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import p105g5.C2344g;
import p105g5.G;
import p105g5.H;

/* JADX INFO: compiled from: RootDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends C2344g implements G {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Drawable f35512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private H f35513y;

    public c(Drawable drawable) {
        super(drawable);
        this.f35512x = null;
    }

    @Override // p105g5.G
    public void d(H h10) {
        this.f35513y = h10;
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    @SuppressLint({"WrongCall"})
    public void draw(Canvas canvas) {
        if (isVisible()) {
            H h10 = this.f35513y;
            if (h10 != null) {
                h10.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f35512x;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f35512x.draw(canvas);
            }
        }
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        H h10 = this.f35513y;
        if (h10 != null) {
            h10.c(z10);
        }
        return super.setVisible(z10, z11);
    }

    public void x(Drawable drawable) {
        this.f35512x = drawable;
        invalidateSelf();
    }
}
