package p054d2;

import T8.AbstractC1093y;
import T8.D;
import T8.Q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p021b1.a;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: CuesWithTimingSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Q<d> f30780v = Q.d().f(new S8.f() { // from class: d2.e
        @Override // S8.f
        public final Object apply(Object obj) {
            return f.g((d) obj);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1093y<AbstractC1093y<a>> f30781q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long[] f30782u;

    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public f(List<d> list) {
        if (list.size() == 1) {
            d dVar = (d) D.g(list);
            long jH = h(dVar.f30777b);
            if (dVar.f30778c == -9223372036854775807L) {
                this.f30781q = AbstractC1093y.A(dVar.f30776a);
                this.f30782u = new long[]{jH};
                return;
            } else {
                this.f30781q = AbstractC1093y.B(dVar.f30776a, AbstractC1093y.z());
                this.f30782u = new long[]{jH, dVar.f30778c + jH};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f30782u = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC1093y abstractC1093yG = AbstractC1093y.G(f30780v, list);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC1093yG.size(); i11++) {
            d dVar2 = (d) abstractC1093yG.get(i11);
            long jH2 = h(dVar2.f30777b);
            long j10 = dVar2.f30778c + jH2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j11 = this.f30782u[i12];
                if (j11 < jH2) {
                    this.f30782u[i10] = jH2;
                    arrayList.add(dVar2.f30776a);
                    i10++;
                } else if (j11 == jH2 && ((AbstractC1093y) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, dVar2.f30776a);
                } else {
                    r.i("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f30782u[i12] = jH2;
                    arrayList.set(i12, dVar2.f30776a);
                }
            } else {
                this.f30782u[i10] = jH2;
                arrayList.add(dVar2.f30776a);
                i10++;
            }
            if (dVar2.f30778c != -9223372036854775807L) {
                this.f30782u[i10] = j10;
                arrayList.add(AbstractC1093y.z());
                i10++;
            }
        }
        this.f30781q = AbstractC1093y.v(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable g(d dVar) {
        return Long.valueOf(h(dVar.f30777b));
    }

    private static long h(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // p054d2.j
    public int b(long j10) {
        int iG = S.g(this.f30782u, j10, false, false);
        if (iG < this.f30781q.size()) {
            return iG;
        }
        return -1;
    }

    @Override // p054d2.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC1093y<a> e(long j10) {
        int iK = S.k(this.f30782u, j10, true, false);
        return iK == -1 ? AbstractC1093y.z() : this.f30781q.get(iK);
    }

    @Override // p054d2.j
    public long d(int i10) {
        C1774a.a(i10 < this.f30781q.size());
        return this.f30782u[i10];
    }

    @Override // p054d2.j
    public int f() {
        return this.f30781q.size();
    }
}
