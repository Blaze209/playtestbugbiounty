package androidx.p018lifecycle;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/G;", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/J;", "provider", "<init>", "(Landroidx/lifecycle/J;)V", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "q", "Landroidx/lifecycle/J;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class G implements InterfaceC1442l {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final J provider;

    public G(J provider) {
        l.g(provider, "provider");
        this.provider = provider;
    }

    @Override // androidx.p018lifecycle.InterfaceC1442l
    public void p(InterfaceC1444n source, AbstractC1440j.a event) {
        l.g(source, "source");
        l.g(event, "event");
        if (event == AbstractC1440j.a.ON_CREATE) {
            source.p().c(this);
            this.provider.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
