package A1;

import T8.AbstractC1093y;
import T8.D;
import java.util.ArrayList;
import p037c1.C1774a;

/* JADX INFO: compiled from: ReplacingCuesResolver.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<p054d2.d> f431a = new ArrayList<>();

    private int f(long j10) {
        for (int i10 = 0; i10 < this.f431a.size(); i10++) {
            if (j10 < this.f431a.get(i10).f30777b) {
                return i10;
            }
        }
        return this.f431a.size();
    }

    @Override // A1.a
    public long a(long j10) {
        if (this.f431a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < this.f431a.get(0).f30777b) {
            return this.f431a.get(0).f30777b;
        }
        for (int i10 = 1; i10 < this.f431a.size(); i10++) {
            p054d2.d dVar = this.f431a.get(i10);
            if (j10 < dVar.f30777b) {
                long j11 = this.f431a.get(i10 - 1).f30779d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= dVar.f30777b) ? dVar.f30777b : j11;
            }
        }
        long j12 = ((p054d2.d) D.d(this.f431a)).f30779d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // A1.a
    public AbstractC1093y<p021b1.a> b(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return AbstractC1093y.z();
        }
        p054d2.d dVar = this.f431a.get(iF - 1);
        long j11 = dVar.f30779d;
        return (j11 == -9223372036854775807L || j10 < j11) ? dVar.f30776a : AbstractC1093y.z();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // A1.a
    public boolean c(p054d2.d dVar, long j10) {
        boolean z10;
        C1774a.a(dVar.f30777b != -9223372036854775807L);
        if (dVar.f30777b <= j10) {
            long j11 = dVar.f30779d;
            if (j11 == -9223372036854775807L || j10 < j11) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        for (int size = this.f431a.size() - 1; size >= 0; size--) {
            if (dVar.f30777b >= this.f431a.get(size).f30777b) {
                this.f431a.add(size + 1, dVar);
                return z10;
            }
            if (this.f431a.get(size).f30777b <= j10) {
                z10 = false;
            }
        }
        this.f431a.add(0, dVar);
        return z10;
    }

    @Override // A1.a
    public void clear() {
        this.f431a.clear();
    }

    @Override // A1.a
    public long d(long j10) {
        if (this.f431a.isEmpty() || j10 < this.f431a.get(0).f30777b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f431a.size(); i10++) {
            long j11 = this.f431a.get(i10).f30777b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                p054d2.d dVar = this.f431a.get(i10 - 1);
                long j12 = dVar.f30779d;
                return (j12 == -9223372036854775807L || j12 > j10) ? dVar.f30777b : j12;
            }
        }
        p054d2.d dVar2 = (p054d2.d) D.d(this.f431a);
        long j13 = dVar2.f30779d;
        return (j13 == -9223372036854775807L || j10 < j13) ? dVar2.f30777b : j13;
    }

    @Override // A1.a
    public void e(long j10) {
        int iF = f(j10);
        if (iF > 0) {
            this.f431a.subList(0, iF).clear();
        }
    }
}
