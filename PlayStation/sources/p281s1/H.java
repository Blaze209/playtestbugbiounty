package p281s1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import p037c1.C1774a;
import p037c1.J;
import p037c1.S;
import p131i1.c;

/* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class H implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f45934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f45935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f45936c;

    /* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
    public static class b implements j.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [s1.H$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // s1.j.b
        public j a(j.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecB = b(aVar);
                try {
                    J.a("configureCodec");
                    mediaCodecB.configure(aVar.f45988b, aVar.f45990d, aVar.f45991e, aVar.f45992f);
                    J.b();
                    J.a("startCodec");
                    mediaCodecB.start();
                    J.b();
                    return new H(mediaCodecB);
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (RuntimeException e12) {
                e = e12;
            }
        }

        protected MediaCodec b(j.a aVar) throws IOException {
            C1774a.f(aVar.f45987a);
            String str = aVar.f45987a.f45996a;
            J.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            J.b();
            return mediaCodecCreateByCodecName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(j.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        dVar.a(this, j10, j11);
    }

    @Override // p281s1.j
    public void a(Bundle bundle) {
        this.f45934a.setParameters(bundle);
    }

    @Override // p281s1.j
    public void b(int i10, int i11, c cVar, long j10, int i12) {
        this.f45934a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // p281s1.j
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f45934a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // p281s1.j
    public boolean d() {
        return false;
    }

    @Override // p281s1.j
    public MediaFormat e() {
        return this.f45934a.getOutputFormat();
    }

    @Override // p281s1.j
    public void f(final j.d dVar, Handler handler) {
        this.f45934a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: s1.G
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f45932a.q(dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p281s1.j
    public void flush() {
        this.f45934a.flush();
    }

    @Override // p281s1.j
    public void g(int i10, long j10) {
        this.f45934a.releaseOutputBuffer(i10, j10);
    }

    @Override // p281s1.j
    public int h() {
        return this.f45934a.dequeueInputBuffer(0L);
    }

    @Override // p281s1.j
    public int i(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f45934a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && S.f22447a < 21) {
                this.f45936c = this.f45934a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // p281s1.j
    public void j(int i10, boolean z10) {
        this.f45934a.releaseOutputBuffer(i10, z10);
    }

    @Override // p281s1.j
    public void k(int i10) {
        this.f45934a.setVideoScalingMode(i10);
    }

    @Override // p281s1.j
    public ByteBuffer l(int i10) {
        return S.f22447a >= 21 ? this.f45934a.getInputBuffer(i10) : ((ByteBuffer[]) S.l(this.f45935b))[i10];
    }

    @Override // p281s1.j
    public void m(Surface surface) {
        this.f45934a.setOutputSurface(surface);
    }

    @Override // p281s1.j
    public ByteBuffer n(int i10) {
        return S.f22447a >= 21 ? this.f45934a.getOutputBuffer(i10) : ((ByteBuffer[]) S.l(this.f45936c))[i10];
    }

    @Override // p281s1.j
    public void release() {
        this.f45935b = null;
        this.f45936c = null;
        try {
            int i10 = S.f22447a;
            if (i10 >= 30 && i10 < 33) {
                this.f45934a.stop();
            }
        } finally {
            this.f45934a.release();
        }
    }

    private H(MediaCodec mediaCodec) {
        this.f45934a = mediaCodec;
        if (S.f22447a < 21) {
            this.f45935b = mediaCodec.getInputBuffers();
            this.f45936c = mediaCodec.getOutputBuffers();
        }
    }
}
