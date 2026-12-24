package p104g4;

import Z3.r;
import Z3.v;
import android.graphics.Bitmap;
import p007a4.d;
import p284s4.j;
import p284s4.k;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements v<Bitmap>, r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Bitmap f33826q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f33827u;

    public e(Bitmap bitmap, d dVar) {
        this.f33826q = (Bitmap) j.e(bitmap, "Bitmap must not be null");
        this.f33827u = (d) j.e(dVar, "BitmapPool must not be null");
    }

    public static e d(Bitmap bitmap, d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // Z3.v
    public int a() {
        return k.h(this.f33826q);
    }

    @Override // Z3.v
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // Z3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f33826q;
    }

    @Override // Z3.r
    public void initialize() {
        this.f33826q.prepareToDraw();
    }

    @Override // Z3.v
    public void recycle() {
        this.f33827u.c(this.f33826q);
    }
}
