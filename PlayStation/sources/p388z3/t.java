package p388z3;

import A3.a;
import A3.q;
import F3.s;
import G3.b;
import L3.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f50609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f50610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f50611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a<Integer, Integer> f50612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f50613v;

    public t(L l10, b bVar, s sVar) {
        super(l10, bVar, sVar.b().d(), sVar.e().d(), sVar.g(), sVar.i(), sVar.j(), sVar.f(), sVar.d());
        this.f50609r = bVar;
        this.f50610s = sVar.h();
        this.f50611t = sVar.k();
        a<Integer, Integer> aVarJ = sVar.c().j();
        this.f50612u = aVarJ;
        aVarJ.a(this);
        bVar.i(aVarJ);
    }

    @Override // p388z3.a, D3.f
    public <T> void d(T t10, c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49311b) {
            this.f50612u.o(cVar);
            return;
        }
        if (t10 == T.f49304K) {
            a<ColorFilter, ColorFilter> aVar = this.f50613v;
            if (aVar != null) {
                this.f50609r.I(aVar);
            }
            if (cVar == null) {
                this.f50613v = null;
                return;
            }
            q qVar = new q(cVar);
            this.f50613v = qVar;
            qVar.a(this);
            this.f50609r.i(this.f50612u);
        }
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50610s;
    }

    @Override // p388z3.a, p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f50611t) {
            return;
        }
        this.f50475i.setColor(((A3.b) this.f50612u).q());
        a<ColorFilter, ColorFilter> aVar = this.f50613v;
        if (aVar != null) {
            this.f50475i.setColorFilter(aVar.h());
        }
        super.h(canvas, matrix, i10);
    }
}
