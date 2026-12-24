package p192m2;

import G1.AbstractC0704e;
import G1.InterfaceC0716q;
import p037c1.C;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class z extends AbstractC0704e {

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    private static final class b implements AbstractC0704e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I f40190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f40191b;

        private AbstractC0704e.C0041e c(C c10, long j10, long j11) {
            int iF = -1;
            int iF2 = -1;
            long j12 = -9223372036854775807L;
            while (c10.a() >= 4) {
                if (z.k(c10.e(), c10.f()) != 442) {
                    c10.V(1);
                } else {
                    c10.V(4);
                    long jL = A.l(c10);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f40190a.b(jL);
                        if (jB > j10) {
                            return j12 == -9223372036854775807L ? AbstractC0704e.C0041e.d(jB, j11) : AbstractC0704e.C0041e.e(j11 + ((long) iF2));
                        }
                        if (100000 + jB > j10) {
                            return AbstractC0704e.C0041e.e(j11 + ((long) c10.f()));
                        }
                        iF2 = c10.f();
                        j12 = jB;
                    }
                    d(c10);
                    iF = c10.f();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC0704e.C0041e.f(j12, j11 + ((long) iF)) : AbstractC0704e.C0041e.f2826d;
        }

        private static void d(C c10) {
            int iK;
            int iG = c10.g();
            if (c10.a() < 10) {
                c10.U(iG);
                return;
            }
            c10.V(9);
            int iH = c10.H() & 7;
            if (c10.a() < iH) {
                c10.U(iG);
                return;
            }
            c10.V(iH);
            if (c10.a() < 4) {
                c10.U(iG);
                return;
            }
            if (z.k(c10.e(), c10.f()) == 443) {
                c10.V(4);
                int iN = c10.N();
                if (c10.a() < iN) {
                    c10.U(iG);
                    return;
                }
                c10.V(iN);
            }
            while (c10.a() >= 4 && (iK = z.k(c10.e(), c10.f())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                c10.V(4);
                if (c10.a() < 2) {
                    c10.U(iG);
                    return;
                }
                c10.U(Math.min(c10.g(), c10.f() + c10.N()));
            }
        }

        @Override // G1.AbstractC0704e.f
        public AbstractC0704e.C0041e a(InterfaceC0716q interfaceC0716q, long j10) {
            long position = interfaceC0716q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC0716q.getLength() - position);
            this.f40191b.Q(iMin);
            interfaceC0716q.n(this.f40191b.e(), 0, iMin);
            return c(this.f40191b, j10, position);
        }

        @Override // G1.AbstractC0704e.f
        public void b() {
            this.f40191b.R(S.f22452f);
        }

        private b(I i10) {
            this.f40190a = i10;
            this.f40191b = new C();
        }
    }

    public z(I i10, long j10, long j11) {
        super(new AbstractC0704e.b(), new b(i10), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
