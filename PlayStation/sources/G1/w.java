package G1;

import T8.AbstractC1093y;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y f2894a;

        public a(y yVar) {
            this.f2894a = yVar;
        }
    }

    public static boolean a(InterfaceC0716q interfaceC0716q) {
        p037c1.C c10 = new p037c1.C(4);
        interfaceC0716q.n(c10.e(), 0, 4);
        return c10.J() == 1716281667;
    }

    public static int b(InterfaceC0716q interfaceC0716q) throws Z0.J {
        interfaceC0716q.i();
        p037c1.C c10 = new p037c1.C(2);
        interfaceC0716q.n(c10.e(), 0, 2);
        int iN = c10.N();
        if ((iN >> 2) == 16382) {
            interfaceC0716q.i();
            return iN;
        }
        interfaceC0716q.i();
        throw Z0.J.a("First frame does not start with sync code.", null);
    }

    public static Z0.H c(InterfaceC0716q interfaceC0716q, boolean z10) {
        Z0.H hA = new D().a(interfaceC0716q, z10 ? null : U1.h.f9381b);
        if (hA == null || hA.i() == 0) {
            return null;
        }
        return hA;
    }

    public static Z0.H d(InterfaceC0716q interfaceC0716q, boolean z10) {
        interfaceC0716q.i();
        long jE = interfaceC0716q.e();
        Z0.H hC = c(interfaceC0716q, z10);
        interfaceC0716q.j((int) (interfaceC0716q.e() - jE));
        return hC;
    }

    public static boolean e(InterfaceC0716q interfaceC0716q, a aVar) {
        interfaceC0716q.i();
        p037c1.B b10 = new p037c1.B(new byte[4]);
        interfaceC0716q.n(b10.f22412a, 0, 4);
        boolean zG = b10.g();
        int iH = b10.h(7);
        int iH2 = b10.h(24) + 4;
        if (iH == 0) {
            aVar.f2894a = h(interfaceC0716q);
        } else {
            y yVar = aVar.f2894a;
            if (yVar == null) {
                throw new IllegalArgumentException();
            }
            if (iH == 3) {
                aVar.f2894a = yVar.b(f(interfaceC0716q, iH2));
            } else if (iH == 4) {
                aVar.f2894a = yVar.c(j(interfaceC0716q, iH2));
            } else if (iH == 6) {
                p037c1.C c10 = new p037c1.C(iH2);
                interfaceC0716q.readFully(c10.e(), 0, iH2);
                c10.V(4);
                aVar.f2894a = yVar.a(AbstractC1093y.A(S1.a.a(c10)));
            } else {
                interfaceC0716q.j(iH2);
            }
        }
        return zG;
    }

    private static y.a f(InterfaceC0716q interfaceC0716q, int i10) {
        p037c1.C c10 = new p037c1.C(i10);
        interfaceC0716q.readFully(c10.e(), 0, i10);
        return g(c10);
    }

    public static y.a g(p037c1.C c10) {
        c10.V(1);
        int iK = c10.K();
        long jF = ((long) c10.f()) + ((long) iK);
        int i10 = iK / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jA = c10.A();
            if (jA == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jA;
            jArrCopyOf2[i11] = c10.A();
            c10.V(2);
        }
        c10.V((int) (jF - ((long) c10.f())));
        return new y.a(jArrCopyOf, jArrCopyOf2);
    }

    private static y h(InterfaceC0716q interfaceC0716q) {
        byte[] bArr = new byte[38];
        interfaceC0716q.readFully(bArr, 0, 38);
        return new y(bArr, 4);
    }

    public static void i(InterfaceC0716q interfaceC0716q) throws Z0.J {
        p037c1.C c10 = new p037c1.C(4);
        interfaceC0716q.readFully(c10.e(), 0, 4);
        if (c10.J() != 1716281667) {
            throw Z0.J.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(InterfaceC0716q interfaceC0716q, int i10) {
        p037c1.C c10 = new p037c1.C(i10);
        interfaceC0716q.readFully(c10.e(), 0, i10);
        c10.V(4);
        return Arrays.asList(S.k(c10, false, false).f2755b);
    }
}
