package androidx.camera.core.internal.compat.quirk;

import A.P0;
import android.os.Build;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f15135a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    private boolean g(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    private int h(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    private static boolean i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f15135a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    static boolean k() {
        return i();
    }

    public byte[] j(n nVar) {
        int iH = 0;
        ByteBuffer byteBufferE = nVar.v()[0].e();
        byte[] bArr = new byte[byteBufferE.capacity()];
        byteBufferE.rewind();
        byteBufferE.get(bArr);
        return (g(bArr) || (iH = h(bArr)) != -1) ? Arrays.copyOfRange(bArr, iH, byteBufferE.limit()) : bArr;
    }
}
