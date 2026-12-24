package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi23.java */
/* JADX INFO: loaded from: classes.dex */
class J extends H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f20870g = true;

    /* JADX INFO: compiled from: ViewUtilsApi23.java */
    static class a {
        static void a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    J() {
    }

    @Override // androidx.transition.B
    @SuppressLint({"NewApi"})
    public void f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i10);
        } else if (f20870g) {
            try {
                a.a(view, i10);
            } catch (NoSuchMethodError unused) {
                f20870g = false;
            }
        }
    }
}
