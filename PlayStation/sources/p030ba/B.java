package p030ba;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: PeriodicalFrameSender.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f22038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f22040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f22042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC1764y f22043f;

    /* JADX INFO: compiled from: PeriodicalFrameSender.java */
    private final class b extends TimerTask {
        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            B.this.d();
        }
    }

    public B(P p10, String str, InterfaceC1764y interfaceC1764y) {
        this.f22038a = p10;
        this.f22039b = str;
        this.f22043f = interfaceC1764y;
    }

    private W b() {
        return c(e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        synchronized (this) {
            try {
                if (this.f22042e != 0 && this.f22038a.B()) {
                    this.f22038a.L(b());
                    this.f22041d = g(this.f22040c, new b(), this.f22042e);
                    return;
                }
                this.f22041d = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private byte[] e() {
        InterfaceC1764y interfaceC1764y = this.f22043f;
        if (interfaceC1764y == null) {
            return null;
        }
        try {
            return interfaceC1764y.a();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g(Timer timer, b bVar, long j10) {
        try {
            timer.schedule(bVar, j10);
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    protected abstract W c(byte[] bArr);

    public long f() {
        long j10;
        synchronized (this) {
            j10 = this.f22042e;
        }
        return j10;
    }

    public void h(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        synchronized (this) {
            this.f22042e = j10;
        }
        if (j10 != 0 && this.f22038a.B()) {
            synchronized (this) {
                try {
                    if (this.f22040c == null) {
                        if (this.f22039b == null) {
                            this.f22040c = new Timer();
                        } else {
                            this.f22040c = new Timer(this.f22039b);
                        }
                    }
                    if (!this.f22041d) {
                        this.f22041d = g(this.f22040c, new b(), j10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void i() {
        h(f());
    }

    public void j() {
        synchronized (this) {
            try {
                Timer timer = this.f22040c;
                if (timer == null) {
                    return;
                }
                this.f22041d = false;
                timer.cancel();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
