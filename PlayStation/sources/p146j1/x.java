package p146j1;

import Z0.M;
import p037c1.InterfaceC1778e;
import p037c1.S;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1778e f37523q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f37524u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f37525v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f37526w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private M f37527x = M.f11940d;

    public x(InterfaceC1778e interfaceC1778e) {
        this.f37523q = interfaceC1778e;
    }

    public void a(long j10) {
        this.f37525v = j10;
        if (this.f37524u) {
            this.f37526w = this.f37523q.b();
        }
    }

    public void b() {
        if (this.f37524u) {
            return;
        }
        this.f37526w = this.f37523q.b();
        this.f37524u = true;
    }

    public void c() {
        if (this.f37524u) {
            a(x());
            this.f37524u = false;
        }
    }

    @Override // p146j1.t
    public void i(M m10) {
        if (this.f37524u) {
            a(x());
        }
        this.f37527x = m10;
    }

    @Override // p146j1.t
    public M m() {
        return this.f37527x;
    }

    @Override // p146j1.t
    public long x() {
        long j10 = this.f37525v;
        if (!this.f37524u) {
            return j10;
        }
        long jB = this.f37523q.b() - this.f37526w;
        M m10 = this.f37527x;
        return j10 + (m10.f11943a == 1.0f ? S.c1(jB) : m10.b(jB));
    }
}
