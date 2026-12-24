package p101g1;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: compiled from: LeastRecentlyUsedCacheEvictor.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet<i> f33769b = new TreeSet<>(new Comparator() { // from class: g1.o
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p.h((i) obj, (i) obj2);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f33770c;

    public p(long j10) {
        this.f33768a = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(i iVar, i iVar2) {
        long j10 = iVar.f33737y;
        long j11 = iVar2.f33737y;
        if (j10 - j11 == 0) {
            return iVar.compareTo(iVar2);
        }
        return j10 < j11 ? -1 : 1;
    }

    private void i(a aVar, long j10) {
        while (this.f33770c + j10 > this.f33768a && !this.f33769b.isEmpty()) {
            aVar.b(this.f33769b.first());
        }
    }

    @Override // g1.a.b
    public void a(a aVar, i iVar) {
        this.f33769b.remove(iVar);
        this.f33770c -= iVar.f33734v;
    }

    @Override // p101g1.d
    public void b(a aVar, String str, long j10, long j11) {
        if (j11 != -1) {
            i(aVar, j11);
        }
    }

    @Override // g1.a.b
    public void c(a aVar, i iVar) {
        this.f33769b.add(iVar);
        this.f33770c += iVar.f33734v;
        i(aVar, 0L);
    }

    @Override // g1.a.b
    public void d(a aVar, i iVar, i iVar2) {
        a(aVar, iVar);
        c(aVar, iVar2);
    }

    @Override // p101g1.d
    public boolean f() {
        return true;
    }

    @Override // p101g1.d
    public void e() {
    }
}
