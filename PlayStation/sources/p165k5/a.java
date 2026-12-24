package p165k5;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: AspectRatioMeasure.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatioMeasure.java */
    public static class C0428a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f38100b;
    }

    private static boolean a(int i10) {
        return i10 == 0 || i10 == -2;
    }

    public static void b(C0428a c0428a, float f10, ViewGroup.LayoutParams layoutParams, int i10, int i11) {
        if (f10 <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0428a.f38100b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0428a.f38099a) - i10) / f10) + i11), c0428a.f38100b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0428a.f38099a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0428a.f38100b) - i11) * f10) + i10), c0428a.f38099a), 1073741824);
        }
    }
}
