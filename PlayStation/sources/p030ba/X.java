package p030ba;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: WebSocketInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
class X extends FilterInputStream {
    public X(InputStream inputStream) {
        super(inputStream);
    }

    private void A(long j10) {
        try {
            skip(j10);
        } catch (IOException unused) {
        }
    }

    private byte[] t(long j10, boolean z10, byte[] bArr) throws T, IOException {
        if (j10 == 0) {
            return null;
        }
        int i10 = (int) j10;
        try {
            byte[] bArr2 = new byte[i10];
            b(bArr2, i10);
            if (z10) {
                W.H(bArr, bArr2);
            }
            return bArr2;
        } catch (OutOfMemoryError e10) {
            A(j10);
            throw new T(S.INSUFFICIENT_MEMORY_FOR_PAYLOAD, "OutOfMemoryError occurred during a trial to allocate a memory area for a frame's payload: " + e10.getMessage(), e10);
        }
    }

    void b(byte[] bArr, int i10) throws C1758s, IOException {
        int i11 = 0;
        while (i11 < i10) {
            int i12 = read(bArr, i11, i10 - i11);
            if (i12 <= 0) {
                throw new C1758s(i10, i11);
            }
            i11 += i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    public W c() throws T, IOException {
        int i10;
        byte b10;
        byte[] bArr;
        byte[] bArr2 = new byte[8];
        try {
            b(bArr2, 2);
            byte b11 = bArr2[0];
            boolean z10 = (b11 & 128) != 0;
            boolean z11 = (b11 & 64) != 0;
            boolean z12 = (b11 & 32) != 0;
            boolean z13 = (b11 & 16) != 0;
            int i11 = b11 & 15;
            byte b12 = bArr2[1];
            boolean z14 = (b12 & 128) != 0;
            long j10 = b12 & 127;
            if (j10 != 126) {
                if (j10 == 127) {
                    b(bArr2, 8);
                    byte b13 = bArr2[0];
                    if ((b13 & 128) != 0) {
                        throw new T(S.INVALID_PAYLOAD_LENGTH, "The payload length of a frame is invalid.");
                    }
                    i10 = ((bArr2[6] & 255) << 8) | ((bArr2[2] & 255) << 40) | ((b13 & 255) << 56) | ((bArr2[1] & 255) << 48) | ((bArr2[3] & 255) << 32) | ((bArr2[4] & 255) << 24) | ((bArr2[5] & 255) << 16);
                    b10 = bArr2[7];
                }
                if (z14) {
                    bArr = new byte[4];
                    b(bArr, 4);
                } else {
                    bArr = null;
                }
                if (2147483647L >= j10) {
                    return new W().J(z10).O(z11).P(z12).Q(z13).L(i11).K(z14).N(t(j10, z14, bArr));
                }
                A(j10);
                throw new T(S.TOO_LONG_PAYLOAD, "The payload length of a frame exceeds the maximum array size in Java.");
            }
            b(bArr2, 2);
            i10 = (bArr2[0] & 255) << 8;
            b10 = bArr2[1];
            j10 = i10 | (b10 & 255);
            if (z14) {
                bArr = new byte[4];
                b(bArr, 4);
            } else {
                bArr = null;
            }
            if (2147483647L >= j10) {
                return new W().J(z10).O(z11).P(z12).Q(z13).L(i11).K(z14).N(t(j10, z14, bArr));
            }
            A(j10);
            throw new T(S.TOO_LONG_PAYLOAD, "The payload length of a frame exceeds the maximum array size in Java.");
        } catch (C1758s e10) {
            if (e10.b() == 0) {
                throw new C1761v();
            }
            throw e10;
        }
    }

    public String p() {
        return C1760u.o(this, "UTF-8");
    }
}
