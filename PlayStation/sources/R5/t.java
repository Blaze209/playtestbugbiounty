package R5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: classes2.dex */
public class t implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final A<Bitmap> f7792a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f7795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7796e;

    public t(int i10, int i11, F f10, O4.d dVar) {
        this.f7793b = i10;
        this.f7794c = i11;
        this.f7795d = f10;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    private Bitmap h(int i10) {
        this.f7795d.a(i10);
        return Bitmap.createBitmap(1, i10, Bitmap.Config.ALPHA_8);
    }

    private synchronized void k(int i10) {
        Bitmap bitmapE;
        while (this.f7796e > i10 && (bitmapE = this.f7792a.e()) != null) {
            int iD = this.f7792a.d(bitmapE);
            this.f7796e -= iD;
            this.f7795d.e(iD);
        }
    }

    @Override // O4.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i10) {
        try {
            int i11 = this.f7796e;
            int i12 = this.f7793b;
            if (i11 > i12) {
                k(i12);
            }
            Bitmap bitmap = this.f7792a.get(i10);
            if (bitmap == null) {
                return h(i10);
            }
            int iD = this.f7792a.d(bitmap);
            this.f7796e -= iD;
            this.f7795d.b(iD);
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // O4.f, P4.h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        int iD = this.f7792a.d(bitmap);
        if (iD <= this.f7794c) {
            this.f7795d.g(iD);
            this.f7792a.c(bitmap);
            synchronized (this) {
                this.f7796e += iD;
            }
        }
    }
}
