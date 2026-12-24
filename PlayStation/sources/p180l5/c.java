package p180l5;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p180l5.a;

/* JADX INFO: compiled from: AnimationBackendDelegateWithInactivityCheck.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T extends p180l5.a> extends p180l5.b<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S4.b f39060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f39061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f39062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f39064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f39065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f39066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f39067m;

    /* JADX INFO: compiled from: AnimationBackendDelegateWithInactivityCheck.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                try {
                    c.this.f39062h = false;
                    if (!c.this.t()) {
                        c.this.u();
                    } else if (c.this.f39066l != null) {
                        c.this.f39066l.f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AnimationBackendDelegateWithInactivityCheck.java */
    public interface b {
        void f();
    }

    private c(T t10, b bVar, S4.b bVar2, ScheduledExecutorService scheduledExecutorService) {
        super(t10);
        this.f39062h = false;
        this.f39064j = 2000L;
        this.f39065k = 1000L;
        this.f39067m = new a();
        this.f39066l = bVar;
        this.f39060f = bVar2;
        this.f39061g = scheduledExecutorService;
    }

    public static <T extends p180l5.a & b> p180l5.b<T> r(T t10, S4.b bVar, ScheduledExecutorService scheduledExecutorService) {
        return s(t10, (b) t10, bVar, scheduledExecutorService);
    }

    public static <T extends p180l5.a> p180l5.b<T> s(T t10, b bVar, S4.b bVar2, ScheduledExecutorService scheduledExecutorService) {
        return new c(t10, bVar, bVar2, scheduledExecutorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        return this.f39060f.now() - this.f39063i > this.f39064j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u() {
        if (!this.f39062h) {
            this.f39062h = true;
            this.f39061g.schedule(this.f39067m, this.f39065k, TimeUnit.MILLISECONDS);
        }
    }

    @Override // p180l5.b, p180l5.a
    public boolean n(Drawable drawable, Canvas canvas, int i10) {
        this.f39063i = this.f39060f.now();
        boolean zN = super.n(drawable, canvas, i10);
        u();
        return zN;
    }
}
