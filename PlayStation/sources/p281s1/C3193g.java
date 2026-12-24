package p281s1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p037c1.C1774a;
import p037c1.S;
import p145j0.e;

/* JADX INFO: renamed from: s1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsynchronousMediaCodecCallback.java */
/* JADX INFO: loaded from: classes.dex */
final class C3193g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f45967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f45968c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f45973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f45974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f45975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f45976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f45977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f45978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f45979n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j.c f45980o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f45966a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f45969d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f45970e = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<MediaCodec.BufferInfo> f45971f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<MediaFormat> f45972g = new ArrayDeque<>();

    C3193g(HandlerThread handlerThread) {
        this.f45967b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f45970e.a(-2);
        this.f45972g.add(mediaFormat);
    }

    private void f() {
        if (!this.f45972g.isEmpty()) {
            this.f45974i = this.f45972g.getLast();
        }
        this.f45969d.b();
        this.f45970e.b();
        this.f45971f.clear();
        this.f45972g.clear();
    }

    private boolean i() {
        return this.f45977l > 0 || this.f45978m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f45979n;
        if (illegalStateException == null) {
            return;
        }
        this.f45979n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f45976k;
        if (cryptoException == null) {
            return;
        }
        this.f45976k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f45975j;
        if (codecException == null) {
            return;
        }
        this.f45975j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f45966a) {
            try {
                if (this.f45978m) {
                    return;
                }
                long j10 = this.f45977l - 1;
                this.f45977l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.f45966a) {
            this.f45979n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f45966a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f45969d.d()) {
                    iE = this.f45969d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f45966a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f45970e.d()) {
                    return -1;
                }
                int iE = this.f45970e.e();
                if (iE >= 0) {
                    C1774a.j(this.f45973h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f45971f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iE == -2) {
                    this.f45973h = this.f45972g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f45966a) {
            this.f45977l++;
            ((Handler) S.l(this.f45968c)).post(new Runnable() { // from class: s1.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45965q.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f45966a) {
            try {
                mediaFormat = this.f45973h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        C1774a.h(this.f45968c == null);
        this.f45967b.start();
        Handler handler = new Handler(this.f45967b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f45968c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f45966a) {
            this.f45976k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f45966a) {
            this.f45975j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f45966a) {
            try {
                this.f45969d.a(i10);
                j.c cVar = this.f45980o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f45966a) {
            try {
                MediaFormat mediaFormat = this.f45974i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f45974i = null;
                }
                this.f45970e.a(i10);
                this.f45971f.add(bufferInfo);
                j.c cVar = this.f45980o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f45966a) {
            b(mediaFormat);
            this.f45974i = null;
        }
    }

    public void p(j.c cVar) {
        synchronized (this.f45966a) {
            this.f45980o = cVar;
        }
    }

    public void q() {
        synchronized (this.f45966a) {
            this.f45978m = true;
            this.f45967b.quit();
            f();
        }
    }
}
