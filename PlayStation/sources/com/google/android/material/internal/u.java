package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import androidx.core.view.M;
import androidx.core.view.i1;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements M {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ c f27905q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f27906u;

        a(c cVar, d dVar) {
            this.f27905q = cVar;
            this.f27906u = dVar;
        }

        @Override // androidx.core.view.M
        public H0 a(View view, H0 h10) {
            return this.f27905q.a(view, h10, new d(this.f27906u));
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface c {
        H0 a(View view, H0 h10, d dVar);
    }

    public static void b(View view, c cVar) {
        C1382f0.B0(view, new a(cVar, new d(C1382f0.E(view), view.getPaddingTop(), C1382f0.D(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer d(View view) {
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(view.getBackground());
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager e(View view) {
        return (InputMethodManager) androidx.core.content.b.j(view.getContext(), InputMethodManager.class);
    }

    public static float f(View view) {
        float fU = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fU += C1382f0.u((View) parent);
        }
        return fU;
    }

    public static boolean g(View view) {
        return C1382f0.z(view) == 1;
    }

    public static PorterDuff.Mode i(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(View view) {
        if (C1382f0.Q(view)) {
            C1382f0.k0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    public static void k(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.t
            @Override // java.lang.Runnable
            public final void run() {
                u.l(view, z10);
            }
        });
    }

    public static void l(View view, boolean z10) {
        i1 i1VarJ;
        if (!z10 || (i1VarJ = C1382f0.J(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            i1VarJ.f(H0.m.b());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27909c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27910d;

        public d(int i10, int i11, int i12, int i13) {
            this.f27907a = i10;
            this.f27908b = i11;
            this.f27909c = i12;
            this.f27910d = i13;
        }

        public void a(View view) {
            C1382f0.D0(view, this.f27907a, this.f27908b, this.f27909c, this.f27910d);
        }

        public d(d dVar) {
            this.f27907a = dVar.f27907a;
            this.f27908b = dVar.f27908b;
            this.f27909c = dVar.f27909c;
            this.f27910d = dVar.f27910d;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C1382f0.k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
