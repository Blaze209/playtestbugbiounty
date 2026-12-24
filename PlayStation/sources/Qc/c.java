package Qc;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class c implements Fc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f7573q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f7574u;

    public c(Class cls, Map map) {
        this.f7573q = cls;
        this.f7574u = map;
    }

    @Override // Fc.a
    public Object invoke() {
        return f.l(this.f7573q, this.f7574u);
    }
}
