package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B f21027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f21028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f21029c;

    /* JADX INFO: compiled from: ViewUtils.java */
    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(y.b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            y.e(view, f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f21027a = new K();
        } else {
            f21027a = new J();
        }
        f21028b = new a(Float.class, "translationAlpha");
        f21029c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f21027a.a(view);
    }

    static float b(View view) {
        return f21027a.b(view);
    }

    static void c(View view) {
        f21027a.c(view);
    }

    static void d(View view, int i10, int i11, int i12, int i13) {
        f21027a.d(view, i10, i11, i12, i13);
    }

    static void e(View view, float f10) {
        f21027a.e(view, f10);
    }

    static void f(View view, int i10) {
        f21027a.f(view, i10);
    }

    static void g(View view, Matrix matrix) {
        f21027a.g(view, matrix);
    }

    static void h(View view, Matrix matrix) {
        f21027a.h(view, matrix);
    }
}
