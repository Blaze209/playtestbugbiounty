package p070e2;

import java.util.Collections;
import java.util.List;
import p021b1.a;
import p037c1.C1774a;
import p054d2.j;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<a> f31893q;

    public f(List<a> list) {
        this.f31893q = list;
    }

    @Override // p054d2.j
    public int b(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // p054d2.j
    public long d(int i10) {
        C1774a.a(i10 == 0);
        return 0L;
    }

    @Override // p054d2.j
    public List<a> e(long j10) {
        return j10 >= 0 ? this.f31893q : Collections.emptyList();
    }

    @Override // p054d2.j
    public int f() {
        return 1;
    }
}
