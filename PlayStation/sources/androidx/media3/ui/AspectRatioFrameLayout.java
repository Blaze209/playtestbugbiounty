package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p237p2.m;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f19914q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f19915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19916v;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f19917q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private float f19918u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f19919v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f19920w;

        private c() {
        }

        public void a(float f10, float f11, boolean z10) {
            this.f19917q = f10;
            this.f19918u = f11;
            this.f19919v = z10;
            if (this.f19920w) {
                return;
            }
            this.f19920w = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19920w = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19916v = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, m.f42354a, 0, 0);
            try {
                this.f19916v = typedArrayObtainStyledAttributes.getInt(m.f42355b, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f19914q = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f19916v;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f19915u <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.f19915u / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.f19914q.a(this.f19915u, f14, false);
            return;
        }
        int i12 = this.f19916v;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f19915u;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.f19915u;
                    } else {
                        f11 = this.f19915u;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f19915u;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.f19915u;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f19915u;
            measuredWidth = (int) (f13 * f10);
        }
        this.f19914q.a(this.f19915u, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.f19915u != f10) {
            this.f19915u = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.f19916v != i10) {
            this.f19916v = i10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
    }
}
