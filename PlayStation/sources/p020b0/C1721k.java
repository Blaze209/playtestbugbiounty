package p020b0;

import F.n;
import android.media.MediaCodec;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p340w0.f;

/* JADX INFO: renamed from: b0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EncodedDataImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class C1721k implements InterfaceC1719i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MediaCodec f21696q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MediaCodec.BufferInfo f21697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f21698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ByteBuffer f21699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final q<Void> f21700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c.a<Void> f21701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicBoolean f21702z = new AtomicBoolean(false);

    C1721k(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        this.f21696q = (MediaCodec) f.g(mediaCodec);
        this.f21698v = i10;
        this.f21699w = mediaCodec.getOutputBuffer(i10);
        this.f21697u = (MediaCodec.BufferInfo) f.g(bufferInfo);
        final AtomicReference atomicReference = new AtomicReference();
        this.f21700x = c.a(new c.InterfaceC0194c() { // from class: b0.j
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return C1721k.p(atomicReference, aVar);
            }
        });
        this.f21701y = (c.a) f.g((c.a) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(AtomicReference atomicReference, c.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    private void t() {
        if (this.f21702z.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    public q<Void> c() {
        return n.B(this.f21700x);
    }

    @Override // p020b0.InterfaceC1719i, java.lang.AutoCloseable
    public void close() {
        if (this.f21702z.getAndSet(true)) {
            return;
        }
        try {
            this.f21696q.releaseOutputBuffer(this.f21698v, false);
            this.f21701y.c(null);
        } catch (IllegalStateException e10) {
            this.f21701y.f(e10);
        }
    }

    @Override // p020b0.InterfaceC1719i
    public ByteBuffer d() {
        t();
        this.f21699w.position(this.f21697u.offset);
        ByteBuffer byteBuffer = this.f21699w;
        MediaCodec.BufferInfo bufferInfo = this.f21697u;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.f21699w;
    }

    @Override // p020b0.InterfaceC1719i
    public long f1() {
        return this.f21697u.presentationTimeUs;
    }

    @Override // p020b0.InterfaceC1719i
    public MediaCodec.BufferInfo k0() {
        return this.f21697u;
    }

    @Override // p020b0.InterfaceC1719i
    public long size() {
        return this.f21697u.size;
    }

    @Override // p020b0.InterfaceC1719i
    public boolean w0() {
        return (this.f21697u.flags & 1) != 0;
    }
}
