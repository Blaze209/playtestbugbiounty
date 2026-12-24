package p281s1;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p037c1.C1774a;
import p037c1.C1781h;
import p037c1.S;
import p068e0.i;
import p131i1.c;

/* JADX INFO: renamed from: s1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes.dex */
class C3191e implements k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque<b> f45950g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f45951h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f45952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f45953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f45954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f45955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1781h f45956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45957f;

    /* JADX INFO: renamed from: s1.e$a */
    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C3191e.this.j(message);
        }
    }

    /* JADX INFO: renamed from: s1.e$b */
    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f45961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f45962d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f45963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f45964f;

        b() {
        }

        public void a(int i10, int i11, int i12, long j10, int i13) {
            this.f45959a = i10;
            this.f45960b = i11;
            this.f45961c = i12;
            this.f45963e = j10;
            this.f45964f = i13;
        }
    }

    public C3191e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C1781h());
    }

    private void f() {
        this.f45956e.c();
        ((Handler) C1774a.f(this.f45954c)).obtainMessage(3).sendToTarget();
        this.f45956e.a();
    }

    private static void g(c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f36804f;
        cryptoInfo.numBytesOfClearData = i(cVar.f36802d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f36803e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C1774a.f(h(cVar.f36800b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C1774a.f(h(cVar.f36799a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f36801c;
        if (S.f22447a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f36805g, cVar.f36806h));
        }
    }

    private static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Message message) {
        b bVar;
        int i10 = message.what;
        if (i10 == 1) {
            bVar = (b) message.obj;
            k(bVar.f45959a, bVar.f45960b, bVar.f45961c, bVar.f45963e, bVar.f45964f);
        } else if (i10 != 2) {
            bVar = null;
            if (i10 == 3) {
                this.f45956e.e();
            } else if (i10 != 4) {
                i.a(this.f45955d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                m((Bundle) message.obj);
            }
        } else {
            bVar = (b) message.obj;
            l(bVar.f45959a, bVar.f45960b, bVar.f45962d, bVar.f45963e, bVar.f45964f);
        }
        if (bVar != null) {
            p(bVar);
        }
    }

    private void k(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f45952a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            i.a(this.f45955d, null, e10);
        }
    }

    private void l(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f45951h) {
                this.f45952a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            i.a(this.f45955d, null, e10);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.f45952a.setParameters(bundle);
        } catch (RuntimeException e10) {
            i.a(this.f45955d, null, e10);
        }
    }

    private void n() {
        ((Handler) C1774a.f(this.f45954c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque<b> arrayDeque = f45950g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque<b> arrayDeque = f45950g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // p281s1.k
    public void a(Bundle bundle) {
        d();
        ((Handler) S.l(this.f45954c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p281s1.k
    public void b(int i10, int i11, c cVar, long j10, int i12) {
        d();
        b bVarO = o();
        bVarO.a(i10, i11, 0, j10, i12);
        g(cVar, bVarO.f45962d);
        ((Handler) S.l(this.f45954c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // p281s1.k
    public void c(int i10, int i11, int i12, long j10, int i13) {
        d();
        b bVarO = o();
        bVarO.a(i10, i11, i12, j10, i13);
        ((Handler) S.l(this.f45954c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // p281s1.k
    public void d() {
        RuntimeException andSet = this.f45955d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // p281s1.k
    public void flush() {
        if (this.f45957f) {
            try {
                n();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // p281s1.k
    public void shutdown() {
        if (this.f45957f) {
            flush();
            this.f45953b.quit();
        }
        this.f45957f = false;
    }

    @Override // p281s1.k
    public void start() {
        if (this.f45957f) {
            return;
        }
        this.f45953b.start();
        this.f45954c = new a(this.f45953b.getLooper());
        this.f45957f = true;
    }

    C3191e(MediaCodec mediaCodec, HandlerThread handlerThread, C1781h c1781h) {
        this.f45952a = mediaCodec;
        this.f45953b = handlerThread;
        this.f45956e = c1781h;
        this.f45955d = new AtomicReference<>();
    }
}
