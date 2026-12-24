package J8;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f4391a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f4392b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f4393c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f4394d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f4395e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f4396f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f4397g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f4398h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f4399i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f4400j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f4401k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4402l = true;

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f4403a = new l();
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f4404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f4405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f4406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f4407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f4408e;

        c(k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f4407d = bVar;
            this.f4404a = kVar;
            this.f4408e = f10;
            this.f4406c = rectF;
            this.f4405b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f4391a[i10] = new m();
            this.f4392b[i10] = new Matrix();
            this.f4393c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(c cVar, int i10) {
        this.f4398h[0] = this.f4391a[i10].k();
        this.f4398h[1] = this.f4391a[i10].l();
        this.f4392b[i10].mapPoints(this.f4398h);
        if (i10 == 0) {
            Path path = cVar.f4405b;
            float[] fArr = this.f4398h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f4405b;
            float[] fArr2 = this.f4398h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f4391a[i10].d(this.f4392b[i10], cVar.f4405b);
        b bVar = cVar.f4407d;
        if (bVar != null) {
            bVar.b(this.f4391a[i10], this.f4392b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f4398h[0] = this.f4391a[i10].i();
        this.f4398h[1] = this.f4391a[i10].j();
        this.f4392b[i10].mapPoints(this.f4398h);
        this.f4399i[0] = this.f4391a[i11].k();
        this.f4399i[1] = this.f4391a[i11].l();
        this.f4392b[i11].mapPoints(this.f4399i);
        float[] fArr = this.f4398h;
        float f10 = fArr[0];
        float[] fArr2 = this.f4399i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f4406c, i10);
        this.f4397g.n(0.0f, 0.0f);
        f fVarJ = j(i10, cVar.f4404a);
        fVarJ.d(fMax, fI, cVar.f4408e, this.f4397g);
        this.f4400j.reset();
        this.f4397g.d(this.f4393c[i10], this.f4400j);
        if (this.f4402l && (fVarJ.a() || l(this.f4400j, i10) || l(this.f4400j, i11))) {
            Path path = this.f4400j;
            path.op(path, this.f4396f, Path.Op.DIFFERENCE);
            this.f4398h[0] = this.f4397g.k();
            this.f4398h[1] = this.f4397g.l();
            this.f4393c[i10].mapPoints(this.f4398h);
            Path path2 = this.f4395e;
            float[] fArr3 = this.f4398h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f4397g.d(this.f4393c[i10], this.f4395e);
        } else {
            this.f4397g.d(this.f4393c[i10], cVar.f4405b);
        }
        b bVar = cVar.f4407d;
        if (bVar != null) {
            bVar.a(this.f4397g, this.f4393c[i10], i10);
        }
    }

    private void f(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private J8.c g(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i10) {
        float[] fArr = this.f4398h;
        m mVar = this.f4391a[i10];
        fArr[0] = mVar.f4411c;
        fArr[1] = mVar.f4412d;
        this.f4392b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f4398h[0]) : Math.abs(rectF.centerY() - this.f4398h[1]);
    }

    private f j(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public static l k() {
        return a.f4403a;
    }

    private boolean l(Path path, int i10) {
        this.f4401k.reset();
        this.f4391a[i10].d(this.f4392b[i10], this.f4401k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f4401k.computeBounds(rectF, true);
        path.op(this.f4401k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i10) {
        h(i10, cVar.f4404a).b(this.f4391a[i10], 90.0f, cVar.f4408e, cVar.f4406c, g(i10, cVar.f4404a));
        float fA = a(i10);
        this.f4392b[i10].reset();
        f(i10, cVar.f4406c, this.f4394d);
        Matrix matrix = this.f4392b[i10];
        PointF pointF = this.f4394d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f4392b[i10].preRotate(fA);
    }

    private void n(int i10) {
        this.f4398h[0] = this.f4391a[i10].i();
        this.f4398h[1] = this.f4391a[i10].j();
        this.f4392b[i10].mapPoints(this.f4398h);
        float fA = a(i10);
        this.f4393c[i10].reset();
        Matrix matrix = this.f4393c[i10];
        float[] fArr = this.f4398h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f4393c[i10].preRotate(fA);
    }

    public void d(k kVar, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f4395e.rewind();
        this.f4396f.rewind();
        this.f4396f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f4395e.close();
        if (this.f4395e.isEmpty()) {
            return;
        }
        path.op(this.f4395e, Path.Op.UNION);
    }

    public void e(k kVar, float f10, RectF rectF, Path path) {
        d(kVar, f10, rectF, null, path);
    }
}
