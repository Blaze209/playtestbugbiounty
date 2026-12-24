package p251q1;

import C1.n;
import Z0.T;
import java.util.List;
import p311u1.b;

/* JADX INFO: compiled from: FilteringHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f44637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<T> f44638b;

    public e(j jVar, List<T> list) {
        this.f44637a = jVar;
        this.f44638b = list;
    }

    @Override // p251q1.j
    public n.a<h> a(g gVar, f fVar) {
        return new b(this.f44637a.a(gVar, fVar), this.f44638b);
    }

    @Override // p251q1.j
    public n.a<h> b() {
        return new b(this.f44637a.b(), this.f44638b);
    }
}
