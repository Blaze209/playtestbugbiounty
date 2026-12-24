package p146j1;

import p037c1.S;

/* JADX INFO: compiled from: DecoderCounters.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f37487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37488l;

    private void b(long j10, int i10) {
        this.f37487k += j10;
        this.f37488l += i10;
    }

    public void a(long j10) {
        b(j10, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return S.K("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f37477a), Integer.valueOf(this.f37478b), Integer.valueOf(this.f37479c), Integer.valueOf(this.f37480d), Integer.valueOf(this.f37481e), Integer.valueOf(this.f37482f), Integer.valueOf(this.f37483g), Integer.valueOf(this.f37484h), Integer.valueOf(this.f37485i), Integer.valueOf(this.f37486j), Long.valueOf(this.f37487k), Integer.valueOf(this.f37488l));
    }
}
