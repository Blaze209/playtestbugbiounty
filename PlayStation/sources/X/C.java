package X;

import android.annotation.SuppressLint;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;

/* JADX INFO: compiled from: BufferedAudioStream.java */
/* JADX INFO: loaded from: classes.dex */
public class C implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f10476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f10478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f10479j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10481l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10470a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f10471b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<a> f10472c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f10473d = E.c.g(E.c.a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f10474e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f10475f = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f10480k = new AtomicBoolean(false);

    /* JADX INFO: compiled from: BufferedAudioStream.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteBuffer f10484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f10485d;

        a(ByteBuffer byteBuffer, p.c cVar, int i10, int i11) {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit() - byteBuffer.position();
            if (iLimit == cVar.a()) {
                this.f10482a = i10;
                this.f10483b = i11;
                this.f10484c = byteBuffer;
                this.f10485d = cVar.b();
                return;
            }
            throw new IllegalStateException("Byte buffer size is not match with packet info: " + iLimit + " != " + cVar.a());
        }

        public int a() {
            return this.f10484c.remaining();
        }

        public p.c b(ByteBuffer byteBuffer) {
            int iRemaining;
            long j10 = this.f10485d;
            int iPosition = this.f10484c.position();
            int iPosition2 = byteBuffer.position();
            if (this.f10484c.remaining() > byteBuffer.remaining()) {
                iRemaining = byteBuffer.remaining();
                this.f10485d += t.d(t.g(iRemaining, this.f10482a), this.f10483b);
                ByteBuffer byteBufferDuplicate = this.f10484c.duplicate();
                byteBufferDuplicate.position(iPosition).limit(iPosition + iRemaining);
                byteBuffer.put(byteBufferDuplicate).limit(iPosition2 + iRemaining).position(iPosition2);
            } else {
                iRemaining = this.f10484c.remaining();
                byteBuffer.put(this.f10484c).limit(iPosition2 + iRemaining).position(iPosition2);
            }
            this.f10484c.position(iPosition + iRemaining);
            return p.c.c(iRemaining, j10);
        }
    }

    public C(p pVar, AbstractC1187a abstractC1187a) {
        this.f10476g = pVar;
        int iD = abstractC1187a.d();
        this.f10477h = iD;
        int iF = abstractC1187a.f();
        this.f10478i = iF;
        p340w0.f.b(((long) iD) > 0, "mBytesPerFrame must be greater than 0.");
        p340w0.f.b(((long) iF) > 0, "mSampleRate must be greater than 0.");
        this.f10479j = 500;
        this.f10481l = iD * 1024;
    }

    private void h() {
        p340w0.f.j(!this.f10471b.get(), "AudioStream has been released.");
    }

    private void i() {
        p340w0.f.j(this.f10470a.get(), "AudioStream has not been started.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f10480k.get()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f10481l);
            a aVar = new a(byteBufferAllocateDirect, this.f10476g.read(byteBufferAllocateDirect), this.f10477h, this.f10478i);
            int i10 = this.f10479j;
            synchronized (this.f10474e) {
                try {
                    this.f10472c.offer(aVar);
                    while (this.f10472c.size() > i10) {
                        this.f10472c.poll();
                        C3236g0.l("BufferedAudioStream", "Drop audio data due to full of queue.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f10480k.get()) {
                this.f10473d.execute(new Runnable() { // from class: X.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f10468q.j();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.f10480k.set(false);
        this.f10476g.release();
        synchronized (this.f10474e) {
            this.f10475f = null;
            this.f10472c.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(p.a aVar, Executor executor) {
        this.f10476g.a(aVar, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        try {
            this.f10476g.start();
            p();
        } catch (p.b e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f10480k.set(false);
        this.f10476g.stop();
        synchronized (this.f10474e) {
            this.f10475f = null;
            this.f10472c.clear();
        }
    }

    private void p() {
        if (this.f10480k.getAndSet(true)) {
            return;
        }
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void o(int i10) {
        int i11 = this.f10481l;
        if (i11 == i10) {
            return;
        }
        int i12 = this.f10477h;
        this.f10481l = (i10 / i12) * i12;
        C3236g0.a("BufferedAudioStream", "Update buffer size from " + i11 + " to " + this.f10481l);
    }

    private void r(final int i10) {
        this.f10473d.execute(new Runnable() { // from class: X.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f10580q.o(i10);
            }
        });
    }

    @Override // X.p
    public void a(final p.a aVar, final Executor executor) {
        boolean z10 = true;
        p340w0.f.j(!this.f10470a.get(), "AudioStream can not be started when setCallback.");
        h();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        p340w0.f.b(z10, "executor can't be null with non-null callback.");
        this.f10473d.execute(new Runnable() { // from class: X.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f10576q.l(aVar, executor);
            }
        });
    }

    @Override // X.p
    @SuppressLint({"BanThreadSleep"})
    public p.c read(ByteBuffer byteBuffer) {
        boolean z10;
        h();
        i();
        r(byteBuffer.remaining());
        p.c cVarC = p.c.c(0, 0L);
        do {
            synchronized (this.f10474e) {
                try {
                    a aVarPoll = this.f10475f;
                    this.f10475f = null;
                    if (aVarPoll == null) {
                        aVarPoll = this.f10472c.poll();
                    }
                    if (aVarPoll != null) {
                        cVarC = aVarPoll.b(byteBuffer);
                        if (aVarPoll.a() > 0) {
                            this.f10475f = aVarPoll;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z10 = cVarC.a() <= 0 && this.f10470a.get() && !this.f10471b.get();
            if (z10) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e10) {
                    C3236g0.m("BufferedAudioStream", "Interruption while waiting for audio data", e10);
                }
            }
        } while (z10);
        return cVarC;
    }

    @Override // X.p
    public void release() {
        if (this.f10471b.getAndSet(true)) {
            return;
        }
        this.f10473d.execute(new Runnable() { // from class: X.B
            @Override // java.lang.Runnable
            public final void run() {
                this.f10469q.k();
            }
        });
    }

    @Override // X.p
    public void start() throws p.b {
        h();
        if (this.f10470a.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new Runnable() { // from class: X.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f10579q.m();
            }
        }, null);
        this.f10473d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f10470a.set(false);
            throw new p.b(e10);
        }
    }

    @Override // X.p
    public void stop() {
        h();
        if (this.f10470a.getAndSet(false)) {
            this.f10473d.execute(new Runnable() { // from class: X.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10575q.n();
                }
            });
        }
    }
}
