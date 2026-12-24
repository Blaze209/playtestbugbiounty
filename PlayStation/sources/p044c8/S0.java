package p044c8;

import java.io.IOException;
import java.io.InputStream;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class S0 {
    static final R0 a(InputStream inputStream, U0 u10) {
        try {
            return b(inputStream, u10);
        } finally {
            try {
                u10.close();
            } catch (IOException unused) {
            }
        }
    }

    private static final R0 b(InputStream inputStream, U0 u10) throws L0 {
        try {
            T0 t0T = u10.t();
            if (t0T == null) {
                throw new L0("Parser being asked to parse an empty input stream");
            }
            try {
                byte bA = t0T.a();
                byte b10 = t0T.b();
                int i10 = 0;
                if (b10 == -128) {
                    long jB = u10.b();
                    if (jB > 1000) {
                        throw new L0("Parser being asked to read a large CBOR array");
                    }
                    c(bA, jB, inputStream, u10);
                    R0[] r0Arr = new R0[(int) jB];
                    while (i10 < jB) {
                        r0Arr[i10] = b(inputStream, u10);
                        i10++;
                    }
                    return new I0(A.r(r0Arr));
                }
                if (b10 != -96) {
                    if (b10 == -64) {
                        throw new L0("Tags are currently unsupported");
                    }
                    if (b10 == -32) {
                        return new J0(u10.D());
                    }
                    if (b10 == 0 || b10 == 32) {
                        long jC = u10.c();
                        c(bA, jC > 0 ? jC : ~jC, inputStream, u10);
                        return new M0(jC);
                    }
                    if (b10 == 64) {
                        byte[] bArrI = u10.I();
                        int length = bArrI.length;
                        c(bA, length, inputStream, u10);
                        return new K0(A0.t(bArrI, 0, length));
                    }
                    if (b10 == 96) {
                        String strA = u10.A();
                        c(bA, strA.length(), inputStream, u10);
                        return new P0(strA);
                    }
                    throw new L0("Unidentifiable major type: " + t0T.c());
                }
                long jP = u10.p();
                if (jP > 1000) {
                    throw new L0("Parser being asked to read a large CBOR map");
                }
                c(bA, jP, inputStream, u10);
                int i11 = (int) jP;
                N0[] n0Arr = new N0[i11];
                R0 r10 = null;
                int i12 = 0;
                while (i12 < jP) {
                    R0 r0B = b(inputStream, u10);
                    if (r10 != null && r0B.compareTo(r10) <= 0) {
                        throw new H0(String.format("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: %s\nCurrent key: %s", r10.toString(), r0B.toString()));
                    }
                    n0Arr[i12] = new N0(r0B, b(inputStream, u10));
                    i12++;
                    r10 = r0B;
                }
                TreeMap treeMap = new TreeMap();
                while (i10 < i11) {
                    N0 n10 = n0Arr[i10];
                    if (treeMap.containsKey(n10.a())) {
                        throw new H0("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put(n10.a(), n10.b());
                    i10++;
                }
                return new O0(H.e(treeMap));
            } catch (IOException e10) {
                e = e10;
                throw new L0("Error in decoding CborValue from bytes", e);
            } catch (RuntimeException e11) {
                e = e11;
                throw new L0("Error in decoding CborValue from bytes", e);
            }
        } catch (IOException e12) {
            throw new L0("Error in decoding CborValue from bytes", e12);
        }
    }

    private static final void c(byte b10, long j10, InputStream inputStream, U0 u10) throws H0 {
        switch (b10) {
            case 24:
                if (j10 >= 24) {
                    return;
                }
                throw new H0("Integer value " + j10 + " after add info could have been represented in 0 additional bytes, but used 1");
            case 25:
                if (j10 >= 256) {
                    return;
                }
                throw new H0("Integer value " + j10 + " after add info could have been represented in 0-1 additional bytes, but used 2");
            case 26:
                if (j10 >= 65536) {
                    return;
                }
                throw new H0("Integer value " + j10 + " after add info could have been represented in 0-2 additional bytes, but used 4");
            case 27:
                if (j10 >= 4294967296L) {
                    return;
                }
                throw new H0("Integer value " + j10 + " after add info could have been represented in 0-4 additional bytes, but used 8");
            default:
                return;
        }
    }
}
