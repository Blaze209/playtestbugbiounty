package p388z3;

import K3.j;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u> f50486a = new ArrayList();

    void a(u uVar) {
        this.f50486a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.f50486a.size() - 1; size >= 0; size--) {
            j.b(path, this.f50486a.get(size));
        }
    }
}
