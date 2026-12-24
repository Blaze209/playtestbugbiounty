package O4;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: PooledByteStreams.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6578b;

    public l(a aVar) {
        this(aVar, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = this.f6578b.get(this.f6577a);
        long j10 = 0;
        while (true) {
            try {
                int i10 = inputStream.read(bArr, 0, this.f6577a);
                if (i10 == -1) {
                    this.f6578b.a(bArr);
                    return j10;
                }
                outputStream.write(bArr, 0, i10);
                j10 += (long) i10;
            } catch (Throwable th) {
                this.f6578b.a(bArr);
                throw th;
            }
        }
    }

    public l(a aVar, int i10) {
        L4.k.b(Boolean.valueOf(i10 > 0));
        this.f6577a = i10;
        this.f6578b = aVar;
    }
}
