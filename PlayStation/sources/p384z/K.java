package p384z;

import A.InterfaceC0652z;
import D.g;
import D.t;
import G.c;
import K.b;
import L.A;
import L.B;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.n;
import java.io.IOException;
import p340w0.f;
import p354x.Y;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class K implements A<U.b, B<n>> {
    K() {
    }

    private static B<n> b(V v10, g gVar, n nVar) {
        return B.k(nVar, gVar, v10.b(), v10.f(), v10.h(), d(nVar));
    }

    private static B<n> c(V v10, g gVar, n nVar) {
        Size size = new Size(nVar.getWidth(), nVar.getHeight());
        int iF = v10.f() - gVar.s();
        Size sizeE = e(iF, size);
        Matrix matrixD = t.d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeE.getWidth(), sizeE.getHeight()), iF);
        return B.l(nVar, gVar, sizeE, f(v10.b(), matrixD), gVar.s(), g(v10.h(), matrixD), d(nVar));
    }

    private static InterfaceC0652z d(n nVar) {
        return nVar.l() instanceof c ? ((c) nVar.l()).f() : InterfaceC0652z.a.a();
    }

    private static Size e(int i10, Size size) {
        return t.i(t.v(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    private static Rect f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private static Matrix g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<n> apply(U.b bVar) throws Y {
        g gVarJ;
        n nVarA = bVar.a();
        V vB = bVar.b();
        if (b.j(nVarA.f())) {
            try {
                gVarJ = g.j(nVarA);
                nVarA.v()[0].e().rewind();
            } catch (IOException e10) {
                throw new Y(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            gVarJ = null;
        }
        if (!D.f50206g.b(nVarA)) {
            return b(vB, gVarJ, nVarA);
        }
        f.h(gVarJ, "JPEG image must have exif.");
        return c(vB, gVarJ, nVarA);
    }
}
