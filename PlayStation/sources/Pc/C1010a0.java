package Pc;

import java.util.Comparator;

/* JADX INFO: renamed from: Pc.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C1010a0 implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Fc.o f7318q;

    public C1010a0(Fc.o oVar) {
        this.f7318q = oVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return AbstractC1016d0.D(this.f7318q, obj, obj2);
    }
}
