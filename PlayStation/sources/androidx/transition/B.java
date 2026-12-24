package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ViewUtilsApi19.java */
/* JADX INFO: loaded from: classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f20864a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f20865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f20866c;

    /* JADX INFO: compiled from: ViewUtilsApi19.java */
    static class a {
        static float a(View view) {
            return view.getTransitionAlpha();
        }

        static void b(View view, float f10) {
            view.setTransitionAlpha(f10);
        }
    }

    B() {
    }

    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (f20864a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f20864a = false;
            }
        }
        return view.getAlpha();
    }

    @SuppressLint({"BanUncheckedReflection"})
    public void d(View view, int i10, int i11, int i12, int i13) {
        throw null;
    }

    @SuppressLint({"NewApi"})
    public void e(View view, float f10) {
        if (f20864a) {
            try {
                a.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f20864a = false;
            }
        }
        view.setAlpha(f10);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public void f(View view, int i10) {
        if (!f20866c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f20865b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f20866c = true;
        }
        Field field = f20865b;
        if (field != null) {
            try {
                f20865b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void g(View view, Matrix matrix) {
        throw null;
    }

    public void h(View view, Matrix matrix) {
        throw null;
    }

    public void a(View view) {
    }

    public void c(View view) {
    }
}
