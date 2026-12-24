package G;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import p354x.C3236g0;
import p354x.X;

/* JADX INFO: compiled from: ScreenFlashWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001e"}, d2 = {"LG/j;", "Lx/X$i;", "screenFlash", "<init>", "(Lx/X$i;)V", "Lqc/E;", "e", "()V", "d", "", "expirationTimeMillis", "Lx/X$j;", "screenFlashListener", "a", "(JLx/X$j;)V", "clear", "h", "()Lx/X$i;", "f", "Lx/X$i;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "lock", "", "c", "Z", "isClearScreenFlashPending", "Lx/X$j;", "pendingListener", "camera-core_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class j implements X.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final X.i screenFlash;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isClearScreenFlashPending;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private X.j pendingListener;

    /* JADX INFO: renamed from: G.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenFlashWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LG/j$a;", "", "<init>", "()V", "Lx/X$i;", "screenFlash", "LG/j;", "a", "(Lx/X$i;)LG/j;", "", "TAG", "Ljava/lang/String;", "camera-core_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(X.i screenFlash) {
            return new j(screenFlash, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ j(X.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(j this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        synchronized (this$0.lock) {
            try {
                if (this$0.pendingListener == null) {
                    C3236g0.l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                this$0.e();
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        E e10;
        synchronized (this.lock) {
            try {
                if (this.isClearScreenFlashPending) {
                    X.i iVar = this.screenFlash;
                    if (iVar != null) {
                        iVar.clear();
                        e10 = E.f45250a;
                    } else {
                        e10 = null;
                    }
                    if (e10 == null) {
                        C3236g0.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    C3236g0.l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.isClearScreenFlashPending = false;
                E e11 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        synchronized (this.lock) {
            try {
                X.j jVar = this.pendingListener;
                if (jVar != null) {
                    jVar.a();
                }
                this.pendingListener = null;
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final j g(X.i iVar) {
        return INSTANCE.a(iVar);
    }

    @Override // x.X.i
    public void a(long expirationTimeMillis, X.j screenFlashListener) {
        E e10;
        kotlin.jvm.internal.l.g(screenFlashListener, "screenFlashListener");
        synchronized (this.lock) {
            this.isClearScreenFlashPending = true;
            this.pendingListener = screenFlashListener;
            E e11 = E.f45250a;
        }
        X.i iVar = this.screenFlash;
        if (iVar != null) {
            iVar.a(expirationTimeMillis, new X.j() { // from class: G.i
                @Override // x.X.j
                public final void a() {
                    j.c(this.f2655a);
                }
            });
            e10 = E.f45250a;
        } else {
            e10 = null;
        }
        if (e10 == null) {
            C3236g0.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            e();
        }
    }

    @Override // x.X.i
    public void clear() {
        d();
    }

    public final void f() {
        e();
        d();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final X.i getScreenFlash() {
        return this.screenFlash;
    }

    private j(X.i iVar) {
        this.screenFlash = iVar;
        this.lock = new Object();
    }
}
