package J6;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: PositionAndSizeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends Animation implements j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f4283A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f4284B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f4285q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f4286u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f4287v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f4288w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f4289x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4290y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4291z;

    public m(View view, int i10, int i11, int i12, int i13) {
        this.f4285q = view;
        d(i10, i11, i12, i13);
    }

    private void d(int i10, int i11, int i12, int i13) {
        this.f4286u = this.f4285q.getX() - this.f4285q.getTranslationX();
        this.f4287v = this.f4285q.getY() - this.f4285q.getTranslationY();
        this.f4290y = this.f4285q.getWidth();
        int height = this.f4285q.getHeight();
        this.f4291z = height;
        this.f4288w = i10 - this.f4286u;
        this.f4289x = i11 - this.f4287v;
        this.f4283A = i12 - this.f4290y;
        this.f4284B = i13 - height;
    }

    @Override // J6.j
    public void a(int i10, int i11, int i12, int i13) {
        d(i10, i11, i12, i13);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        float f11 = this.f4286u + (this.f4288w * f10);
        float f12 = this.f4287v + (this.f4289x * f10);
        this.f4285q.layout(Math.round(f11), Math.round(f12), Math.round(f11 + this.f4290y + (this.f4283A * f10)), Math.round(f12 + this.f4291z + (this.f4284B * f10)));
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
