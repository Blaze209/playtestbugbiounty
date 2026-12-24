package A3;

import java.util.Collections;

/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class q<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A f527i;

    public q(L3.c<A> cVar) {
        this(cVar, null);
    }

    @Override // A3.a
    float c() {
        return 1.0f;
    }

    @Override // A3.a
    public A h() {
        L3.c<A> cVar = this.f460e;
        A a10 = this.f527i;
        return cVar.b(0.0f, 0.0f, a10, a10, f(), f(), f());
    }

    @Override // A3.a
    A i(L3.a<K> aVar, float f10) {
        return h();
    }

    @Override // A3.a
    public void l() {
        if (this.f460e != null) {
            super.l();
        }
    }

    @Override // A3.a
    public void n(float f10) {
        this.f459d = f10;
    }

    public q(L3.c<A> cVar, A a10) {
        super(Collections.emptyList());
        o(cVar);
        this.f527i = a10;
    }
}
