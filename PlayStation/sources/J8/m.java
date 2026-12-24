package J8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f4409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f4410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f4411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f4412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f4413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f4414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<f> f4415g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f4416h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4417i;

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f4418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f4419d;

        a(List list, Matrix matrix) {
            this.f4418c = list;
            this.f4419d = matrix;
        }

        @Override // J8.m.g
        public void b(Matrix matrix, I8.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f4418c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(this.f4419d, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f4421c;

        public b(d dVar) {
            this.f4421c = dVar;
        }

        @Override // J8.m.g
        public void b(Matrix matrix, I8.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f4421c.k(), this.f4421c.o(), this.f4421c.l(), this.f4421c.j()), i10, this.f4421c.m(), this.f4421c.n());
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f4422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f4423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f4424e;

        public c(e eVar, float f10, float f11) {
            this.f4422c = eVar;
            this.f4423d = f10;
            this.f4424e = f11;
        }

        @Override // J8.m.g
        public void b(Matrix matrix, I8.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f4422c.f4433c - this.f4424e, this.f4422c.f4432b - this.f4423d), 0.0f);
            this.f4436a.set(matrix);
            this.f4436a.preTranslate(this.f4423d, this.f4424e);
            this.f4436a.preRotate(c());
            aVar.b(canvas, this.f4436a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f4422c.f4433c - this.f4424e) / (this.f4422c.f4432b - this.f4423d)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f4425h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f4426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f4427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f4428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f4429e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f4430f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f4431g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f4429e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f4426b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f4428d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f4430f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f4431g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f4427c;
        }

        private void p(float f10) {
            this.f4429e = f10;
        }

        private void q(float f10) {
            this.f4426b = f10;
        }

        private void r(float f10) {
            this.f4428d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f4430f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f4431g = f10;
        }

        private void u(float f10) {
            this.f4427c = f10;
        }

        @Override // J8.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4434a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f4425h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f4433c;

        @Override // J8.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4434a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f4432b, this.f4433c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f4434a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f4435b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f4436a = new Matrix();

        g() {
        }

        public final void a(I8.a aVar, int i10, Canvas canvas) {
            b(f4435b, aVar, i10, canvas);
        }

        public abstract void b(Matrix matrix, I8.a aVar, int i10, Canvas canvas);
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f4416h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f4416h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f4413e;
    }

    private float h() {
        return this.f4414f;
    }

    private void p(float f10) {
        this.f4413e = f10;
    }

    private void q(float f10) {
        this.f4414f = f10;
    }

    private void r(float f10) {
        this.f4411c = f10;
    }

    private void s(float f10) {
        this.f4412d = f10;
    }

    private void t(float f10) {
        this.f4409a = f10;
    }

    private void u(float f10) {
        this.f4410b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f4415g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f4415g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4415g.get(i10).a(matrix, path);
        }
    }

    boolean e() {
        return this.f4417i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f4416h), new Matrix(matrix));
    }

    float i() {
        return this.f4411c;
    }

    float j() {
        return this.f4412d;
    }

    float k() {
        return this.f4409a;
    }

    float l() {
        return this.f4410b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f4432b = f10;
        eVar.f4433c = f11;
        this.f4415g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f4415g.clear();
        this.f4416h.clear();
        this.f4417i = false;
    }
}
