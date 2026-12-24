package p131i1;

import java.util.ArrayDeque;
import p037c1.C1774a;
import p131i1.e;
import p131i1.f;
import p131i1.g;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<I extends f, O extends g, E extends e> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f36824a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f36828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f36829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f36831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f36832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f36833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f36834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f36835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f36836m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f36825b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f36837n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f36826c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f36827d = new ArrayDeque<>();

    /* JADX INFO: compiled from: SimpleDecoder.java */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.v();
        }
    }

    protected h(I[] iArr, O[] oArr) {
        this.f36828e = iArr;
        this.f36830g = iArr.length;
        for (int i10 = 0; i10 < this.f36830g; i10++) {
            ((I[]) this.f36828e)[i10] = i();
        }
        this.f36829f = oArr;
        this.f36831h = oArr.length;
        for (int i11 = 0; i11 < this.f36831h; i11++) {
            ((O[]) this.f36829f)[i11] = j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f36824a = aVar;
        aVar.start();
    }

    private boolean h() {
        return !this.f36826c.isEmpty() && this.f36831h > 0;
    }

    private boolean m() {
        E e10;
        synchronized (this.f36825b) {
            while (!this.f36835l && !h()) {
                try {
                    this.f36825b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f36835l) {
                return false;
            }
            I iRemoveFirst = this.f36826c.removeFirst();
            O[] oArr = this.f36829f;
            int i10 = this.f36831h - 1;
            this.f36831h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f36834k;
            this.f36834k = false;
            if (iRemoveFirst.m()) {
                o10.h(4);
            } else {
                o10.f36821u = iRemoveFirst.f36817y;
                if (iRemoveFirst.n()) {
                    o10.h(134217728);
                }
                if (!p(iRemoveFirst.f36817y)) {
                    o10.f36823w = true;
                }
                try {
                    e10 = (E) l(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) k(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) k(e12);
                }
                if (e10 != null) {
                    synchronized (this.f36825b) {
                        this.f36833j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f36825b) {
                try {
                    if (this.f36834k) {
                        o10.t();
                    } else if (o10.f36823w) {
                        this.f36836m++;
                        o10.t();
                    } else {
                        o10.f36822v = this.f36836m;
                        this.f36836m = 0;
                        this.f36827d.addLast(o10);
                    }
                    s(iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void q() {
        if (h()) {
            this.f36825b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends i1.e */
    private void r() throws E {
        E e10 = this.f36833j;
        if (e10 != null) {
            throw e10;
        }
    }

    private void s(I i10) {
        i10.j();
        I[] iArr = this.f36828e;
        int i11 = this.f36830g;
        this.f36830g = i11 + 1;
        iArr[i11] = i10;
    }

    private void u(O o10) {
        o10.j();
        O[] oArr = this.f36829f;
        int i10 = this.f36831h;
        this.f36831h = i10 + 1;
        oArr[i10] = o10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (m());
    }

    @Override // p131i1.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void f(I i10) {
        synchronized (this.f36825b) {
            r();
            C1774a.a(i10 == this.f36832i);
            this.f36826c.addLast(i10);
            q();
            this.f36832i = null;
        }
    }

    @Override // p131i1.d
    public final void c(long j10) {
        synchronized (this.f36825b) {
            try {
                C1774a.h(this.f36830g == this.f36828e.length || this.f36834k);
                this.f36837n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p131i1.d
    public final void flush() {
        synchronized (this.f36825b) {
            try {
                this.f36834k = true;
                this.f36836m = 0;
                I i10 = this.f36832i;
                if (i10 != null) {
                    s(i10);
                    this.f36832i = null;
                }
                while (!this.f36826c.isEmpty()) {
                    s(this.f36826c.removeFirst());
                }
                while (!this.f36827d.isEmpty()) {
                    this.f36827d.removeFirst().t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract I i();

    protected abstract O j();

    protected abstract E k(Throwable th);

    protected abstract E l(I i10, O o10, boolean z10);

    @Override // p131i1.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final I e() {
        I i10;
        synchronized (this.f36825b) {
            r();
            C1774a.h(this.f36832i == null);
            int i11 = this.f36830g;
            if (i11 == 0) {
                i10 = null;
            } else {
                I[] iArr = this.f36828e;
                int i12 = i11 - 1;
                this.f36830g = i12;
                i10 = iArr[i12];
            }
            this.f36832i = i10;
        }
        return i10;
    }

    @Override // p131i1.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final O a() {
        synchronized (this.f36825b) {
            try {
                r();
                if (this.f36827d.isEmpty()) {
                    return null;
                }
                return this.f36827d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean p(long j10) {
        boolean z10;
        synchronized (this.f36825b) {
            long j11 = this.f36837n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    @Override // p131i1.d
    public void release() {
        synchronized (this.f36825b) {
            this.f36835l = true;
            this.f36825b.notify();
        }
        try {
            this.f36824a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected void t(O o10) {
        synchronized (this.f36825b) {
            u(o10);
            q();
        }
    }

    protected final void w(int i10) {
        C1774a.h(this.f36830g == this.f36828e.length);
        for (I i11 : this.f36828e) {
            i11.u(i10);
        }
    }
}
