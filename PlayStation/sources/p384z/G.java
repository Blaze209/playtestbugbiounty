package p384z;

import D.g;
import L.A;
import L.B;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2Image.java */
/* JADX INFO: loaded from: classes.dex */
public class G implements A<B<byte[]>, B<n>> {
    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<n> apply(B<byte[]> b10) {
        q qVar = new q(o.a(b10.h().getWidth(), b10.h().getHeight(), 256, 2));
        n nVarE = ImageProcessingUtil.e(qVar, b10.c());
        qVar.m();
        Objects.requireNonNull(nVarE);
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        return B.k(nVarE, gVarD, b10.b(), b10.f(), b10.g(), b10.a());
    }
}
