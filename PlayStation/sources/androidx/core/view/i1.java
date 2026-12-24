package androidx.core.view;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f16417a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f16418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f16419b;

        a(Window window, T t10) {
            this.f16418a = window;
            this.f16419b = t10;
        }

        private void g(int i10) {
            if (i10 == 1) {
                h(4);
            } else if (i10 == 2) {
                h(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f16419b.a();
            }
        }

        private void j(int i10) {
            if (i10 == 1) {
                k(4);
                l(1024);
            } else if (i10 == 2) {
                k(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f16419b.b();
            }
        }

        @Override // androidx.core.view.i1.e
        int a() {
            return 0;
        }

        @Override // androidx.core.view.i1.e
        void b(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    g(i11);
                }
            }
        }

        @Override // androidx.core.view.i1.e
        void e(int i10) {
            if (i10 == 0) {
                k(6144);
                return;
            }
            if (i10 == 1) {
                k(4096);
                h(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                k(2048);
                h(4096);
            }
        }

        @Override // androidx.core.view.i1.e
        void f(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    j(i11);
                }
            }
        }

        protected void h(int i10) {
            View decorView = this.f16418a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void i(int i10) {
            this.f16418a.addFlags(i10);
        }

        protected void k(int i10) {
            View decorView = this.f16418a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void l(int i10) {
            this.f16418a.clearFlags(i10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class b extends a {
        b(Window window, T t10) {
            super(window, t10);
        }

        @Override // androidx.core.view.i1.e
        public void d(boolean z10) {
            if (!z10) {
                k(8192);
                return;
            }
            l(67108864);
            i(Integer.MIN_VALUE);
            h(8192);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class c extends b {
        c(Window window, T t10) {
            super(window, t10);
        }

        @Override // androidx.core.view.i1.e
        public void c(boolean z10) {
            if (!z10) {
                k(16);
                return;
            }
            l(134217728);
            i(Integer.MIN_VALUE);
            h(16);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class e {
        e() {
        }

        int a() {
            throw null;
        }

        void b(int i10) {
            throw null;
        }

        public void c(boolean z10) {
            throw null;
        }

        public void d(boolean z10) {
            throw null;
        }

        void e(int i10) {
            throw null;
        }

        void f(int i10) {
            throw null;
        }
    }

    @Deprecated
    private i1(WindowInsetsController windowInsetsController) {
        this.f16417a = new d(windowInsetsController, this, new T(windowInsetsController));
    }

    @Deprecated
    public static i1 g(WindowInsetsController windowInsetsController) {
        return new i1(windowInsetsController);
    }

    @SuppressLint({"WrongConstant"})
    public int a() {
        return this.f16417a.a();
    }

    public void b(int i10) {
        this.f16417a.b(i10);
    }

    public void c(boolean z10) {
        this.f16417a.c(z10);
    }

    public void d(boolean z10) {
        this.f16417a.d(z10);
    }

    public void e(int i10) {
        this.f16417a.e(i10);
    }

    public void f(int i10) {
        this.f16417a.f(i10);
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i1 f16420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f16421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final T f16422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p145j0.k<Object, WindowInsetsController.OnControllableInsetsChangedListener> f16423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f16424e;

        d(Window window, i1 i1Var, T t10) {
            this(window.getInsetsController(), i1Var, t10);
            this.f16424e = window;
        }

        @Override // androidx.core.view.i1.e
        @SuppressLint({"WrongConstant"})
        int a() {
            return this.f16421b.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.i1.e
        void b(int i10) {
            if ((i10 & 8) != 0) {
                this.f16422c.a();
            }
            this.f16421b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.i1.e
        public void c(boolean z10) {
            if (z10) {
                if (this.f16424e != null) {
                    g(16);
                }
                this.f16421b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f16424e != null) {
                    h(16);
                }
                this.f16421b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.i1.e
        public void d(boolean z10) {
            if (z10) {
                if (this.f16424e != null) {
                    g(8192);
                }
                this.f16421b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f16424e != null) {
                    h(8192);
                }
                this.f16421b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.i1.e
        void e(int i10) {
            this.f16421b.setSystemBarsBehavior(i10);
        }

        @Override // androidx.core.view.i1.e
        void f(int i10) {
            if ((i10 & 8) != 0) {
                this.f16422c.b();
            }
            this.f16421b.show(i10 & (-9));
        }

        protected void g(int i10) {
            View decorView = this.f16424e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void h(int i10) {
            View decorView = this.f16424e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, i1 i1Var, T t10) {
            this.f16423d = new p145j0.k<>();
            this.f16421b = windowInsetsController;
            this.f16420a = i1Var;
            this.f16422c = t10;
        }
    }

    public i1(Window window, View view) {
        T t10 = new T(view);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16417a = new d(window, this, t10);
        } else {
            this.f16417a = new c(window, t10);
        }
    }
}
