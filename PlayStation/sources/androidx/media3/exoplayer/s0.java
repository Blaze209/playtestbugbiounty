package androidx.media3.exoplayer;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p037c1.C1774a;
import p037c1.InterfaceC1778e;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f18104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1778e f18106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Z0.Y f18107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f18109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f18110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f18112i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18113j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18117n;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void d(s0 s0Var);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void G(int i10, Object obj);
    }

    public s0(a aVar, b bVar, Z0.Y y10, int i10, InterfaceC1778e interfaceC1778e, Looper looper) {
        this.f18105b = aVar;
        this.f18104a = bVar;
        this.f18107d = y10;
        this.f18110g = looper;
        this.f18106c = interfaceC1778e;
        this.f18111h = i10;
    }

    public synchronized boolean a(long j10) {
        boolean z10;
        try {
            C1774a.h(this.f18114k);
            C1774a.h(this.f18110g.getThread() != Thread.currentThread());
            long jB = this.f18106c.b() + j10;
            while (true) {
                z10 = this.f18116m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f18106c.f();
                wait(j10);
                j10 = jB - this.f18106c.b();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18115l;
    }

    public boolean b() {
        return this.f18113j;
    }

    public Looper c() {
        return this.f18110g;
    }

    public int d() {
        return this.f18111h;
    }

    public Object e() {
        return this.f18109f;
    }

    public long f() {
        return this.f18112i;
    }

    public b g() {
        return this.f18104a;
    }

    public Z0.Y h() {
        return this.f18107d;
    }

    public int i() {
        return this.f18108e;
    }

    public synchronized boolean j() {
        return this.f18117n;
    }

    public synchronized void k(boolean z10) {
        this.f18115l = z10 | this.f18115l;
        this.f18116m = true;
        notifyAll();
    }

    public s0 l() {
        C1774a.h(!this.f18114k);
        if (this.f18112i == -9223372036854775807L) {
            C1774a.a(this.f18113j);
        }
        this.f18114k = true;
        this.f18105b.d(this);
        return this;
    }

    public s0 m(Object obj) {
        C1774a.h(!this.f18114k);
        this.f18109f = obj;
        return this;
    }

    public s0 n(int i10) {
        C1774a.h(!this.f18114k);
        this.f18108e = i10;
        return this;
    }
}
