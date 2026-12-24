package X;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;

/* JADX INFO: compiled from: SilentAudioStream.java */
/* JADX INFO: loaded from: classes.dex */
public class E implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10487a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f10488b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f10491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p.a f10493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f10494h;

    public E(AbstractC1187a abstractC1187a) {
        this.f10489c = abstractC1187a.d();
        this.f10490d = abstractC1187a.f();
    }

    private static void c(long j10) {
        long jF = j10 - f();
        if (jF > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(jF));
            } catch (InterruptedException e10) {
                C3236g0.m("SilentAudioStream", "Ignore interruption", e10);
            }
        }
    }

    private void d() {
        p340w0.f.j(!this.f10488b.get(), "AudioStream has been released.");
    }

    private void e() {
        p340w0.f.j(this.f10487a.get(), "AudioStream has not been started.");
    }

    private static long f() {
        return System.nanoTime();
    }

    private void h() {
        final p.a aVar = this.f10493g;
        Executor executor = this.f10494h;
        if (aVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: X.D
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a(true);
            }
        });
    }

    private void i(ByteBuffer byteBuffer, int i10) {
        p340w0.f.i(i10 <= byteBuffer.remaining());
        byte[] bArr = this.f10491e;
        if (bArr == null || bArr.length < i10) {
            this.f10491e = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f10491e, 0, i10).limit(i10 + iPosition).position(iPosition);
    }

    @Override // X.p
    public void a(p.a aVar, Executor executor) {
        boolean z10 = true;
        p340w0.f.j(!this.f10487a.get(), "AudioStream can not be started when setCallback.");
        d();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        p340w0.f.b(z10, "executor can't be null with non-null callback.");
        this.f10493g = aVar;
        this.f10494h = executor;
    }

    @Override // X.p
    public p.c read(ByteBuffer byteBuffer) {
        d();
        e();
        long jG = t.g(byteBuffer.remaining(), this.f10489c);
        int iE = (int) t.e(jG, this.f10489c);
        if (iE <= 0) {
            return p.c.c(0, this.f10492f);
        }
        long jD = this.f10492f + t.d(jG, this.f10490d);
        c(jD);
        i(byteBuffer, iE);
        p.c cVarC = p.c.c(iE, this.f10492f);
        this.f10492f = jD;
        return cVarC;
    }

    @Override // X.p
    public void release() {
        this.f10488b.getAndSet(true);
    }

    @Override // X.p
    public void start() {
        d();
        if (this.f10487a.getAndSet(true)) {
            return;
        }
        this.f10492f = f();
        h();
    }

    @Override // X.p
    public void stop() {
        d();
        this.f10487a.set(false);
    }
}
