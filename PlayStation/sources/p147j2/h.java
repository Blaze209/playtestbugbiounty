package p147j2;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p021b1.a;
import p037c1.S;
import p054d2.j;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f37592q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long[] f37593u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map<String, g> f37594v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map<String, e> f37595w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<String, String> f37596x;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f37592q = cVar;
        this.f37595w = map2;
        this.f37596x = map3;
        this.f37594v = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f37593u = cVar.j();
    }

    @Override // p054d2.j
    public int b(long j10) {
        int iG = S.g(this.f37593u, j10, false, false);
        if (iG < this.f37593u.length) {
            return iG;
        }
        return -1;
    }

    @Override // p054d2.j
    public long d(int i10) {
        return this.f37593u[i10];
    }

    @Override // p054d2.j
    public List<a> e(long j10) {
        return this.f37592q.h(j10, this.f37594v, this.f37595w, this.f37596x);
    }

    @Override // p054d2.j
    public int f() {
        return this.f37593u.length;
    }
}
