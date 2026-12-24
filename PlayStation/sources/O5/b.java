package O5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BaseCloseableStaticBitmap.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a implements f {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static boolean f6582B = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f6583A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private P4.a<Bitmap> f6584w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile Bitmap f6585x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final o f6586y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f6587z;

    protected b(Bitmap bitmap, P4.h<Bitmap> hVar, o oVar, int i10, int i11) {
        this.f6585x = (Bitmap) L4.k.g(bitmap);
        this.f6584w = P4.a.Y0(this.f6585x, (P4.h) L4.k.g(hVar));
        this.f6586y = oVar;
        this.f6587z = i10;
        this.f6583A = i11;
    }

    private synchronized P4.a<Bitmap> B0() {
        P4.a<Bitmap> aVar;
        aVar = this.f6584w;
        this.f6584w = null;
        this.f6585x = null;
        return aVar;
    }

    private static int L0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int T0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public static boolean V0() {
        return f6582B;
    }

    @Override // O5.a, O5.e
    public o I0() {
        return this.f6586y;
    }

    @Override // O5.f
    public int I1() {
        return this.f6583A;
    }

    @Override // O5.f
    public synchronized P4.a<Bitmap> M() {
        return P4.a.b0(this.f6584w);
    }

    @Override // O5.d
    public Bitmap S0() {
        return this.f6585x;
    }

    @Override // O5.f
    public int Z() {
        return this.f6587z;
    }

    @Override // O5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        P4.a<Bitmap> aVarB0 = B0();
        if (aVarB0 != null) {
            aVarB0.close();
        }
    }

    @Override // O5.e, O5.l
    public int getHeight() {
        int i10;
        return (this.f6587z % 180 != 0 || (i10 = this.f6583A) == 5 || i10 == 7) ? T0(this.f6585x) : L0(this.f6585x);
    }

    @Override // O5.e, O5.l
    public int getWidth() {
        int i10;
        return (this.f6587z % 180 != 0 || (i10 = this.f6583A) == 5 || i10 == 7) ? L0(this.f6585x) : T0(this.f6585x);
    }

    @Override // O5.e
    /* JADX INFO: renamed from: isClosed */
    public synchronized boolean getClosed() {
        return this.f6584w == null;
    }

    @Override // O5.e
    public int q() {
        return Z5.c.j(this.f6585x);
    }

    protected b(P4.a<Bitmap> aVar, o oVar, int i10, int i11) {
        P4.a<Bitmap> aVar2 = (P4.a) L4.k.g(aVar.T());
        this.f6584w = aVar2;
        this.f6585x = aVar2.m0();
        this.f6586y = oVar;
        this.f6587z = i10;
        this.f6583A = i11;
    }
}
