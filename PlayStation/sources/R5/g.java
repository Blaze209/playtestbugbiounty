package R5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapCounter.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final P4.h<Bitmap> f7768e;

    /* JADX INFO: compiled from: BitmapCounter.java */
    class a implements P4.h<Bitmap> {
        a() {
        }

        @Override // P4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Bitmap bitmap) {
            try {
                g.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public g(int i10, int i11) {
        L4.k.b(Boolean.valueOf(i10 > 0));
        L4.k.b(Boolean.valueOf(i11 > 0));
        this.f7766c = i10;
        this.f7767d = i11;
        this.f7768e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int iJ = Z5.c.j(bitmap);
        L4.k.c(this.f7764a > 0, "No bitmaps registered.");
        long j10 = iJ;
        L4.k.d(j10 <= this.f7765b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iJ), Long.valueOf(this.f7765b));
        this.f7765b -= j10;
        this.f7764a--;
    }

    public synchronized int b() {
        return this.f7764a;
    }

    public synchronized int c() {
        return this.f7766c;
    }

    public synchronized int d() {
        return this.f7767d;
    }

    public P4.h<Bitmap> e() {
        return this.f7768e;
    }

    public synchronized long f() {
        return this.f7765b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int iJ = Z5.c.j(bitmap);
        int i10 = this.f7764a;
        if (i10 < this.f7766c) {
            long j10 = this.f7765b;
            long j11 = iJ;
            if (j10 + j11 <= this.f7767d) {
                this.f7764a = i10 + 1;
                this.f7765b = j10 + j11;
                return true;
            }
        }
        return false;
    }
}
