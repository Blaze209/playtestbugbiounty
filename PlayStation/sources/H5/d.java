package H5;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: PlatformBitmapFactory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public P4.a<Bitmap> a(int i10, int i11) {
        return b(i10, i11, Bitmap.Config.ARGB_8888);
    }

    public P4.a<Bitmap> b(int i10, int i11, Bitmap.Config config) {
        return c(i10, i11, config, null);
    }

    public P4.a<Bitmap> c(int i10, int i11, Bitmap.Config config, Object obj) {
        return d(i10, i11, config);
    }

    public abstract P4.a<Bitmap> d(int i10, int i11, Bitmap.Config config);
}
