package X;

import A.J0;
import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p020b0.h0;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f10517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<Boolean> f10518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicBoolean f10519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final p f10520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final E f10521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f10522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    e f10523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    W.c.a f10524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f10525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Executor f10526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    c f10527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    W.c<? extends h0> f10528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private F.c<h0> f10529m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private J0.a<W.c.a> f10530n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f10531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f10532p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f10533q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f10534r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f10535s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    double f10536t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f10537u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f10538v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f10539w;

    /* JADX INFO: compiled from: AudioSource.java */
    class a implements J0.a<W.c.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ W.c f10540a;

        a(W.c cVar) {
            this.f10540a = cVar;
        }

        @Override // A.J0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(W.c.a aVar) {
            Objects.requireNonNull(aVar);
            if (n.this.f10528l == this.f10540a) {
                C3236g0.a("AudioSource", "Receive BufferProvider state change: " + n.this.f10524h + " to " + aVar);
                n nVar = n.this;
                if (nVar.f10524h != aVar) {
                    nVar.f10524h = aVar;
                    nVar.S();
                }
            }
        }

        @Override // A.J0.a
        public void onError(Throwable th) {
            n nVar = n.this;
            if (nVar.f10528l == this.f10540a) {
                nVar.C(th);
            }
        }
    }

    /* JADX INFO: compiled from: AudioSource.java */
    class b implements F.c<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ W.c f10542a;

        b(W.c cVar) {
            this.f10542a = cVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (n.this.f10528l != this.f10542a) {
                return;
            }
            C3236g0.a("AudioSource", "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
            if (th instanceof IllegalStateException) {
                return;
            }
            n.this.C(th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(h0 h0Var) {
            n nVar = n.this;
            if (!nVar.f10525i || nVar.f10528l != this.f10542a) {
                h0Var.cancel();
                return;
            }
            if (nVar.f10531o && nVar.p()) {
                n.this.J();
            }
            p pVarM = n.this.m();
            ByteBuffer byteBufferD = h0Var.d();
            p.c cVar = pVarM.read(byteBufferD);
            if (cVar.a() > 0) {
                n nVar2 = n.this;
                if (nVar2.f10534r) {
                    nVar2.F(byteBufferD, cVar.a());
                }
                if (n.this.f10526j != null) {
                    long jB = cVar.b();
                    n nVar3 = n.this;
                    if (jB - nVar3.f10537u >= 200) {
                        nVar3.f10537u = cVar.b();
                        n.this.G(byteBufferD);
                    }
                }
                byteBufferD.limit(byteBufferD.position() + cVar.a());
                h0Var.e(TimeUnit.NANOSECONDS.toMicros(cVar.b()));
                h0Var.c();
            } else {
                C3236g0.l("AudioSource", "Unable to read data from AudioStream.");
                h0Var.cancel();
            }
            n.this.K();
        }
    }

    /* JADX INFO: compiled from: AudioSource.java */
    class d implements p.a {
        d() {
        }

        @Override // X.p.a
        public void a(boolean z10) {
            n nVar = n.this;
            nVar.f10533q = z10;
            if (nVar.f10523g == e.STARTED) {
                nVar.D();
            }
        }
    }

    /* JADX INFO: compiled from: AudioSource.java */
    enum e {
        CONFIGURED,
        STARTED,
        RELEASED
    }

    public n(AbstractC1187a abstractC1187a, Executor executor, Context context) {
        this(abstractC1187a, executor, context, new q() { // from class: X.h
            @Override // X.q
            public final p a(AbstractC1187a abstractC1187a2, Context context2) {
                return new s(abstractC1187a2, context2);
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        int iOrdinal = this.f10523g.ordinal();
        if (iOrdinal == 1) {
            N(e.CONFIGURED);
            S();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            C3236g0.l("AudioSource", "AudioSource is released. Calling stop() is a no-op.");
        }
    }

    private void I(W.c<? extends h0> cVar) {
        W.c<? extends h0> cVar2 = this.f10528l;
        if (cVar2 != null) {
            J0.a<W.c.a> aVar = this.f10530n;
            Objects.requireNonNull(aVar);
            cVar2.a(aVar);
            this.f10528l = null;
            this.f10530n = null;
            this.f10529m = null;
            this.f10524h = W.c.a.INACTIVE;
            S();
        }
        if (cVar != null) {
            this.f10528l = cVar;
            this.f10530n = new a(cVar);
            this.f10529m = new b(cVar);
            W.c.a aVarL = l(cVar);
            if (aVarL != null) {
                this.f10524h = aVarL;
                S();
            }
            this.f10528l.c(this.f10517a, this.f10530n);
        }
    }

    private void P() {
        if (this.f10525i) {
            return;
        }
        try {
            C3236g0.a("AudioSource", "startSendingAudio");
            this.f10520d.start();
            this.f10531o = false;
        } catch (p.b e10) {
            C3236g0.m("AudioSource", "Failed to start AudioStream", e10);
            this.f10531o = true;
            this.f10521e.start();
            this.f10532p = n();
            D();
        }
        this.f10525i = true;
        K();
    }

    private void R() {
        if (this.f10525i) {
            this.f10525i = false;
            C3236g0.a("AudioSource", "stopSendingAudio");
            this.f10520d.stop();
        }
    }

    private static W.c.a l(W.c<? extends h0> cVar) {
        try {
            com.google.common.util.concurrent.q<? extends h0> qVarE = cVar.e();
            if (qVarE.isDone()) {
                return (W.c.a) qVarE.get();
            }
            return null;
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    private static long n() {
        return System.nanoTime();
    }

    public static boolean o(int i10, int i11, int i12) {
        return s.k(i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(boolean z10) {
        int iOrdinal = this.f10523g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else {
            if (this.f10534r == z10) {
                return;
            }
            this.f10534r = z10;
            if (this.f10523g == e.STARTED) {
                D();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(c cVar) {
        cVar.c(this.f10536t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(androidx.concurrent.futures.c.a aVar) {
        try {
            int iOrdinal = this.f10523g.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                I(null);
                this.f10521e.release();
                this.f10520d.release();
                R();
                N(e.RELEASED);
            }
            aVar.c(null);
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object w(final androidx.concurrent.futures.c.a aVar) {
        this.f10517a.execute(new Runnable() { // from class: X.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f10510q.v(aVar);
            }
        });
        return "AudioSource-release";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(Executor executor, c cVar) {
        int iOrdinal = this.f10523g.ordinal();
        if (iOrdinal == 0) {
            this.f10526j = executor;
            this.f10527k = cVar;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(W.c cVar) {
        int iOrdinal = this.f10523g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else if (this.f10528l != cVar) {
            I(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(boolean z10) {
        int iOrdinal = this.f10523g.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
            return;
        }
        this.f10518b.set(null);
        this.f10519c.set(false);
        N(e.STARTED);
        B(z10);
        S();
    }

    public void B(final boolean z10) {
        this.f10517a.execute(new Runnable() { // from class: X.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f10506q.q(z10);
            }
        });
    }

    void C(final Throwable th) {
        Executor executor = this.f10526j;
        final c cVar = this.f10527k;
        if (executor == null || cVar == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: X.d
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onError(th);
            }
        });
    }

    void D() {
        Executor executor = this.f10526j;
        final c cVar = this.f10527k;
        if (executor == null || cVar == null) {
            return;
        }
        final boolean z10 = this.f10534r || this.f10531o || this.f10533q;
        if (Objects.equals(this.f10518b.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: X.j
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(z10);
            }
        });
    }

    void E(final boolean z10) {
        Executor executor = this.f10526j;
        final c cVar = this.f10527k;
        if (executor == null || cVar == null || this.f10519c.getAndSet(z10) == z10) {
            return;
        }
        executor.execute(new Runnable() { // from class: X.c
            @Override // java.lang.Runnable
            public final void run() {
                cVar.b(z10);
            }
        });
    }

    void F(ByteBuffer byteBuffer, int i10) {
        byte[] bArr = this.f10535s;
        if (bArr == null || bArr.length < i10) {
            this.f10535s = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f10535s, 0, i10);
        byteBuffer.limit(byteBuffer.position()).position(iPosition);
    }

    void G(ByteBuffer byteBuffer) {
        Executor executor = this.f10526j;
        final c cVar = this.f10527k;
        if (this.f10538v == 2) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            double dMax = 0.0d;
            while (shortBufferAsShortBuffer.hasRemaining()) {
                dMax = Math.max(dMax, Math.abs((int) shortBufferAsShortBuffer.get()));
            }
            this.f10536t = dMax / 32767.0d;
            if (executor == null || cVar == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: X.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10515q.u(cVar);
                }
            });
        }
    }

    public com.google.common.util.concurrent.q<Void> H() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: X.e
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f10501a.w(aVar);
            }
        });
    }

    void J() {
        p340w0.f.i(this.f10531o);
        try {
            this.f10520d.start();
            C3236g0.a("AudioSource", "Retry start AudioStream succeed");
            this.f10521e.stop();
            this.f10531o = false;
        } catch (p.b e10) {
            C3236g0.m("AudioSource", "Retry start AudioStream failed", e10);
            this.f10532p = n();
        }
    }

    void K() {
        W.c<? extends h0> cVar = this.f10528l;
        Objects.requireNonNull(cVar);
        com.google.common.util.concurrent.q<? extends h0> qVarB = cVar.b();
        F.c<h0> cVar2 = this.f10529m;
        Objects.requireNonNull(cVar2);
        F.n.j(qVarB, cVar2, this.f10517a);
    }

    public void L(final Executor executor, final c cVar) {
        this.f10517a.execute(new Runnable() { // from class: X.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f10512q.x(executor, cVar);
            }
        });
    }

    public void M(final W.c<? extends h0> cVar) {
        this.f10517a.execute(new Runnable() { // from class: X.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f10504q.y(cVar);
            }
        });
    }

    void N(e eVar) {
        C3236g0.a("AudioSource", "Transitioning internal state: " + this.f10523g + " --> " + eVar);
        this.f10523g = eVar;
    }

    public void O(final boolean z10) {
        this.f10517a.execute(new Runnable() { // from class: X.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f10502q.z(z10);
            }
        });
    }

    public void Q() {
        this.f10517a.execute(new Runnable() { // from class: X.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f10496q.A();
            }
        });
    }

    void S() {
        if (this.f10523g != e.STARTED) {
            R();
            return;
        }
        boolean z10 = this.f10524h == W.c.a.ACTIVE;
        E(!z10);
        if (z10) {
            P();
        } else {
            R();
        }
    }

    p m() {
        return this.f10531o ? this.f10521e : this.f10520d;
    }

    boolean p() {
        p340w0.f.i(this.f10532p > 0);
        return n() - this.f10532p >= this.f10522f;
    }

    n(AbstractC1187a abstractC1187a, Executor executor, Context context, q qVar, long j10) throws o {
        this.f10518b = new AtomicReference<>(null);
        this.f10519c = new AtomicBoolean(false);
        this.f10523g = e.CONFIGURED;
        this.f10524h = W.c.a.INACTIVE;
        this.f10537u = 0L;
        Executor executorG = E.c.g(executor);
        this.f10517a = executorG;
        this.f10522f = TimeUnit.MILLISECONDS.toNanos(j10);
        try {
            C c10 = new C(qVar.a(abstractC1187a, context), abstractC1187a);
            this.f10520d = c10;
            c10.a(new d(), executorG);
            this.f10521e = new E(abstractC1187a);
            this.f10538v = abstractC1187a.b();
            this.f10539w = abstractC1187a.c();
        } catch (p.b | IllegalArgumentException e10) {
            throw new o("Unable to create AudioStream", e10);
        }
    }

    /* JADX INFO: compiled from: AudioSource.java */
    public interface c {
        void a(boolean z10);

        void c(double d10);

        void onError(Throwable th);

        default void b(boolean z10) {
        }
    }
}
