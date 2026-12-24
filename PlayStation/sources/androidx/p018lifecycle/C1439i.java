package androidx.p018lifecycle;

import android.os.Bundle;
import app.notifee.core.event.NotificationEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p342w2.d;
import p342w2.f;

/* JADX INFO: renamed from: androidx.lifecycle.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacySavedStateHandleController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/lifecycle/i;", "", "<init>", "()V", "Lw2/d;", "registry", "Landroidx/lifecycle/j;", "lifecycle", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/H;", "b", "(Lw2/d;Landroidx/lifecycle/j;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/H;", "Landroidx/lifecycle/P;", "viewModel", "Lqc/E;", "a", "(Landroidx/lifecycle/P;Lw2/d;Landroidx/lifecycle/j;)V", "c", "(Lw2/d;Landroidx/lifecycle/j;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C1439i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1439i f17196a = new C1439i();

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    /* JADX INFO: compiled from: LegacySavedStateHandleController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/i$a;", "Lw2/d$a;", "<init>", "()V", "Lw2/f;", "owner", "Lqc/E;", "a", "(Lw2/f;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a implements d.a {
        @Override // w2.d.a
        public void a(f owner) {
            l.g(owner, "owner");
            if (!(owner instanceof T)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            S sO = ((T) owner).o();
            d dVarA = owner.A();
            Iterator<String> it = sO.c().iterator();
            while (it.hasNext()) {
                P pB = sO.b(it.next());
                l.d(pB);
                C1439i.a(pB, dVarA, owner.p());
            }
            if (sO.c().isEmpty()) {
                return;
            }
            dVarA.i(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.i$b */
    /* JADX INFO: compiled from: LegacySavedStateHandleController.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/i$b", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b implements InterfaceC1442l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AbstractC1440j f17197q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f17198u;

        b(AbstractC1440j abstractC1440j, d dVar) {
            this.f17197q = abstractC1440j;
            this.f17198u = dVar;
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n source, AbstractC1440j.a event) {
            l.g(source, "source");
            l.g(event, "event");
            if (event == AbstractC1440j.a.ON_START) {
                this.f17197q.c(this);
                this.f17198u.i(a.class);
            }
        }
    }

    private C1439i() {
    }

    public static final void a(P viewModel, d registry, AbstractC1440j lifecycle) {
        l.g(viewModel, "viewModel");
        l.g(registry, "registry");
        l.g(lifecycle, "lifecycle");
        H h10 = (H) viewModel.c("androidx.lifecycle.savedstate.vm.tag");
        if (h10 == null || h10.getIsAttached()) {
            return;
        }
        h10.c(registry, lifecycle);
        f17196a.c(registry, lifecycle);
    }

    public static final H b(d registry, AbstractC1440j lifecycle, String key, Bundle defaultArgs) {
        l.g(registry, "registry");
        l.g(lifecycle, "lifecycle");
        l.d(key);
        H h10 = new H(key, F.INSTANCE.a(registry.b(key), defaultArgs));
        h10.c(registry, lifecycle);
        f17196a.c(registry, lifecycle);
        return h10;
    }

    private final void c(d registry, AbstractC1440j lifecycle) {
        AbstractC1440j.b state = lifecycle.getState();
        if (state == AbstractC1440j.b.INITIALIZED || state.d(AbstractC1440j.b.STARTED)) {
            registry.i(a.class);
        } else {
            lifecycle.a(new b(lifecycle, registry));
        }
    }
}
