package Z5;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: StreamProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LZ5/g;", "", "<init>", "()V", "Ljava/io/InputStream;", "stream", "", "numBytes", "", "isLittleEndian", "a", "(Ljava/io/InputStream;IZ)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f12773a = new g();

    private g() {
    }

    public static final int a(InputStream stream, int numBytes, boolean isLittleEndian) throws IOException {
        int i10;
        l.g(stream, "stream");
        int i11 = 0;
        for (int i12 = 0; i12 < numBytes; i12++) {
            int i13 = stream.read();
            if (i13 == -1) {
                throw new IOException("no more bytes");
            }
            if (isLittleEndian) {
                i10 = (i13 & 255) << (i12 * 8);
            } else {
                i11 <<= 8;
                i10 = i13 & 255;
            }
            i11 |= i10;
        }
        return i11;
    }
}
