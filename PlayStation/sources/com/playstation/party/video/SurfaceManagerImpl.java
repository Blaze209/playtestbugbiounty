package com.playstation.party.video;

import F6.a;
import android.view.Surface;
import android.view.SurfaceView;
import android.widget.RelativeLayout;
import com.facebook.react.uimanager.D0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p262qc.E;
import p262qc.t;
import p277rc.I;
import p290sa.b;

/* JADX INFO: compiled from: SurfaceManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR2\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00070$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%R$\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\t0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010%R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00070$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0018\u00101\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/playstation/party/video/SurfaceManagerImpl;", "", "<init>", "()V", "Lqc/E;", "onStartCreateViewInstance", "onEndCreateViewInstance", "Lsa/b;", "shareScreenSurfaceHolder", "Landroid/view/SurfaceView;", "surfaceView", "e", "(Lsa/b;Landroid/view/SurfaceView;)V", "", "screenDisplayMode", "Landroid/view/Surface;", "s", "c", "(Ljava/lang/String;Landroid/view/Surface;)V", "b", "()Landroid/view/Surface;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "Landroid/widget/RelativeLayout;", "a", "(Lcom/facebook/react/uimanager/D0;)Landroid/widget/RelativeLayout;", "view", "setScreenDisplayMode", "(Landroid/widget/RelativeLayout;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getSurfaceCallback", "()Lkotlin/jvm/functions/Function1;", "d", "(Lkotlin/jvm/functions/Function1;)V", "surfaceCallback", "", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "displayModeSurfaceHolderMap", "viewSurfaceViewMap", "f", "viewSurfaceHolderMap", "g", "Lcom/facebook/react/uimanager/D0;", "themedReactContext", "h", "Ljava/lang/String;", "currentScreenDisplayMode", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurfaceManagerImpl {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Function1<? super Surface, E> surfaceCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static D0 themedReactContext;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static String currentScreenDisplayMode;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SurfaceManagerImpl f29503a = new SurfaceManagerImpl();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static Map<String, Surface> map = I.m(t.a("Other", null), t.a("Room", null), t.a("Full", null));

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static Map<String, b> displayModeSurfaceHolderMap = I.m(t.a("Other", null), t.a("Room", null), t.a("Full", null));

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static Map<RelativeLayout, SurfaceView> viewSurfaceViewMap = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static Map<RelativeLayout, b> viewSurfaceHolderMap = new LinkedHashMap();

    private SurfaceManagerImpl() {
    }

    private final void e(b shareScreenSurfaceHolder, SurfaceView surfaceView) {
        shareScreenSurfaceHolder.b(surfaceView != null ? surfaceView.getHolder() : null);
    }

    private final native void onEndCreateViewInstance();

    private final native void onStartCreateViewInstance();

    public final RelativeLayout a(D0 reactContext) {
        l.g(reactContext, "reactContext");
        onStartCreateViewInstance();
        SurfaceView surfaceView = new SurfaceView(reactContext);
        b bVar = new b();
        surfaceView.getHolder().addCallback(bVar);
        e(bVar, surfaceView);
        RelativeLayout relativeLayout = new RelativeLayout(reactContext);
        viewSurfaceHolderMap.put(relativeLayout, bVar);
        viewSurfaceViewMap.put(relativeLayout, surfaceView);
        relativeLayout.addView(surfaceView);
        themedReactContext = reactContext;
        onEndCreateViewInstance();
        return relativeLayout;
    }

    public final Surface b() {
        return map.get(currentScreenDisplayMode);
    }

    public final void c(String screenDisplayMode, Surface s10) {
        l.g(screenDisplayMode, "screenDisplayMode");
        C3028c.f40820a.a("setSurface: " + screenDisplayMode + " " + s10);
        map.put(screenDisplayMode, s10);
        Surface surface = map.get("Full");
        if (surface == null && (surface = map.get("Room")) == null) {
            surface = map.get("Other");
        }
        Function1<? super Surface, E> function1 = surfaceCallback;
        if (function1 != null) {
            function1.invoke(surface);
        }
    }

    public final void d(Function1<? super Surface, E> function1) {
        surfaceCallback = function1;
    }

    @a(name = "screenDisplayMode")
    public final void setScreenDisplayMode(RelativeLayout view, String screenDisplayMode) {
        l.g(view, "view");
        l.g(screenDisplayMode, "screenDisplayMode");
        currentScreenDisplayMode = screenDisplayMode;
        if (viewSurfaceHolderMap.containsKey(view)) {
            b bVar = viewSurfaceHolderMap.get(view);
            if (bVar != null) {
                bVar.a(screenDisplayMode);
            }
            displayModeSurfaceHolderMap.put(screenDisplayMode, viewSurfaceHolderMap.get(view));
            if (l.c(screenDisplayMode, "Other")) {
                SurfaceView surfaceView = viewSurfaceViewMap.get(view);
                if (surfaceView != null) {
                    surfaceView.setClipToOutline(true);
                }
                SurfaceView surfaceView2 = viewSurfaceViewMap.get(view);
                if (surfaceView2 != null) {
                    surfaceView2.setOutlineProvider(new p290sa.a());
                }
            }
        }
    }
}
