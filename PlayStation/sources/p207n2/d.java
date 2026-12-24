package p207n2;

import G1.InterfaceC0716q;
import Z0.J;
import android.util.Pair;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: compiled from: WavHeaderReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f40642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f40643b;

        private a(int i10, long j10) {
            this.f40642a = i10;
            this.f40643b = j10;
        }

        public static a a(InterfaceC0716q interfaceC0716q, C c10) {
            interfaceC0716q.n(c10.e(), 0, 8);
            c10.U(0);
            return new a(c10.q(), c10.x());
        }
    }

    public static boolean a(InterfaceC0716q interfaceC0716q) {
        C c10 = new C(8);
        int i10 = a.a(interfaceC0716q, c10).f40642a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC0716q.n(c10.e(), 0, 4);
        c10.U(0);
        int iQ = c10.q();
        if (iQ == 1463899717) {
            return true;
        }
        r.d("WavHeaderReader", "Unsupported form type: " + iQ);
        return false;
    }

    public static c b(InterfaceC0716q interfaceC0716q) throws J {
        byte[] bArr;
        C c10 = new C(16);
        a aVarD = d(1718449184, interfaceC0716q, c10);
        C1774a.h(aVarD.f40643b >= 16);
        interfaceC0716q.n(c10.e(), 0, 16);
        c10.U(0);
        int iZ = c10.z();
        int iZ2 = c10.z();
        int iY = c10.y();
        int iY2 = c10.y();
        int iZ3 = c10.z();
        int iZ4 = c10.z();
        int i10 = ((int) aVarD.f40643b) - 16;
        if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            interfaceC0716q.n(bArr2, 0, i10);
            bArr = bArr2;
        } else {
            bArr = S.f22452f;
        }
        interfaceC0716q.j((int) (interfaceC0716q.e() - interfaceC0716q.getPosition()));
        return new c(iZ, iZ2, iY, iY2, iZ3, iZ4, bArr);
    }

    public static long c(InterfaceC0716q interfaceC0716q) {
        C c10 = new C(8);
        a aVarA = a.a(interfaceC0716q, c10);
        if (aVarA.f40642a != 1685272116) {
            interfaceC0716q.i();
            return -1L;
        }
        interfaceC0716q.f(8);
        c10.U(0);
        interfaceC0716q.n(c10.e(), 0, 8);
        long jV = c10.v();
        interfaceC0716q.j(((int) aVarA.f40643b) + 8);
        return jV;
    }

    private static a d(int i10, InterfaceC0716q interfaceC0716q, C c10) throws J {
        a aVarA = a.a(interfaceC0716q, c10);
        while (aVarA.f40642a != i10) {
            r.i("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f40642a);
            long j10 = aVarA.f40643b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw J.d("Chunk is too large (~2GB+) to skip; id: " + aVarA.f40642a);
            }
            interfaceC0716q.j((int) j11);
            aVarA = a.a(interfaceC0716q, c10);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(InterfaceC0716q interfaceC0716q) throws J {
        interfaceC0716q.i();
        a aVarD = d(1684108385, interfaceC0716q, new C(8));
        interfaceC0716q.j(8);
        return Pair.create(Long.valueOf(interfaceC0716q.getPosition()), Long.valueOf(aVarD.f40643b));
    }
}
