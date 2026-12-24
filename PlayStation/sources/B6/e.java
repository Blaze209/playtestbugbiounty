package B6;

import android.os.Handler;
import android.os.Looper;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.D;
import ke.H;
import ke.I;
import ke.z;
import ze.C3376h;

/* JADX INFO: compiled from: ReconnectingWebSocket.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends I {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1001i = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1002a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f1004c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private H f1007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f1008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f1009h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1005d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1003b = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ReconnectingWebSocket.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.l();
        }
    }

    /* JADX INFO: compiled from: ReconnectingWebSocket.java */
    public interface b {
        void a();

        void onConnected();
    }

    /* JADX INFO: compiled from: ReconnectingWebSocket.java */
    public interface c {
        void a(C3376h c3376h);

        void onMessage(String str);
    }

    public e(String str, c cVar, b bVar) {
        this.f1002a = str;
        this.f1008g = cVar;
        this.f1009h = bVar;
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f1004c = aVar.f(10L, timeUnit).W(10L, timeUnit).S(0L, TimeUnit.MINUTES).c();
    }

    private void h(String str, Throwable th) {
        M4.a.n(f1001i, "Error occurred, shutting down websocket connection: " + str, th);
        j();
    }

    private void j() {
        H h10 = this.f1007f;
        if (h10 != null) {
            try {
                h10.e(1000, "End of session");
            } catch (Exception unused) {
            }
            this.f1007f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l() {
        if (!this.f1005d) {
            k();
        }
    }

    private void m() {
        if (this.f1005d) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.f1006e) {
            M4.a.J(f1001i, "Couldn't connect to \"" + this.f1002a + "\", will silently retry");
            this.f1006e = true;
        }
        this.f1003b.postDelayed(new a(), 2000L);
    }

    @Override // ke.I
    public synchronized void a(H h10, int i10, String str) {
        try {
            this.f1007f = null;
            if (!this.f1005d) {
                b bVar = this.f1009h;
                if (bVar != null) {
                    bVar.a();
                }
                m();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // ke.I
    public synchronized void c(H h10, Throwable th, D d10) {
        try {
            if (this.f1007f != null) {
                h("Websocket exception", th);
            }
            if (!this.f1005d) {
                b bVar = this.f1009h;
                if (bVar != null) {
                    bVar.a();
                }
                m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // ke.I
    public synchronized void d(H h10, String str) {
        c cVar = this.f1008g;
        if (cVar != null) {
            cVar.onMessage(str);
        }
    }

    @Override // ke.I
    public synchronized void e(H h10, C3376h c3376h) {
        c cVar = this.f1008g;
        if (cVar != null) {
            cVar.a(c3376h);
        }
    }

    @Override // ke.I
    public synchronized void f(H h10, D d10) {
        this.f1007f = h10;
        this.f1006e = false;
        b bVar = this.f1009h;
        if (bVar != null) {
            bVar.onConnected();
        }
    }

    public void i() {
        this.f1005d = true;
        j();
        this.f1008g = null;
        b bVar = this.f1009h;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void k() {
        if (this.f1005d) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.f1004c.E(new B.a().l(this.f1002a).b(), this);
    }

    public synchronized void n(String str) {
        H h10 = this.f1007f;
        if (h10 == null) {
            throw new ClosedChannelException();
        }
        h10.b(str);
    }
}
