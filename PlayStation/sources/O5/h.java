package O5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: DefaultCloseableStaticBitmap.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends b {
    protected h(P4.a<Bitmap> aVar, o oVar, int i10, int i11) {
        super(aVar, oVar, i10, i11);
    }

    protected void finalize() throws Throwable {
        if (getClosed()) {
            return;
        }
        M4.a.L("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    protected h(Bitmap bitmap, P4.h<Bitmap> hVar, o oVar, int i10, int i11) {
        super(bitmap, hVar, oVar, i10, i11);
    }
}
