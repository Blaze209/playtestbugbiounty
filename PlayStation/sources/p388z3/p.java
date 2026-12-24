package p388z3;

import A3.a;
import A3.d;
import D3.e;
import F3.m;
import G3.b;
import K3.i;
import L3.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements e, m, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f50588a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f50589b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f50590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f50591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f50592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f50593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Float, Float> f50594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Float, Float> f50595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A3.p f50596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f50597j;

    public p(L l10, b bVar, m mVar) {
        this.f50590c = l10;
        this.f50591d = bVar;
        this.f50592e = mVar.c();
        this.f50593f = mVar.f();
        d dVarJ = mVar.b().j();
        this.f50594g = dVarJ;
        bVar.i(dVarJ);
        dVarJ.a(this);
        d dVarJ2 = mVar.d().j();
        this.f50595h = dVarJ2;
        bVar.i(dVarJ2);
        dVarJ2.a(this);
        A3.p pVarB = mVar.e().b();
        this.f50596i = pVarB;
        pVarB.a(bVar);
        pVarB.b(this);
    }

    @Override // A3.a.b
    public void a() {
        this.f50590c.invalidateSelf();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        this.f50597j.c(list, list2);
    }

    @Override // D3.f
    public <T> void d(T t10, c<T> cVar) {
        if (this.f50596i.c(t10, cVar)) {
            return;
        }
        if (t10 == T.f49330u) {
            this.f50594g.o(cVar);
        } else if (t10 == T.f49331v) {
            this.f50595h.o(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
        for (int i11 = 0; i11 < this.f50597j.j().size(); i11++) {
            c cVar = this.f50597j.j().get(i11);
            if (cVar instanceof k) {
                i.k(eVar, i10, list, eVar2, (k) cVar);
            }
        }
    }

    @Override // p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f50597j.f(rectF, matrix, z10);
    }

    @Override // p388z3.j
    public void g(ListIterator<c> listIterator) {
        if (this.f50597j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f50597j = new d(this.f50590c, this.f50591d, "Repeater", this.f50593f, arrayList, null);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50592e;
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f50594g.h().floatValue();
        float fFloatValue2 = this.f50595h.h().floatValue();
        float fFloatValue3 = this.f50596i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f50596i.e().h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f50588a.set(matrix);
            float f10 = i11;
            this.f50588a.preConcat(this.f50596i.g(f10 + fFloatValue2));
            this.f50597j.h(canvas, this.f50588a, (int) (i10 * i.i(fFloatValue3, fFloatValue4, f10 / fFloatValue)));
        }
    }

    @Override // p388z3.m
    public Path m() {
        Path pathM = this.f50597j.m();
        this.f50589b.reset();
        float fFloatValue = this.f50594g.h().floatValue();
        float fFloatValue2 = this.f50595h.h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f50588a.set(this.f50596i.g(i10 + fFloatValue2));
            this.f50589b.addPath(pathM, this.f50588a);
        }
        return this.f50589b;
    }
}
