package p272r7;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: TransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class u implements Closeable {

    /* JADX INFO: compiled from: TransportRuntimeComponent.java */
    interface a {
        a a(Context context);

        u b();
    }

    u() {
    }

    abstract InterfaceC3351d b();

    abstract t c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b().close();
    }
}
