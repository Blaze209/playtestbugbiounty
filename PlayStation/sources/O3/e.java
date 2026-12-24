package O3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ControlsConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\nR\"\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u0018\u0010\nR\"\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u001e\u0010\nR\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR\"\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b#\u0010\nR\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b%\u0010\nR\"\u0010(\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b'\u0010\nR$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00102\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0006\u001a\u0004\b*\u0010\b\"\u0004\b1\u0010\nR\"\u00109\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b4\u00106\"\u0004\b7\u00108¨\u0006:"}, d2 = {"LO3/e;", "", "<init>", "()V", "", "a", "Z", "k", "()Z", "y", "(Z)V", "hideSeekBar", "b", "o", "hideDuration", "c", "h", "v", "hidePosition", "d", "g", "u", "hidePlayPause", "e", "p", "hideForward", "f", "j", "x", "hideRewind", "s", "hideNext", "i", "w", "hidePrevious", "q", "hideFullscreen", "r", "hideNavigationBarOnFullScreenMode", "t", "hideNotificationBarOnFullScreenMode", "", "l", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "A", "(Ljava/lang/String;)V", "liveLabel", "z", "hideSettingButton", "", "n", "I", "()I", "B", "(I)V", "seekIncrementMS", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean hideSeekBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hideDuration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hidePosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hidePlayPause;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean hideForward;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hideRewind;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean hideNext;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean hidePrevious;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean hideFullscreen;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String liveLabel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean hideNavigationBarOnFullScreenMode = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean hideNotificationBarOnFullScreenMode = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean hideSettingButton = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int seekIncrementMS = 10000;

    /* JADX INFO: renamed from: O3.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ControlsConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LO3/e$a;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "controlsConfig", "LO3/e;", "a", "(Lcom/facebook/react/bridge/ReadableMap;)LO3/e;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(ReadableMap controlsConfig) {
            e eVar = new e();
            if (controlsConfig != null) {
                eVar.y(Q3.b.b(controlsConfig, "hideSeekBar", false));
                eVar.o(Q3.b.b(controlsConfig, "hideDuration", false));
                eVar.v(Q3.b.b(controlsConfig, "hidePosition", false));
                eVar.u(Q3.b.b(controlsConfig, "hidePlayPause", false));
                eVar.p(Q3.b.b(controlsConfig, "hideForward", false));
                eVar.x(Q3.b.b(controlsConfig, "hideRewind", false));
                eVar.s(Q3.b.b(controlsConfig, "hideNext", false));
                eVar.w(Q3.b.b(controlsConfig, "hidePrevious", false));
                eVar.q(Q3.b.b(controlsConfig, "hideFullscreen", false));
                eVar.B(Q3.b.e(controlsConfig, "seekIncrementMS", 10000));
                eVar.r(Q3.b.b(controlsConfig, "hideNavigationBarOnFullScreenMode", true));
                eVar.t(Q3.b.b(controlsConfig, "hideNotificationBarOnFullScreenMode", true));
                eVar.A(Q3.b.h(controlsConfig, "liveLabel", null));
                eVar.z(Q3.b.b(controlsConfig, "hideSettingButton", true));
            }
            return eVar;
        }

        private Companion() {
        }
    }

    public final void A(String str) {
        this.liveLabel = str;
    }

    public final void B(int i10) {
        this.seekIncrementMS = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHideDuration() {
        return this.hideDuration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHideForward() {
        return this.hideForward;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHideFullscreen() {
        return this.hideFullscreen;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getHideNavigationBarOnFullScreenMode() {
        return this.hideNavigationBarOnFullScreenMode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getHideNext() {
        return this.hideNext;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getHideNotificationBarOnFullScreenMode() {
        return this.hideNotificationBarOnFullScreenMode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getHidePlayPause() {
        return this.hidePlayPause;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getHidePosition() {
        return this.hidePosition;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getHidePrevious() {
        return this.hidePrevious;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getHideRewind() {
        return this.hideRewind;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getHideSeekBar() {
        return this.hideSeekBar;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getHideSettingButton() {
        return this.hideSettingButton;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getLiveLabel() {
        return this.liveLabel;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getSeekIncrementMS() {
        return this.seekIncrementMS;
    }

    public final void o(boolean z10) {
        this.hideDuration = z10;
    }

    public final void p(boolean z10) {
        this.hideForward = z10;
    }

    public final void q(boolean z10) {
        this.hideFullscreen = z10;
    }

    public final void r(boolean z10) {
        this.hideNavigationBarOnFullScreenMode = z10;
    }

    public final void s(boolean z10) {
        this.hideNext = z10;
    }

    public final void t(boolean z10) {
        this.hideNotificationBarOnFullScreenMode = z10;
    }

    public final void u(boolean z10) {
        this.hidePlayPause = z10;
    }

    public final void v(boolean z10) {
        this.hidePosition = z10;
    }

    public final void w(boolean z10) {
        this.hidePrevious = z10;
    }

    public final void x(boolean z10) {
        this.hideRewind = z10;
    }

    public final void y(boolean z10) {
        this.hideSeekBar = z10;
    }

    public final void z(boolean z10) {
        this.hideSettingButton = z10;
    }
}
