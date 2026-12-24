package p085f1;

import Z0.InterfaceC1267k;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: f1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2176g extends InterfaceC1267k {

    /* JADX INFO: renamed from: f1.g$a */
    /* JADX INFO: compiled from: DataSource.java */
    public interface a {
        InterfaceC2176g a();
    }

    long a(o oVar);

    void close();

    default Map<String, List<String>> h() {
        return Collections.emptyMap();
    }

    void k(H h10);

    Uri m();
}
