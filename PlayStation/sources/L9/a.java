package L9;

import L7.h;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.y;
import java.io.Closeable;
import java.util.List;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public interface a extends Closeable, InterfaceC1443m, h {
    AbstractC3022l<List<M9.a>> U(P9.a aVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @y(AbstractC1440j.a.ON_DESTROY)
    void close();
}
