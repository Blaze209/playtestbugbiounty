package p020b0;

import F.n;
import android.media.MediaCodec;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p340w0.f;

/* JADX INFO: compiled from: InputBufferImpl.java */
/* JADX INFO: loaded from: classes.dex */
class j0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f21688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f21690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q<Void> f21691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c.a<Void> f21692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f21693f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21694g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21695h = false;

    j0(MediaCodec mediaCodec, int i10) {
        this.f21688a = (MediaCodec) f.g(mediaCodec);
        this.f21689b = f.d(i10);
        this.f21690c = mediaCodec.getInputBuffer(i10);
        final AtomicReference atomicReference = new AtomicReference();
        this.f21691d = c.a(new c.InterfaceC0194c() { // from class: b0.i0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return j0.g(atomicReference, aVar);
            }
        });
        this.f21692e = (c.a) f.g((c.a) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(AtomicReference atomicReference, c.a aVar) {
        atomicReference.set(aVar);
        return "Terminate InputBuffer";
    }

    private void h() {
        if (this.f21693f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }

    @Override // p020b0.h0
    public q<Void> a() {
        return n.B(this.f21691d);
    }

    @Override // p020b0.h0
    public void b(boolean z10) {
        h();
        this.f21695h = z10;
    }

    @Override // p020b0.h0
    public boolean c() {
        if (this.f21693f.getAndSet(true)) {
            return false;
        }
        try {
            this.f21688a.queueInputBuffer(this.f21689b, this.f21690c.position(), this.f21690c.limit(), this.f21694g, this.f21695h ? 4 : 0);
            this.f21692e.c(null);
            return true;
        } catch (IllegalStateException e10) {
            this.f21692e.f(e10);
            return false;
        }
    }

    @Override // p020b0.h0
    public boolean cancel() {
        if (this.f21693f.getAndSet(true)) {
            return false;
        }
        try {
            this.f21688a.queueInputBuffer(this.f21689b, 0, 0, 0L, 0);
            this.f21692e.c(null);
        } catch (IllegalStateException e10) {
            this.f21692e.f(e10);
        }
        return true;
    }

    @Override // p020b0.h0
    public ByteBuffer d() {
        h();
        return this.f21690c;
    }

    @Override // p020b0.h0
    public void e(long j10) {
        h();
        f.a(j10 >= 0);
        this.f21694g = j10;
    }
}
