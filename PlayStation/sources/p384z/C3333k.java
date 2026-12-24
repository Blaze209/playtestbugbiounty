package p384z;

import D.g;
import K.b;
import L.A;
import L.B;
import L.C0840v;
import L.C0843y;
import android.graphics.Bitmap;
import androidx.camera.core.n;
import java.util.Objects;

/* JADX INFO: renamed from: z.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEffect.java */
/* JADX INFO: loaded from: classes.dex */
public class C3333k implements A<B<Bitmap>, B<Bitmap>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0843y f50340a;

    C3333k(C0843y c0843y) {
        this.f50340a = c0843y;
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<Bitmap> b10) {
        n nVarA = this.f50340a.e(new C0840v(new Z(b10), 1)).a();
        Objects.requireNonNull(nVarA);
        Bitmap bitmapD = b.d(nVarA.v(), nVarA.getWidth(), nVarA.getHeight());
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        return B.j(bitmapD, gVarD, b10.b(), b10.f(), b10.g(), b10.a());
    }
}
