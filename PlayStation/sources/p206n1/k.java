package p206n1;

import Z0.C1276u;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p037c1.S;

/* JADX INFO: compiled from: SegmentBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i f40577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f40578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f40579c;

    /* JADX INFO: compiled from: SegmentBase.java */
    public static abstract class a extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f40580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f40581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<d> f40582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f40583g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f40584h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final long f40585i;

        public a(i iVar, long j10, long j11, long j12, long j13, List<d> list, long j14, long j15, long j16) {
            super(iVar, j10, j11);
            this.f40580d = j12;
            this.f40581e = j13;
            this.f40582f = list;
            this.f40585i = j14;
            this.f40583g = j15;
            this.f40584h = j16;
        }

        public long c(long j10, long j11) {
            long jG = g(j10);
            return jG != -1 ? jG : (int) (i((j11 - this.f40584h) + this.f40585i, j10) - d(j10, j11));
        }

        public long d(long j10, long j11) {
            if (g(j10) == -1) {
                long j12 = this.f40583g;
                if (j12 != -9223372036854775807L) {
                    return Math.max(e(), i((j11 - this.f40584h) - j12, j10));
                }
            }
            return e();
        }

        public long e() {
            return this.f40580d;
        }

        public long f(long j10, long j11) {
            if (this.f40582f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j10, j11) + c(j10, j11);
            return (j(jD) + h(jD, j10)) - this.f40585i;
        }

        public abstract long g(long j10);

        public final long h(long j10, long j11) {
            List<d> list = this.f40582f;
            if (list != null) {
                return (list.get((int) (j10 - this.f40580d)).f40591b * 1000000) / this.f40578b;
            }
            long jG = g(j11);
            return (jG == -1 || j10 != (e() + jG) - 1) ? (this.f40581e * 1000000) / this.f40578b : j11 - j(j10);
        }

        public long i(long j10, long j11) {
            long jE = e();
            long jG = g(j11);
            if (jG == 0) {
                return jE;
            }
            if (this.f40582f == null) {
                long j12 = this.f40580d + (j10 / ((this.f40581e * 1000000) / this.f40578b));
                if (j12 < jE) {
                    return jE;
                }
                return jG == -1 ? j12 : Math.min(j12, (jE + jG) - 1);
            }
            long j13 = (jG + jE) - 1;
            long j14 = jE;
            while (j14 <= j13) {
                long j15 = ((j13 - j14) / 2) + j14;
                long j16 = j(j15);
                if (j16 < j10) {
                    j14 = j15 + 1;
                } else {
                    if (j16 <= j10) {
                        return j15;
                    }
                    j13 = j15 - 1;
                }
            }
            return j14 == jE ? j14 : j13;
        }

        public final long j(long j10) {
            List<d> list = this.f40582f;
            return S.r1(list != null ? list.get((int) (j10 - this.f40580d)).f40590a - this.f40579c : (j10 - this.f40580d) * this.f40581e, 1000000L, this.f40578b);
        }

        public abstract i k(j jVar, long j10);

        public boolean l() {
            return this.f40582f != null;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class b extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final List<i> f40586j;

        public b(i iVar, long j10, long j11, long j12, long j13, List<d> list, long j14, List<i> list2, long j15, long j16) {
            super(iVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f40586j = list2;
        }

        @Override // n1.k.a
        public long g(long j10) {
            return this.f40586j.size();
        }

        @Override // n1.k.a
        public i k(j jVar, long j10) {
            return this.f40586j.get((int) (j10 - this.f40580d));
        }

        @Override // n1.k.a
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class c extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final n f40587j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final n f40588k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f40589l;

        public c(i iVar, long j10, long j11, long j12, long j13, long j14, List<d> list, long j15, n nVar, n nVar2, long j16, long j17) {
            super(iVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f40587j = nVar;
            this.f40588k = nVar2;
            this.f40589l = j13;
        }

        @Override // p206n1.k
        public i a(j jVar) {
            n nVar = this.f40587j;
            if (nVar == null) {
                return super.a(jVar);
            }
            C1276u c1276u = jVar.f40564b;
            return new i(nVar.a(c1276u.f12324a, 0L, c1276u.f12332i, 0L), 0L, -1L);
        }

        @Override // n1.k.a
        public long g(long j10) {
            List<d> list = this.f40582f;
            if (list != null) {
                return list.size();
            }
            long j11 = this.f40589l;
            if (j11 != -1) {
                return (j11 - this.f40580d) + 1;
            }
            if (j10 != -9223372036854775807L) {
                return V8.a.a(BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f40578b)), BigInteger.valueOf(this.f40581e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // n1.k.a
        public i k(j jVar, long j10) {
            List<d> list = this.f40582f;
            long j11 = list != null ? list.get((int) (j10 - this.f40580d)).f40590a : (j10 - this.f40580d) * this.f40581e;
            n nVar = this.f40588k;
            C1276u c1276u = jVar.f40564b;
            return new i(nVar.a(c1276u.f12324a, j10, c1276u.f12332i, j11), 0L, -1L);
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f40590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f40591b;

        public d(long j10, long j11) {
            this.f40590a = j10;
            this.f40591b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f40590a == dVar.f40590a && this.f40591b == dVar.f40591b;
        }

        public int hashCode() {
            return (((int) this.f40590a) * 31) + ((int) this.f40591b);
        }
    }

    public k(i iVar, long j10, long j11) {
        this.f40577a = iVar;
        this.f40578b = j10;
        this.f40579c = j11;
    }

    public i a(j jVar) {
        return this.f40577a;
    }

    public long b() {
        return S.r1(this.f40579c, 1000000L, this.f40578b);
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class e extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f40592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f40593e;

        public e(i iVar, long j10, long j11, long j12, long j13) {
            super(iVar, j10, j11);
            this.f40592d = j12;
            this.f40593e = j13;
        }

        public i c() {
            long j10 = this.f40593e;
            if (j10 <= 0) {
                return null;
            }
            return new i(null, this.f40592d, j10);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
