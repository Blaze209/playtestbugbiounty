package I9;

import L7.h;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.y;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.io.Closeable;
import java.util.List;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface c extends Closeable, InterfaceC1443m, h {
    AbstractC3022l<List<IdentifiedLanguage>> a0(String str);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @y(AbstractC1440j.a.ON_DESTROY)
    void close();
}
