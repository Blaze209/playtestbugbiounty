package p239p4;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p254q4.d;

/* JADX INFO: compiled from: ImageViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<Z> extends k<ImageView, Z> implements d.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Animatable f42437A;

    public f(ImageView imageView) {
        super(imageView);
    }

    private void p(Z z10) {
        if (!(z10 instanceof Animatable)) {
            this.f42437A = null;
            return;
        }
        Animatable animatable = (Animatable) z10;
        this.f42437A = animatable;
        animatable.start();
    }

    private void r(Z z10) {
        q(z10);
        p(z10);
    }

    @Override // q4.d.a
    public void a(Drawable drawable) {
        ((ImageView) this.f42442q).setImageDrawable(drawable);
    }

    @Override // q4.d.a
    public Drawable d() {
        return ((ImageView) this.f42442q).getDrawable();
    }

    @Override // p239p4.a, p239p4.j
    public void g(Drawable drawable) {
        super.g(drawable);
        r(null);
        a(drawable);
    }

    @Override // p239p4.j
    public void h(Z z10, d<? super Z> dVar) {
        if (dVar == null || !dVar.a(z10, this)) {
            r(z10);
        } else {
            p(z10);
        }
    }

    @Override // p239p4.k, p239p4.a, p239p4.j
    public void i(Drawable drawable) {
        super.i(drawable);
        r(null);
        a(drawable);
    }

    @Override // p239p4.k, p239p4.a, p239p4.j
    public void j(Drawable drawable) {
        super.j(drawable);
        Animatable animatable = this.f42437A;
        if (animatable != null) {
            animatable.stop();
        }
        r(null);
        a(drawable);
    }

    @Override // p239p4.a, p194m4.m
    public void onStart() {
        Animatable animatable = this.f42437A;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p239p4.a, p194m4.m
    public void onStop() {
        Animatable animatable = this.f42437A;
        if (animatable != null) {
            animatable.stop();
        }
    }

    protected abstract void q(Z z10);
}
