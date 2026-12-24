package p254q4;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: compiled from: DrawableCrossFadeTransition.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44946b;

    public b(int i10, boolean z10) {
        this.f44945a = i10;
        this.f44946b = z10;
    }

    @Override // p254q4.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableD = aVar.d();
        if (drawableD == null) {
            drawableD = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableD, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f44946b);
        transitionDrawable.startTransition(this.f44945a);
        aVar.a(transitionDrawable);
        return true;
    }
}
