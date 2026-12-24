package p281s1;

import android.media.MediaCodec;
import android.os.Bundle;
import p131i1.c;

/* JADX INFO: compiled from: SynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes.dex */
class I implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f45937a;

    public I(MediaCodec mediaCodec) {
        this.f45937a = mediaCodec;
    }

    @Override // p281s1.k
    public void a(Bundle bundle) {
        this.f45937a.setParameters(bundle);
    }

    @Override // p281s1.k
    public void b(int i10, int i11, c cVar, long j10, int i12) {
        this.f45937a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // p281s1.k
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f45937a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // p281s1.k
    public void d() {
    }

    @Override // p281s1.k
    public void flush() {
    }

    @Override // p281s1.k
    public void shutdown() {
    }

    @Override // p281s1.k
    public void start() {
    }
}
