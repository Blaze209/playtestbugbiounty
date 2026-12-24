package com.brentvatne.exoplayer;

import T8.AbstractC1093y;
import T8.e0;
import Z0.C1276u;
import Z0.InterfaceC1258b;
import Z0.h0;
import Z0.l0;
import android.R;
import android.content.Context;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.SubtitleView;
import java.util.List;
import kotlin.Metadata;
import p037c1.C1774a;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExoPlayerView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0002^_B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\tJ\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0016J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010@\u001a\u00060=R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010\u0017\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bJ\u0010K\u0012\u0004\bL\u0010\tR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010V\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010N\u001a\u0004\bS\u0010T\"\u0004\bU\u0010(R\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0011\u0010\\\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b[\u0010T¨\u0006`"}, d2 = {"Lcom/brentvatne/exoplayer/j;", "Landroid/widget/FrameLayout;", "LZ0/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "f", "()V", "k", "LZ0/h0;", "tracks", "l", "(LZ0/h0;)V", "LO3/j;", "style", "setSubtitleStyle", "(LO3/j;)V", "", "color", "setShutterColor", "(I)V", "viewType", "n", "g", "m", "requestLayout", "Landroid/view/ViewGroup;", "getAdViewGroup", "()Landroid/view/ViewGroup;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "setPlayer", "(Landroidx/media3/exoplayer/ExoPlayer;)V", "resizeMode", "setResizeMode", "", "hideShutterView", "setHideShutterView", "(Z)V", "h", "q", "Landroid/content/Context;", "Landroid/view/View;", "value", "u", "Landroid/view/View;", "getSurfaceView", "()Landroid/view/View;", "surfaceView", "v", "shutterView", "Landroidx/media3/ui/SubtitleView;", "w", "Landroidx/media3/ui/SubtitleView;", "subtitleLayout", "Lcom/brentvatne/exoplayer/a;", "x", "Lcom/brentvatne/exoplayer/a;", "layout", "Lcom/brentvatne/exoplayer/j$b;", "y", "Lcom/brentvatne/exoplayer/j$b;", "componentListener", "z", "Landroidx/media3/exoplayer/ExoPlayer;", "Landroid/view/ViewGroup$LayoutParams;", "A", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "B", "Landroid/widget/FrameLayout;", "adOverlayFrameLayout", "C", "I", "getViewType$annotations", "D", "Z", "E", "LO3/j;", "localStyle", "F", "getAdsShown", "()Z", "setAdsShown", "adsShown", "Ljava/lang/Runnable;", "G", "Ljava/lang/Runnable;", "measureAndLayout", "i", "isPlaying", "H", "b", "a", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1854j extends FrameLayout implements InterfaceC1258b {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private ViewGroup.LayoutParams layoutParams;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private FrameLayout adOverlayFrameLayout;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private int viewType;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean hideShutterView;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private O3.j localStyle;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean adsShown;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final Runnable measureAndLayout;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private View surfaceView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private View shutterView;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private SubtitleView subtitleLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private C1845a layout;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private b componentListener;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.j$b */
    /* JADX INFO: compiled from: ExoPlayerView.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/brentvatne/exoplayer/j$b;", "LZ0/N$d;", "<init>", "(Lcom/brentvatne/exoplayer/j;)V", "", "Lb1/a;", "cues", "Lqc/E;", "u", "(Ljava/util/List;)V", "LZ0/l0;", "videoSize", "a", "(LZ0/l0;)V", "g0", "()V", "LZ0/h0;", "tracks", "h0", "(LZ0/h0;)V", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b implements Z0.N.d {
        public b() {
        }

        @Override // Z0.N.d
        public void a(l0 videoSize) {
            ExoPlayer exoPlayer;
            kotlin.jvm.internal.l.g(videoSize, "videoSize");
            if (videoSize.f12249b == 0 || videoSize.f12248a == 0 || (exoPlayer = C1854j.this.player) == null) {
                return;
            }
            C1854j.this.l(exoPlayer.h0());
        }

        @Override // Z0.N.d
        public void g0() {
            C1854j.this.shutterView.setVisibility(4);
        }

        @Override // Z0.N.d
        public void h0(h0 tracks) {
            kotlin.jvm.internal.l.g(tracks, "tracks");
            C1854j.this.l(tracks);
        }

        @Override // Z0.N.d
        public void u(List<p021b1.a> cues) {
            kotlin.jvm.internal.l.g(cues, "cues");
            C1854j.this.subtitleLayout.setCues(cues);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1854j(Context context) {
        super(context, null, 0);
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
        this.layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.viewType = 1;
        this.localStyle = new O3.j();
        this.componentListener = new b();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        C1845a c1845a = new C1845a(context);
        this.layout = c1845a;
        c1845a.setLayoutParams(layoutParams);
        View view = new View(context);
        this.shutterView = view;
        view.setLayoutParams(this.layoutParams);
        this.shutterView.setBackgroundColor(androidx.core.content.b.c(context, R.color.black));
        SubtitleView subtitleView = new SubtitleView(context);
        this.subtitleLayout = subtitleView;
        subtitleView.setLayoutParams(this.layoutParams);
        this.subtitleLayout.e();
        this.subtitleLayout.f();
        n(this.viewType);
        this.layout.addView(this.shutterView, 1, this.layoutParams);
        if (this.localStyle.getSubtitlesFollowVideo()) {
            this.layout.addView(this.subtitleLayout, this.layoutParams);
        }
        addViewInLayout(this.layout, 0, layoutParams);
        if (!this.localStyle.getSubtitlesFollowVideo()) {
            addViewInLayout(this.subtitleLayout, 1, this.layoutParams);
        }
        this.measureAndLayout = new Runnable() { // from class: com.brentvatne.exoplayer.i
            @Override // java.lang.Runnable
            public final void run() {
                C1854j.j(this.f23166q);
            }
        };
    }

    private final void f() {
        View view = this.surfaceView;
        if (view instanceof TextureView) {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.M0((TextureView) view);
                return;
            }
            return;
        }
        if (view instanceof SurfaceView) {
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 != null) {
                exoPlayer2.T0((SurfaceView) view);
                return;
            }
            return;
        }
        Log.w("clearVideoView", "Unexpected surfaceView type: " + (view != null ? view.getClass().getName() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(C1854j c1854j) {
        c1854j.measure(View.MeasureSpec.makeMeasureSpec(c1854j.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c1854j.getHeight(), 1073741824));
        c1854j.layout(c1854j.getLeft(), c1854j.getTop(), c1854j.getRight(), c1854j.getBottom());
    }

    private final void k() {
        View view = this.surfaceView;
        if (view instanceof TextureView) {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.X0((TextureView) view);
                return;
            }
            return;
        }
        if (view instanceof SurfaceView) {
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 != null) {
                exoPlayer2.N0((SurfaceView) view);
                return;
            }
            return;
        }
        Log.w("setVideoView", "Unexpected surfaceView type: " + (view != null ? view.getClass().getName() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(h0 tracks) {
        if (tracks == null) {
            return;
        }
        AbstractC1093y<h0.a> abstractC1093yB = tracks.b();
        kotlin.jvm.internal.l.f(abstractC1093yB, "getGroups(...)");
        e0<h0.a> it = abstractC1093yB.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            h0.a next = it.next();
            if (next.f() == 2 && next.f12211a > 0) {
                C1276u c1276uD = next.d(0);
                kotlin.jvm.internal.l.f(c1276uD, "getTrackFormat(...)");
                if (c1276uD.f12343t > 0 || c1276uD.f12344u > 0) {
                    this.layout.b(c1276uD);
                    return;
                }
                return;
            }
        }
        m();
    }

    public final void g() {
        if (this.adsShown) {
            this.layout.removeView(this.adOverlayFrameLayout);
            this.adOverlayFrameLayout = null;
            this.adsShown = false;
        }
    }

    @Override // Z0.InterfaceC1258b
    public /* bridge */ /* synthetic */ List getAdOverlayInfos() {
        return super.getAdOverlayInfos();
    }

    public ViewGroup getAdViewGroup() {
        Object objG = C1774a.g(this.adOverlayFrameLayout, "exo_ad_overlay must be present for ad playback");
        kotlin.jvm.internal.l.f(objG, "checkNotNull(...)");
        return (ViewGroup) objG;
    }

    public final boolean getAdsShown() {
        return this.adsShown;
    }

    public final View getSurfaceView() {
        return this.surfaceView;
    }

    public final void h() {
        this.layout.a();
    }

    public final boolean i() {
        ExoPlayer exoPlayer = this.player;
        return (exoPlayer == null || exoPlayer == null || !exoPlayer.k0()) ? false : true;
    }

    public final void m() {
        this.shutterView.setVisibility(this.hideShutterView ? 4 : 0);
    }

    public final void n(int viewType) {
        boolean z10;
        this.viewType = viewType;
        boolean z11 = true;
        if (viewType == 0) {
            if (this.surfaceView instanceof TextureView) {
                z11 = false;
            } else {
                this.surfaceView = new TextureView(this.context);
            }
            View view = this.surfaceView;
            kotlin.jvm.internal.l.e(view, "null cannot be cast to non-null type android.view.TextureView");
            ((TextureView) view).setOpaque(false);
            z10 = z11;
        } else if (viewType == 1 || viewType == 2) {
            if (this.surfaceView instanceof SurfaceView) {
                z10 = false;
            } else {
                this.surfaceView = new SurfaceView(this.context);
                z10 = true;
            }
            View view2 = this.surfaceView;
            kotlin.jvm.internal.l.e(view2, "null cannot be cast to non-null type android.view.SurfaceView");
            ((SurfaceView) view2).setSecure(viewType == 2);
        } else {
            Q3.a.h("ExoPlayerView", "Unexpected texture view type: " + viewType);
            z10 = false;
        }
        if (z10) {
            View view3 = this.surfaceView;
            if (view3 != null) {
                view3.setLayoutParams(this.layoutParams);
            }
            if (this.layout.getChildAt(0) != null) {
                this.layout.removeViewAt(0);
            }
            this.layout.addView(this.surfaceView, 0, this.layoutParams);
            if (this.player != null) {
                k();
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.measureAndLayout);
    }

    public final void setAdsShown(boolean z10) {
        this.adsShown = z10;
    }

    public final void setHideShutterView(boolean hideShutterView) {
        this.hideShutterView = hideShutterView;
        m();
    }

    public final void setPlayer(ExoPlayer player) {
        if (kotlin.jvm.internal.l.c(this.player, player)) {
            return;
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            kotlin.jvm.internal.l.d(exoPlayer);
            exoPlayer.s0(this.componentListener);
            f();
        }
        this.player = player;
        m();
        if (player != null) {
            k();
            player.F(this.componentListener);
        }
    }

    public final void setResizeMode(int resizeMode) {
        if (this.layout.getResizeMode() != resizeMode) {
            this.layout.setResizeMode(resizeMode);
            post(this.measureAndLayout);
        }
    }

    public final void setShutterColor(int color) {
        this.shutterView.setBackgroundColor(color);
    }

    public final void setSubtitleStyle(O3.j style) {
        kotlin.jvm.internal.l.g(style, "style");
        this.subtitleLayout.e();
        this.subtitleLayout.f();
        if (style.getFontSize() > 0) {
            this.subtitleLayout.b(2, style.getFontSize());
        }
        this.subtitleLayout.setPadding(style.getPaddingLeft(), style.getPaddingTop(), style.getPaddingTop(), style.getPaddingBottom());
        if (style.getOpacity() == 0.0f) {
            this.subtitleLayout.setVisibility(8);
        } else {
            this.subtitleLayout.setAlpha(style.getOpacity());
            this.subtitleLayout.setVisibility(0);
        }
        if (this.localStyle.getSubtitlesFollowVideo() != style.getSubtitlesFollowVideo()) {
            if (style.getSubtitlesFollowVideo()) {
                removeViewInLayout(this.subtitleLayout);
                this.layout.addView(this.subtitleLayout, this.layoutParams);
            } else {
                this.layout.removeViewInLayout(this.subtitleLayout);
                addViewInLayout(this.subtitleLayout, 1, this.layoutParams, false);
            }
            requestLayout();
        }
        this.localStyle = style;
    }

    private static /* synthetic */ void getViewType$annotations() {
    }
}
