package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi21.java */
/* JADX INFO: loaded from: classes.dex */
class F extends B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f20867d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f20868e = true;

    /* JADX INFO: compiled from: ViewUtilsApi21.java */
    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    F() {
    }

    @Override // androidx.transition.B
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f20867d) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f20867d = false;
            }
        }
    }

    @Override // androidx.transition.B
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f20868e) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f20868e = false;
            }
        }
    }
}
