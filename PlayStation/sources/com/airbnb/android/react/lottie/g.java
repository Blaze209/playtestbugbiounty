package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.C1382f0;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import kotlin.Metadata;
import p358x3.C3295j;
import p358x3.C3296k;
import p358x3.b0;

/* JADX INFO: compiled from: LottieAnimationViewManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010\u0014J!\u0010$\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b'\u0010%J!\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b)\u0010%J!\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010%J\u001f\u0010-\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\nH\u0007¢\u0006\u0004\b-\u0010\u000eJ!\u0010/\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b/\u0010%J!\u00101\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b1\u0010%J\u001f\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\f2\u0006\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u0002092\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b>\u00104J\u001f\u0010@\u001a\u00020\f2\u0006\u0010?\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b@\u00104J\u001f\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\bB\u00104J\u001f\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\bD\u00104J!\u0010F\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\bF\u0010%J!\u0010I\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\bI\u0010JJ!\u0010L\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010G2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\bL\u0010JR&\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010M8FX\u0087\u0004¢\u0006\f\u0012\u0004\bO\u0010\u0003\u001a\u0004\bN\u0010\u0018¨\u0006Q"}, d2 = {"Lcom/airbnb/android/react/lottie/g;", "", "<init>", "()V", "Lcom/facebook/react/uimanager/D0;", "context", "Lx3/j;", "e", "(Lcom/facebook/react/uimanager/D0;)Lx3/j;", "view", "", "isCancelled", "Lqc/E;", "r", "(Lx3/j;Z)V", "", "error", "p", "(Lx3/j;Ljava/lang/Throwable;)V", "q", "(Lx3/j;)V", "", "", "f", "()Ljava/util/Map;", "", "startFrame", "endFrame", "j", "(Lx3/j;II)V", "l", "h", "n", "name", "Lcom/airbnb/android/react/lottie/h;", "viewManager", "F", "(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V", "json", "E", "urlString", "G", "uri", "D", "cacheComposition", "t", "resizeMode", "C", "renderMode", "B", "hardwareAccelerationAndroid", "x", "(ZLcom/airbnb/android/react/lottie/h;)V", "", ReactProgressBarViewManager.PROP_PROGRESS, "A", "(FLcom/airbnb/android/react/lottie/h;)V", "", "speed", "H", "(DLcom/airbnb/android/react/lottie/h;)V", "loop", "z", "autoPlay", "s", "enableMergePaths", "v", "enableSafeMode", "w", "imageAssetsFolder", "y", "Lcom/facebook/react/bridge/ReadableArray;", "colorFilters", "u", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/airbnb/android/react/lottie/h;)V", "textFilters", "I", "", "g", "getExportedViewConstants$annotations", "exportedViewConstants", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f22974a = new g();

    /* JADX INFO: compiled from: LottieAnimationViewManagerImpl.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/airbnb/android/react/lottie/g$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lqc/E;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f22975q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ C3295j f22976u;

        a(boolean z10, C3295j c3295j) {
            this.f22975q = z10;
            this.f22976u = c3295j;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            kotlin.jvm.internal.l.g(v10, "v");
            C3295j c3295j = (C3295j) v10;
            if (this.f22975q) {
                this.f22976u.x();
            } else {
                this.f22976u.y();
            }
            c3295j.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            kotlin.jvm.internal.l.g(v10, "v");
            ((C3295j) v10).removeOnAttachStateChangeListener(this);
        }
    }

    private g() {
    }

    public static final void A(float progress, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.m(Float.valueOf(progress));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    public static final void B(String renderMode, h viewManager) {
        b0 b0Var;
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        if (renderMode == null) {
            b0Var = null;
        } else {
            int iHashCode = renderMode.hashCode();
            if (iHashCode != 165298699) {
                if (iHashCode != 899536360) {
                    if (iHashCode == 2101957031 && renderMode.equals("SOFTWARE")) {
                        b0Var = b0.SOFTWARE;
                    } else {
                        b0Var = null;
                    }
                } else if (renderMode.equals("HARDWARE")) {
                    b0Var = b0.HARDWARE;
                } else {
                    b0Var = null;
                }
            } else if (renderMode.equals("AUTOMATIC")) {
                b0Var = b0.AUTOMATIC;
            } else {
                b0Var = null;
            }
        }
        viewManager.n(b0Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    public static final void C(String resizeMode, h viewManager) {
        ImageView.ScaleType scaleType;
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        if (resizeMode == null) {
            scaleType = null;
        } else {
            int iHashCode = resizeMode.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && resizeMode.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = null;
                    }
                } else if (resizeMode.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    scaleType = null;
                }
            } else if (resizeMode.equals("center")) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = null;
            }
        }
        viewManager.o(scaleType);
    }

    public static final void D(String uri, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.p(uri);
        viewManager.a();
    }

    public static final void E(String json, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.c(json);
        viewManager.a();
    }

    public static final void F(String name, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        if (name != null && !Zd.l.M(name, ".", false, 2, null)) {
            name = name + ".json";
        }
        viewManager.d(name);
        viewManager.a();
    }

    public static final void G(String urlString, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.e(urlString);
        viewManager.a();
    }

    public static final void H(double speed, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.q(Float.valueOf((float) speed));
    }

    public static final void I(ReadableArray textFilters, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.r(textFilters);
    }

    public static final C3295j e(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        C3295j c3295j = new C3295j(context);
        c3295j.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        return c3295j;
    }

    public static final Map<String, Object> f() {
        Map<String, Object> mapF = p058d6.d.f("topAnimationFinish", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAnimationFinish"), "topAnimationFailure", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAnimationFailure"), "topAnimationLoaded", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAnimationLoaded"));
        kotlin.jvm.internal.l.f(mapF, "of(...)");
        return mapF;
    }

    public static final Map<String, Object> g() {
        Map<String, Object> mapA = p058d6.d.a().b("VERSION", 1).a();
        kotlin.jvm.internal.l.f(mapA, "build(...)");
        return mapA;
    }

    public static final void h(final C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.f
            @Override // java.lang.Runnable
            public final void run() {
                g.i(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(C3295j c3295j) {
        if (C1382f0.Q(c3295j)) {
            c3295j.w();
        }
    }

    public static final void j(final C3295j view, final int startFrame, final int endFrame) {
        kotlin.jvm.internal.l.g(view, "view");
        final boolean z10 = (startFrame == -1 || endFrame == -1) ? false : true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.e
            @Override // java.lang.Runnable
            public final void run() {
                g.k(z10, startFrame, endFrame, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(boolean z10, int i10, int i11, C3295j c3295j) {
        if (!z10) {
            C3296k composition = c3295j.getComposition();
            Integer numValueOf = composition != null ? Integer.valueOf((int) composition.p()) : null;
            C3296k composition2 = c3295j.getComposition();
            Integer numValueOf2 = composition2 != null ? Integer.valueOf((int) composition2.f()) : null;
            int minFrame = (int) c3295j.getMinFrame();
            int maxFrame = (int) c3295j.getMaxFrame();
            if (numValueOf != null && numValueOf2 != null && (minFrame != numValueOf.intValue() || maxFrame != numValueOf2.intValue())) {
                c3295j.F(numValueOf.intValue(), numValueOf2.intValue());
            }
        } else if (i10 > i11) {
            c3295j.F(i11, i10);
            if (c3295j.getSpeed() > 0.0f) {
                c3295j.z();
            }
        } else {
            c3295j.F(i10, i11);
            if (c3295j.getSpeed() < 0.0f) {
                c3295j.z();
            }
        }
        if (!C1382f0.Q(c3295j)) {
            c3295j.addOnAttachStateChangeListener(new a(z10, c3295j));
        } else if (z10) {
            c3295j.x();
        } else {
            c3295j.y();
        }
    }

    public static final void l(final C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.c
            @Override // java.lang.Runnable
            public final void run() {
                g.m(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(C3295j c3295j) {
        if (C1382f0.Q(c3295j)) {
            c3295j.l();
            c3295j.setProgress(0.0f);
        }
    }

    public static final void n(final C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.d
            @Override // java.lang.Runnable
            public final void run() {
                g.o(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(C3295j c3295j) {
        if (C1382f0.Q(c3295j)) {
            c3295j.y();
        }
    }

    public static final void p(C3295j view, Throwable error) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(error, "error");
        Context context = view.getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        D0 d10 = (D0) context;
        EventDispatcher eventDispatcherC = J0.c(d10, view.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new j(d10.c(), view.getId(), error));
        }
    }

    public static final void q(C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        D0 d10 = (D0) context;
        EventDispatcher eventDispatcherC = J0.c(d10, view.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new l(d10.c(), view.getId()));
        }
    }

    public static final void r(C3295j view, boolean isCancelled) {
        kotlin.jvm.internal.l.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        D0 d10 = (D0) context;
        EventDispatcher eventDispatcherC = J0.c(d10, view.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new k(d10.c(), view.getId(), isCancelled));
        }
    }

    public static final void s(boolean autoPlay, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.f(Boolean.valueOf(autoPlay));
    }

    public static final void t(C3295j view, boolean cacheComposition) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setCacheComposition(cacheComposition);
    }

    public static final void u(ReadableArray colorFilters, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.g(colorFilters);
    }

    public static final void v(boolean enableMergePaths, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.h(Boolean.valueOf(enableMergePaths));
    }

    public static final void w(boolean enableSafeMode, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.i(Boolean.valueOf(enableSafeMode));
    }

    public static final void x(boolean hardwareAccelerationAndroid, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.k(hardwareAccelerationAndroid ? 2 : 1);
    }

    public static final void y(String imageAssetsFolder, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.j(imageAssetsFolder);
    }

    public static final void z(boolean loop, h viewManager) {
        kotlin.jvm.internal.l.g(viewManager, "viewManager");
        viewManager.l(Boolean.valueOf(loop));
    }
}
