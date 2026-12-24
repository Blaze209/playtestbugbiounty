package p164k4;

import X3.f;
import X3.m;
import Z3.j;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.bumptech.glide.request.h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p007a4.d;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V3.a f38070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f38071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f38072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final l f38073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f38074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k<Bitmap> f38078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f38079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f38081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f38082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private m<Bitmap> f38083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f38084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f38087r;

    /* JADX INFO: compiled from: GifFrameLoader.java */
    static class a extends p239p4.c<Bitmap> {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Handler f38088w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final int f38089x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final long f38090y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Bitmap f38091z;

        a(Handler handler, int i10, long j10) {
            this.f38088w = handler;
            this.f38089x = i10;
            this.f38090y = j10;
        }

        Bitmap a() {
            return this.f38091z;
        }

        @Override // p239p4.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void h(Bitmap bitmap, p254q4.d<? super Bitmap> dVar) {
            this.f38091z = bitmap;
            this.f38088w.sendMessageAtTime(this.f38088w.obtainMessage(1, this), this.f38090y);
        }

        @Override // p239p4.j
        public void j(Drawable drawable) {
            this.f38091z = null;
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f38073d.clear((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, V3.a aVar, int i10, int i11, m<Bitmap> mVar, Bitmap bitmap) {
        this(cVar.h(), com.bumptech.glide.c.C(cVar.j()), aVar, null, i(com.bumptech.glide.c.C(cVar.j()), i10, i11), mVar, bitmap);
    }

    private static f g() {
        return new p269r4.d(Double.valueOf(Math.random()));
    }

    private static k<Bitmap> i(l lVar, int i10, int i11) {
        return lVar.asBitmap().apply((com.bumptech.glide.request.a<?>) h.diskCacheStrategyOf(j.f12590b).useAnimationPool(true).skipMemoryCache(true).override(i10, i11));
    }

    private void l() {
        if (!this.f38075f || this.f38076g) {
            return;
        }
        if (this.f38077h) {
            p284s4.j.a(this.f38084o == null, "Pending target must be null when starting from the first frame");
            this.f38070a.f();
            this.f38077h = false;
        }
        a aVar = this.f38084o;
        if (aVar != null) {
            this.f38084o = null;
            m(aVar);
            return;
        }
        this.f38076g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f38070a.d());
        this.f38070a.c();
        this.f38081l = new a(this.f38071b, this.f38070a.g(), jUptimeMillis);
        this.f38078i.apply((com.bumptech.glide.request.a<?>) h.signatureOf(g())).mo34load((Object) this.f38070a).into(this.f38081l);
    }

    private void n() {
        Bitmap bitmap = this.f38082m;
        if (bitmap != null) {
            this.f38074e.c(bitmap);
            this.f38082m = null;
        }
    }

    private void p() {
        if (this.f38075f) {
            return;
        }
        this.f38075f = true;
        this.f38080k = false;
        l();
    }

    private void q() {
        this.f38075f = false;
    }

    void a() {
        this.f38072c.clear();
        n();
        q();
        a aVar = this.f38079j;
        if (aVar != null) {
            this.f38073d.clear(aVar);
            this.f38079j = null;
        }
        a aVar2 = this.f38081l;
        if (aVar2 != null) {
            this.f38073d.clear(aVar2);
            this.f38081l = null;
        }
        a aVar3 = this.f38084o;
        if (aVar3 != null) {
            this.f38073d.clear(aVar3);
            this.f38084o = null;
        }
        this.f38070a.clear();
        this.f38080k = true;
    }

    ByteBuffer b() {
        return this.f38070a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f38079j;
        return aVar != null ? aVar.a() : this.f38082m;
    }

    int d() {
        a aVar = this.f38079j;
        if (aVar != null) {
            return aVar.f38089x;
        }
        return -1;
    }

    Bitmap e() {
        return this.f38082m;
    }

    int f() {
        return this.f38070a.a();
    }

    int h() {
        return this.f38087r;
    }

    int j() {
        return this.f38070a.h() + this.f38085p;
    }

    int k() {
        return this.f38086q;
    }

    void m(a aVar) {
        this.f38076g = false;
        if (this.f38080k) {
            this.f38071b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f38075f) {
            if (this.f38077h) {
                this.f38071b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f38084o = aVar;
                return;
            }
        }
        if (aVar.a() != null) {
            n();
            a aVar2 = this.f38079j;
            this.f38079j = aVar;
            for (int size = this.f38072c.size() - 1; size >= 0; size--) {
                this.f38072c.get(size).a();
            }
            if (aVar2 != null) {
                this.f38071b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(m<Bitmap> mVar, Bitmap bitmap) {
        this.f38083n = (m) p284s4.j.d(mVar);
        this.f38082m = (Bitmap) p284s4.j.d(bitmap);
        this.f38078i = this.f38078i.apply((com.bumptech.glide.request.a<?>) new h().transform(mVar));
        this.f38085p = p284s4.k.h(bitmap);
        this.f38086q = bitmap.getWidth();
        this.f38087r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f38080k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f38072c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f38072c.isEmpty();
        this.f38072c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f38072c.remove(bVar);
        if (this.f38072c.isEmpty()) {
            q();
        }
    }

    g(d dVar, l lVar, V3.a aVar, Handler handler, k<Bitmap> kVar, m<Bitmap> mVar, Bitmap bitmap) {
        this.f38072c = new ArrayList();
        this.f38073d = lVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f38074e = dVar;
        this.f38071b = handler;
        this.f38078i = kVar;
        this.f38070a = aVar;
        o(mVar, bitmap);
    }
}
