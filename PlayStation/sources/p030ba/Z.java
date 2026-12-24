package p030ba;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: WebSocketOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
class Z extends BufferedOutputStream {
    public Z(OutputStream outputStream) {
        super(outputStream);
    }

    private void A(W w10) throws IOException {
        byte[] bArr;
        int iV = w10.v();
        if (iV <= 125) {
            return;
        }
        if (iV <= 65535) {
            bArr = new byte[]{(byte) ((iV >> 8) & 255), (byte) (iV & 255)};
        } else {
            bArr = new byte[8];
            for (int i10 = 7; i10 >= 0; i10--) {
                bArr[i10] = (byte) (iV & 255);
                iV >>>= 8;
            }
        }
        write(bArr);
    }

    private void D(W w10, byte[] bArr) throws IOException {
        byte[] bArrU = w10.u();
        if (bArrU == null) {
            return;
        }
        byte[] bArr2 = new byte[bArrU.length];
        for (int i10 = 0; i10 < bArrU.length; i10++) {
            bArr2[i10] = (byte) ((bArrU[i10] ^ bArr[i10 % 4]) & 255);
        }
        write(bArr2);
    }

    private void p(W w10) throws IOException {
        write((w10.t() & 15) | (w10.r() ? 128 : 0) | (w10.x() ? 64 : 0) | (w10.y() ? 32 : 0) | (w10.z() ? 16 : 0));
    }

    private void t(W w10) throws IOException {
        int i10;
        int iV = w10.v();
        if (iV <= 125) {
            i10 = iV | 128;
        } else {
            i10 = iV <= 65535 ? 254 : 255;
        }
        write(i10);
    }

    public void b(W w10) throws IOException {
        p(w10);
        t(w10);
        A(w10);
        byte[] bArrM = C1760u.m(4);
        write(bArrM);
        D(w10, bArrM);
    }

    public void c(String str) throws IOException {
        write(C1760u.d(str));
    }
}
