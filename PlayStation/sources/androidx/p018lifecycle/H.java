package androidx.p018lifecycle;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p342w2.d;

/* JADX INFO: compiled from: SavedStateHandleController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/lifecycle/H;", "Landroidx/lifecycle/l;", "Ljava/io/Closeable;", "", "key", "Landroidx/lifecycle/F;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/F;)V", "Lw2/d;", "registry", "Landroidx/lifecycle/j;", "lifecycle", "Lqc/E;", "c", "(Lw2/d;Landroidx/lifecycle/j;)V", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "close", "()V", "q", "Ljava/lang/String;", "u", "Landroidx/lifecycle/F;", "t", "()Landroidx/lifecycle/F;", "", "<set-?>", "v", "Z", "A", "()Z", "isAttached", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class H implements InterfaceC1442l, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final F handle;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isAttached;

    public H(String key, F handle) {
        l.g(key, "key");
        l.g(handle, "handle");
        this.key = key;
        this.handle = handle;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    public final void c(d registry, AbstractC1440j lifecycle) {
        l.g(registry, "registry");
        l.g(lifecycle, "lifecycle");
        if (this.isAttached) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.isAttached = true;
        lifecycle.a(this);
        registry.h(this.key, this.handle.getSavedStateProvider());
    }

    @Override // androidx.p018lifecycle.InterfaceC1442l
    public void p(InterfaceC1444n source, AbstractC1440j.a event) {
        l.g(source, "source");
        l.g(event, "event");
        if (event == AbstractC1440j.a.ON_DESTROY) {
            this.isAttached = false;
            source.p().c(this);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final F getHandle() {
        return this.handle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
