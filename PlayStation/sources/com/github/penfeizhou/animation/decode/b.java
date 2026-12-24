package com.github.penfeizhou.animation.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: FrameSeqDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<R extends Reader, W extends com.github.penfeizhou.animation.io.e> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f26294u = "b";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Rect f26295v = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p182l7.b f26297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f26298c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26301f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set<j> f26303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f26304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f26305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f26306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set<Bitmap> f26307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f26308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Map<Bitmap, Canvas> f26309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected ByteBuffer f26310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected volatile Rect f26311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private W f26312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private R f26313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile k f26315t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected List<com.github.penfeizhou.animation.decode.a<R, W>> f26299d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f26300e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f26302g = null;

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f26304i.get()) {
                return;
            }
            if (!b.this.q()) {
                b.this.R();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jQ = b.this.Q();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            b.this.f26298c.removeCallbacks(b.this.f26305j);
            b.this.f26298c.postDelayed(this, Math.max(0L, jQ - jCurrentTimeMillis2));
            for (j jVar : b.this.f26303h) {
                ByteBuffer byteBuffer = b.this.f26310o;
                if (byteBuffer != null) {
                    jVar.a(byteBuffer);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.github.penfeizhou.animation.decode.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class RunnableC0323b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f26317q;

        RunnableC0323b(j jVar) {
            this.f26317q = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f26303h.add(this.f26317q);
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f26319q;

        c(j jVar) {
            this.f26319q = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f26303h.remove(this.f26319q);
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f26303h.size() == 0) {
                b.this.R();
            }
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Thread f26322q;

        e(Thread thread) {
            this.f26322q = thread;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.f26311p == null) {
                        if (b.this.f26313r == null) {
                            b bVar = b.this;
                            bVar.f26313r = bVar.A(bVar.f26297b.a());
                        } else {
                            b.this.f26313r.reset();
                        }
                        b bVar2 = b.this;
                        bVar2.D(bVar2.I(bVar2.f26313r));
                    }
                } finally {
                    LockSupport.unpark(this.f26322q);
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                b.this.f26311p = b.f26295v;
            } catch (OutOfMemoryError e11) {
                e = e11;
                e.printStackTrace();
                b.this.f26311p = b.f26295v;
            }
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.E();
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f26301f = 0;
            b bVar = b.this;
            bVar.f26300e = -1;
            bVar.f26314s = false;
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    class i implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f26327q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f26328u;

        i(int i10, boolean z10) {
            this.f26327q = i10;
            this.f26328u = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
            try {
                b bVar = b.this;
                bVar.f26306k = this.f26327q;
                bVar.D(bVar.I(bVar.A(bVar.f26297b.a())));
                if (this.f26328u) {
                    b.this.E();
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    public interface j {
        void a(ByteBuffer byteBuffer);

        void b();

        void onStart();
    }

    /* JADX INFO: compiled from: FrameSeqDecoder.java */
    private enum k {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public b(p182l7.b bVar, j jVar) {
        HashSet hashSet = new HashSet();
        this.f26303h = hashSet;
        this.f26304i = new AtomicBoolean(true);
        this.f26305j = new a();
        this.f26306k = 1;
        this.f26307l = new HashSet();
        this.f26308m = new Object();
        this.f26309n = new WeakHashMap();
        this.f26312q = (W) C();
        this.f26313r = null;
        this.f26314s = false;
        this.f26315t = k.IDLE;
        this.f26297b = bVar;
        if (jVar != null) {
            hashSet.add(jVar);
        }
        int iA = p107g7.a.b().a();
        this.f26296a = iA;
        this.f26298c = new Handler(p107g7.a.b().c(iA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Rect rect) {
        this.f26311p = rect;
        long jWidth = ((long) rect.width()) * ((long) rect.height());
        int i10 = this.f26306k;
        long j10 = ((jWidth / (((long) i10) * ((long) i10))) + 1) * 4;
        try {
            this.f26310o = ByteBuffer.allocate((int) j10);
            if (this.f26312q == null) {
                this.f26312q = (W) C();
            }
        } catch (OutOfMemoryError e10) {
            Log.e(f26294u, String.format("OutOfMemoryError in FrameSeqDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j10 / 1048576.0d), Long.valueOf(j10)));
            this.f26310o = null;
            this.f26311p = f26295v;
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f26304i.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (w() == 0) {
                try {
                    R r10 = this.f26313r;
                    if (r10 == null) {
                        this.f26313r = (R) A(this.f26297b.a());
                    } else {
                        r10.reset();
                    }
                    D(I(this.f26313r));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            String str = f26294u;
            Log.i(str, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f26315t = k.RUNNING;
            if (z() != 0 && this.f26314s) {
                Log.i(str, r() + " No need to started");
                return;
            }
            this.f26300e = -1;
            this.f26298c.removeCallbacks(this.f26305j);
            this.f26305j.run();
            Iterator<j> it = this.f26303h.iterator();
            while (it.hasNext()) {
                it.next().onStart();
            }
        } catch (Throwable th2) {
            Log.i(f26294u, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f26315t = k.RUNNING;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.f26298c.removeCallbacks(this.f26305j);
        this.f26299d.clear();
        synchronized (this.f26308m) {
            try {
                for (Bitmap bitmap : this.f26307l) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.f26307l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f26310o != null) {
            this.f26310o = null;
        }
        this.f26309n.clear();
        try {
            R r10 = this.f26313r;
            if (r10 != null) {
                r10.close();
                this.f26313r = null;
            }
            W w10 = this.f26312q;
            if (w10 != null) {
                w10.close();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        K();
        this.f26315t = k.IDLE;
        Iterator<j> it = this.f26303h.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long Q() {
        int i10 = this.f26300e + 1;
        this.f26300e = i10;
        if (i10 >= w()) {
            this.f26300e = 0;
            this.f26301f++;
        }
        com.github.penfeizhou.animation.decode.a<R, W> aVarU = u(this.f26300e);
        if (aVarU == null) {
            return 0L;
        }
        M(aVarU);
        return aVarU.frameDuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        if (!G() || w() == 0) {
            return false;
        }
        if (z() <= 0 || this.f26301f < z() - 1) {
            return true;
        }
        if (this.f26301f == z() - 1 && this.f26300e < w() - 1) {
            return true;
        }
        this.f26314s = true;
        return false;
    }

    private String r() {
        return "";
    }

    private int z() {
        Integer num = this.f26302g;
        return num != null ? num.intValue() : x();
    }

    protected abstract R A(Reader reader);

    public int B() {
        return this.f26306k;
    }

    protected abstract W C();

    public boolean G() {
        return this.f26315t == k.RUNNING || this.f26315t == k.INITIALIZING;
    }

    protected Bitmap H(int i10, int i11) {
        synchronized (this.f26308m) {
            try {
                Iterator<Bitmap> it = this.f26307l.iterator();
                Bitmap bitmapCreateBitmap = null;
                while (it.hasNext()) {
                    int i12 = i10 * i11 * 4;
                    Bitmap next = it.next();
                    if (next != null && next.getAllocationByteCount() >= i12) {
                        it.remove();
                        if (next.getWidth() != i10 || next.getHeight() != i11) {
                            if (i10 > 0 && i11 > 0) {
                                next.reconfigure(i10, i11, Bitmap.Config.ARGB_8888);
                            }
                        }
                        next.eraseColor(0);
                        return next;
                    }
                    bitmapCreateBitmap = next;
                }
                if (i10 <= 0 || i11 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                } catch (OutOfMemoryError e11) {
                    e11.printStackTrace();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract Rect I(R r10);

    protected void J(Bitmap bitmap) {
        synchronized (this.f26308m) {
            if (bitmap != null) {
                try {
                    this.f26307l.add(bitmap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected abstract void K();

    public void L(j jVar) {
        this.f26298c.post(new c(jVar));
    }

    protected abstract void M(com.github.penfeizhou.animation.decode.a<R, W> aVar);

    public void N() {
        this.f26298c.post(new h());
    }

    public int O(int i10, int i11) {
        int iT = t(i10, i11);
        if (iT != B()) {
            boolean zG = G();
            this.f26298c.removeCallbacks(this.f26305j);
            this.f26298c.post(new i(iT, zG));
        }
        return iT;
    }

    public void P() {
        if (this.f26311p == f26295v) {
            return;
        }
        if (this.f26315t != k.RUNNING) {
            k kVar = this.f26315t;
            k kVar2 = k.INITIALIZING;
            if (kVar != kVar2) {
                if (this.f26315t == k.FINISHING) {
                    Log.e(f26294u, r() + " Processing,wait for finish at " + this.f26315t);
                }
                this.f26315t = kVar2;
                if (Looper.myLooper() == this.f26298c.getLooper()) {
                    E();
                    return;
                } else {
                    this.f26298c.post(new f());
                    return;
                }
            }
        }
        Log.i(f26294u, r() + " Already started");
    }

    public void R() {
        if (this.f26311p == f26295v) {
            return;
        }
        k kVar = this.f26315t;
        k kVar2 = k.FINISHING;
        if (kVar == kVar2 || this.f26315t == k.IDLE) {
            Log.i(f26294u, r() + "No need to stop");
            return;
        }
        if (this.f26315t == k.INITIALIZING) {
            Log.e(f26294u, r() + "Processing,wait for finish at " + this.f26315t);
        }
        this.f26315t = kVar2;
        if (Looper.myLooper() == this.f26298c.getLooper()) {
            F();
        } else {
            this.f26298c.post(new g());
        }
    }

    public void S() {
        this.f26298c.post(new d());
    }

    public void p(j jVar) {
        this.f26298c.post(new RunnableC0323b(jVar));
    }

    public Rect s() {
        if (this.f26311p == null) {
            if (this.f26315t == k.FINISHING) {
                Log.e(f26294u, "In finishing,do not interrupt");
            }
            Thread threadCurrentThread = Thread.currentThread();
            this.f26298c.post(new e(threadCurrentThread));
            LockSupport.park(threadCurrentThread);
        }
        return this.f26311p == null ? f26295v : this.f26311p;
    }

    protected int t(int i10, int i11) {
        int i12 = 1;
        if (i10 != 0 && i11 != 0) {
            int iMin = Math.min(s().width() / i10, s().height() / i11);
            while (true) {
                int i13 = i12 * 2;
                if (i13 > iMin) {
                    break;
                }
                i12 = i13;
            }
        }
        return i12;
    }

    public com.github.penfeizhou.animation.decode.a<R, W> u(int i10) {
        if (i10 < 0 || i10 >= this.f26299d.size()) {
            return null;
        }
        return this.f26299d.get(i10);
    }

    public Bitmap v(int i10) {
        if (this.f26315t != k.IDLE) {
            Log.e(f26294u, r() + ",stop first");
            return null;
        }
        this.f26315t = k.RUNNING;
        this.f26304i.compareAndSet(true, false);
        if (this.f26299d.size() == 0) {
            R r10 = this.f26313r;
            if (r10 == null) {
                this.f26313r = (R) A(this.f26297b.a());
            } else {
                r10.reset();
            }
            D(I(this.f26313r));
        }
        if (i10 < 0) {
            i10 += this.f26299d.size();
        }
        int i11 = i10 >= 0 ? i10 : 0;
        this.f26300e = -1;
        while (this.f26300e < i11 && q()) {
            Q();
        }
        this.f26310o.rewind();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(s().width() / B(), s().height() / B(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(this.f26310o);
        F();
        return bitmapCreateBitmap;
    }

    public int w() {
        return this.f26299d.size();
    }

    protected abstract int x();

    public int y() {
        int iCapacity;
        synchronized (this.f26308m) {
            try {
                iCapacity = 0;
                for (Bitmap bitmap : this.f26307l) {
                    if (!bitmap.isRecycled()) {
                        iCapacity += bitmap.getAllocationByteCount();
                    }
                }
                ByteBuffer byteBuffer = this.f26310o;
                if (byteBuffer != null) {
                    iCapacity += byteBuffer.capacity();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iCapacity;
    }
}
