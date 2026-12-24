package com.bugsnag.android.repackaged.dslplatform.json;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class Base64 {
    private static final byte[] BA;
    private static final char[] CA;
    private static final byte[] EMPTY_ARRAY;
    private static final int[] IA;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = charArray;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            IA[CA[i10]] = i10;
        }
        IA[61] = 0;
        BA = new byte[CA.length];
        int i11 = 0;
        while (true) {
            char[] cArr = CA;
            if (i11 >= cArr.length) {
                EMPTY_ARRAY = new byte[0];
                return;
            } else {
                BA[i11] = (byte) cArr[i11];
                i11++;
            }
        }
    }

    Base64() {
    }

    static byte[] decodeFast(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14 = i11 - i10;
        if (i14 == 0) {
            return EMPTY_ARRAY;
        }
        int i15 = i11 - 1;
        int i16 = i10;
        while (i16 < i15 && IA[bArr[i16] & 255] < 0) {
            i16++;
        }
        while (i15 > 0 && IA[bArr[i15] & 255] < 0) {
            i15--;
        }
        int i17 = 0;
        if (bArr[i15] == 61) {
            i12 = bArr[i15 + (-1)] == 61 ? 2 : 1;
        } else {
            i12 = 0;
        }
        int i18 = (i15 - i16) + 1;
        if (i14 > 76) {
            i13 = (bArr[76] == 13 ? i18 / 78 : 0) << 1;
        } else {
            i13 = 0;
        }
        int i19 = (((i18 - i13) * 6) >> 3) - i12;
        byte[] bArr2 = new byte[i19];
        int i20 = (i19 / 3) * 3;
        int i21 = 0;
        int i22 = 0;
        while (i21 < i20) {
            int[] iArr = IA;
            int i23 = i16 + 4;
            int i24 = iArr[bArr[i16 + 3]] | (iArr[bArr[i16 + 1]] << 12) | (iArr[bArr[i16]] << 18) | (iArr[bArr[i16 + 2]] << 6);
            bArr2[i21] = (byte) (i24 >> 16);
            int i25 = i21 + 2;
            bArr2[i21 + 1] = (byte) (i24 >> 8);
            i21 += 3;
            bArr2[i25] = (byte) i24;
            if (i13 <= 0 || (i22 = i22 + 1) != 19) {
                i16 = i23;
            } else {
                i16 += 6;
                i22 = 0;
            }
        }
        if (i21 < i19) {
            int i26 = 0;
            while (i16 <= i15 - i12) {
                i17 |= IA[bArr[i16]] << (18 - (i26 * 6));
                i26++;
                i16++;
            }
            int i27 = 16;
            while (i21 < i19) {
                bArr2[i21] = (byte) (i17 >> i27);
                i27 -= 8;
                i21++;
            }
        }
        return bArr2;
    }

    static int encodeToBytes(byte[] bArr, byte[] bArr2, int i10) {
        int length = bArr.length;
        int i11 = (length / 3) * 3;
        int i12 = length - 1;
        int i13 = ((i12 / 3) + 1) << 2;
        int i14 = i10;
        int i15 = 0;
        while (i15 < i11) {
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) << 8) | ((bArr[i15] & 255) << 16);
            i15 += 3;
            int i18 = i17 | (bArr[i16] & 255);
            byte[] bArr3 = BA;
            bArr2[i14] = bArr3[(i18 >>> 18) & 63];
            bArr2[i14 + 1] = bArr3[(i18 >>> 12) & 63];
            int i19 = i14 + 3;
            bArr2[i14 + 2] = bArr3[(i18 >>> 6) & 63];
            i14 += 4;
            bArr2[i19] = bArr3[i18 & 63];
        }
        int i20 = length - i11;
        if (i20 > 0) {
            int i21 = ((bArr[i11] & 255) << 10) | (i20 == 2 ? (bArr[i12] & 255) << 2 : 0);
            int i22 = i10 + i13;
            byte[] bArr4 = BA;
            bArr2[i22 - 4] = bArr4[i21 >> 12];
            bArr2[i22 - 3] = bArr4[(i21 >>> 6) & 63];
            bArr2[i22 - 2] = i20 == 2 ? bArr4[i21 & 63] : (byte) 61;
            bArr2[i22 - 1] = 61;
        }
        return i13;
    }

    static int findEnd(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (IA[bArr[i10] & 255] < 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }
}
