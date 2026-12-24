package E1;

import android.content.Context;
import android.view.Surface;
import p037c1.InterfaceC1778e;
import p037c1.S;

/* JADX INFO: compiled from: VideoFrameReleaseControl.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f1933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1935d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f1938g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1941j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1936e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f1937f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1939h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f1940i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1942k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC1778e f1943l = InterfaceC1778e.f22468a;

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1944a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1945b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f1944a = -9223372036854775807L;
            this.f1945b = -9223372036854775807L;
        }

        public long f() {
            return this.f1944a;
        }

        public long g() {
            return this.f1945b;
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public interface b {
        boolean L(long j10, long j11);

        boolean c(long j10, long j11, long j12, boolean z10, boolean z11);

        boolean z(long j10, long j11, boolean z10);
    }

    public n(Context context, b bVar, long j10) {
        this.f1932a = bVar;
        this.f1934c = j10;
        this.f1933b = new p(context);
    }

    private long b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f1942k));
        return this.f1935d ? j13 - (S.c1(this.f1943l.b()) - j11) : j13;
    }

    private void f(int i10) {
        this.f1936e = Math.min(this.f1936e, i10);
    }

    private boolean s(long j10, long j11, long j12) {
        if (this.f1940i != -9223372036854775807L && !this.f1941j) {
            return false;
        }
        int i10 = this.f1936e;
        if (i10 == 0) {
            return this.f1935d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 == 3) {
            return this.f1935d && this.f1932a.L(j11, S.c1(this.f1943l.b()) - this.f1938g);
        }
        throw new IllegalStateException();
    }

    public void a() {
        if (this.f1936e == 0) {
            this.f1936e = 1;
        }
    }

    public int c(long j10, long j11, long j12, long j13, boolean z10, a aVar) {
        aVar.h();
        if (this.f1937f == -9223372036854775807L) {
            this.f1937f = j11;
        }
        if (this.f1939h != j10) {
            this.f1933b.h(j10);
            this.f1939h = j10;
        }
        aVar.f1944a = b(j11, j12, j10);
        boolean z11 = false;
        if (s(j11, aVar.f1944a, j13)) {
            return 0;
        }
        if (!this.f1935d || j11 == this.f1937f) {
            return 5;
        }
        long jC = this.f1943l.c();
        aVar.f1945b = this.f1933b.b((aVar.f1944a * 1000) + jC);
        aVar.f1944a = (aVar.f1945b - jC) / 1000;
        if (this.f1940i != -9223372036854775807L && !this.f1941j) {
            z11 = true;
        }
        if (this.f1932a.c(aVar.f1944a, j11, j12, z10, z11)) {
            return 4;
        }
        if (this.f1932a.z(aVar.f1944a, j12, z10)) {
            return z11 ? 3 : 2;
        }
        return aVar.f1944a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z10) {
        if (z10 && this.f1936e == 3) {
            this.f1940i = -9223372036854775807L;
            return true;
        }
        if (this.f1940i == -9223372036854775807L) {
            return false;
        }
        if (this.f1943l.b() < this.f1940i) {
            return true;
        }
        this.f1940i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z10) {
        this.f1941j = z10;
        this.f1940i = this.f1934c > 0 ? this.f1943l.b() + this.f1934c : -9223372036854775807L;
    }

    public void g() {
        f(0);
    }

    public void h(boolean z10) {
        this.f1936e = z10 ? 1 : 0;
    }

    public boolean i() {
        boolean z10 = this.f1936e != 3;
        this.f1936e = 3;
        this.f1938g = S.c1(this.f1943l.b());
        return z10;
    }

    public void j() {
        f(2);
    }

    public void k() {
        this.f1935d = true;
        this.f1938g = S.c1(this.f1943l.b());
        this.f1933b.k();
    }

    public void l() {
        this.f1935d = false;
        this.f1940i = -9223372036854775807L;
        this.f1933b.l();
    }

    public void m() {
        this.f1933b.j();
        this.f1939h = -9223372036854775807L;
        this.f1937f = -9223372036854775807L;
        f(1);
        this.f1940i = -9223372036854775807L;
    }

    public void n(int i10) {
        this.f1933b.o(i10);
    }

    public void o(InterfaceC1778e interfaceC1778e) {
        this.f1943l = interfaceC1778e;
    }

    public void p(float f10) {
        this.f1933b.g(f10);
    }

    public void q(Surface surface) {
        this.f1933b.m(surface);
        f(1);
    }

    public void r(float f10) {
        if (f10 == this.f1942k) {
            return;
        }
        this.f1942k = f10;
        this.f1933b.i(f10);
    }
}
