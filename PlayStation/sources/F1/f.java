package F1;

import java.util.ArrayList;
import java.util.zip.Inflater;
import p037c1.B;
import p037c1.C;
import p037c1.S;

/* JADX INFO: compiled from: ProjectionDecoder.java */
/* JADX INFO: loaded from: classes.dex */
final class f {
    public static e a(byte[] bArr, int i10) {
        ArrayList<e.a> arrayListF;
        C c10 = new C(bArr);
        try {
            arrayListF = c(c10) ? f(c10) : e(c10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new e(arrayListF.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new e(arrayListF.get(0), arrayListF.get(1), i10);
    }

    private static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean c(C c10) {
        c10.V(4);
        int iQ = c10.q();
        c10.U(0);
        return iQ == 1886547818;
    }

    private static e.a d(C c10) {
        int iQ = c10.q();
        if (iQ > 10000) {
            return null;
        }
        float[] fArr = new float[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            fArr[i10] = c10.p();
        }
        int iQ2 = c10.q();
        if (iQ2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iQ) * 2.0d) / dLog);
        B b10 = new B(c10.e());
        int i11 = 8;
        b10.p(c10.f() * 8);
        float[] fArr2 = new float[iQ2 * 5];
        int i12 = 5;
        int[] iArr = new int[5];
        int i13 = 0;
        int i14 = 0;
        while (i13 < iQ2) {
            int i15 = 0;
            while (i15 < i12) {
                int iB = iArr[i15] + b(b10.h(iCeil));
                if (iB >= iQ || iB < 0) {
                    return null;
                }
                fArr2[i14] = fArr[iB];
                iArr[i15] = iB;
                i15++;
                i14++;
                i12 = 5;
            }
            i13++;
            i12 = 5;
        }
        b10.p((b10.e() + 7) & (-8));
        int i16 = 32;
        int iH = b10.h(32);
        e.b[] bVarArr = new e.b[iH];
        int i17 = 0;
        while (i17 < iH) {
            int iH2 = b10.h(i11);
            int iH3 = b10.h(i11);
            int iH4 = b10.h(i16);
            if (iH4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iQ2) * d10) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int iB2 = 0;
            for (int i18 = 0; i18 < iH4; i18++) {
                iB2 += b(b10.h(iCeil2));
                if (iB2 < 0 || iB2 >= iQ2) {
                    return null;
                }
                int i19 = i18 * 3;
                int i20 = iB2 * 5;
                fArr3[i19] = fArr2[i20];
                fArr3[i19 + 1] = fArr2[i20 + 1];
                fArr3[i19 + 2] = fArr2[i20 + 2];
                int i21 = i18 * 2;
                fArr4[i21] = fArr2[i20 + 3];
                fArr4[i21 + 1] = fArr2[i20 + 4];
            }
            bVarArr[i17] = new e.b(iH2, fArr3, fArr4, iH3);
            i17++;
            i16 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new e.a(bVarArr);
    }

    private static ArrayList<e.a> e(C c10) {
        if (c10.H() != 0) {
            return null;
        }
        c10.V(7);
        int iQ = c10.q();
        if (iQ == 1684433976) {
            C c11 = new C();
            Inflater inflater = new Inflater(true);
            try {
                if (!S.K0(c10, c11, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                c10 = c11;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iQ != 1918990112) {
            return null;
        }
        return g(c10);
    }

    private static ArrayList<e.a> f(C c10) {
        int iQ;
        c10.V(8);
        int iF = c10.f();
        int iG = c10.g();
        while (iF < iG && (iQ = c10.q() + iF) > iF && iQ <= iG) {
            int iQ2 = c10.q();
            if (iQ2 == 2037673328 || iQ2 == 1836279920) {
                c10.T(iQ);
                return e(c10);
            }
            c10.U(iQ);
            iF = iQ;
        }
        return null;
    }

    private static ArrayList<e.a> g(C c10) {
        ArrayList<e.a> arrayList = new ArrayList<>();
        int iF = c10.f();
        int iG = c10.g();
        while (iF < iG) {
            int iQ = c10.q() + iF;
            if (iQ <= iF || iQ > iG) {
                return null;
            }
            if (c10.q() == 1835365224) {
                e.a aVarD = d(c10);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            c10.U(iQ);
            iF = iQ;
        }
        return arrayList;
    }
}
