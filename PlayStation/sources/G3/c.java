package G3;

import A3.q;
import K3.j;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p358x3.C3290e;
import p358x3.C3296k;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private A3.a<Float, Float> f3022E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final List<b> f3023F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final RectF f3024G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final RectF f3025H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Paint f3026I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f3027J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f3028K;

    /* JADX INFO: compiled from: CompositionLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3029a;

        static {
            int[] iArr = new int[e.b.values().length];
            f3029a = iArr;
            try {
                iArr[e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3029a[e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(L l10, e eVar, List<e> list, C3296k c3296k) {
        int i10;
        b bVar;
        super(l10, eVar);
        this.f3023F = new ArrayList();
        this.f3024G = new RectF();
        this.f3025H = new RectF();
        this.f3026I = new Paint();
        this.f3028K = true;
        E3.b bVarV = eVar.v();
        if (bVarV != null) {
            A3.d dVarJ = bVarV.j();
            this.f3022E = dVarJ;
            i(dVarJ);
            this.f3022E.a(this);
        } else {
            this.f3022E = null;
        }
        p145j0.h hVar = new p145j0.h(c3296k.k().size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = list.get(size);
            b bVarV2 = b.v(this, eVar2, l10, c3296k);
            if (bVarV2 != null) {
                hVar.i(bVarV2.A().e(), bVarV2);
                if (bVar2 != null) {
                    bVar2.K(bVarV2);
                    bVar2 = null;
                } else {
                    this.f3023F.add(0, bVarV2);
                    int i11 = a.f3029a[eVar2.i().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        bVar2 = bVarV2;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < hVar.l(); i10++) {
            b bVar3 = (b) hVar.f(hVar.h(i10));
            if (bVar3 != null && (bVar = (b) hVar.f(bVar3.A().k())) != null) {
                bVar3.M(bVar);
            }
        }
    }

    @Override // G3.b
    protected void J(D3.e eVar, int i10, List<D3.e> list, D3.e eVar2) {
        for (int i11 = 0; i11 < this.f3023F.size(); i11++) {
            this.f3023F.get(i11).e(eVar, i10, list, eVar2);
        }
    }

    @Override // G3.b
    public void L(boolean z10) {
        super.L(z10);
        Iterator<b> it = this.f3023F.iterator();
        while (it.hasNext()) {
            it.next().L(z10);
        }
    }

    @Override // G3.b
    public void N(float f10) {
        if (C3290e.h()) {
            C3290e.b("CompositionLayer#setProgress");
        }
        this.f3027J = f10;
        super.N(f10);
        if (this.f3022E != null) {
            f10 = ((this.f3022E.h().floatValue() * this.f3010q.c().i()) - this.f3010q.c().p()) / (this.f3009p.J().e() + 0.01f);
        }
        if (this.f3022E == null) {
            f10 -= this.f3010q.s();
        }
        if (this.f3010q.w() != 0.0f && !"__container".equals(this.f3010q.j())) {
            f10 /= this.f3010q.w();
        }
        for (int size = this.f3023F.size() - 1; size >= 0; size--) {
            this.f3023F.get(size).N(f10);
        }
        if (C3290e.h()) {
            C3290e.c("CompositionLayer#setProgress");
        }
    }

    public float Q() {
        return this.f3027J;
    }

    public void R(boolean z10) {
        this.f3028K = z10;
    }

    @Override // G3.b, D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49298E) {
            if (cVar == null) {
                A3.a<Float, Float> aVar = this.f3022E;
                if (aVar != null) {
                    aVar.o(null);
                    return;
                }
                return;
            }
            q qVar = new q(cVar);
            this.f3022E = qVar;
            qVar.a(this);
            i(this.f3022E);
        }
    }

    @Override // G3.b, p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        for (int size = this.f3023F.size() - 1; size >= 0; size--) {
            this.f3024G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f3023F.get(size).f(this.f3024G, this.f3008o, true);
            rectF.union(this.f3024G);
        }
    }

    @Override // G3.b
    void u(Canvas canvas, Matrix matrix, int i10) {
        if (C3290e.h()) {
            C3290e.b("CompositionLayer#draw");
        }
        this.f3025H.set(0.0f, 0.0f, this.f3010q.m(), this.f3010q.l());
        matrix.mapRect(this.f3025H);
        boolean z10 = this.f3009p.f0() && this.f3023F.size() > 1 && i10 != 255;
        if (z10) {
            this.f3026I.setAlpha(i10);
            j.n(canvas, this.f3025H, this.f3026I);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.f3023F.size() - 1; size >= 0; size--) {
            if (((this.f3028K || !"__container".equals(this.f3010q.j())) && !this.f3025H.isEmpty()) ? canvas.clipRect(this.f3025H) : true) {
                this.f3023F.get(size).h(canvas, matrix, i10);
            }
        }
        canvas.restore();
        if (C3290e.h()) {
            C3290e.c("CompositionLayer#draw");
        }
    }
}
