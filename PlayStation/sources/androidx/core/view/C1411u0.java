package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1411u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f16449a;

    /* JADX INFO: renamed from: androidx.core.view.u0$c */
    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    private static class c extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Interpolator f16452e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f16453f = new S0.a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f16454g = new DecelerateInterpolator();

        /* JADX INFO: renamed from: androidx.core.view.u0$c$a */
        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f16455a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private H0 f16456b;

            /* JADX INFO: renamed from: androidx.core.view.u0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class C0212a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1411u0 f16457a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ H0 f16458b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ H0 f16459c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f16460d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f16461e;

                C0212a(C1411u0 c1411u0, H0 h10, H0 h11, int i10, View view) {
                    this.f16457a = c1411u0;
                    this.f16458b = h10;
                    this.f16459c = h11;
                    this.f16460d = i10;
                    this.f16461e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f16457a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f16461e, c.o(this.f16458b, this.f16459c, this.f16457a.b(), this.f16460d), Collections.singletonList(this.f16457a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.u0$c$a$b */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1411u0 f16463a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f16464b;

                b(C1411u0 c1411u0, View view) {
                    this.f16463a = c1411u0;
                    this.f16464b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f16463a.e(1.0f);
                    c.i(this.f16464b, this.f16463a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.u0$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class RunnableC0213c implements Runnable {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ View f16466q;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ C1411u0 f16467u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ a f16468v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f16469w;

                RunnableC0213c(View view, C1411u0 c1411u0, a aVar, ValueAnimator valueAnimator) {
                    this.f16466q = view;
                    this.f16467u = c1411u0;
                    this.f16468v = aVar;
                    this.f16469w = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f16466q, this.f16467u, this.f16468v);
                    this.f16469w.start();
                }
            }

            a(View view, b bVar) {
                this.f16455a = bVar;
                H0 h0G = C1382f0.G(view);
                this.f16456b = h0G != null ? new H0.b(h0G).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f16456b = H0.y(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                H0 h0Y = H0.y(windowInsets, view);
                if (this.f16456b == null) {
                    this.f16456b = C1382f0.G(view);
                }
                if (this.f16456b == null) {
                    this.f16456b = h0Y;
                    return c.m(view, windowInsets);
                }
                b bVarN = c.n(view);
                if (bVarN != null && Objects.equals(bVarN.mDispachedInsets, windowInsets)) {
                    return c.m(view, windowInsets);
                }
                int iE = c.e(h0Y, this.f16456b);
                if (iE == 0) {
                    return c.m(view, windowInsets);
                }
                H0 h10 = this.f16456b;
                C1411u0 c1411u0 = new C1411u0(iE, c.g(iE, h0Y, h10), 160L);
                c1411u0.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1411u0.a());
                a aVarF = c.f(h0Y, h10, iE);
                c.j(view, c1411u0, windowInsets, false);
                duration.addUpdateListener(new C0212a(c1411u0, h0Y, h10, iE, view));
                duration.addListener(new b(c1411u0, view));
                P.a(view, new RunnableC0213c(view, c1411u0, aVarF, duration));
                this.f16456b = h0Y;
                return c.m(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        static int e(H0 h10, H0 h11) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!h10.f(i11).equals(h11.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        static a f(H0 h10, H0 h11, int i10) {
            androidx.core.graphics.d dVarF = h10.f(i10);
            androidx.core.graphics.d dVarF2 = h11.f(i10);
            return new a(androidx.core.graphics.d.c(Math.min(dVarF.f16211a, dVarF2.f16211a), Math.min(dVarF.f16212b, dVarF2.f16212b), Math.min(dVarF.f16213c, dVarF2.f16213c), Math.min(dVarF.f16214d, dVarF2.f16214d)), androidx.core.graphics.d.c(Math.max(dVarF.f16211a, dVarF2.f16211a), Math.max(dVarF.f16212b, dVarF2.f16212b), Math.max(dVarF.f16213c, dVarF2.f16213c), Math.max(dVarF.f16214d, dVarF2.f16214d)));
        }

        static Interpolator g(int i10, H0 h10, H0 h11) {
            if ((i10 & 8) != 0) {
                return h10.f(H0.m.b()).f16214d > h11.f(H0.m.b()).f16214d ? f16452e : f16453f;
            }
            return f16454g;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, C1411u0 c1411u0) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.onEnd(c1411u0);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), c1411u0);
                }
            }
        }

        static void j(View view, C1411u0 c1411u0, WindowInsets windowInsets, boolean z10) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.mDispachedInsets = windowInsets;
                if (!z10) {
                    bVarN.onPrepare(c1411u0);
                    z10 = bVarN.getDispatchMode() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), c1411u0, windowInsets, z10);
                }
            }
        }

        static void k(View view, H0 h10, List<C1411u0> list) {
            b bVarN = n(view);
            if (bVarN != null) {
                h10 = bVarN.onProgress(h10, list);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), h10, list);
                }
            }
        }

        static void l(View view, C1411u0 c1411u0, a aVar) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.onStart(c1411u0, aVar);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), c1411u0, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(p265r0.e.f45472S) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(p265r0.e.f45479Z);
            if (tag instanceof a) {
                return ((a) tag).f16455a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static H0 o(H0 h10, H0 h11, float f10, int i10) {
            H0.b bVar = new H0.b(h10);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    bVar.b(i11, h10.f(i11));
                } else {
                    androidx.core.graphics.d dVarF = h10.f(i11);
                    androidx.core.graphics.d dVarF2 = h11.f(i11);
                    float f11 = 1.0f - f10;
                    bVar.b(i11, H0.o(dVarF, (int) (((double) ((dVarF.f16211a - dVarF2.f16211a) * f11)) + 0.5d), (int) (((double) ((dVarF.f16212b - dVarF2.f16212b) * f11)) + 0.5d), (int) (((double) ((dVarF.f16213c - dVarF2.f16213c) * f11)) + 0.5d), (int) (((double) ((dVarF.f16214d - dVarF2.f16214d) * f11)) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void p(View view, b bVar) {
            Object tag = view.getTag(p265r0.e.f45472S);
            if (bVar == null) {
                view.setTag(p265r0.e.f45479Z, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerH = h(view, bVar);
            view.setTag(p265r0.e.f45479Z, onApplyWindowInsetsListenerH);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerH);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$e */
    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f16477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f16478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f16479d;

        e(int i10, Interpolator interpolator, long j10) {
            this.f16476a = i10;
            this.f16478c = interpolator;
            this.f16479d = j10;
        }

        public long a() {
            return this.f16479d;
        }

        public float b() {
            Interpolator interpolator = this.f16478c;
            return interpolator != null ? interpolator.getInterpolation(this.f16477b) : this.f16477b;
        }

        public int c() {
            return this.f16476a;
        }

        public void d(float f10) {
            this.f16477b = f10;
        }
    }

    public C1411u0(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16449a = new d(i10, interpolator, j10);
        } else {
            this.f16449a = new c(i10, interpolator, j10);
        }
    }

    static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static C1411u0 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C1411u0(windowInsetsAnimation);
    }

    public long a() {
        return this.f16449a.a();
    }

    public float b() {
        return this.f16449a.b();
    }

    public int c() {
        return this.f16449a.c();
    }

    public void e(float f10) {
        this.f16449a.d(f10);
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$d */
    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WindowInsetsAnimation f16471e;

        /* JADX INFO: renamed from: androidx.core.view.u0$d$a */
        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f16472a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<C1411u0> f16473b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<C1411u0> f16474c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, C1411u0> f16475d;

            a(b bVar) {
                super(bVar.getDispatchMode());
                this.f16475d = new HashMap<>();
                this.f16472a = bVar;
            }

            private C1411u0 a(WindowInsetsAnimation windowInsetsAnimation) {
                C1411u0 c1411u0 = this.f16475d.get(windowInsetsAnimation);
                if (c1411u0 != null) {
                    return c1411u0;
                }
                C1411u0 c1411u0F = C1411u0.f(windowInsetsAnimation);
                this.f16475d.put(windowInsetsAnimation, c1411u0F);
                return c1411u0F;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16472a.onEnd(a(windowInsetsAnimation));
                this.f16475d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16472a.onPrepare(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<C1411u0> arrayList = this.f16474c;
                if (arrayList == null) {
                    ArrayList<C1411u0> arrayList2 = new ArrayList<>(list.size());
                    this.f16474c = arrayList2;
                    this.f16473b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = F0.a(list.get(size));
                    C1411u0 c1411u0A = a(windowInsetsAnimationA);
                    c1411u0A.e(windowInsetsAnimationA.getFraction());
                    this.f16474c.add(c1411u0A);
                }
                return this.f16472a.onProgress(H0.x(windowInsets), this.f16473b).w();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f16472a.onStart(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f16471e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            C0.a();
            return B0.a(aVar.a().f(), aVar.b().f());
        }

        public static androidx.core.graphics.d f(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.d.e(bounds.getUpperBound());
        }

        public static androidx.core.graphics.d g(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.d.e(bounds.getLowerBound());
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.C1411u0.e
        public long a() {
            return this.f16471e.getDurationMillis();
        }

        @Override // androidx.core.view.C1411u0.e
        public float b() {
            return this.f16471e.getInterpolatedFraction();
        }

        @Override // androidx.core.view.C1411u0.e
        public int c() {
            return this.f16471e.getTypeMask();
        }

        @Override // androidx.core.view.C1411u0.e
        public void d(float f10) {
            this.f16471e.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(A0.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$a */
    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.core.graphics.d f16450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.graphics.d f16451b;

        public a(androidx.core.graphics.d dVar, androidx.core.graphics.d dVar2) {
            this.f16450a = dVar;
            this.f16451b = dVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public androidx.core.graphics.d a() {
            return this.f16450a;
        }

        public androidx.core.graphics.d b() {
            return this.f16451b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f16450a + " upper=" + this.f16451b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f16450a = d.g(bounds);
            this.f16451b = d.f(bounds);
        }
    }

    private C1411u0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16449a = new d(windowInsetsAnimation);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$b */
    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static abstract class b {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        WindowInsets mDispachedInsets;
        private final int mDispatchMode;

        public b(int i10) {
            this.mDispatchMode = i10;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public abstract H0 onProgress(H0 h10, List<C1411u0> list);

        public void onEnd(C1411u0 c1411u0) {
        }

        public void onPrepare(C1411u0 c1411u0) {
        }

        public a onStart(C1411u0 c1411u0, a aVar) {
            return aVar;
        }
    }
}
