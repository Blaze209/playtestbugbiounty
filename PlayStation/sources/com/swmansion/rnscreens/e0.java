package com.swmansion.rnscreens;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.C1382f0;
import androidx.core.view.C1409t0;
import androidx.core.view.H0;
import androidx.core.view.i1;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScreenWindowTraits.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\u0004*\u0001/\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ#\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ+\u0010 \u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\b \u0010\u001eJ!\u0010!\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b!\u0010\u001aJ!\u0010\"\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\"\u0010\u001aJ!\u0010#\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b#\u0010\u001aJ!\u0010$\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b$\u0010\u001aJ+\u0010%\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b%\u0010\u001eR\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010.\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00100¨\u00062"}, d2 = {"Lcom/swmansion/rnscreens/e0;", "", "<init>", "()V", "Lcom/swmansion/rnscreens/t;", "screen", "Lcom/swmansion/rnscreens/t$g;", "trait", "k", "(Lcom/swmansion/rnscreens/t;Lcom/swmansion/rnscreens/t$g;)Lcom/swmansion/rnscreens/t;", "j", "i", "", "h", "(Lcom/swmansion/rnscreens/t;Lcom/swmansion/rnscreens/t$g;)Z", "", "color", "l", "(I)Z", "Lqc/E;", "f", "g", "e", "Landroid/app/Activity;", "activity", "t", "(Lcom/swmansion/rnscreens/t;Landroid/app/Activity;)V", "Lcom/facebook/react/bridge/ReactContext;", "context", "m", "(Lcom/swmansion/rnscreens/t;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V", "v", "w", "o", "q", "s", "r", "x", "b", "Z", "didSetOrientation", "c", "didSetStatusBarAppearance", "d", "didSetNavigationBarAppearance", "Ljava/lang/Integer;", "defaultStatusBarColor", "com/swmansion/rnscreens/e0$d", "Lcom/swmansion/rnscreens/e0$d;", "windowInsetsListener", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean didSetOrientation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean didSetStatusBarAppearance;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static boolean didSetNavigationBarAppearance;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static Integer defaultStatusBarColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f30321a = new e0();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static d windowInsetsListener = new d();

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30327a;

        static {
            int[] iArr = new int[C2101t.g.values().length];
            try {
                iArr[C2101t.g.ORIENTATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2101t.g.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2101t.g.STYLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2101t.g.TRANSLUCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2101t.g.HIDDEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C2101t.g.ANIMATED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C2101t.g.NAVIGATION_BAR_COLOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C2101t.g.NAVIGATION_BAR_TRANSLUCENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C2101t.g.NAVIGATION_BAR_HIDDEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f30327a = iArr;
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/swmansion/rnscreens/e0$b", "Lcom/facebook/react/bridge/GuardedRunnable;", "Lqc/E;", "runGuarded", "()V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends GuardedRunnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f30328q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Integer f30329u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f30330v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Integer num, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f30328q = activity;
            this.f30329u = num;
            this.f30330v = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Window window, ValueAnimator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            Object animatedValue = animator.getAnimatedValue();
            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            final Window window = this.f30328q.getWindow();
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), this.f30329u);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.f0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e0.b.b(window, valueAnimator);
                }
            });
            if (this.f30330v) {
                valueAnimatorOfObject.setDuration(300L).setStartDelay(0L);
            } else {
                valueAnimatorOfObject.setDuration(0L).setStartDelay(300L);
            }
            valueAnimatorOfObject.start();
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/swmansion/rnscreens/e0$c", "Lcom/facebook/react/bridge/GuardedRunnable;", "Lqc/E;", "runGuarded", "()V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends GuardedRunnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f30331q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f30332u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Activity activity, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f30331q = activity;
            this.f30332u = z10;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            View decorView = this.f30331q.getWindow().getDecorView();
            kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
            if (this.f30332u) {
                C2092j c2092j = C2092j.f30426q;
                c2092j.e(decorView);
                c2092j.b(e0.windowInsetsListener);
            } else {
                C2092j.f30426q.g(e0.windowInsetsListener);
            }
            C1382f0.k0(decorView);
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/swmansion/rnscreens/e0$d", "Landroidx/core/view/M;", "Landroid/view/View;", "v", "Landroidx/core/view/H0;", "insets", "a", "(Landroid/view/View;Landroidx/core/view/H0;)Landroidx/core/view/H0;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements androidx.core.view.M {
        d() {
        }

        @Override // androidx.core.view.M
        public H0 a(View v10, H0 insets) {
            kotlin.jvm.internal.l.g(v10, "v");
            kotlin.jvm.internal.l.g(insets, "insets");
            H0 h0Z = C1382f0.Z(v10, insets);
            kotlin.jvm.internal.l.f(h0Z, "onApplyWindowInsets(...)");
            if (Build.VERSION.SDK_INT < 30) {
                H0 h0R = h0Z.r(h0Z.k(), 0, h0Z.l(), h0Z.j());
                kotlin.jvm.internal.l.f(h0R, "replaceSystemWindowInsets(...)");
                return h0R;
            }
            androidx.core.graphics.d dVarF = h0Z.f(H0.m.f());
            kotlin.jvm.internal.l.f(dVarF, "getInsets(...)");
            H0 h0A = new H0.b().b(H0.m.f(), androidx.core.graphics.d.c(dVarF.f16211a, 0, dVarF.f16213c, dVarF.f16214d)).a();
            kotlin.jvm.internal.l.f(h0A, "build(...)");
            return h0A;
        }
    }

    private e0() {
    }

    private final boolean h(C2101t screen, C2101t.g trait) {
        switch (a.f30327a[trait.ordinal()]) {
            case 1:
                if (screen.getScreenOrientation() == null) {
                    return false;
                }
                break;
            case 2:
                if (screen.getStatusBarColor() == null) {
                    return false;
                }
                break;
            case 3:
                if (screen.getStatusBarStyle() == null) {
                    return false;
                }
                break;
            case 4:
                if (screen.getIsStatusBarTranslucent() == null) {
                    return false;
                }
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                if (screen.getIsStatusBarHidden() == null) {
                    return false;
                }
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                if (screen.getIsStatusBarAnimated() == null) {
                    return false;
                }
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                if (screen.getNavigationBarColor() == null) {
                    return false;
                }
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                if (screen.getIsNavigationBarTranslucent() == null) {
                    return false;
                }
                break;
            case 9:
                if (screen.getIsNavigationBarHidden() == null) {
                    return false;
                }
                break;
            default:
                throw new p262qc.l();
        }
        return true;
    }

    private final C2101t i(C2101t screen, C2101t.g trait) {
        B fragmentWrapper;
        if (screen == null || (fragmentWrapper = screen.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator<C2103v> it = fragmentWrapper.m().iterator();
        while (it.hasNext()) {
            C2101t topScreen = it.next().getTopScreen();
            e0 e0Var = f30321a;
            C2101t c2101tI = e0Var.i(topScreen, trait);
            if (c2101tI != null) {
                return c2101tI;
            }
            if (topScreen != null && e0Var.h(topScreen, trait)) {
                return topScreen;
            }
        }
        return null;
    }

    private final C2101t j(C2101t screen, C2101t.g trait) {
        for (ViewParent container = screen.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C2101t) {
                C2101t c2101t = (C2101t) container;
                if (h(c2101t, trait)) {
                    return c2101t;
                }
            }
        }
        return null;
    }

    private final C2101t k(C2101t screen, C2101t.g trait) {
        C2101t c2101tI = i(screen, trait);
        if (c2101tI != null) {
            return c2101tI;
        }
        return h(screen, trait) ? screen : j(screen, trait);
    }

    private final boolean l(int color) {
        return ((double) 1) - ((((((double) Color.red(color)) * 0.299d) + (((double) Color.green(color)) * 0.587d)) + (((double) Color.blue(color)) * 0.114d)) / ((double) 255)) < 0.5d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(boolean z10, i1 i1Var) {
        if (z10) {
            i1Var.b(H0.m.f());
        } else {
            i1Var.f(H0.m.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Window window, int i10) {
        new i1(window, window.getDecorView()).c(f30321a.l(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(Activity activity, String str) {
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
        new i1(activity.getWindow(), decorView).d(kotlin.jvm.internal.l.c(str, "dark"));
    }

    public final void e() {
        didSetNavigationBarAppearance = true;
    }

    public final void f() {
        didSetOrientation = true;
    }

    public final void g() {
        didSetStatusBarAppearance = true;
    }

    public final void m(C2101t screen, Activity activity, ReactContext context) {
        Integer statusBarColor;
        Boolean isStatusBarAnimated;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null || context == null) {
            return;
        }
        if (defaultStatusBarColor == null) {
            defaultStatusBarColor = Integer.valueOf(activity.getWindow().getStatusBarColor());
        }
        C2101t c2101tK = k(screen, C2101t.g.COLOR);
        C2101t c2101tK2 = k(screen, C2101t.g.ANIMATED);
        if (c2101tK == null || (statusBarColor = c2101tK.getStatusBarColor()) == null) {
            statusBarColor = defaultStatusBarColor;
        }
        UiThreadUtil.runOnUiThread(new b(activity, statusBarColor, (c2101tK2 == null || (isStatusBarAnimated = c2101tK2.getIsStatusBarAnimated()) == null) ? false : isStatusBarAnimated.booleanValue(), context.getExceptionHandler()));
    }

    public final void o(C2101t screen, Activity activity) {
        Boolean isStatusBarHidden;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null) {
            return;
        }
        C2101t c2101tK = k(screen, C2101t.g.HIDDEN);
        final boolean zBooleanValue = (c2101tK == null || (isStatusBarHidden = c2101tK.getIsStatusBarHidden()) == null) ? false : isStatusBarHidden.booleanValue();
        Window window = activity.getWindow();
        final i1 i1Var = new i1(window, window.getDecorView());
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.b0
            @Override // java.lang.Runnable
            public final void run() {
                e0.n(zBooleanValue, i1Var);
            }
        });
    }

    public final void q(C2101t screen, Activity activity) {
        Integer navigationBarColor;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null) {
            return;
        }
        final Window window = activity.getWindow();
        C2101t c2101tK = k(screen, C2101t.g.NAVIGATION_BAR_COLOR);
        final int navigationBarColor2 = (c2101tK == null || (navigationBarColor = c2101tK.getNavigationBarColor()) == null) ? window.getNavigationBarColor() : navigationBarColor.intValue();
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.d0
            @Override // java.lang.Runnable
            public final void run() {
                e0.p(window, navigationBarColor2);
            }
        });
        window.setNavigationBarColor(navigationBarColor2);
    }

    public final void r(C2101t screen, Activity activity) {
        Boolean isNavigationBarHidden;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        C2101t c2101tK = k(screen, C2101t.g.NAVIGATION_BAR_HIDDEN);
        if (!((c2101tK == null || (isNavigationBarHidden = c2101tK.getIsNavigationBarHidden()) == null) ? false : isNavigationBarHidden.booleanValue())) {
            new i1(window, window.getDecorView()).f(H0.m.e());
            return;
        }
        i1 i1Var = new i1(window, window.getDecorView());
        i1Var.b(H0.m.e());
        i1Var.e(2);
    }

    public final void s(C2101t screen, Activity activity) {
        Boolean isNavigationBarTranslucent;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null || p064dc.b.f31195a.a()) {
            return;
        }
        Window window = activity.getWindow();
        C2101t c2101tK = k(screen, C2101t.g.NAVIGATION_BAR_TRANSLUCENT);
        if (c2101tK == null || (isNavigationBarTranslucent = c2101tK.getIsNavigationBarTranslucent()) == null) {
            return;
        }
        C1409t0.b(window, !isNavigationBarTranslucent.booleanValue());
    }

    public final void t(C2101t screen, Activity activity) {
        Integer screenOrientation;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null) {
            return;
        }
        C2101t c2101tK = k(screen, C2101t.g.ORIENTATION);
        activity.setRequestedOrientation((c2101tK == null || (screenOrientation = c2101tK.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
    }

    public final void v(C2101t screen, final Activity activity, ReactContext context) {
        final String statusBarStyle;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null || context == null) {
            return;
        }
        C2101t c2101tK = k(screen, C2101t.g.STYLE);
        if (c2101tK == null || (statusBarStyle = c2101tK.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.c0
            @Override // java.lang.Runnable
            public final void run() {
                e0.u(activity, statusBarStyle);
            }
        });
    }

    public final void w(C2101t screen, Activity activity, ReactContext context) {
        Boolean isStatusBarTranslucent;
        kotlin.jvm.internal.l.g(screen, "screen");
        if (activity == null || context == null || p064dc.b.f31195a.a()) {
            return;
        }
        C2101t c2101tK = k(screen, C2101t.g.TRANSLUCENT);
        UiThreadUtil.runOnUiThread(new c(activity, (c2101tK == null || (isStatusBarTranslucent = c2101tK.getIsStatusBarTranslucent()) == null) ? false : isStatusBarTranslucent.booleanValue(), context.getExceptionHandler()));
    }

    public final void x(C2101t screen, Activity activity, ReactContext context) {
        kotlin.jvm.internal.l.g(screen, "screen");
        if (didSetOrientation) {
            t(screen, activity);
        }
        if (didSetStatusBarAppearance) {
            m(screen, activity, context);
            v(screen, activity, context);
            w(screen, activity, context);
            o(screen, activity);
        }
        if (didSetNavigationBarAppearance) {
            q(screen, activity);
            s(screen, activity);
            r(screen, activity);
        }
    }
}
