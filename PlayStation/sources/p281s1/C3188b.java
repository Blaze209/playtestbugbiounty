package p281s1;

import S8.s;
import Z0.C1276u;
import Z0.I;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import p037c1.J;
import p037c1.S;
import p131i1.c;

/* JADX INFO: renamed from: s1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class C3188b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f45940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3193g f45941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f45942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45944e;

    /* JADX INFO: renamed from: s1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
    public static final class C0515b implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s<HandlerThread> f45945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s<HandlerThread> f45946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f45947c;

        public C0515b(final int i10) {
            this(new s() { // from class: s1.c
                @Override // S8.s
                public final Object get() {
                    return C3188b.C0515b.f(i10);
                }
            }, new s() { // from class: s1.d
                @Override // S8.s
                public final Object get() {
                    return C3188b.C0515b.g(i10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread f(int i10) {
            return new HandlerThread(C3188b.t(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread g(int i10) {
            return new HandlerThread(C3188b.u(i10));
        }

        private static boolean h(C1276u c1276u) {
            int i10 = S.f22447a;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || I.s(c1276u.f12337n);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [s1.b$a] */
        /* JADX WARN: Type inference failed for: r1v1, types: [s1.b] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // s1.j.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C3188b a(j.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            k c3191e;
            String str = aVar.f45987a.f45996a;
            ?? r10 = 0;
            r10 = 0;
            try {
                J.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i10 = aVar.f45992f;
                    if (this.f45947c && h(aVar.f45989c)) {
                        c3191e = new I(mediaCodecCreateByCodecName);
                        i10 |= 4;
                    } else {
                        c3191e = new C3191e(mediaCodecCreateByCodecName, this.f45946b.get());
                    }
                    C3188b c3188b = new C3188b(mediaCodecCreateByCodecName, this.f45945a.get(), c3191e);
                    try {
                        J.b();
                        c3188b.w(aVar.f45988b, aVar.f45990d, aVar.f45991e, i10);
                        return c3188b;
                    } catch (Exception e10) {
                        e = e10;
                        r10 = c3188b;
                        if (r10 != 0) {
                            r10.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void e(boolean z10) {
            this.f45947c = z10;
        }

        C0515b(s<HandlerThread> sVar, s<HandlerThread> sVar2) {
            this.f45945a = sVar;
            this.f45946b = sVar2;
            this.f45947c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int i10) {
        return v(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(int i10) {
        return v(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String v(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        this.f45941b.h(this.f45940a);
        J.a("configureCodec");
        this.f45940a.configure(mediaFormat, surface, mediaCrypto, i10);
        J.b();
        this.f45942c.start();
        J.a("startCodec");
        this.f45940a.start();
        J.b();
        this.f45944e = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(j.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        dVar.a(this, j10, j11);
    }

    @Override // p281s1.j
    public void a(Bundle bundle) {
        this.f45942c.a(bundle);
    }

    @Override // p281s1.j
    public void b(int i10, int i11, c cVar, long j10, int i12) {
        this.f45942c.b(i10, i11, cVar, j10, i12);
    }

    @Override // p281s1.j
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f45942c.c(i10, i11, i12, j10, i13);
    }

    @Override // p281s1.j
    public boolean d() {
        return false;
    }

    @Override // p281s1.j
    public MediaFormat e() {
        return this.f45941b.g();
    }

    @Override // p281s1.j
    public void f(final j.d dVar, Handler handler) {
        this.f45940a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: s1.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f45938a.x(dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p281s1.j
    public void flush() {
        this.f45942c.flush();
        this.f45940a.flush();
        this.f45941b.e();
        this.f45940a.start();
    }

    @Override // p281s1.j
    public void g(int i10, long j10) {
        this.f45940a.releaseOutputBuffer(i10, j10);
    }

    @Override // p281s1.j
    public int h() {
        this.f45942c.d();
        return this.f45941b.c();
    }

    @Override // p281s1.j
    public int i(MediaCodec.BufferInfo bufferInfo) {
        this.f45942c.d();
        return this.f45941b.d(bufferInfo);
    }

    @Override // p281s1.j
    public void j(int i10, boolean z10) {
        this.f45940a.releaseOutputBuffer(i10, z10);
    }

    @Override // p281s1.j
    public void k(int i10) {
        this.f45940a.setVideoScalingMode(i10);
    }

    @Override // p281s1.j
    public ByteBuffer l(int i10) {
        return this.f45940a.getInputBuffer(i10);
    }

    @Override // p281s1.j
    public void m(Surface surface) {
        this.f45940a.setOutputSurface(surface);
    }

    @Override // p281s1.j
    public ByteBuffer n(int i10) {
        return this.f45940a.getOutputBuffer(i10);
    }

    @Override // p281s1.j
    public boolean o(j.c cVar) {
        this.f45941b.p(cVar);
        return true;
    }

    @Override // p281s1.j
    public void release() {
        try {
            if (this.f45944e == 1) {
                this.f45942c.shutdown();
                this.f45941b.q();
            }
            this.f45944e = 2;
            if (this.f45943d) {
                return;
            }
            try {
                int i10 = S.f22447a;
                if (i10 >= 30 && i10 < 33) {
                    this.f45940a.stop();
                }
            } finally {
                this.f45940a.release();
                this.f45943d = true;
            }
        } catch (Throwable th) {
            if (!this.f45943d) {
                try {
                    int i11 = S.f22447a;
                    if (i11 >= 30 && i11 < 33) {
                        this.f45940a.stop();
                    }
                } finally {
                    this.f45940a.release();
                    this.f45943d = true;
                }
            }
            throw th;
        }
    }

    private C3188b(MediaCodec mediaCodec, HandlerThread handlerThread, k kVar) {
        this.f45940a = mediaCodec;
        this.f45941b = new C3193g(handlerThread);
        this.f45942c = kVar;
        this.f45944e = 0;
    }
}
