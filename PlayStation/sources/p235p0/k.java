package p235p0;

import java.util.ArrayList;
import p220o0.f;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f42220h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f42223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f42224d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f42226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f42227g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42221a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42222b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<m> f42225e = new ArrayList<>();

    public k(m mVar, int i10) {
        this.f42223c = null;
        this.f42224d = null;
        int i11 = f42220h;
        this.f42226f = i11;
        f42220h = i11 + 1;
        this.f42223c = mVar;
        this.f42224d = mVar;
        this.f42227g = i10;
    }

    private long c(f fVar, long j10) {
        m mVar = fVar.f42199d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f42206k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f42206k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f42199d != mVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f42201f) + j10));
                }
            }
        }
        if (fVar != mVar.f42239i) {
            return jMin;
        }
        long j11 = j10 - mVar.j();
        return Math.min(Math.min(jMin, c(mVar.f42238h, j11)), j11 - ((long) mVar.f42238h.f42201f));
    }

    private long d(f fVar, long j10) {
        m mVar = fVar.f42199d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f42206k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f42206k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f42199d != mVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f42201f) + j10));
                }
            }
        }
        if (fVar != mVar.f42238h) {
            return jMax;
        }
        long j11 = j10 + mVar.j();
        return Math.max(Math.max(jMax, d(mVar.f42239i, j11)), j11 - ((long) mVar.f42239i.f42201f));
    }

    public void a(m mVar) {
        this.f42225e.add(mVar);
        this.f42224d = mVar;
    }

    public long b(f fVar, int i10) {
        long j10;
        int i11;
        m mVar = this.f42223c;
        if (mVar instanceof c) {
            if (((c) mVar).f42236f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(mVar instanceof j)) {
                return 0L;
            }
        } else if (!(mVar instanceof l)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f41371e : fVar.f41373f).f42238h;
        f fVar3 = (i10 == 0 ? fVar.f41371e : fVar.f41373f).f42239i;
        boolean zContains = mVar.f42238h.f42207l.contains(fVar2);
        boolean zContains2 = this.f42223c.f42239i.f42207l.contains(fVar3);
        long j11 = this.f42223c.j();
        if (zContains && zContains2) {
            long jD = d(this.f42223c.f42238h, 0L);
            long jC = c(this.f42223c.f42239i, 0L);
            long j12 = jD - j11;
            m mVar2 = this.f42223c;
            int i12 = mVar2.f42239i.f42201f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = mVar2.f42238h.f42201f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fO = mVar2.f42232b.o(i10);
            float f10 = fO > 0.0f ? (long) ((j13 / fO) + (j12 / (1.0f - fO))) : 0L;
            long j14 = ((long) ((f10 * fO) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fO)) + 0.5f));
            m mVar3 = this.f42223c;
            j10 = ((long) mVar3.f42238h.f42201f) + j14;
            i11 = mVar3.f42239i.f42201f;
        } else {
            if (zContains) {
                f fVar4 = this.f42223c.f42238h;
                return Math.max(d(fVar4, fVar4.f42201f), ((long) this.f42223c.f42238h.f42201f) + j11);
            }
            if (zContains2) {
                f fVar5 = this.f42223c.f42239i;
                return Math.max(-c(fVar5, fVar5.f42201f), ((long) (-this.f42223c.f42239i.f42201f)) + j11);
            }
            m mVar4 = this.f42223c;
            j10 = ((long) mVar4.f42238h.f42201f) + mVar4.j();
            i11 = this.f42223c.f42239i.f42201f;
        }
        return j10 - ((long) i11);
    }
}
