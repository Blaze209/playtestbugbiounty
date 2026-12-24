package p030ba;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ba.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListenerManager.java */
/* JADX INFO: loaded from: classes2.dex */
class C1759t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f22279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Y> f22280b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22281c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Y> f22282d;

    public C1759t(P p10) {
        this.f22279a = p10;
    }

    private List<Y> E() {
        synchronized (this.f22280b) {
            try {
                if (!this.f22281c) {
                    return this.f22282d;
                }
                ArrayList arrayList = new ArrayList(this.f22280b.size());
                Iterator<Y> it = this.f22280b.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                this.f22282d = arrayList;
                this.f22281c = false;
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(Y y10, Throwable th) {
        try {
            y10.k(this.f22279a, th);
        } catch (Throwable unused) {
        }
    }

    public void A(N n10, Thread thread) {
        for (Y y10 : E()) {
            try {
                y10.x(this.f22279a, n10, thread);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void B(N n10, Thread thread) {
        for (Y y10 : E()) {
            try {
                y10.e(this.f22279a, n10, thread);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void C(N n10, Thread thread) {
        for (Y y10 : E()) {
            try {
                y10.z(this.f22279a, n10, thread);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void D(T t10) {
        for (Y y10 : E()) {
            try {
                y10.y(this.f22279a, t10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void a(Y y10) {
        if (y10 == null) {
            return;
        }
        synchronized (this.f22280b) {
            this.f22280b.add(y10);
            this.f22281c = true;
        }
    }

    public void c(W w10) {
        for (Y y10 : E()) {
            try {
                y10.s(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void d(byte[] bArr) {
        for (Y y10 : E()) {
            try {
                y10.l(this.f22279a, bArr);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void e(W w10) {
        for (Y y10 : E()) {
            try {
                y10.g(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void f(T t10) {
        for (Y y10 : E()) {
            try {
                y10.q(this.f22279a, t10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void g(Map<String, List<String>> map) {
        for (Y y10 : E()) {
            try {
                y10.r(this.f22279a, map);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void h(W w10) {
        for (Y y10 : E()) {
            try {
                y10.B(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void i(W w10, W w11, boolean z10) {
        for (Y y10 : E()) {
            try {
                y10.t(this.f22279a, w10, w11, z10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void j(T t10) {
        for (Y y10 : E()) {
            try {
                y10.A(this.f22279a, t10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void k(W w10) {
        for (Y y10 : E()) {
            try {
                y10.f(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void l(T t10, W w10) {
        for (Y y10 : E()) {
            try {
                y10.c(this.f22279a, t10, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void m(W w10) {
        for (Y y10 : E()) {
            try {
                y10.a(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void n(W w10) {
        for (Y y10 : E()) {
            try {
                y10.i(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void o(T t10, byte[] bArr) {
        for (Y y10 : E()) {
            try {
                y10.d(this.f22279a, t10, bArr);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void p(T t10, List<W> list) {
        for (Y y10 : E()) {
            try {
                y10.o(this.f22279a, t10, list);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void q(W w10) {
        for (Y y10 : E()) {
            try {
                y10.C(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void r(W w10) {
        for (Y y10 : E()) {
            try {
                y10.v(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void s(T t10, W w10) {
        for (Y y10 : E()) {
            try {
                y10.m(this.f22279a, t10, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void t(W w10) {
        for (Y y10 : E()) {
            try {
                y10.b(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void u(String str, List<String[]> list) {
        for (Y y10 : E()) {
            try {
                y10.j(this.f22279a, str, list);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void v(a0 a0Var) {
        for (Y y10 : E()) {
            try {
                y10.n(this.f22279a, a0Var);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void w(W w10) {
        for (Y y10 : E()) {
            try {
                y10.u(this.f22279a, w10);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void x(String str) {
        for (Y y10 : E()) {
            try {
                y10.h(this.f22279a, str);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void y(byte[] bArr) {
        for (Y y10 : E()) {
            try {
                y10.w(this.f22279a, bArr);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }

    public void z(T t10, byte[] bArr) {
        for (Y y10 : E()) {
            try {
                y10.p(this.f22279a, t10, bArr);
            } catch (Throwable th) {
                b(y10, th);
            }
        }
    }
}
