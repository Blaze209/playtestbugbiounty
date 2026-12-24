package p180l5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: AnimationBackend.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends d {

    /* JADX INFO: renamed from: l5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimationBackend.java */
    public interface InterfaceC0444a {
    }

    int c();

    void clear();

    void d(Rect rect);

    int e();

    void g(InterfaceC0444a interfaceC0444a);

    void h(ColorFilter colorFilter);

    void l(int i10);

    boolean n(Drawable drawable, Canvas canvas, int i10);
}
