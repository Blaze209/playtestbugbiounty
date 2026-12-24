package p007a4;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LruPoolStrategy.java */
/* JADX INFO: loaded from: classes.dex */
interface k {
    String a(int i10, int i11, Bitmap.Config config);

    int b(Bitmap bitmap);

    void c(Bitmap bitmap);

    Bitmap d(int i10, int i11, Bitmap.Config config);

    String e(Bitmap bitmap);

    Bitmap removeLast();
}
