package p192m2;

import G1.AbstractC0704e;
import G1.InterfaceC0716q;
import p037c1.C;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class G extends AbstractC0704e {

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    private static final class a implements AbstractC0704e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I f39824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f39825b = new C();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f39826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f39827d;

        public a(int i10, I i11, int i12) {
            this.f39826c = i10;
            this.f39824a = i11;
            this.f39827d = i12;
        }

        private AbstractC0704e.C0041e c(C c10, long j10, long j11) {
            int iA;
            int iA2;
            int iG = c10.g();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (c10.a() >= 188 && (iA2 = (iA = L.a(c10.e(), c10.f(), iG)) + 188) <= iG) {
                long jC = L.c(c10, iA, this.f39826c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f39824a.b(jC);
                    if (jB > j10) {
                        return j14 == -9223372036854775807L ? AbstractC0704e.C0041e.d(jB, j11) : AbstractC0704e.C0041e.e(j11 + j13);
                    }
                    if (100000 + jB > j10) {
                        return AbstractC0704e.C0041e.e(j11 + ((long) iA));
                    }
                    j13 = iA;
                    j14 = jB;
                }
                c10.U(iA2);
                j12 = iA2;
            }
            return j14 != -9223372036854775807L ? AbstractC0704e.C0041e.f(j14, j11 + j12) : AbstractC0704e.C0041e.f2826d;
        }

        @Override // G1.AbstractC0704e.f
        public AbstractC0704e.C0041e a(InterfaceC0716q interfaceC0716q, long j10) {
            long position = interfaceC0716q.getPosition();
            int iMin = (int) Math.min(this.f39827d, interfaceC0716q.getLength() - position);
            this.f39825b.Q(iMin);
            interfaceC0716q.n(this.f39825b.e(), 0, iMin);
            return c(this.f39825b, j10, position);
        }

        @Override // G1.AbstractC0704e.f
        public void b() {
            this.f39825b.R(S.f22452f);
        }
    }

    public G(I i10, long j10, long j11, int i11, int i12) {
        super(new AbstractC0704e.b(), new a(i11, i10, i12), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
