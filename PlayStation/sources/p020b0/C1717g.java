package p020b0;

import android.media.MediaCodec;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import p340w0.f;

/* JADX INFO: renamed from: b0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BufferCopiedEncodedData.java */
/* JADX INFO: loaded from: classes.dex */
public class C1717g implements InterfaceC1719i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ByteBuffer f21679q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MediaCodec.BufferInfo f21680u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final q<Void> f21681v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c.a<Void> f21682w;

    public C1717g(InterfaceC1719i interfaceC1719i) {
        this.f21680u = p(interfaceC1719i);
        this.f21679q = c(interfaceC1719i);
        final AtomicReference atomicReference = new AtomicReference();
        this.f21681v = c.a(new c.InterfaceC0194c() { // from class: b0.f
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return C1717g.t(atomicReference, aVar);
            }
        });
        this.f21682w = (c.a) f.g((c.a) atomicReference.get());
    }

    private ByteBuffer c(InterfaceC1719i interfaceC1719i) {
        ByteBuffer byteBufferD = interfaceC1719i.d();
        MediaCodec.BufferInfo bufferInfoK0 = interfaceC1719i.k0();
        byteBufferD.position(bufferInfoK0.offset);
        byteBufferD.limit(bufferInfoK0.offset + bufferInfoK0.size);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfoK0.size);
        byteBufferAllocate.order(byteBufferD.order());
        byteBufferAllocate.put(byteBufferD);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private MediaCodec.BufferInfo p(InterfaceC1719i interfaceC1719i) {
        MediaCodec.BufferInfo bufferInfoK0 = interfaceC1719i.k0();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, bufferInfoK0.size, bufferInfoK0.presentationTimeUs, bufferInfoK0.flags);
        return bufferInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object t(AtomicReference atomicReference, c.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    @Override // p020b0.InterfaceC1719i, java.lang.AutoCloseable
    public void close() {
        this.f21682w.c(null);
    }

    @Override // p020b0.InterfaceC1719i
    public ByteBuffer d() {
        return this.f21679q;
    }

    @Override // p020b0.InterfaceC1719i
    public long f1() {
        return this.f21680u.presentationTimeUs;
    }

    @Override // p020b0.InterfaceC1719i
    public MediaCodec.BufferInfo k0() {
        return this.f21680u;
    }

    @Override // p020b0.InterfaceC1719i
    public long size() {
        return this.f21680u.size;
    }

    @Override // p020b0.InterfaceC1719i
    public boolean w0() {
        return (this.f21680u.flags & 1) != 0;
    }
}
