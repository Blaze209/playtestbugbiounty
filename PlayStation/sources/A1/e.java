package A1;

import T8.AbstractC1093y;
import T8.Q;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: MergingCuesResolver.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Q<p054d2.d> f429b = Q.d().f(new S8.f() { // from class: A1.c
        @Override // S8.f
        public final Object apply(Object obj) {
            return e.h((p054d2.d) obj);
        }
    }).a(Q.d().g().f(new S8.f() { // from class: A1.d
        @Override // S8.f
        public final Object apply(Object obj) {
            return e.i((p054d2.d) obj);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p054d2.d> f430a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h(p054d2.d dVar) {
        return Long.valueOf(dVar.f30777b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long i(p054d2.d dVar) {
        return Long.valueOf(dVar.f30778c);
    }

    @Override // A1.a
    public long a(long j10) {
        long jMin = -9223372036854775807L;
        for (int i10 = 0; i10 < this.f430a.size(); i10++) {
            long j11 = this.f430a.get(i10).f30777b;
            long j12 = this.f430a.get(i10).f30779d;
            if (j10 < j11) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A1.a
    public AbstractC1093y<p021b1.a> b(long j10) {
        if (!this.f430a.isEmpty()) {
            if (j10 >= this.f430a.get(0).f30777b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f430a.size(); i10++) {
                    p054d2.d dVar = this.f430a.get(i10);
                    if (j10 >= dVar.f30777b && j10 < dVar.f30779d) {
                        arrayList.add(dVar);
                    }
                    if (j10 < dVar.f30777b) {
                        break;
                    }
                }
                AbstractC1093y abstractC1093yG = AbstractC1093y.G(f429b, arrayList);
                AbstractC1093y.a aVarS = AbstractC1093y.s();
                for (int i11 = 0; i11 < abstractC1093yG.size(); i11++) {
                    aVarS.j(((p054d2.d) abstractC1093yG.get(i11)).f30776a);
                }
                return aVarS.k();
            }
        }
        return AbstractC1093y.z();
    }

    @Override // A1.a
    public boolean c(p054d2.d dVar, long j10) {
        C1774a.a(dVar.f30777b != -9223372036854775807L);
        C1774a.a(dVar.f30778c != -9223372036854775807L);
        boolean z10 = dVar.f30777b <= j10 && j10 < dVar.f30779d;
        for (int size = this.f430a.size() - 1; size >= 0; size--) {
            if (dVar.f30777b >= this.f430a.get(size).f30777b) {
                this.f430a.add(size + 1, dVar);
                return z10;
            }
        }
        this.f430a.add(0, dVar);
        return z10;
    }

    @Override // A1.a
    public void clear() {
        this.f430a.clear();
    }

    @Override // A1.a
    public long d(long j10) {
        if (this.f430a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < this.f430a.get(0).f30777b) {
            return -9223372036854775807L;
        }
        long jMax = this.f430a.get(0).f30777b;
        for (int i10 = 0; i10 < this.f430a.size(); i10++) {
            long j11 = this.f430a.get(i10).f30777b;
            long j12 = this.f430a.get(i10).f30779d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // A1.a
    public void e(long j10) {
        int i10 = 0;
        while (i10 < this.f430a.size()) {
            long j11 = this.f430a.get(i10).f30777b;
            if (j10 > j11 && j10 > this.f430a.get(i10).f30779d) {
                this.f430a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
