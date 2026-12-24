package O5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: CloseableStaticBitmap.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f extends d {
    static f O0(P4.a<Bitmap> aVar, o oVar, int i10, int i11) {
        return b.V0() ? new b(aVar, oVar, i10, i11) : new h(aVar, oVar, i10, i11);
    }

    static f X0(P4.a<Bitmap> aVar, o oVar, int i10) {
        return O0(aVar, oVar, i10, 0);
    }

    static f p0(Bitmap bitmap, P4.h<Bitmap> hVar, o oVar, int i10, int i11) {
        return b.V0() ? new b(bitmap, hVar, oVar, i10, i11) : new h(bitmap, hVar, oVar, i10, i11);
    }

    static f r0(Bitmap bitmap, P4.h<Bitmap> hVar, o oVar, int i10) {
        return p0(bitmap, hVar, oVar, i10, 0);
    }

    int I1();

    P4.a<Bitmap> M();

    int Z();
}
