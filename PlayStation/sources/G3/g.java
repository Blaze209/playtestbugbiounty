package G3;

import F3.q;
import I3.C0740j;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p388z3.d f3077E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final c f3078F;

    g(L l10, e eVar, c cVar, C3296k c3296k) {
        super(l10, eVar);
        this.f3078F = cVar;
        p388z3.d dVar = new p388z3.d(l10, this, new q("__container", eVar.o(), false), c3296k);
        this.f3077E = dVar;
        dVar.c(Collections.emptyList(), Collections.emptyList());
    }

    @Override // G3.b
    protected void J(D3.e eVar, int i10, List<D3.e> list, D3.e eVar2) {
        this.f3077E.e(eVar, i10, list, eVar2);
    }

    @Override // G3.b, p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        this.f3077E.f(rectF, this.f3008o, z10);
    }

    @Override // G3.b
    void u(Canvas canvas, Matrix matrix, int i10) {
        this.f3077E.h(canvas, matrix, i10);
    }

    @Override // G3.b
    public F3.a x() {
        F3.a aVarX = super.x();
        return aVarX != null ? aVarX : this.f3078F.x();
    }

    @Override // G3.b
    public C0740j z() {
        C0740j c0740jZ = super.z();
        return c0740jZ != null ? c0740jZ : this.f3078F.z();
    }
}
