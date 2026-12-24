package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class H0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0 f16315b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f16316a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f16317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f16318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f16319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f16320d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f16317a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f16318b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f16319c = declaredField3;
                declaredField3.setAccessible(true);
                f16320d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        public static H0 a(View view) {
            if (f16320d && view.isAttachedToWindow()) {
                try {
                    Object obj = f16317a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f16318b.get(obj);
                        Rect rect2 = (Rect) f16319c.get(obj);
                        if (rect != null && rect2 != null) {
                            H0 h0A = new b().c(androidx.core.graphics.d.d(rect)).d(androidx.core.graphics.d.d(rect2)).a();
                            h0A.u(h0A);
                            h0A.d(view.getRootView());
                            return h0A;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.H0.f
        void c(int i10, androidx.core.graphics.d dVar) {
            this.f16328c.setInsets(n.a(i10), dVar.f());
        }

        e(H0 h10) {
            super(h10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H0 f16329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.core.graphics.d[] f16330b;

        f() {
            this(new H0((H0) null));
        }

        protected final void a() {
            androidx.core.graphics.d[] dVarArr = this.f16330b;
            if (dVarArr != null) {
                androidx.core.graphics.d dVarF = dVarArr[m.c(1)];
                androidx.core.graphics.d dVarF2 = this.f16330b[m.c(2)];
                if (dVarF2 == null) {
                    dVarF2 = this.f16329a.f(2);
                }
                if (dVarF == null) {
                    dVarF = this.f16329a.f(1);
                }
                g(androidx.core.graphics.d.b(dVarF, dVarF2));
                androidx.core.graphics.d dVar = this.f16330b[m.c(16)];
                if (dVar != null) {
                    f(dVar);
                }
                androidx.core.graphics.d dVar2 = this.f16330b[m.c(32)];
                if (dVar2 != null) {
                    d(dVar2);
                }
                androidx.core.graphics.d dVar3 = this.f16330b[m.c(64)];
                if (dVar3 != null) {
                    h(dVar3);
                }
            }
        }

        H0 b() {
            throw null;
        }

        void c(int i10, androidx.core.graphics.d dVar) {
            if (this.f16330b == null) {
                this.f16330b = new androidx.core.graphics.d[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f16330b[m.c(i11)] = dVar;
                }
            }
        }

        void e(androidx.core.graphics.d dVar) {
            throw null;
        }

        void g(androidx.core.graphics.d dVar) {
            throw null;
        }

        f(H0 h10) {
            this.f16329a = h10;
        }

        void d(androidx.core.graphics.d dVar) {
        }

        void f(androidx.core.graphics.d dVar) {
        }

        void h(androidx.core.graphics.d dVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class i extends h {
        i(H0 h10, WindowInsets windowInsets) {
            super(h10, windowInsets);
        }

        @Override // androidx.core.view.H0.l
        H0 a() {
            return H0.x(this.f16336c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f16336c, iVar.f16336c) && Objects.equals(this.f16340g, iVar.f16340g);
        }

        @Override // androidx.core.view.H0.l
        C1414w f() {
            return C1414w.e(this.f16336c.getDisplayCutout());
        }

        @Override // androidx.core.view.H0.l
        public int hashCode() {
            return this.f16336c.hashCode();
        }

        i(H0 h10, i iVar) {
            super(h10, iVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class k extends j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final H0 f16345q = H0.x(WindowInsets.CONSUMED);

        k(H0 h10, WindowInsets windowInsets) {
            super(h10, windowInsets);
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        public androidx.core.graphics.d g(int i10) {
            return androidx.core.graphics.d.e(this.f16336c.getInsets(n.a(i10)));
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        public androidx.core.graphics.d h(int i10) {
            return androidx.core.graphics.d.e(this.f16336c.getInsetsIgnoringVisibility(n.a(i10)));
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        public boolean q(int i10) {
            return this.f16336c.isVisible(n.a(i10));
        }

        k(H0 h10, k kVar) {
            super(h10, kVar);
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class m {
        public static int a() {
            return 128;
        }

        public static int b() {
            return 8;
        }

        static int c(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int d() {
            return 32;
        }

        public static int e() {
            return 2;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 7;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static final class n {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f16315b = k.f16345q;
        } else {
            f16315b = l.f16346b;
        }
    }

    private H0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f16316a = new k(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f16316a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f16316a = new i(this, windowInsets);
        } else {
            this.f16316a = new h(this, windowInsets);
        }
    }

    static androidx.core.graphics.d o(androidx.core.graphics.d dVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, dVar.f16211a - i10);
        int iMax2 = Math.max(0, dVar.f16212b - i11);
        int iMax3 = Math.max(0, dVar.f16213c - i12);
        int iMax4 = Math.max(0, dVar.f16214d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? dVar : androidx.core.graphics.d.c(iMax, iMax2, iMax3, iMax4);
    }

    public static H0 x(WindowInsets windowInsets) {
        return y(windowInsets, null);
    }

    public static H0 y(WindowInsets windowInsets, View view) {
        H0 h10 = new H0((WindowInsets) p340w0.f.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            h10.u(C1382f0.G(view));
            h10.d(view.getRootView());
        }
        return h10;
    }

    @Deprecated
    public H0 a() {
        return this.f16316a.a();
    }

    @Deprecated
    public H0 b() {
        return this.f16316a.b();
    }

    @Deprecated
    public H0 c() {
        return this.f16316a.c();
    }

    void d(View view) {
        this.f16316a.d(view);
    }

    public C1414w e() {
        return this.f16316a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H0) {
            return p340w0.b.a(this.f16316a, ((H0) obj).f16316a);
        }
        return false;
    }

    public androidx.core.graphics.d f(int i10) {
        return this.f16316a.g(i10);
    }

    public androidx.core.graphics.d g(int i10) {
        return this.f16316a.h(i10);
    }

    @Deprecated
    public androidx.core.graphics.d h() {
        return this.f16316a.j();
    }

    public int hashCode() {
        l lVar = this.f16316a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public androidx.core.graphics.d i() {
        return this.f16316a.k();
    }

    @Deprecated
    public int j() {
        return this.f16316a.l().f16214d;
    }

    @Deprecated
    public int k() {
        return this.f16316a.l().f16211a;
    }

    @Deprecated
    public int l() {
        return this.f16316a.l().f16213c;
    }

    @Deprecated
    public int m() {
        return this.f16316a.l().f16212b;
    }

    public H0 n(int i10, int i11, int i12, int i13) {
        return this.f16316a.n(i10, i11, i12, i13);
    }

    public boolean p() {
        return this.f16316a.o();
    }

    public boolean q(int i10) {
        return this.f16316a.q(i10);
    }

    @Deprecated
    public H0 r(int i10, int i11, int i12, int i13) {
        return new b(this).d(androidx.core.graphics.d.c(i10, i11, i12, i13)).a();
    }

    void s(androidx.core.graphics.d[] dVarArr) {
        this.f16316a.r(dVarArr);
    }

    void t(androidx.core.graphics.d dVar) {
        this.f16316a.s(dVar);
    }

    void u(H0 h10) {
        this.f16316a.t(h10);
    }

    void v(androidx.core.graphics.d dVar) {
        this.f16316a.u(dVar);
    }

    public WindowInsets w() {
        l lVar = this.f16316a;
        if (lVar instanceof g) {
            return ((g) lVar).f16336c;
        }
        return null;
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f16322e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f16323f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor<WindowInsets> f16324g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f16325h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f16326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.d f16327d;

        c() {
            this.f16326c = i();
        }

        private static WindowInsets i() {
            if (!f16323f) {
                try {
                    f16322e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f16323f = true;
            }
            Field field = f16322e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f16325h) {
                try {
                    f16324g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f16325h = true;
            }
            Constructor<WindowInsets> constructor = f16324g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.H0.f
        H0 b() {
            a();
            H0 h0X = H0.x(this.f16326c);
            h0X.s(this.f16330b);
            h0X.v(this.f16327d);
            return h0X;
        }

        @Override // androidx.core.view.H0.f
        void e(androidx.core.graphics.d dVar) {
            this.f16327d = dVar;
        }

        @Override // androidx.core.view.H0.f
        void g(androidx.core.graphics.d dVar) {
            WindowInsets windowInsets = this.f16326c;
            if (windowInsets != null) {
                this.f16326c = windowInsets.replaceSystemWindowInsets(dVar.f16211a, dVar.f16212b, dVar.f16213c, dVar.f16214d);
            }
        }

        c(H0 h10) {
            super(h10);
            this.f16326c = h10.w();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f16328c;

        d() {
            this.f16328c = P0.a();
        }

        @Override // androidx.core.view.H0.f
        H0 b() {
            a();
            H0 h0X = H0.x(this.f16328c.build());
            h0X.s(this.f16330b);
            return h0X;
        }

        @Override // androidx.core.view.H0.f
        void d(androidx.core.graphics.d dVar) {
            this.f16328c.setMandatorySystemGestureInsets(dVar.f());
        }

        @Override // androidx.core.view.H0.f
        void e(androidx.core.graphics.d dVar) {
            this.f16328c.setStableInsets(dVar.f());
        }

        @Override // androidx.core.view.H0.f
        void f(androidx.core.graphics.d dVar) {
            this.f16328c.setSystemGestureInsets(dVar.f());
        }

        @Override // androidx.core.view.H0.f
        void g(androidx.core.graphics.d dVar) {
            this.f16328c.setSystemWindowInsets(dVar.f());
        }

        @Override // androidx.core.view.H0.f
        void h(androidx.core.graphics.d dVar) {
            this.f16328c.setTappableElementInsets(dVar.f());
        }

        d(H0 h10) {
            WindowInsets.Builder builderA;
            super(h10);
            WindowInsets windowInsetsW = h10.w();
            if (windowInsetsW != null) {
                builderA = O0.a(windowInsetsW);
            } else {
                builderA = P0.a();
            }
            this.f16328c = builderA;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class h extends g {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private androidx.core.graphics.d f16341m;

        h(H0 h10, WindowInsets windowInsets) {
            super(h10, windowInsets);
            this.f16341m = null;
        }

        @Override // androidx.core.view.H0.l
        H0 b() {
            return H0.x(this.f16336c.consumeStableInsets());
        }

        @Override // androidx.core.view.H0.l
        H0 c() {
            return H0.x(this.f16336c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.H0.l
        final androidx.core.graphics.d j() {
            if (this.f16341m == null) {
                this.f16341m = androidx.core.graphics.d.c(this.f16336c.getStableInsetLeft(), this.f16336c.getStableInsetTop(), this.f16336c.getStableInsetRight(), this.f16336c.getStableInsetBottom());
            }
            return this.f16341m;
        }

        @Override // androidx.core.view.H0.l
        boolean o() {
            return this.f16336c.isConsumed();
        }

        @Override // androidx.core.view.H0.l
        public void u(androidx.core.graphics.d dVar) {
            this.f16341m = dVar;
        }

        h(H0 h10, h hVar) {
            super(h10, hVar);
            this.f16341m = null;
            this.f16341m = hVar.f16341m;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f16331h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static Method f16332i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Class<?> f16333j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Field f16334k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f16335l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f16336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.d[] f16337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.d f16338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private H0 f16339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.core.graphics.d f16340g;

        g(H0 h10, WindowInsets windowInsets) {
            super(h10);
            this.f16338e = null;
            this.f16336c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void A() {
            try {
                f16332i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f16333j = cls;
                f16334k = cls.getDeclaredField("mVisibleInsets");
                f16335l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f16334k.setAccessible(true);
                f16335l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f16331h = true;
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.d v(int i10, boolean z10) {
            androidx.core.graphics.d dVarB = androidx.core.graphics.d.f16210e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    dVarB = androidx.core.graphics.d.b(dVarB, w(i11, z10));
                }
            }
            return dVarB;
        }

        private androidx.core.graphics.d x() {
            H0 h10 = this.f16339f;
            return h10 != null ? h10.h() : androidx.core.graphics.d.f16210e;
        }

        private androidx.core.graphics.d y(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f16331h) {
                A();
            }
            Method method = f16332i;
            if (method != null && f16333j != null && f16334k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f16334k.get(f16335l.get(objInvoke));
                    if (rect != null) {
                        return androidx.core.graphics.d.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @Override // androidx.core.view.H0.l
        void d(View view) {
            androidx.core.graphics.d dVarY = y(view);
            if (dVarY == null) {
                dVarY = androidx.core.graphics.d.f16210e;
            }
            s(dVarY);
        }

        @Override // androidx.core.view.H0.l
        void e(H0 h10) {
            h10.u(this.f16339f);
            h10.t(this.f16340g);
        }

        @Override // androidx.core.view.H0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f16340g, ((g) obj).f16340g);
            }
            return false;
        }

        @Override // androidx.core.view.H0.l
        public androidx.core.graphics.d g(int i10) {
            return v(i10, false);
        }

        @Override // androidx.core.view.H0.l
        public androidx.core.graphics.d h(int i10) {
            return v(i10, true);
        }

        @Override // androidx.core.view.H0.l
        final androidx.core.graphics.d l() {
            if (this.f16338e == null) {
                this.f16338e = androidx.core.graphics.d.c(this.f16336c.getSystemWindowInsetLeft(), this.f16336c.getSystemWindowInsetTop(), this.f16336c.getSystemWindowInsetRight(), this.f16336c.getSystemWindowInsetBottom());
            }
            return this.f16338e;
        }

        @Override // androidx.core.view.H0.l
        H0 n(int i10, int i11, int i12, int i13) {
            b bVar = new b(H0.x(this.f16336c));
            bVar.d(H0.o(l(), i10, i11, i12, i13));
            bVar.c(H0.o(j(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // androidx.core.view.H0.l
        boolean p() {
            return this.f16336c.isRound();
        }

        @Override // androidx.core.view.H0.l
        @SuppressLint({"WrongConstant"})
        boolean q(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !z(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.H0.l
        public void r(androidx.core.graphics.d[] dVarArr) {
            this.f16337d = dVarArr;
        }

        @Override // androidx.core.view.H0.l
        void s(androidx.core.graphics.d dVar) {
            this.f16340g = dVar;
        }

        @Override // androidx.core.view.H0.l
        void t(H0 h10) {
            this.f16339f = h10;
        }

        protected androidx.core.graphics.d w(int i10, boolean z10) {
            androidx.core.graphics.d dVarH;
            int i11;
            if (i10 == 1) {
                return z10 ? androidx.core.graphics.d.c(0, Math.max(x().f16212b, l().f16212b), 0, 0) : androidx.core.graphics.d.c(0, l().f16212b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    androidx.core.graphics.d dVarX = x();
                    androidx.core.graphics.d dVarJ = j();
                    return androidx.core.graphics.d.c(Math.max(dVarX.f16211a, dVarJ.f16211a), 0, Math.max(dVarX.f16213c, dVarJ.f16213c), Math.max(dVarX.f16214d, dVarJ.f16214d));
                }
                androidx.core.graphics.d dVarL = l();
                H0 h10 = this.f16339f;
                dVarH = h10 != null ? h10.h() : null;
                int iMin = dVarL.f16214d;
                if (dVarH != null) {
                    iMin = Math.min(iMin, dVarH.f16214d);
                }
                return androidx.core.graphics.d.c(dVarL.f16211a, 0, dVarL.f16213c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return k();
                }
                if (i10 == 32) {
                    return i();
                }
                if (i10 == 64) {
                    return m();
                }
                if (i10 != 128) {
                    return androidx.core.graphics.d.f16210e;
                }
                H0 h11 = this.f16339f;
                C1414w c1414wE = h11 != null ? h11.e() : f();
                return c1414wE != null ? androidx.core.graphics.d.c(c1414wE.b(), c1414wE.d(), c1414wE.c(), c1414wE.a()) : androidx.core.graphics.d.f16210e;
            }
            androidx.core.graphics.d[] dVarArr = this.f16337d;
            dVarH = dVarArr != null ? dVarArr[m.c(8)] : null;
            if (dVarH != null) {
                return dVarH;
            }
            androidx.core.graphics.d dVarL2 = l();
            androidx.core.graphics.d dVarX2 = x();
            int i12 = dVarL2.f16214d;
            if (i12 > dVarX2.f16214d) {
                return androidx.core.graphics.d.c(0, 0, 0, i12);
            }
            androidx.core.graphics.d dVar = this.f16340g;
            return (dVar == null || dVar.equals(androidx.core.graphics.d.f16210e) || (i11 = this.f16340g.f16214d) <= dVarX2.f16214d) ? androidx.core.graphics.d.f16210e : androidx.core.graphics.d.c(0, 0, 0, i11);
        }

        protected boolean z(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !w(i10, false).equals(androidx.core.graphics.d.f16210e);
        }

        g(H0 h10, g gVar) {
            this(h10, new WindowInsets(gVar.f16336c));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class j extends i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private androidx.core.graphics.d f16342n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.d f16343o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.d f16344p;

        j(H0 h10, WindowInsets windowInsets) {
            super(h10, windowInsets);
            this.f16342n = null;
            this.f16343o = null;
            this.f16344p = null;
        }

        @Override // androidx.core.view.H0.l
        androidx.core.graphics.d i() {
            if (this.f16343o == null) {
                this.f16343o = androidx.core.graphics.d.e(this.f16336c.getMandatorySystemGestureInsets());
            }
            return this.f16343o;
        }

        @Override // androidx.core.view.H0.l
        androidx.core.graphics.d k() {
            if (this.f16342n == null) {
                this.f16342n = androidx.core.graphics.d.e(this.f16336c.getSystemGestureInsets());
            }
            return this.f16342n;
        }

        @Override // androidx.core.view.H0.l
        androidx.core.graphics.d m() {
            if (this.f16344p == null) {
                this.f16344p = androidx.core.graphics.d.e(this.f16336c.getTappableElementInsets());
            }
            return this.f16344p;
        }

        @Override // androidx.core.view.H0.g, androidx.core.view.H0.l
        H0 n(int i10, int i11, int i12, int i13) {
            return H0.x(this.f16336c.inset(i10, i11, i12, i13));
        }

        j(H0 h10, j jVar) {
            super(h10, jVar);
            this.f16342n = null;
            this.f16343o = null;
            this.f16344p = null;
        }

        @Override // androidx.core.view.H0.h, androidx.core.view.H0.l
        public void u(androidx.core.graphics.d dVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f16321a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f16321a = new e();
            } else if (i10 >= 29) {
                this.f16321a = new d();
            } else {
                this.f16321a = new c();
            }
        }

        public H0 a() {
            return this.f16321a.b();
        }

        public b b(int i10, androidx.core.graphics.d dVar) {
            this.f16321a.c(i10, dVar);
            return this;
        }

        @Deprecated
        public b c(androidx.core.graphics.d dVar) {
            this.f16321a.e(dVar);
            return this;
        }

        @Deprecated
        public b d(androidx.core.graphics.d dVar) {
            this.f16321a.g(dVar);
            return this;
        }

        public b(H0 h10) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f16321a = new e(h10);
            } else if (i10 >= 29) {
                this.f16321a = new d(h10);
            } else {
                this.f16321a = new c(h10);
            }
        }
    }

    public H0(H0 h10) {
        if (h10 != null) {
            l lVar = h10.f16316a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && (lVar instanceof k)) {
                this.f16316a = new k(this, (k) lVar);
            } else if (i10 >= 29 && (lVar instanceof j)) {
                this.f16316a = new j(this, (j) lVar);
            } else if (i10 >= 28 && (lVar instanceof i)) {
                this.f16316a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f16316a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f16316a = new g(this, (g) lVar);
            } else {
                this.f16316a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f16316a = new l(this);
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final H0 f16346b = new b().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final H0 f16347a;

        l(H0 h10) {
            this.f16347a = h10;
        }

        H0 a() {
            return this.f16347a;
        }

        H0 b() {
            return this.f16347a;
        }

        H0 c() {
            return this.f16347a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return p() == lVar.p() && o() == lVar.o() && p340w0.b.a(l(), lVar.l()) && p340w0.b.a(j(), lVar.j()) && p340w0.b.a(f(), lVar.f());
        }

        C1414w f() {
            return null;
        }

        androidx.core.graphics.d g(int i10) {
            return androidx.core.graphics.d.f16210e;
        }

        androidx.core.graphics.d h(int i10) {
            if ((i10 & 8) == 0) {
                return androidx.core.graphics.d.f16210e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return p340w0.b.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        androidx.core.graphics.d i() {
            return l();
        }

        androidx.core.graphics.d j() {
            return androidx.core.graphics.d.f16210e;
        }

        androidx.core.graphics.d k() {
            return l();
        }

        androidx.core.graphics.d l() {
            return androidx.core.graphics.d.f16210e;
        }

        androidx.core.graphics.d m() {
            return l();
        }

        H0 n(int i10, int i11, int i12, int i13) {
            return f16346b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i10) {
            return true;
        }

        void d(View view) {
        }

        void e(H0 h10) {
        }

        public void r(androidx.core.graphics.d[] dVarArr) {
        }

        void s(androidx.core.graphics.d dVar) {
        }

        void t(H0 h10) {
        }

        public void u(androidx.core.graphics.d dVar) {
        }
    }
}
