package p130i0;

import android.content.res.ColorStateList;

/* JADX INFO: compiled from: CardViewApi21Impl.java */
/* JADX INFO: loaded from: classes.dex */
class b implements d {
    b() {
    }

    private e n(c cVar) {
        return (e) cVar.d();
    }

    @Override // p130i0.d
    public ColorStateList a(c cVar) {
        return n(cVar).b();
    }

    @Override // p130i0.d
    public void b(c cVar, float f10) {
        n(cVar).h(f10);
    }

    @Override // p130i0.d
    public float c(c cVar) {
        return n(cVar).c();
    }

    @Override // p130i0.d
    public void d(c cVar, float f10) {
        n(cVar).g(f10, cVar.c(), cVar.b());
        o(cVar);
    }

    @Override // p130i0.d
    public float e(c cVar) {
        return m(cVar) * 2.0f;
    }

    @Override // p130i0.d
    public float f(c cVar) {
        return m(cVar) * 2.0f;
    }

    @Override // p130i0.d
    public void g(c cVar, float f10) {
        cVar.e().setElevation(f10);
    }

    @Override // p130i0.d
    public float h(c cVar) {
        return cVar.e().getElevation();
    }

    @Override // p130i0.d
    public void i(c cVar) {
        d(cVar, c(cVar));
    }

    @Override // p130i0.d
    public void k(c cVar) {
        d(cVar, c(cVar));
    }

    @Override // p130i0.d
    public void l(c cVar, ColorStateList colorStateList) {
        n(cVar).f(colorStateList);
    }

    @Override // p130i0.d
    public float m(c cVar) {
        return n(cVar).d();
    }

    public void o(c cVar) {
        if (!cVar.c()) {
            cVar.a(0, 0, 0, 0);
            return;
        }
        float fC = c(cVar);
        float fM = m(cVar);
        int iCeil = (int) Math.ceil(f.a(fC, fM, cVar.b()));
        int iCeil2 = (int) Math.ceil(f.b(fC, fM, cVar.b()));
        cVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // p130i0.d
    public void j() {
    }
}
