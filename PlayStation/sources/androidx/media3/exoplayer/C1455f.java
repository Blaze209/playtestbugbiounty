package androidx.media3.exoplayer;

import app.notifee.core.event.BlockStateEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import java.util.HashMap;
import java.util.Iterator;
import p037c1.C1774a;
import p161k1.B1;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLoadControl.java */
/* JADX INFO: loaded from: classes.dex */
public class C1455f implements W {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1.g f17782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f17785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f17787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f17788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f17789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f17790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<B1, b> f17791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17792l;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b */
    /* JADX INFO: compiled from: DefaultLoadControl.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17794b;

        private b() {
        }
    }

    public C1455f() {
        this(new C1.g(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void a(int i10, int i11, String str, String str2) {
        C1774a.b(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int w(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 131072;
        }
    }

    private void x(B1 b10) {
        if (this.f17791k.remove(b10) != null) {
            z();
        }
    }

    private void y(B1 b10) {
        b bVar = (b) C1774a.f(this.f17791k.get(b10));
        int i10 = this.f17787g;
        if (i10 == -1) {
            i10 = 13107200;
        }
        bVar.f17794b = i10;
        bVar.f17793a = false;
    }

    private void z() {
        if (this.f17791k.isEmpty()) {
            this.f17782b.g();
        } else {
            this.f17782b.h(c());
        }
    }

    protected int b(u0[] u0VarArr, B1.z[] zVarArr) {
        int iW = 0;
        for (int i10 = 0; i10 < u0VarArr.length; i10++) {
            if (zVarArr[i10] != null) {
                iW += w(u0VarArr[i10].a());
            }
        }
        return Math.max(13107200, iW);
    }

    int c() {
        Iterator<b> it = this.f17791k.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += it.next().f17794b;
        }
        return i10;
    }

    @Override // androidx.media3.exoplayer.W
    public boolean f(W.a aVar) {
        long jR0 = p037c1.S.r0(aVar.f17513e, aVar.f17514f);
        long jMin = aVar.f17516h ? this.f17786f : this.f17785e;
        long j10 = aVar.f17517i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        return jMin <= 0 || jR0 >= jMin || (!this.f17788h && this.f17782b.d() >= c());
    }

    @Override // androidx.media3.exoplayer.W
    public long j(B1 b10) {
        return this.f17789i;
    }

    @Override // androidx.media3.exoplayer.W
    public void k(B1 b10, Z0.Y y10, x1.D.b bVar, u0[] u0VarArr, p356x1.m0 m0Var, B1.z[] zVarArr) {
        b bVar2 = (b) C1774a.f(this.f17791k.get(b10));
        int iB = this.f17787g;
        if (iB == -1) {
            iB = b(u0VarArr, zVarArr);
        }
        bVar2.f17794b = iB;
        z();
    }

    @Override // androidx.media3.exoplayer.W
    public boolean l(W.a aVar) {
        b bVar = (b) C1774a.f(this.f17791k.get(aVar.f17509a));
        boolean z10 = true;
        boolean z11 = this.f17782b.d() >= c();
        long jMin = this.f17783c;
        float f10 = aVar.f17514f;
        if (f10 > 1.0f) {
            jMin = Math.min(p037c1.S.m0(jMin, f10), this.f17784d);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f17513e;
        if (j10 < jMax) {
            if (!this.f17788h && z11) {
                z10 = false;
            }
            bVar.f17793a = z10;
            if (!z10 && j10 < 500000) {
                p037c1.r.i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f17784d || z11) {
            bVar.f17793a = false;
        }
        return bVar.f17793a;
    }

    @Override // androidx.media3.exoplayer.W
    public void m(B1 b10) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f17792l;
        C1774a.i(j10 == -1 || j10 == id2, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f17792l = id2;
        if (!this.f17791k.containsKey(b10)) {
            this.f17791k.put(b10, new b());
        }
        y(b10);
    }

    @Override // androidx.media3.exoplayer.W
    public boolean o(B1 b10) {
        return this.f17790j;
    }

    @Override // androidx.media3.exoplayer.W
    public void s(B1 b10) {
        x(b10);
        if (this.f17791k.isEmpty()) {
            this.f17792l = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.W
    public C1.b u() {
        return this.f17782b;
    }

    @Override // androidx.media3.exoplayer.W
    public void v(B1 b10) {
        x(b10);
    }

    protected C1455f(C1.g gVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        a(i12, 0, "bufferForPlaybackMs", "0");
        a(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        a(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i11, i10, "maxBufferMs", "minBufferMs");
        a(i15, 0, "backBufferDurationMs", "0");
        this.f17782b = gVar;
        this.f17783c = p037c1.S.c1(i10);
        this.f17784d = p037c1.S.c1(i11);
        this.f17785e = p037c1.S.c1(i12);
        this.f17786f = p037c1.S.c1(i13);
        this.f17787g = i14;
        this.f17788h = z10;
        this.f17789i = p037c1.S.c1(i15);
        this.f17790j = z11;
        this.f17791k = new HashMap<>();
        this.f17792l = -1L;
    }
}
