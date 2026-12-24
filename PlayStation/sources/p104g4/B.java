package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class B implements k<Bitmap, Bitmap> {
    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(Bitmap bitmap, int i10, int i11, i iVar) {
        return new a(bitmap);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, i iVar) {
        return true;
    }

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements v<Bitmap> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Bitmap f33807q;

        a(Bitmap bitmap) {
            this.f33807q = bitmap;
        }

        @Override // Z3.v
        public int a() {
            return p284s4.k.h(this.f33807q);
        }

        @Override // Z3.v
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @Override // Z3.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f33807q;
        }

        @Override // Z3.v
        public void recycle() {
        }
    }
}
