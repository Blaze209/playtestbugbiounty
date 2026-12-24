package p030ba;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: WritingThread.java */
/* JADX INFO: loaded from: classes2.dex */
class c0 extends b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f22237A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final LinkedList<W> f22238v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AbstractC1765z f22239w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private W f22241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22242z;

    public c0(P p10) {
        super("WritingThread", p10, N.WRITING_THREAD);
        this.f22238v = new LinkedList<>();
        this.f22239w = p10.t();
    }

    private void c(W w10) {
        Iterator<W> it = this.f22238v.iterator();
        int i10 = 0;
        while (it.hasNext() && j(it.next())) {
            i10++;
        }
        this.f22238v.add(i10, w10);
    }

    private void d() {
        a0 a0Var;
        boolean z10;
        L lV = this.f22233q.v();
        synchronized (lV) {
            try {
                a0 a0VarC = lV.c();
                a0Var = a0.CLOSING;
                if (a0VarC == a0Var || a0VarC == a0.CLOSED) {
                    z10 = false;
                } else {
                    lV.a(L.a.CLIENT);
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f22233q.r().v(a0Var);
        }
    }

    private void e() throws T {
        try {
            f();
            synchronized (this) {
                this.f22242z = false;
            }
        } catch (IOException e10) {
            T t10 = new T(S.FLUSH_ERROR, "Flushing frames to the server failed: " + e10.getMessage(), e10);
            C1759t c1759tR = this.f22233q.r();
            c1759tR.j(t10);
            c1759tR.s(t10, null);
            throw t10;
        }
    }

    private void f() throws IOException {
        this.f22233q.s().flush();
    }

    private long g(long j10) throws T {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (1000 >= jCurrentTimeMillis - j10) {
            return j10;
        }
        e();
        return jCurrentTimeMillis;
    }

    private void h() {
        try {
            f();
        } catch (IOException unused) {
        }
    }

    private boolean i(boolean z10) {
        return z10 || this.f22233q.w() || this.f22242z || this.f22241y != null;
    }

    private static boolean j(W w10) {
        return w10.E() || w10.F();
    }

    private void k() {
        this.f22233q.H();
        while (true) {
            int iQ = q();
            if (iQ == 1) {
                break;
            }
            if (iQ == 3) {
                h();
            } else if (iQ == 2) {
                continue;
            } else {
                try {
                    p(false);
                } catch (T unused) {
                    try {
                        p(true);
                    } catch (T unused2) {
                        return;
                    }
                }
            }
        }
        p(true);
    }

    private void l() {
        this.f22233q.G(this.f22241y);
    }

    private void o(W w10) throws T {
        W wF = W.f(w10, this.f22239w);
        this.f22233q.r().t(wF);
        if (this.f22241y != null) {
            this.f22233q.r().n(wF);
            return;
        }
        if (wF.B()) {
            this.f22241y = wF;
        }
        if (wF.B()) {
            d();
        }
        try {
            this.f22233q.s().b(wF);
            this.f22233q.r().m(wF);
        } catch (IOException e10) {
            T t10 = new T(S.IO_ERROR_IN_WRITING, "An I/O error occurred when a frame was tried to be sent: " + e10.getMessage(), e10);
            C1759t c1759tR = this.f22233q.r();
            c1759tR.j(t10);
            c1759tR.s(t10, wF);
            throw t10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        o(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (r2.E() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if (r2.F() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (i(r5) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
    
        r0 = g(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        e();
        r0 = java.lang.System.currentTimeMillis();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void p(boolean r5) throws p030ba.T {
        /*
            r4 = this;
            long r0 = java.lang.System.currentTimeMillis()
        L4:
            monitor-enter(r4)
            java.util.LinkedList<ba.W> r2 = r4.f22238v     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> L1d
            ba.W r2 = (p030ba.W) r2     // Catch: java.lang.Throwable -> L1d
            r4.notifyAll()     // Catch: java.lang.Throwable -> L1d
            if (r2 != 0) goto L1f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            boolean r5 = r4.i(r5)
            if (r5 == 0) goto L1c
            r4.e()
        L1c:
            return
        L1d:
            r5 = move-exception
            goto L44
        L1f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.o(r2)
            boolean r3 = r2.E()
            if (r3 != 0) goto L3c
            boolean r2 = r2.F()
            if (r2 == 0) goto L30
            goto L3c
        L30:
            boolean r2 = r4.i(r5)
            if (r2 != 0) goto L37
            goto L4
        L37:
            long r0 = r4.g(r0)
            goto L4
        L3c:
            r4.e()
            long r0 = java.lang.System.currentTimeMillis()
            goto L4
        L44:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p030ba.c0.p(boolean):void");
    }

    private int q() {
        synchronized (this) {
            try {
                if (this.f22240x) {
                    return 1;
                }
                if (this.f22241y != null) {
                    return 1;
                }
                if (this.f22238v.size() == 0) {
                    if (this.f22242z) {
                        this.f22242z = false;
                        return 3;
                    }
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                if (this.f22240x) {
                    return 1;
                }
                if (this.f22238v.size() != 0) {
                    return 0;
                }
                if (!this.f22242z) {
                    return 2;
                }
                this.f22242z = false;
                return 3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p030ba.b0
    public void b() {
        try {
            k();
        } catch (Throwable th) {
            T t10 = new T(S.UNEXPECTED_ERROR_IN_WRITING_THREAD, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            C1759t c1759tR = this.f22233q.r();
            c1759tR.j(t10);
            c1759tR.D(t10);
        }
        synchronized (this) {
            this.f22237A = true;
            notifyAll();
        }
        l();
    }

    public boolean m(W w10) {
        int iO;
        synchronized (this) {
            while (!this.f22237A) {
                try {
                    if (!this.f22240x && this.f22241y == null && !w10.D() && (iO = this.f22233q.o()) != 0 && this.f22238v.size() >= iO) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (j(w10)) {
                        c(w10);
                    } else {
                        this.f22238v.addLast(w10);
                    }
                    notifyAll();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public void n() {
        synchronized (this) {
            this.f22240x = true;
            notifyAll();
        }
    }
}
