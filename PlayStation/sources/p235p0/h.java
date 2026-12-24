package p235p0;

import p220o0.e;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes.dex */
class h extends m {
    public h(e eVar) {
        super(eVar);
        eVar.f41371e.f();
        eVar.f41373f.f();
        this.f42236f = ((p220o0.h) eVar).K0();
    }

    private void q(f fVar) {
        this.f42238h.f42206k.add(fVar);
        fVar.f42207l.add(this.f42238h);
    }

    @Override // p235p0.m, p235p0.d
    public void a(d dVar) {
        f fVar = this.f42238h;
        if (fVar.f42198c && !fVar.f42205j) {
            this.f42238h.d((int) ((fVar.f42207l.get(0).f42202g * ((p220o0.h) this.f42232b).N0()) + 0.5f));
        }
    }

    @Override // p235p0.m
    void d() {
        p220o0.h hVar = (p220o0.h) this.f42232b;
        int iL0 = hVar.L0();
        int iM0 = hVar.M0();
        hVar.N0();
        if (hVar.K0() == 1) {
            if (iL0 != -1) {
                this.f42238h.f42207l.add(this.f42232b.f41350N.f41371e.f42238h);
                this.f42232b.f41350N.f41371e.f42238h.f42206k.add(this.f42238h);
                this.f42238h.f42201f = iL0;
            } else if (iM0 != -1) {
                this.f42238h.f42207l.add(this.f42232b.f41350N.f41371e.f42239i);
                this.f42232b.f41350N.f41371e.f42239i.f42206k.add(this.f42238h);
                this.f42238h.f42201f = -iM0;
            } else {
                f fVar = this.f42238h;
                fVar.f42197b = true;
                fVar.f42207l.add(this.f42232b.f41350N.f41371e.f42239i);
                this.f42232b.f41350N.f41371e.f42239i.f42206k.add(this.f42238h);
            }
            q(this.f42232b.f41371e.f42238h);
            q(this.f42232b.f41371e.f42239i);
            return;
        }
        if (iL0 != -1) {
            this.f42238h.f42207l.add(this.f42232b.f41350N.f41373f.f42238h);
            this.f42232b.f41350N.f41373f.f42238h.f42206k.add(this.f42238h);
            this.f42238h.f42201f = iL0;
        } else if (iM0 != -1) {
            this.f42238h.f42207l.add(this.f42232b.f41350N.f41373f.f42239i);
            this.f42232b.f41350N.f41373f.f42239i.f42206k.add(this.f42238h);
            this.f42238h.f42201f = -iM0;
        } else {
            f fVar2 = this.f42238h;
            fVar2.f42197b = true;
            fVar2.f42207l.add(this.f42232b.f41350N.f41373f.f42239i);
            this.f42232b.f41350N.f41373f.f42239i.f42206k.add(this.f42238h);
        }
        q(this.f42232b.f41373f.f42238h);
        q(this.f42232b.f41373f.f42239i);
    }

    @Override // p235p0.m
    public void e() {
        if (((p220o0.h) this.f42232b).K0() == 1) {
            this.f42232b.F0(this.f42238h.f42202g);
        } else {
            this.f42232b.G0(this.f42238h.f42202g);
        }
    }

    @Override // p235p0.m
    void f() {
        this.f42238h.c();
    }

    @Override // p235p0.m
    boolean m() {
        return false;
    }
}
