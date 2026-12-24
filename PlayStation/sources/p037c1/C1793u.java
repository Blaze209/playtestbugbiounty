package p037c1;

import Z0.C1266j;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: c1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaFormatUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1793u {
    public static void a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void b(MediaFormat mediaFormat, C1266j c1266j) {
        if (c1266j != null) {
            d(mediaFormat, "color-transfer", c1266j.f12232c);
            d(mediaFormat, "color-standard", c1266j.f12230a);
            d(mediaFormat, "color-range", c1266j.f12231b);
            a(mediaFormat, "hdr-static-info", c1266j.f12233d);
        }
    }

    public static void c(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    public static void d(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    public static void e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer("csd-" + i10, ByteBuffer.wrap(list.get(i10)));
        }
    }
}
