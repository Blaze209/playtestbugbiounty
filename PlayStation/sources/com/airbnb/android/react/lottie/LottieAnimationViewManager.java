package com.airbnb.android.react.lottie;

import android.animation.Animator;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p358x3.C3295j;
import p358x3.C3296k;
import p358x3.P;
import p358x3.S;

/* JADX INFO: compiled from: LottieAnimationViewManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\rJ)\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b \u0010\u001eJ!\u0010\"\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\"\u0010\u001eJ!\u0010%\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b(\u0010\u001eJ!\u0010*\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b*\u0010\u001eJ!\u0010,\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00106\u001a\u00020#H\u0007¢\u0006\u0004\b7\u0010&J\u001f\u00109\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00108\u001a\u00020#H\u0007¢\u0006\u0004\b9\u0010&J!\u0010;\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b;\u0010\u001eJ\u001f\u0010=\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010<\u001a\u00020#H\u0007¢\u0006\u0004\b=\u0010&J\u001f\u0010?\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010>\u001a\u00020#H\u0007¢\u0006\u0004\b?\u0010&J!\u0010A\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\bD\u0010BJ!\u0010F\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\bF\u0010\u001eJ\u0017\u0010G\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\bG\u0010HR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006L"}, d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lx3/j;", "<init>", "()V", "view", "Lcom/airbnb/android/react/lottie/h;", "getOrCreatePropertyManager", "(Lx3/j;)Lcom/airbnb/android/react/lottie/h;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lx3/j;", "", "getExportedCustomDirectEventTypeConstants", "commandName", "Lcom/facebook/react/bridge/ReadableArray;", "args", "Lqc/E;", "receiveCommand", "(Lx3/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "name", "setSourceName", "(Lx3/j;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "", "cacheComposition", "setCacheComposition", "(Lx3/j;Z)V", "resizeMode", "setResizeMode", "renderMode", "setRenderMode", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "(Lx3/j;Ljava/lang/Boolean;)V", "", ReactProgressBarViewManager.PROP_PROGRESS, "setProgress", "(Lx3/j;F)V", "", "speed", "setSpeed", "(Lx3/j;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths", "setEnableMergePaths", "enableSafeMode", "setEnableSafeMode", "colorFilters", "setColorFilters", "(Lx3/j;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFilters", "uri", "setSourceDotLottie", "onAfterUpdateTransaction", "(Lx3/j;)V", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LottieAnimationViewManager extends SimpleViewManager<C3295j> {
    private final WeakHashMap<C3295j, h> propManagersMap = new WeakHashMap<>();

    /* JADX INFO: compiled from: LottieAnimationViewManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/airbnb/android/react/lottie/LottieAnimationViewManager$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lqc/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3295j f22964a;

        a(C3295j c3295j) {
            this.f22964a = c3295j;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            g.r(this.f22964a, true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            g.r(this.f22964a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(C3295j c3295j, Throwable th) {
        kotlin.jvm.internal.l.d(th);
        g.p(c3295j, th);
    }

    private final h getOrCreatePropertyManager(C3295j view) {
        h hVar = this.propManagersMap.get(view);
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(view);
        this.propManagersMap.put(view, hVar2);
        return hVar2;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return g.f();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return g.g();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "LottieAnimationView";
    }

    @F6.a(name = "autoPlay")
    public final void setAutoPlay(C3295j view, boolean autoPlay) {
        kotlin.jvm.internal.l.g(view, "view");
        g.s(autoPlay, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "cacheComposition")
    public final void setCacheComposition(C3295j view, boolean cacheComposition) {
        kotlin.jvm.internal.l.d(view);
        g.t(view, cacheComposition);
    }

    @F6.a(name = "colorFilters")
    public final void setColorFilters(C3295j view, ReadableArray colorFilters) {
        kotlin.jvm.internal.l.g(view, "view");
        g.u(colorFilters, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "enableMergePathsAndroidForKitKatAndAbove")
    public final void setEnableMergePaths(C3295j view, boolean enableMergePaths) {
        kotlin.jvm.internal.l.g(view, "view");
        g.v(enableMergePaths, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "enableSafeModeAndroid")
    public final void setEnableSafeMode(C3295j view, boolean enableSafeMode) {
        kotlin.jvm.internal.l.g(view, "view");
        g.w(enableSafeMode, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "hardwareAccelerationAndroid")
    public final void setHardwareAccelerationAndroid(C3295j view, Boolean hardwareAccelerationAndroid) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.d(hardwareAccelerationAndroid);
        g.x(hardwareAccelerationAndroid.booleanValue(), getOrCreatePropertyManager(view));
    }

    @F6.a(name = "imageAssetsFolder")
    public final void setImageAssetsFolder(C3295j view, String imageAssetsFolder) {
        kotlin.jvm.internal.l.g(view, "view");
        g.y(imageAssetsFolder, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "loop")
    public final void setLoop(C3295j view, boolean loop) {
        kotlin.jvm.internal.l.g(view, "view");
        g.z(loop, getOrCreatePropertyManager(view));
    }

    @F6.a(name = ReactProgressBarViewManager.PROP_PROGRESS)
    public final void setProgress(C3295j view, float progress) {
        kotlin.jvm.internal.l.g(view, "view");
        g.A(progress, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "renderMode")
    public final void setRenderMode(C3295j view, String renderMode) {
        kotlin.jvm.internal.l.g(view, "view");
        g.B(renderMode, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "resizeMode")
    public final void setResizeMode(C3295j view, String resizeMode) {
        kotlin.jvm.internal.l.g(view, "view");
        g.C(resizeMode, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "sourceDotLottieURI")
    public final void setSourceDotLottie(C3295j view, String uri) {
        kotlin.jvm.internal.l.g(view, "view");
        g.D(uri, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "sourceJson")
    public final void setSourceJson(C3295j view, String json) {
        kotlin.jvm.internal.l.g(view, "view");
        g.E(json, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "sourceName")
    public final void setSourceName(C3295j view, String name) {
        kotlin.jvm.internal.l.g(view, "view");
        g.F(name, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "sourceURL")
    public final void setSourceURL(C3295j view, String urlString) {
        kotlin.jvm.internal.l.g(view, "view");
        g.G(urlString, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "speed")
    public final void setSpeed(C3295j view, double speed) {
        kotlin.jvm.internal.l.g(view, "view");
        g.H(speed, getOrCreatePropertyManager(view));
    }

    @F6.a(name = "textFiltersAndroid")
    public final void setTextFilters(C3295j view, ReadableArray textFilters) {
        kotlin.jvm.internal.l.g(view, "view");
        g.I(textFilters, getOrCreatePropertyManager(view));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C3295j createViewInstance(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        final C3295j c3295jE = g.e(context);
        c3295jE.setFailureListener(new P() { // from class: com.airbnb.android.react.lottie.a
            @Override // p358x3.P
            public final void onResult(Object obj) {
                LottieAnimationViewManager.createViewInstance$lambda$0(c3295jE, (Throwable) obj);
            }
        });
        c3295jE.j(new S() { // from class: com.airbnb.android.react.lottie.b
            @Override // p358x3.S
            public final void a(C3296k c3296k) {
                g.q(c3295jE);
            }
        });
        c3295jE.i(new a(c3295jE));
        return c3295jE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onAfterUpdateTransaction(view);
        getOrCreatePropertyManager(view).a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C3295j view, String commandName, ReadableArray args) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(commandName, "commandName");
        switch (commandName.hashCode()) {
            case -934426579:
                if (commandName.equals("resume")) {
                    g.n(view);
                    break;
                }
                break;
            case 3443508:
                if (commandName.equals("play")) {
                    g.j(view, args != null ? args.getInt(0) : -1, args != null ? args.getInt(1) : -1);
                    break;
                }
                break;
            case 106440182:
                if (commandName.equals("pause")) {
                    g.h(view);
                    break;
                }
                break;
            case 108404047:
                if (commandName.equals("reset")) {
                    g.l(view);
                    break;
                }
                break;
        }
    }
}
