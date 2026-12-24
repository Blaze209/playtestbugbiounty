package p037c1;

import Z0.G;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.common.util.concurrent.q;

/* JADX INFO: renamed from: c1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1776c {
    q<Bitmap> a(Uri uri);

    q<Bitmap> b(byte[] bArr);

    default q<Bitmap> c(G g10) {
        byte[] bArr = g10.f11868k;
        if (bArr != null) {
            return b(bArr);
        }
        Uri uri = g10.f11870m;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }
}
