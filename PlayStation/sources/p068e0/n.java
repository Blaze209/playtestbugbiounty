package p068e0;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import com.google.common.util.concurrent.q;
import p354x.J0;

/* JADX INFO: compiled from: PreviewViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Size f31757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FrameLayout f31758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f31759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31760d = false;

    /* JADX INFO: compiled from: PreviewViewImplementation.java */
    interface a {
        void a();
    }

    n(FrameLayout frameLayout, f fVar) {
        this.f31758b = frameLayout;
        this.f31759c = fVar;
    }

    Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        return this.f31759c.a(bitmapC, new Size(this.f31758b.getWidth(), this.f31758b.getHeight()), this.f31758b.getLayoutDirection());
    }

    abstract View b();

    abstract Bitmap c();

    abstract void d();

    abstract void e();

    void f() {
        this.f31760d = true;
        h();
    }

    abstract void g(J0 j10, a aVar);

    void h() {
        View viewB = b();
        if (viewB == null || !this.f31760d) {
            return;
        }
        this.f31759c.s(new Size(this.f31758b.getWidth(), this.f31758b.getHeight()), this.f31758b.getLayoutDirection(), viewB);
    }

    abstract q<Void> i();
}
