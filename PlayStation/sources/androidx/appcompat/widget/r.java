package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: AppCompatImageView.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends ImageView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1350e f14913q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C1362q f14914u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14915v;

    public r(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            c1350e.b();
        }
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            return c1350e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            return c1350e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            return c1362q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            return c1362q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f14914u.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            c1350e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            c1350e.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1362q c1362q = this.f14914u;
        if (c1362q != null && drawable != null && !this.f14915v) {
            c1362q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C1362q c1362q2 = this.f14914u;
        if (c1362q2 != null) {
            c1362q2.c();
            if (this.f14915v) {
                return;
            }
            this.f14914u.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f14915v = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.i(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            c1350e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1350e c1350e = this.f14913q;
        if (c1350e != null) {
            c1350e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1362q c1362q = this.f14914u;
        if (c1362q != null) {
            c1362q.k(mode);
        }
    }

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        this.f14915v = false;
        c0.a(this, getContext());
        C1350e c1350e = new C1350e(this);
        this.f14913q = c1350e;
        c1350e.e(attributeSet, i10);
        C1362q c1362q = new C1362q(this);
        this.f14914u = c1362q;
        c1362q.g(attributeSet, i10);
    }
}
