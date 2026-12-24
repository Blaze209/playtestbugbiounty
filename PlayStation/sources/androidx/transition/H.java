package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi22.java */
/* JADX INFO: loaded from: classes.dex */
class H extends F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f20869f = true;

    /* JADX INFO: compiled from: ViewUtilsApi22.java */
    static class a {
        static void a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    H() {
    }

    @Override // androidx.transition.B
    @SuppressLint({"NewApi"})
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f20869f) {
            try {
                a.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f20869f = false;
            }
        }
    }
}
