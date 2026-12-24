package p342w2;

import android.os.Bundle;
import androidx.p018lifecycle.AbstractC1440j;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SavedStateRegistryController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"Lw2/e;", "", "Lw2/f;", "owner", "<init>", "(Lw2/f;)V", "Lqc/E;", "c", "()V", "Landroid/os/Bundle;", "savedState", "d", "(Landroid/os/Bundle;)V", "outBundle", "e", "a", "Lw2/f;", "Lw2/d;", "b", "Lw2/d;", "()Lw2/d;", "savedStateRegistry", "", "Z", "attached", "savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d savedStateRegistry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean attached;

    /* JADX INFO: renamed from: w2.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SavedStateRegistryController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lw2/e$a;", "", "<init>", "()V", "Lw2/f;", "owner", "Lw2/e;", "a", "(Lw2/f;)Lw2/e;", "savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(f owner) {
            l.g(owner, "owner");
            return new e(owner, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ e(f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public static final e a(f fVar) {
        return INSTANCE.a(fVar);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    public final void c() {
        AbstractC1440j abstractC1440jP = this.owner.p();
        if (abstractC1440jP.getState() != AbstractC1440j.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        abstractC1440jP.a(new b(this.owner));
        this.savedStateRegistry.e(abstractC1440jP);
        this.attached = true;
    }

    public final void d(Bundle savedState) {
        if (!this.attached) {
            c();
        }
        AbstractC1440j abstractC1440jP = this.owner.p();
        if (!abstractC1440jP.getState().d(AbstractC1440j.b.STARTED)) {
            this.savedStateRegistry.f(savedState);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + abstractC1440jP.getState()).toString());
    }

    public final void e(Bundle outBundle) {
        l.g(outBundle, "outBundle");
        this.savedStateRegistry.g(outBundle);
    }

    private e(f fVar) {
        this.owner = fVar;
        this.savedStateRegistry = new d();
    }
}
