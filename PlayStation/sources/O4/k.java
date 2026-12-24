package O4;

import L4.p;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: PooledByteBufferOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends OutputStream {
    public abstract h b();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws X {
        try {
            super.close();
        } catch (IOException e10) {
            p.a(e10);
        }
    }

    public abstract int size();
}
