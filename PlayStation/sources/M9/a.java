package M9;

import M7.C0860j;
import Q9.b;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N9.a f5987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f5988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point[] f5989c;

    public a(N9.a aVar, Matrix matrix) {
        this.f5987a = (N9.a) C0860j.l(aVar);
        Rect rectG = aVar.g();
        if (rectG != null && matrix != null) {
            b.c(rectG, matrix);
        }
        this.f5988b = rectG;
        Point[] pointArrJ = aVar.j();
        if (pointArrJ != null && matrix != null) {
            b.b(pointArrJ, matrix);
        }
        this.f5989c = pointArrJ;
    }

    public Rect a() {
        return this.f5988b;
    }

    public Point[] b() {
        return this.f5989c;
    }

    public int c() {
        int iF = this.f5987a.f();
        if (iF > 4096 || iF == 0) {
            return -1;
        }
        return iF;
    }

    public String d() {
        return this.f5987a.h();
    }

    public int e() {
        return this.f5987a.i();
    }
}
