package L;

import A.InterfaceC0652z;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class B<T> {
    public static B<Bitmap> j(Bitmap bitmap, D.g gVar, Rect rect, int i10, Matrix matrix, InterfaceC0652z interfaceC0652z) {
        return new C0821b(bitmap, gVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, interfaceC0652z);
    }

    public static B<androidx.camera.core.n> k(androidx.camera.core.n nVar, D.g gVar, Rect rect, int i10, Matrix matrix, InterfaceC0652z interfaceC0652z) {
        return l(nVar, gVar, new Size(nVar.getWidth(), nVar.getHeight()), rect, i10, matrix, interfaceC0652z);
    }

    public static B<androidx.camera.core.n> l(androidx.camera.core.n nVar, D.g gVar, Size size, Rect rect, int i10, Matrix matrix, InterfaceC0652z interfaceC0652z) {
        if (K.b.j(nVar.f())) {
            p340w0.f.h(gVar, "JPEG image must have Exif.");
        }
        return new C0821b(nVar, gVar, nVar.f(), size, rect, i10, matrix, interfaceC0652z);
    }

    public static B<byte[]> m(byte[] bArr, D.g gVar, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC0652z interfaceC0652z) {
        return new C0821b(bArr, gVar, i10, size, rect, i11, matrix, interfaceC0652z);
    }

    public abstract InterfaceC0652z a();

    public abstract Rect b();

    public abstract T c();

    public abstract D.g d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return D.t.h(b(), h());
    }
}
