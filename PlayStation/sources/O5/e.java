package O5;

import java.io.Closeable;

/* JADX INFO: compiled from: CloseableImage.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e extends Closeable, l, P4.d, p330v5.a {
    boolean E1();

    o I0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getHeight();

    int getWidth();

    boolean isClosed();

    l l();

    int q();
}
