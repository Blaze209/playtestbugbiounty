package J6;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: OpacityAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class l extends Animation {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f4278q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f4279u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f4280v;

    public l(View view, float f10, float f11) {
        this.f4278q = view;
        this.f4279u = f10;
        this.f4280v = f11 - f10;
        setAnimationListener(new a(view));
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        this.f4278q.setAlpha(this.f4279u + (this.f4280v * f10));
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return false;
    }

    /* JADX INFO: compiled from: OpacityAnimation.java */
    static class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4282b = false;

        public a(View view) {
            this.f4281a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.f4282b) {
                this.f4281a.setLayerType(0, null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (this.f4281a.hasOverlappingRendering() && this.f4281a.getLayerType() == 0) {
                this.f4282b = true;
                this.f4281a.setLayerType(2, null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
