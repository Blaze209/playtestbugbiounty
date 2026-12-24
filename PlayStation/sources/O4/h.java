package O4;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: PooledByteBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public interface h extends Closeable {

    /* JADX INFO: compiled from: PooledByteBuffer.java */
    public static class a extends RuntimeException {
        public a() {
            super("Invalid bytebuf. Already closed");
        }
    }

    ByteBuffer d();

    byte i(int i10);

    boolean isClosed();

    int k(int i10, byte[] bArr, int i11, int i12);

    long o();

    int size();
}
