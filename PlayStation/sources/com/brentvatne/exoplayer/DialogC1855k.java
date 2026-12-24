package com.brentvatne.exoplayer;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import androidx.core.view.i1;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FullScreenPlayerView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001RB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010#\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00132\b\u0010!\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b#\u0010$J5\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0014¢\u0006\u0004\b,\u0010\u0012J\u000f\u0010-\u001a\u00020\u0010H\u0014¢\u0006\u0004\b-\u0010\u0012J\r\u0010.\u001a\u00020\u0010¢\u0006\u0004\b.\u0010\u0012J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010N¨\u0006S"}, d2 = {"Lcom/brentvatne/exoplayer/k;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "Lcom/brentvatne/exoplayer/j;", "exoPlayerView", "Lcom/brentvatne/exoplayer/P;", "reactExoplayerView", "Landroidx/media3/ui/c;", "playerControlView", "La/F;", "onBackPressedCallback", "LO3/e;", "controlsConfig", "<init>", "(Landroid/content/Context;Lcom/brentvatne/exoplayer/j;Lcom/brentvatne/exoplayer/P;Landroidx/media3/ui/c;La/F;LO3/e;)V", "Lqc/E;", "f", "()V", "", "isFullscreen", "", "d", "(Z)I", "i", "(Landroidx/media3/ui/c;Z)V", "Landroid/widget/FrameLayout$LayoutParams;", "c", "()Landroid/widget/FrameLayout$LayoutParams;", "Landroidx/core/view/i1;", "inset", "type", "shouldHide", "initialVisibility", "systemBarsBehavior", "g", "(Landroidx/core/view/i1;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Landroid/view/Window;", "window", "hideNavigationBarOnFullScreenMode", "hideNotificationBarOnFullScreenMode", "k", "(Landroid/view/Window;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "j", "onStart", "onStop", "e", "onAttachedToWindow", "q", "Lcom/brentvatne/exoplayer/j;", "u", "Lcom/brentvatne/exoplayer/P;", "v", "Landroidx/media3/ui/c;", "w", "La/F;", "x", "LO3/e;", "Landroid/view/ViewGroup;", "y", "Landroid/view/ViewGroup;", "parent", "Landroid/widget/FrameLayout;", "z", "Landroid/widget/FrameLayout;", "containerView", "Landroid/os/Handler;", "A", "Landroid/os/Handler;", "mKeepScreenOnHandler", "Lcom/brentvatne/exoplayer/k$a;", "B", "Lcom/brentvatne/exoplayer/k$a;", "mKeepScreenOnUpdater", "C", "Ljava/lang/Integer;", "initialSystemBarsBehavior", "D", "Ljava/lang/Boolean;", "initialNavigationBarIsVisible", "E", "initialNotificationBarIsVisible", "a", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"PrivateResource"})
public final class DialogC1855k extends Dialog {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Handler mKeepScreenOnHandler;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final a mKeepScreenOnUpdater;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Integer initialSystemBarsBehavior;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private Boolean initialNavigationBarIsVisible;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Boolean initialNotificationBarIsVisible;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C1854j exoPlayerView;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final P reactExoplayerView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final androidx.media3.ui.c playerControlView;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final p002a.F onBackPressedCallback;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final O3.e controlsConfig;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ViewGroup parent;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final FrameLayout containerView;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.k$a */
    /* JADX INFO: compiled from: FullScreenPlayerView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/brentvatne/exoplayer/k$a;", "Ljava/lang/Runnable;", "Lcom/brentvatne/exoplayer/k;", "fullScreenPlayerView", "<init>", "(Lcom/brentvatne/exoplayer/k;)V", "Lqc/E;", "run", "()V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "q", "Ljava/lang/ref/WeakReference;", "mFullscreenPlayer", "u", "a", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<DialogC1855k> mFullscreenPlayer;

        public a(DialogC1855k fullScreenPlayerView) {
            kotlin.jvm.internal.l.g(fullScreenPlayerView, "fullScreenPlayerView");
            this.mFullscreenPlayer = new WeakReference<>(fullScreenPlayerView);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DialogC1855k dialogC1855k = this.mFullscreenPlayer.get();
                if (dialogC1855k != null) {
                    Window window = dialogC1855k.getWindow();
                    if (window != null) {
                        if (dialogC1855k.exoPlayerView.i()) {
                            window.addFlags(128);
                        } else {
                            window.clearFlags(128);
                        }
                    }
                    dialogC1855k.mKeepScreenOnHandler.postDelayed(this, 200L);
                }
            } catch (Exception e10) {
                Q3.a.b("ExoPlayer Exception", "Failed to flag FLAG_KEEP_SCREEN_ON on fullscreen.");
                Q3.a.b("ExoPlayer Exception", e10.toString());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1855k(Context context, C1854j exoPlayerView, P reactExoplayerView, androidx.media3.ui.c cVar, p002a.F onBackPressedCallback, O3.e controlsConfig) {
        super(context, R.style.Theme.Black.NoTitleBar);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(exoPlayerView, "exoPlayerView");
        kotlin.jvm.internal.l.g(reactExoplayerView, "reactExoplayerView");
        kotlin.jvm.internal.l.g(onBackPressedCallback, "onBackPressedCallback");
        kotlin.jvm.internal.l.g(controlsConfig, "controlsConfig");
        this.exoPlayerView = exoPlayerView;
        this.reactExoplayerView = reactExoplayerView;
        this.playerControlView = cVar;
        this.onBackPressedCallback = onBackPressedCallback;
        this.controlsConfig = controlsConfig;
        FrameLayout frameLayout = new FrameLayout(context);
        this.containerView = frameLayout;
        this.mKeepScreenOnHandler = new Handler(Looper.getMainLooper());
        this.mKeepScreenOnUpdater = new a(this);
        setContentView(frameLayout, c());
        Window window = getWindow();
        if (window != null) {
            this.initialSystemBarsBehavior = Integer.valueOf(new i1(window, window.getDecorView()).a());
            H0 h0G = C1382f0.G(window.getDecorView());
            boolean z10 = false;
            this.initialNavigationBarIsVisible = Boolean.valueOf(h0G != null && h0G.q(H0.m.e()));
            H0 h0G2 = C1382f0.G(window.getDecorView());
            if (h0G2 != null && h0G2.q(H0.m.f())) {
                z10 = true;
            }
            this.initialNotificationBarIsVisible = Boolean.valueOf(z10);
        }
    }

    private final FrameLayout.LayoutParams c() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, 0);
        return layoutParams;
    }

    private final int d(boolean isFullscreen) {
        return isFullscreen ? p237p2.h.f42294b : p237p2.h.f42293a;
    }

    private final void f() {
        Window window = getWindow();
        if (window != null) {
            k(window, this.initialNavigationBarIsVisible, this.initialNotificationBarIsVisible, this.initialSystemBarsBehavior);
        }
    }

    private final void g(i1 inset, int type, Boolean shouldHide, Boolean initialVisibility, Integer systemBarsBehavior) {
        if (shouldHide != null) {
            if (kotlin.jvm.internal.l.c(shouldHide, initialVisibility)) {
                shouldHide = null;
            }
            if (shouldHide != null) {
                if (!shouldHide.booleanValue()) {
                    inset.f(type);
                    return;
                }
                inset.b(type);
                if (systemBarsBehavior != null) {
                    inset.e(systemBarsBehavior.intValue());
                }
            }
        }
    }

    static /* synthetic */ void h(DialogC1855k dialogC1855k, i1 i1Var, int i10, Boolean bool, Boolean bool2, Integer num, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            num = null;
        }
        dialogC1855k.g(i1Var, i10, bool, bool2, num);
    }

    private final void i(androidx.media3.ui.c playerControlView, boolean isFullscreen) {
        ImageButton imageButton = (ImageButton) playerControlView.findViewById(R3.a.f7681c);
        if (imageButton != null) {
            int iD = d(isFullscreen);
            String string = isFullscreen ? getContext().getString(p237p2.l.f42322b) : getContext().getString(p237p2.l.f42321a);
            kotlin.jvm.internal.l.d(string);
            imageButton.setImageResource(iD);
            imageButton.setContentDescription(string);
        }
    }

    private final void j() {
        Window window = getWindow();
        if (window != null) {
            k(window, Boolean.valueOf(this.controlsConfig.getHideNavigationBarOnFullScreenMode()), Boolean.valueOf(this.controlsConfig.getHideNotificationBarOnFullScreenMode()), 2);
        }
        if (this.controlsConfig.getHideNotificationBarOnFullScreenMode()) {
            androidx.media3.ui.c cVar = this.playerControlView;
            LinearLayout linearLayout = cVar != null ? (LinearLayout) cVar.findViewById(R3.a.f7682d) : null;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                kotlin.jvm.internal.l.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = 40;
                linearLayout.setLayoutParams(layoutParams2);
            }
        }
    }

    private final void k(Window window, Boolean hideNavigationBarOnFullScreenMode, Boolean hideNotificationBarOnFullScreenMode, Integer systemBarsBehavior) {
        i1 i1Var = new i1(window, window.getDecorView());
        g(i1Var, H0.m.e(), hideNavigationBarOnFullScreenMode, this.initialNavigationBarIsVisible, systemBarsBehavior);
        h(this, i1Var, H0.m.f(), hideNotificationBarOnFullScreenMode, this.initialNotificationBarIsVisible, null, 16, null);
    }

    public final void e() {
        int childCount = this.containerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (this.containerView.getChildAt(i10) != this.exoPlayerView) {
                this.containerView.getChildAt(i10).setVisibility(8);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.reactExoplayerView.getPreventsDisplaySleepDuringVideoPlayback()) {
            this.mKeepScreenOnHandler.post(this.mKeepScreenOnUpdater);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        ViewGroup viewGroup = (ViewGroup) this.exoPlayerView.getParent();
        this.parent = viewGroup;
        if (viewGroup != null) {
            viewGroup.removeView(this.exoPlayerView);
        }
        this.containerView.addView(this.exoPlayerView, c());
        androidx.media3.ui.c cVar = this.playerControlView;
        if (cVar != null) {
            i(cVar, true);
            ViewGroup viewGroup2 = this.parent;
            if (viewGroup2 != null) {
                viewGroup2.removeView(cVar);
            }
            this.containerView.addView(cVar, c());
        }
        j();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.mKeepScreenOnHandler.removeCallbacks(this.mKeepScreenOnUpdater);
        this.containerView.removeView(this.exoPlayerView);
        ViewGroup viewGroup = this.parent;
        if (viewGroup != null) {
            viewGroup.addView(this.exoPlayerView, c());
        }
        androidx.media3.ui.c cVar = this.playerControlView;
        if (cVar != null) {
            i(cVar, false);
            this.containerView.removeView(cVar);
            ViewGroup viewGroup2 = this.parent;
            if (viewGroup2 != null) {
                viewGroup2.addView(cVar, c());
            }
        }
        ViewGroup viewGroup3 = this.parent;
        if (viewGroup3 != null) {
            viewGroup3.requestLayout();
        }
        this.parent = null;
        this.onBackPressedCallback.d();
        f();
    }
}
