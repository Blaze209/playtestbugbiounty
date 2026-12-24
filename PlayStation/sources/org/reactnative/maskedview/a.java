package org.reactnative.maskedview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.facebook.react.views.view.g;

/* JADX INFO: compiled from: RNCMaskedView.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Bitmap f42154q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f42155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f42156v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PorterDuffXfermode f42157w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f42158x;

    public a(Context context) {
        super(context);
        this.f42154q = null;
        this.f42155u = false;
        this.f42158x = 2;
        this.f42156v = new Paint(1);
        this.f42157w = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    public static Bitmap f(View view) {
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    private void h() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setVisibility(0);
            Bitmap bitmap = this.f42154q;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.f42154q = f(childAt);
            childAt.setVisibility(4);
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f42155u) {
            h();
            this.f42155u = false;
        }
        if (this.f42154q != null) {
            setLayerType(this.f42158x, this.f42156v);
            this.f42156v.setXfermode(this.f42157w);
            canvas.drawBitmap(this.f42154q, 0.0f, 0.0f, this.f42156v);
            this.f42156v.setXfermode(null);
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f42155u = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        View childAt;
        super.onDescendantInvalidated(view, view2);
        if (!this.f42155u && (childAt = getChildAt(0)) != null && childAt.equals(view)) {
            this.f42155u = true;
        }
        invalidate();
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f42155u = true;
        }
    }

    public void setRenderingMode(String str) {
        this.f42158x = str.equals("software") ? 1 : 2;
    }
}
