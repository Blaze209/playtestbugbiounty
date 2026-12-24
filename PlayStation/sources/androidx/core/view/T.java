package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16360a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16361a;

        a(View view) {
            this.f16361a = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        @Override // androidx.core.view.T.c
        void a() {
            View view = this.f16361a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f16361a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.T.c
        void b() {
            final View viewFindViewById = this.f16361a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f16361a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.S
                @Override // java.lang.Runnable
                public final void run() {
                    T.a.d(viewFindViewById);
                }
            });
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class c {
        c() {
        }

        void a() {
            throw null;
        }

        void b() {
            throw null;
        }
    }

    public T(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16360a = new b(view);
        } else {
            this.f16360a = new a(view);
        }
    }

    public void a() {
        this.f16360a.a();
    }

    public void b() {
        this.f16360a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f16362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsetsController f16363c;

        b(View view) {
            super(view);
            this.f16362b = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(AtomicBoolean atomicBoolean, WindowInsetsController windowInsetsController, int i10) {
            atomicBoolean.set((i10 & 8) != 0);
        }

        @Override // androidx.core.view.T.a, androidx.core.view.T.c
        void a() {
            View view;
            WindowInsetsController windowInsetsController = this.f16363c;
            if (windowInsetsController == null) {
                View view2 = this.f16362b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.a0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    T.b.f(atomicBoolean, windowInsetsController2, i10);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f16362b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f16362b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.T.a, androidx.core.view.T.c
        void b() {
            View view = this.f16362b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f16363c;
            if (windowInsetsController == null) {
                View view2 = this.f16362b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.b();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f16363c = windowInsetsController;
        }
    }

    @Deprecated
    T(WindowInsetsController windowInsetsController) {
        this.f16360a = new b(windowInsetsController);
    }
}
