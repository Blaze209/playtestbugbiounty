package Vb;

import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.swmansion.rnscreens.A;
import com.swmansion.rnscreens.C2101t;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: ScreenEventEmitter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\bJ%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"LVb/i;", "", "Lcom/swmansion/rnscreens/t;", "screen", "<init>", "(Lcom/swmansion/rnscreens/t;)V", "Lqc/E;", "c", "()Lqc/E;", "a", "d", "b", "", ReactProgressBarViewManager.PROP_PROGRESS, "", "isExitAnimation", "isGoingForward", "e", "(FZZ)V", "Lcom/swmansion/rnscreens/t;", "getScreen", "()Lcom/swmansion/rnscreens/t;", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "f", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "reactEventDispatcher", "", "g", "()I", "reactSurfaceId", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2101t screen;

    public i(C2101t screen) {
        kotlin.jvm.internal.l.g(screen, "screen");
        this.screen = screen;
    }

    public final E a() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.c(new f(g(), this.screen.getId()));
        return E.f45250a;
    }

    public final E b() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.c(new g(g(), this.screen.getId()));
        return E.f45250a;
    }

    public final E c() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.c(new k(g(), this.screen.getId()));
        return E.f45250a;
    }

    public final E d() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.c(new l(g(), this.screen.getId()));
        return E.f45250a;
    }

    public final void e(float progress, boolean isExitAnimation, boolean isGoingForward) {
        float fJ = Lc.g.j(progress, 0.0f, 1.0f);
        short sA = A.INSTANCE.a(fJ);
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF != null) {
            eventDispatcherF.c(new j(g(), this.screen.getId(), fJ, isExitAnimation, isGoingForward, sA));
        }
    }

    public final EventDispatcher f() {
        return this.screen.getReactEventDispatcher();
    }

    public final int g() {
        return J0.f(this.screen);
    }
}
