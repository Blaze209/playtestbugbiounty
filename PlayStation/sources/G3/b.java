package G3;

import A3.p;
import F3.o;
import I3.C0740j;
import K3.j;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p358x3.C3290e;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements p388z3.e, A3.a.b, D3.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Paint f2990A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    float f2991B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    BlurMaskFilter f2992C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    p373y3.a f2993D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f2994a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f2995b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f2996c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f2997d = new p373y3.a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f2998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f2999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f3000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f3001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f3002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f3003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f3004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f3005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final RectF f3006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f3007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Matrix f3008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final L f3009p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f3010q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private A3.h f3011r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private A3.d f3012s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f3013t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f3014u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<b> f3015v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List<A3.a<?, ?>> f3016w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p f3017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3018y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3019z;

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3021b;

        static {
            int[] iArr = new int[F3.i.a.values().length];
            f3021b = iArr;
            try {
                iArr[F3.i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3021b[F3.i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3021b[F3.i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3021b[F3.i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f3020a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3020a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3020a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3020a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3020a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3020a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3020a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    b(L l10, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f2998e = new p373y3.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f2999f = new p373y3.a(1, mode2);
        p373y3.a aVar = new p373y3.a(1);
        this.f3000g = aVar;
        this.f3001h = new p373y3.a(PorterDuff.Mode.CLEAR);
        this.f3002i = new RectF();
        this.f3003j = new RectF();
        this.f3004k = new RectF();
        this.f3005l = new RectF();
        this.f3006m = new RectF();
        this.f3008o = new Matrix();
        this.f3016w = new ArrayList();
        this.f3018y = true;
        this.f2991B = 0.0f;
        this.f3009p = l10;
        this.f3010q = eVar;
        this.f3007n = eVar.j() + "#draw";
        if (eVar.i() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        p pVarB = eVar.x().b();
        this.f3017x = pVarB;
        pVarB.b(this);
        if (eVar.h() != null && !eVar.h().isEmpty()) {
            A3.h hVar = new A3.h(eVar.h());
            this.f3011r = hVar;
            Iterator<A3.a<o, Path>> it = hVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (A3.a<Integer, Integer> aVar2 : this.f3011r.c()) {
                i(aVar2);
                aVar2.a(this);
            }
        }
        P();
    }

    private void D(RectF rectF, Matrix matrix) {
        this.f3004k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (B()) {
            int size = this.f3011r.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                F3.i iVar = this.f3011r.b().get(i10);
                Path pathH = this.f3011r.a().get(i10).h();
                if (pathH != null) {
                    this.f2994a.set(pathH);
                    this.f2994a.transform(matrix);
                    int i11 = a.f3021b[iVar.a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && iVar.d()) {
                        return;
                    }
                    this.f2994a.computeBounds(this.f3006m, false);
                    if (i10 == 0) {
                        this.f3004k.set(this.f3006m);
                    } else {
                        RectF rectF2 = this.f3004k;
                        rectF2.set(Math.min(rectF2.left, this.f3006m.left), Math.min(this.f3004k.top, this.f3006m.top), Math.max(this.f3004k.right, this.f3006m.right), Math.max(this.f3004k.bottom, this.f3006m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f3004k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void E(RectF rectF, Matrix matrix) {
        if (C() && this.f3010q.i() != e.b.INVERT) {
            this.f3005l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f3013t.f(this.f3005l, matrix, true);
            if (rectF.intersect(this.f3005l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void F() {
        this.f3009p.invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        O(this.f3012s.q() == 1.0f);
    }

    private void H(float f10) {
        this.f3009p.J().n().a(this.f3010q.j(), f10);
    }

    private void O(boolean z10) {
        if (z10 != this.f3018y) {
            this.f3018y = z10;
            F();
        }
    }

    private void P() {
        if (this.f3010q.f().isEmpty()) {
            O(true);
            return;
        }
        A3.d dVar = new A3.d(this.f3010q.f());
        this.f3012s = dVar;
        dVar.m();
        this.f3012s.a(new A3.a.b() { // from class: G3.a
            @Override // A3.a.b
            public final void a() {
                this.f2989a.G();
            }
        });
        O(this.f3012s.h().floatValue() == 1.0f);
        i(this.f3012s);
    }

    private void j(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar, A3.a<Integer, Integer> aVar2) {
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        this.f2997d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2994a, this.f2997d);
    }

    private void k(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar, A3.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f3002i, this.f2998e);
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        this.f2997d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2994a, this.f2997d);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar, A3.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f3002i, this.f2997d);
        canvas.drawRect(this.f3002i, this.f2997d);
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        this.f2997d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2994a, this.f2999f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar, A3.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f3002i, this.f2998e);
        canvas.drawRect(this.f3002i, this.f2997d);
        this.f2999f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        canvas.drawPath(this.f2994a, this.f2999f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar, A3.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f3002i, this.f2999f);
        canvas.drawRect(this.f3002i, this.f2997d);
        this.f2999f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        canvas.drawPath(this.f2994a, this.f2999f);
        canvas.restore();
    }

    private void p(Canvas canvas, Matrix matrix) {
        if (C3290e.h()) {
            C3290e.b("Layer#saveLayer");
        }
        j.o(canvas, this.f3002i, this.f2998e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            t(canvas);
        }
        if (C3290e.h()) {
            C3290e.c("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.f3011r.b().size(); i10++) {
            F3.i iVar = this.f3011r.b().get(i10);
            A3.a<o, Path> aVar = this.f3011r.a().get(i10);
            A3.a<Integer, Integer> aVar2 = this.f3011r.c().get(i10);
            int i11 = a.f3021b[iVar.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f2997d.setColor(-16777216);
                        this.f2997d.setAlpha(255);
                        canvas.drawRect(this.f3002i, this.f2997d);
                    }
                    if (iVar.d()) {
                        o(canvas, matrix, aVar, aVar2);
                    } else {
                        q(canvas, matrix, aVar);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (iVar.d()) {
                            l(canvas, matrix, aVar, aVar2);
                        } else {
                            j(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (iVar.d()) {
                    n(canvas, matrix, aVar, aVar2);
                } else {
                    k(canvas, matrix, aVar, aVar2);
                }
            } else if (r()) {
                this.f2997d.setAlpha(255);
                canvas.drawRect(this.f3002i, this.f2997d);
            }
        }
        if (C3290e.h()) {
            C3290e.b("Layer#restoreLayer");
        }
        canvas.restore();
        if (C3290e.h()) {
            C3290e.c("Layer#restoreLayer");
        }
    }

    private void q(Canvas canvas, Matrix matrix, A3.a<o, Path> aVar) {
        this.f2994a.set(aVar.h());
        this.f2994a.transform(matrix);
        canvas.drawPath(this.f2994a, this.f2999f);
    }

    private boolean r() {
        if (this.f3011r.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f3011r.b().size(); i10++) {
            if (this.f3011r.b().get(i10).a() != F3.i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void s() {
        if (this.f3015v != null) {
            return;
        }
        if (this.f3014u == null) {
            this.f3015v = Collections.emptyList();
            return;
        }
        this.f3015v = new ArrayList();
        for (b bVar = this.f3014u; bVar != null; bVar = bVar.f3014u) {
            this.f3015v.add(bVar);
        }
    }

    private void t(Canvas canvas) {
        if (C3290e.h()) {
            C3290e.b("Layer#clearLayer");
        }
        RectF rectF = this.f3002i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f3001h);
        if (C3290e.h()) {
            C3290e.c("Layer#clearLayer");
        }
    }

    static b v(c cVar, e eVar, L l10, C3296k c3296k) {
        switch (a.f3020a[eVar.g().ordinal()]) {
            case 1:
                return new g(l10, eVar, cVar, c3296k);
            case 2:
                return new c(l10, eVar, c3296k.o(eVar.n()), c3296k);
            case 3:
                return new h(l10, eVar);
            case 4:
                return new d(l10, eVar);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return new f(l10, eVar);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return new i(l10, eVar);
            default:
                K3.d.c("Unknown layer type " + eVar.g());
                return null;
        }
    }

    e A() {
        return this.f3010q;
    }

    boolean B() {
        A3.h hVar = this.f3011r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }

    boolean C() {
        return this.f3013t != null;
    }

    public void I(A3.a<?, ?> aVar) {
        this.f3016w.remove(aVar);
    }

    void K(b bVar) {
        this.f3013t = bVar;
    }

    void L(boolean z10) {
        if (z10 && this.f2990A == null) {
            this.f2990A = new p373y3.a();
        }
        this.f3019z = z10;
    }

    void M(b bVar) {
        this.f3014u = bVar;
    }

    void N(float f10) {
        if (C3290e.h()) {
            C3290e.b("BaseLayer#setProgress");
            C3290e.b("BaseLayer#setProgress.transform");
        }
        this.f3017x.j(f10);
        if (C3290e.h()) {
            C3290e.c("BaseLayer#setProgress.transform");
        }
        if (this.f3011r != null) {
            if (C3290e.h()) {
                C3290e.b("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.f3011r.a().size(); i10++) {
                this.f3011r.a().get(i10).n(f10);
            }
            if (C3290e.h()) {
                C3290e.c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f3012s != null) {
            if (C3290e.h()) {
                C3290e.b("BaseLayer#setProgress.inout");
            }
            this.f3012s.n(f10);
            if (C3290e.h()) {
                C3290e.c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f3013t != null) {
            if (C3290e.h()) {
                C3290e.b("BaseLayer#setProgress.matte");
            }
            this.f3013t.N(f10);
            if (C3290e.h()) {
                C3290e.c("BaseLayer#setProgress.matte");
            }
        }
        if (C3290e.h()) {
            C3290e.b("BaseLayer#setProgress.animations." + this.f3016w.size());
        }
        for (int i11 = 0; i11 < this.f3016w.size(); i11++) {
            this.f3016w.get(i11).n(f10);
        }
        if (C3290e.h()) {
            C3290e.c("BaseLayer#setProgress.animations." + this.f3016w.size());
            C3290e.c("BaseLayer#setProgress");
        }
    }

    @Override // A3.a.b
    public void a() {
        F();
    }

    @Override // D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        this.f3017x.c(t10, cVar);
    }

    @Override // D3.f
    public void e(D3.e eVar, int i10, List<D3.e> list, D3.e eVar2) {
        b bVar = this.f3013t;
        if (bVar != null) {
            D3.e eVarA = eVar2.a(bVar.getName());
            if (eVar.c(this.f3013t.getName(), i10)) {
                list.add(eVarA.i(this.f3013t));
            }
            if (eVar.h(getName(), i10)) {
                this.f3013t.J(eVar, eVar.e(this.f3013t.getName(), i10) + i10, list, eVarA);
            }
        }
        if (eVar.g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                J(eVar, i10 + eVar.e(getName(), i10), list, eVar2);
            }
        }
    }

    @Override // p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f3002i.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.f3008o.set(matrix);
        if (z10) {
            List<b> list = this.f3015v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3008o.preConcat(this.f3015v.get(size).f3017x.f());
                }
            } else {
                b bVar = this.f3014u;
                if (bVar != null) {
                    this.f3008o.preConcat(bVar.f3017x.f());
                }
            }
        }
        this.f3008o.preConcat(this.f3017x.f());
    }

    @Override // p388z3.c
    public String getName() {
        return this.f3010q.j();
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        Integer numH;
        C3290e.b(this.f3007n);
        if (!this.f3018y || this.f3010q.y()) {
            C3290e.c(this.f3007n);
            return;
        }
        s();
        if (C3290e.h()) {
            C3290e.b("Layer#parentMatrix");
        }
        this.f2995b.reset();
        this.f2995b.set(matrix);
        for (int size = this.f3015v.size() - 1; size >= 0; size--) {
            this.f2995b.preConcat(this.f3015v.get(size).f3017x.f());
        }
        if (C3290e.h()) {
            C3290e.c("Layer#parentMatrix");
        }
        A3.a<?, Integer> aVarH = this.f3017x.h();
        int iIntValue = (int) ((((i10 / 255.0f) * ((aVarH == null || (numH = aVarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!C() && !B() && w() == F3.h.NORMAL) {
            this.f2995b.preConcat(this.f3017x.f());
            if (C3290e.h()) {
                C3290e.b("Layer#drawLayer");
            }
            u(canvas, this.f2995b, iIntValue);
            if (C3290e.h()) {
                C3290e.c("Layer#drawLayer");
            }
            H(C3290e.c(this.f3007n));
            return;
        }
        if (C3290e.h()) {
            C3290e.b("Layer#computeBounds");
        }
        f(this.f3002i, this.f2995b, false);
        E(this.f3002i, matrix);
        this.f2995b.preConcat(this.f3017x.f());
        D(this.f3002i, this.f2995b);
        this.f3003j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f2996c);
        if (!this.f2996c.isIdentity()) {
            Matrix matrix2 = this.f2996c;
            matrix2.invert(matrix2);
            this.f2996c.mapRect(this.f3003j);
        }
        if (!this.f3002i.intersect(this.f3003j)) {
            this.f3002i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (C3290e.h()) {
            C3290e.c("Layer#computeBounds");
        }
        if (this.f3002i.width() >= 1.0f && this.f3002i.height() >= 1.0f) {
            if (C3290e.h()) {
                C3290e.b("Layer#saveLayer");
            }
            this.f2997d.setAlpha(255);
            androidx.core.graphics.e.b(this.f2997d, w().d());
            j.n(canvas, this.f3002i, this.f2997d);
            if (C3290e.h()) {
                C3290e.c("Layer#saveLayer");
            }
            if (w() != F3.h.MULTIPLY) {
                t(canvas);
            } else {
                if (this.f2993D == null) {
                    p373y3.a aVar = new p373y3.a();
                    this.f2993D = aVar;
                    aVar.setColor(-1);
                }
                RectF rectF = this.f3002i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f2993D);
            }
            if (C3290e.h()) {
                C3290e.b("Layer#drawLayer");
            }
            u(canvas, this.f2995b, iIntValue);
            if (C3290e.h()) {
                C3290e.c("Layer#drawLayer");
            }
            if (B()) {
                p(canvas, this.f2995b);
            }
            if (C()) {
                if (C3290e.h()) {
                    C3290e.b("Layer#drawMatte");
                    C3290e.b("Layer#saveLayer");
                }
                j.o(canvas, this.f3002i, this.f3000g, 19);
                if (C3290e.h()) {
                    C3290e.c("Layer#saveLayer");
                }
                t(canvas);
                this.f3013t.h(canvas, matrix, iIntValue);
                if (C3290e.h()) {
                    C3290e.b("Layer#restoreLayer");
                }
                canvas.restore();
                if (C3290e.h()) {
                    C3290e.c("Layer#restoreLayer");
                    C3290e.c("Layer#drawMatte");
                }
            }
            if (C3290e.h()) {
                C3290e.b("Layer#restoreLayer");
            }
            canvas.restore();
            if (C3290e.h()) {
                C3290e.c("Layer#restoreLayer");
            }
        }
        if (this.f3019z && (paint = this.f2990A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f2990A.setColor(-251901);
            this.f2990A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f3002i, this.f2990A);
            this.f2990A.setStyle(Paint.Style.FILL);
            this.f2990A.setColor(1357638635);
            canvas.drawRect(this.f3002i, this.f2990A);
        }
        H(C3290e.c(this.f3007n));
    }

    public void i(A3.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f3016w.add(aVar);
    }

    abstract void u(Canvas canvas, Matrix matrix, int i10);

    public F3.h w() {
        return this.f3010q.a();
    }

    public F3.a x() {
        return this.f3010q.b();
    }

    public BlurMaskFilter y(float f10) {
        if (this.f2991B == f10) {
            return this.f2992C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f2992C = blurMaskFilter;
        this.f2991B = f10;
        return blurMaskFilter;
    }

    public C0740j z() {
        return this.f3010q.d();
    }

    @Override // p388z3.c
    public void c(List<p388z3.c> list, List<p388z3.c> list2) {
    }

    void J(D3.e eVar, int i10, List<D3.e> list, D3.e eVar2) {
    }
}
