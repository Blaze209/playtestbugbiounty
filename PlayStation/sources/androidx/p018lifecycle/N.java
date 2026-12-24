package androidx.p018lifecycle;

import android.os.Handler;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/N;", "", "Landroidx/lifecycle/n;", "provider", "<init>", "(Landroidx/lifecycle/n;)V", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "f", "(Landroidx/lifecycle/j$a;)V", "c", "()V", "b", "e", "d", "Landroidx/lifecycle/o;", "a", "Landroidx/lifecycle/o;", "registry", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/N$a;", "Landroidx/lifecycle/N$a;", "lastDispatchRunnable", "Landroidx/lifecycle/j;", "()Landroidx/lifecycle/j;", "lifecycle", "lifecycle-service_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1445o registry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a lastDispatchRunnable;

    /* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/N$a;", "Ljava/lang/Runnable;", "Landroidx/lifecycle/o;", "registry", "Landroidx/lifecycle/j$a;", "event", "<init>", "(Landroidx/lifecycle/o;Landroidx/lifecycle/j$a;)V", "Lqc/E;", "run", "()V", "q", "Landroidx/lifecycle/o;", "u", "Landroidx/lifecycle/j$a;", "getEvent", "()Landroidx/lifecycle/j$a;", "", "v", "Z", "wasExecuted", "lifecycle-service_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final C1445o registry;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final AbstractC1440j.a event;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private boolean wasExecuted;

        public a(C1445o registry, AbstractC1440j.a event) {
            l.g(registry, "registry");
            l.g(event, "event");
            this.registry = registry;
            this.event = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wasExecuted) {
                return;
            }
            this.registry.h(this.event);
            this.wasExecuted = true;
        }
    }

    public N(InterfaceC1444n provider) {
        l.g(provider, "provider");
        this.registry = new C1445o(provider);
        this.handler = new Handler();
    }

    private final void f(AbstractC1440j.a event) {
        a aVar = this.lastDispatchRunnable;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.registry, event);
        this.lastDispatchRunnable = aVar2;
        Handler handler = this.handler;
        l.d(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public AbstractC1440j a() {
        return this.registry;
    }

    public void b() {
        f(AbstractC1440j.a.ON_START);
    }

    public void c() {
        f(AbstractC1440j.a.ON_CREATE);
    }

    public void d() {
        f(AbstractC1440j.a.ON_STOP);
        f(AbstractC1440j.a.ON_DESTROY);
    }

    public void e() {
        f(AbstractC1440j.a.ON_START);
    }
}
