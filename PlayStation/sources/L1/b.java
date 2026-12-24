package L1;

import G1.AbstractC0704e;
import G1.InterfaceC0716q;
import G1.v;
import G1.y;
import java.util.Objects;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends AbstractC0704e {

    /* JADX INFO: renamed from: L1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    private static final class C0073b implements AbstractC0704e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f5436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f5438c;

        private long c(InterfaceC0716q interfaceC0716q) {
            while (interfaceC0716q.e() < interfaceC0716q.getLength() - 6 && !v.h(interfaceC0716q, this.f5436a, this.f5437b, this.f5438c)) {
                interfaceC0716q.f(1);
            }
            if (interfaceC0716q.e() < interfaceC0716q.getLength() - 6) {
                return this.f5438c.f2893a;
            }
            interfaceC0716q.f((int) (interfaceC0716q.getLength() - interfaceC0716q.e()));
            return this.f5436a.f2906j;
        }

        @Override // G1.AbstractC0704e.f
        public AbstractC0704e.C0041e a(InterfaceC0716q interfaceC0716q, long j10) {
            long position = interfaceC0716q.getPosition();
            long jC = c(interfaceC0716q);
            long jE = interfaceC0716q.e();
            interfaceC0716q.f(Math.max(6, this.f5436a.f2899c));
            long jC2 = c(interfaceC0716q);
            long jE2 = interfaceC0716q.e();
            if (jC > j10 || jC2 <= j10) {
                return jC2 <= j10 ? AbstractC0704e.C0041e.f(jC2, jE2) : AbstractC0704e.C0041e.d(jC, position);
            }
            return AbstractC0704e.C0041e.e(jE);
        }

        private C0073b(y yVar, int i10) {
            this.f5436a = yVar;
            this.f5437b = i10;
            this.f5438c = new v.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final y yVar, int i10, long j10, long j11) {
        super(new AbstractC0704e.d() { // from class: L1.a
            @Override // G1.AbstractC0704e.d
            public final long a(long j12) {
                return yVar.i(j12);
            }
        }, new C0073b(yVar, i10), yVar.f(), 0L, yVar.f2906j, j10, j11, yVar.d(), Math.max(6, yVar.f2899c));
        Objects.requireNonNull(yVar);
    }
}
