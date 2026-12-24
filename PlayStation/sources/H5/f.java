package H5;

import P4.h;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: SimpleBitmapReleaser.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements h<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f3513a;

    private f() {
    }

    public static f b() {
        if (f3513a == null) {
            f3513a = new f();
        }
        return f3513a;
    }

    @Override // P4.h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }
}
