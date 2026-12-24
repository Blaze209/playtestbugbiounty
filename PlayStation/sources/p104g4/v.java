package p104g4;

import Z3.r;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p284s4.j;

/* JADX INFO: compiled from: LazyBitmapDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Z3.v<BitmapDrawable>, r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Resources f33886q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Z3.v<Bitmap> f33887u;

    private v(Resources resources, Z3.v<Bitmap> vVar) {
        this.f33886q = (Resources) j.d(resources);
        this.f33887u = (Z3.v) j.d(vVar);
    }

    public static Z3.v<BitmapDrawable> d(Resources resources, Z3.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new v(resources, vVar);
    }

    @Override // Z3.v
    public int a() {
        return this.f33887u.a();
    }

    @Override // Z3.v
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // Z3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f33886q, this.f33887u.get());
    }

    @Override // Z3.r
    public void initialize() {
        Z3.v<Bitmap> vVar = this.f33887u;
        if (vVar instanceof r) {
            ((r) vVar).initialize();
        }
    }

    @Override // Z3.v
    public void recycle() {
        this.f33887u.recycle();
    }
}
