package Qc;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class b implements Fc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f7572q;

    public b(Map map) {
        this.f7572q = map;
    }

    @Override // Fc.a
    public Object invoke() {
        return Integer.valueOf(f.j(this.f7572q));
    }
}
