package com.facebook.soloader;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;

/* JADX INFO: compiled from: MinElf.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: compiled from: MinElf.java */
    protected static class a extends UnsatisfiedLinkError {
        a(String str) {
            super(str);
        }
    }

    public static String[] a(h hVar) {
        return hVar instanceof i ? c((i) hVar) : b(hVar);
    }

    private static String[] b(h hVar) {
        long jD;
        long jG;
        String str;
        long j10;
        long jG2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jG3 = g(hVar, byteBufferAllocate, 0L);
        if (jG3 != 1179403647) {
            throw new a("file is not ELF: magic is 0x" + Long.toHexString(jG3) + ", it should be " + Long.toHexString(1179403647L));
        }
        boolean z10 = h(hVar, byteBufferAllocate, 4L) == 1;
        if (h(hVar, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jG4 = z10 ? g(hVar, byteBufferAllocate, 28L) : d(hVar, byteBufferAllocate, 32L);
        long jF = z10 ? f(hVar, byteBufferAllocate, 44L) : f(hVar, byteBufferAllocate, 56L);
        int iF = f(hVar, byteBufferAllocate, z10 ? 42L : 54L);
        if (jF == 65535) {
            long jG5 = z10 ? g(hVar, byteBufferAllocate, 32L) : d(hVar, byteBufferAllocate, 40L);
            jF = z10 ? g(hVar, byteBufferAllocate, jG5 + 28) : g(hVar, byteBufferAllocate, jG5 + 44);
        }
        long j11 = jG4;
        long j12 = 0;
        while (true) {
            if (j12 >= jF) {
                jD = 0;
                break;
            }
            if ((z10 ? g(hVar, byteBufferAllocate, j11) : g(hVar, byteBufferAllocate, j11)) == 2) {
                if (!z10) {
                    jD = d(hVar, byteBufferAllocate, j11 + 8);
                    break;
                }
                jD = g(hVar, byteBufferAllocate, j11 + 4);
                break;
            }
            j11 += (long) iF;
            j12++;
        }
        if (jD == 0) {
            throw new a("ELF file does not contain dynamic linking information");
        }
        long j13 = jD;
        int i10 = 0;
        long jG6 = 0;
        do {
            jG = z10 ? g(hVar, byteBufferAllocate, j13) : d(hVar, byteBufferAllocate, j13);
            str = "malformed DT_NEEDED section";
            if (jG == 1) {
                if (i10 == Integer.MAX_VALUE) {
                    throw new a("malformed DT_NEEDED section");
                }
                i10++;
            } else if (jG == 5) {
                jG6 = z10 ? g(hVar, byteBufferAllocate, j13 + 4) : d(hVar, byteBufferAllocate, j13 + 8);
            }
            j13 += z10 ? 8L : 16L;
        } while (jG != 0);
        if (jG6 == 0) {
            throw new a("Dynamic section string-table not found");
        }
        long j14 = jG4;
        int i11 = 0;
        while (true) {
            if (i11 >= jF) {
                jD = jD;
                j10 = 0;
                jG2 = 0;
                break;
            }
            if ((z10 ? g(hVar, byteBufferAllocate, j14) : g(hVar, byteBufferAllocate, j14)) == 1) {
                long jG7 = z10 ? g(hVar, byteBufferAllocate, j14 + 8) : d(hVar, byteBufferAllocate, j14 + 16);
                long jG8 = z10 ? g(hVar, byteBufferAllocate, j14 + 20) : d(hVar, byteBufferAllocate, j14 + 40);
                if (jG7 <= jG6 && jG6 < jG8 + jG7) {
                    jG2 = (z10 ? g(hVar, byteBufferAllocate, j14 + 4) : d(hVar, byteBufferAllocate, j14 + 8)) + (jG6 - jG7);
                    j10 = 0;
                    break;
                }
            } else {
                jF = jF;
                jD = jD;
            }
            j14 += (long) iF;
            i11++;
            jF = jF;
            jD = jD;
        }
        if (jG2 == j10) {
            throw new a("did not find file offset of DT_STRTAB table");
        }
        String[] strArr = new String[i10];
        long j15 = jD;
        int i12 = 0;
        while (true) {
            long jG9 = z10 ? g(hVar, byteBufferAllocate, j15) : d(hVar, byteBufferAllocate, j15);
            if (jG9 == 1) {
                strArr[i12] = e(hVar, byteBufferAllocate, (z10 ? g(hVar, byteBufferAllocate, j15 + 4) : d(hVar, byteBufferAllocate, j15 + 8)) + jG2);
                if (i12 == Integer.MAX_VALUE) {
                    throw new a(str);
                }
                i12++;
            }
            j15 += z10 ? 8L : 16L;
            if (jG9 == 0) {
                if (i12 == i10) {
                    return strArr;
                }
                throw new a(str);
            }
            str = str;
        }
    }

    private static String[] c(i iVar) throws ClosedByInterruptException {
        int i10 = 0;
        while (true) {
            try {
                return b(iVar);
            } catch (ClosedByInterruptException e10) {
                i10++;
                if (i10 > 4) {
                    throw e10;
                }
                Thread.interrupted();
                p.c("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e10);
                iVar.b();
            }
        }
    }

    private static long d(h hVar, ByteBuffer byteBuffer, long j10) {
        i(hVar, byteBuffer, 8, j10);
        return byteBuffer.getLong();
    }

    private static String e(h hVar, ByteBuffer byteBuffer, long j10) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short sH = h(hVar, byteBuffer, j10);
            if (sH == 0) {
                return sb2.toString();
            }
            sb2.append((char) sH);
            j10 = j11;
        }
    }

    private static int f(h hVar, ByteBuffer byteBuffer, long j10) {
        i(hVar, byteBuffer, 2, j10);
        return byteBuffer.getShort() & 65535;
    }

    private static long g(h hVar, ByteBuffer byteBuffer, long j10) {
        i(hVar, byteBuffer, 4, j10);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    private static short h(h hVar, ByteBuffer byteBuffer, long j10) {
        i(hVar, byteBuffer, 1, j10);
        return (short) (byteBuffer.get() & 255);
    }

    private static void i(h hVar, ByteBuffer byteBuffer, int i10, long j10) {
        int iO0;
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        while (byteBuffer.remaining() > 0 && (iO0 = hVar.o0(byteBuffer, j10)) != -1) {
            j10 += (long) iO0;
        }
        if (byteBuffer.remaining() > 0) {
            throw new a("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
