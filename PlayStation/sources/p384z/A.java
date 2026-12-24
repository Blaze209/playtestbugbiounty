package p384z;

import K.b;
import L.B;
import android.graphics.Bitmap;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.nio.ByteBuffer;
import p354x.Y;

/* JADX INFO: compiled from: Image2Bitmap.java */
/* JADX INFO: loaded from: classes.dex */
public class A implements L.A<B<n>, Bitmap> {
    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(B<n> b10) throws Throwable {
        q qVar;
        Bitmap bitmapM;
        q qVar2 = null;
        try {
            try {
                if (b10.e() == 35) {
                    n nVarC = b10.c();
                    boolean z10 = b10.f() % 180 != 0;
                    qVar = new q(o.a(z10 ? nVarC.getHeight() : nVarC.getWidth(), z10 ? nVarC.getWidth() : nVarC.getHeight(), 1, 2));
                    try {
                        n nVarG = ImageProcessingUtil.g(nVarC, qVar, ByteBuffer.allocateDirect(nVarC.getWidth() * nVarC.getHeight() * 4), b10.f(), false);
                        nVarC.close();
                        if (nVarG == null) {
                            throw new Y(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapM = b.b(nVarG);
                        nVarG.close();
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new Y(0, "Can't convert " + (b10.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th) {
                        th = th;
                        qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.close();
                        }
                        throw th;
                    }
                } else {
                    if (b10.e() != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + b10.e());
                    }
                    n nVarC2 = b10.c();
                    Bitmap bitmapB = b.b(nVarC2);
                    nVarC2.close();
                    qVar = null;
                    bitmapM = b.m(bitmapB, b10.f());
                }
                if (qVar != null) {
                    qVar.close();
                }
                return bitmapM;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
