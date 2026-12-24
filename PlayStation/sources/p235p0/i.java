package p235p0;

import java.util.Iterator;
import p220o0.a;
import p220o0.e;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: classes.dex */
class i extends m {
    public i(e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f42238h.f42206k.add(fVar);
        fVar.f42207l.add(this.f42238h);
    }

    @Override // p235p0.m, p235p0.d
    public void a(d dVar) {
        a aVar = (a) this.f42232b;
        int iL0 = aVar.L0();
        Iterator<f> it = this.f42238h.f42207l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = it.next().f42202g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iL0 == 0 || iL0 == 2) {
            this.f42238h.d(i11 + aVar.M0());
        } else {
            this.f42238h.d(i10 + aVar.M0());
        }
    }

    @Override // p235p0.m
    void d() {
        e eVar = this.f42232b;
        if (eVar instanceof a) {
            this.f42238h.f42197b = true;
            a aVar = (a) eVar;
            int iL0 = aVar.L0();
            boolean zK0 = aVar.K0();
            int i10 = 0;
            if (iL0 == 0) {
                this.f42238h.f42200e = f.a.LEFT;
                while (i10 < aVar.f41491x0) {
                    e eVar2 = aVar.f41490w0[i10];
                    if (zK0 || eVar2.O() != 8) {
                        f fVar = eVar2.f41371e.f42238h;
                        fVar.f42206k.add(this.f42238h);
                        this.f42238h.f42207l.add(fVar);
                    }
                    i10++;
                }
                q(this.f42232b.f41371e.f42238h);
                q(this.f42232b.f41371e.f42239i);
                return;
            }
            if (iL0 == 1) {
                this.f42238h.f42200e = f.a.RIGHT;
                while (i10 < aVar.f41491x0) {
                    e eVar3 = aVar.f41490w0[i10];
                    if (zK0 || eVar3.O() != 8) {
                        f fVar2 = eVar3.f41371e.f42239i;
                        fVar2.f42206k.add(this.f42238h);
                        this.f42238h.f42207l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f42232b.f41371e.f42238h);
                q(this.f42232b.f41371e.f42239i);
                return;
            }
            if (iL0 == 2) {
                this.f42238h.f42200e = f.a.TOP;
                while (i10 < aVar.f41491x0) {
                    e eVar4 = aVar.f41490w0[i10];
                    if (zK0 || eVar4.O() != 8) {
                        f fVar3 = eVar4.f41373f.f42238h;
                        fVar3.f42206k.add(this.f42238h);
                        this.f42238h.f42207l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f42232b.f41373f.f42238h);
                q(this.f42232b.f41373f.f42239i);
                return;
            }
            if (iL0 != 3) {
                return;
            }
            this.f42238h.f42200e = f.a.BOTTOM;
            while (i10 < aVar.f41491x0) {
                e eVar5 = aVar.f41490w0[i10];
                if (zK0 || eVar5.O() != 8) {
                    f fVar4 = eVar5.f41373f.f42239i;
                    fVar4.f42206k.add(this.f42238h);
                    this.f42238h.f42207l.add(fVar4);
                }
                i10++;
            }
            q(this.f42232b.f41373f.f42238h);
            q(this.f42232b.f41373f.f42239i);
        }
    }

    @Override // p235p0.m
    public void e() {
        e eVar = this.f42232b;
        if (eVar instanceof a) {
            int iL0 = ((a) eVar).L0();
            if (iL0 == 0 || iL0 == 1) {
                this.f42232b.F0(this.f42238h.f42202g);
            } else {
                this.f42232b.G0(this.f42238h.f42202g);
            }
        }
    }

    @Override // p235p0.m
    void f() {
        this.f42233c = null;
        this.f42238h.c();
    }

    @Override // p235p0.m
    boolean m() {
        return false;
    }
}
