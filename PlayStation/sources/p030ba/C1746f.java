package p030ba;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: renamed from: ba.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeflateCompressor.java */
/* JADX INFO: loaded from: classes2.dex */
class C1746f {
    public static byte[] a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflaterB = b();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflaterB);
        deflaterOutputStream.write(bArr, 0, bArr.length);
        deflaterOutputStream.close();
        deflaterB.end();
        return byteArrayOutputStream.toByteArray();
    }

    private static Deflater b() {
        return new Deflater(-1, true);
    }
}
