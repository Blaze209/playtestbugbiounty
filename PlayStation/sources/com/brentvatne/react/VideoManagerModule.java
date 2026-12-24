package com.brentvatne.react;

import Hc.a;
import O3.i;
import android.view.View;
import com.brentvatne.exoplayer.P;
import com.brentvatne.react.VideoManagerModule;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.J0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: VideoManagerModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001,B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010!J!\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/brentvatne/react/VideoManagerModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "reactTag", "Lkotlin/Function1;", "Lcom/brentvatne/exoplayer/P;", "Lqc/E;", "callback", "performOnPlayerView", "(ILkotlin/jvm/functions/Function1;)V", "", "getName", "()Ljava/lang/String;", "", "paused", "setPlayerPauseStateCmd", "(ILjava/lang/Boolean;)V", "", "time", "tolerance", "seekCmd", "(IFF)V", "volume", "setVolumeCmd", "(IF)V", "fullScreen", "setFullScreenCmd", "(IZ)V", "enterPictureInPictureCmd", "(I)V", "exitPictureInPictureCmd", "Lcom/facebook/react/bridge/ReadableMap;", "source", "setSourceCmd", "(ILcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getCurrentPosition", "(ILcom/facebook/react/bridge/Promise;)V", "Companion", "a", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoManagerModule extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "VideoManager";

    public VideoManagerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E enterPictureInPictureCmd$lambda$5(P p10) {
        if (p10 != null) {
            p10.u1();
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E exitPictureInPictureCmd$lambda$6(P p10) {
        if (p10 != null) {
            p10.v1();
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E getCurrentPosition$lambda$8(Promise promise, P p10) {
        if (p10 != null) {
            p10.z1(promise);
        }
        return E.f45250a;
    }

    private final void performOnPlayerView(final int reactTag, final Function1<? super P, E> callback) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: R3.g
            @Override // java.lang.Runnable
            public final void run() {
                VideoManagerModule.performOnPlayerView$lambda$0(this.f7704q, reactTag, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performOnPlayerView$lambda$0(VideoManagerModule videoManagerModule, int i10, Function1 function1) {
        try {
            UIManager uIManagerG = J0.g(videoManagerModule.getReactApplicationContext(), 1);
            View viewResolveView = uIManagerG != null ? uIManagerG.resolveView(i10) : null;
            if (viewResolveView instanceof P) {
                function1.invoke(viewResolveView);
            } else {
                function1.invoke(null);
            }
        } catch (Exception unused) {
            function1.invoke(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E seekCmd$lambda$2(float f10, P p10) {
        if (p10 != null) {
            p10.t2(a.c(f10 * 1000.0f));
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setFullScreenCmd$lambda$4(boolean z10, P p10) {
        if (p10 != null) {
            p10.setFullscreen(z10);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setPlayerPauseStateCmd$lambda$1(Boolean bool, P p10) {
        if (p10 != null) {
            l.d(bool);
            p10.setPausedModifier(bool.booleanValue());
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setSourceCmd$lambda$7(ReadableMap readableMap, VideoManagerModule videoManagerModule, P p10) {
        if (p10 != null) {
            i.Companion companion = i.INSTANCE;
            ReactApplicationContext reactApplicationContext = videoManagerModule.getReactApplicationContext();
            l.f(reactApplicationContext, "getReactApplicationContext(...)");
            p10.setSrc(companion.c(readableMap, reactApplicationContext));
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setVolumeCmd$lambda$3(float f10, P p10) {
        if (p10 != null) {
            p10.setVolumeModifier(f10);
        }
        return E.f45250a;
    }

    @ReactMethod
    public final void enterPictureInPictureCmd(int reactTag) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.enterPictureInPictureCmd$lambda$5((P) obj);
            }
        });
    }

    @ReactMethod
    public final void exitPictureInPictureCmd(int reactTag) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.exitPictureInPictureCmd$lambda$6((P) obj);
            }
        });
    }

    @ReactMethod
    public final void getCurrentPosition(int reactTag, final Promise promise) {
        l.g(promise, "promise");
        performOnPlayerView(reactTag, new Function1() { // from class: R3.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.getCurrentPosition$lambda$8(promise, (P) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public final void seekCmd(int reactTag, final float time, float tolerance) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.seekCmd$lambda$2(time, (P) obj);
            }
        });
    }

    @ReactMethod
    public final void setFullScreenCmd(int reactTag, final boolean fullScreen) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setFullScreenCmd$lambda$4(fullScreen, (P) obj);
            }
        });
    }

    @ReactMethod
    public final void setPlayerPauseStateCmd(int reactTag, final Boolean paused) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setPlayerPauseStateCmd$lambda$1(paused, (P) obj);
            }
        });
    }

    @ReactMethod
    public final void setSourceCmd(int reactTag, final ReadableMap source) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setSourceCmd$lambda$7(source, this, (P) obj);
            }
        });
    }

    @ReactMethod
    public final void setVolumeCmd(int reactTag, final float volume) {
        performOnPlayerView(reactTag, new Function1() { // from class: R3.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setVolumeCmd$lambda$3(volume, (P) obj);
            }
        });
    }
}
