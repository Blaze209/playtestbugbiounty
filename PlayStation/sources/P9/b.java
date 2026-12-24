package P9;

import android.media.Image;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f7194a;

    b(Image image) {
        this.f7194a = image;
    }

    final Image a() {
        return this.f7194a;
    }

    final Image.Plane[] b() {
        return this.f7194a.getPlanes();
    }
}
