package Nd;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
class A implements Fc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set f6334q;

    public A(Set set) {
        this.f6334q = set;
    }

    @Override // Fc.a
    public Object invoke() {
        return B.f(this.f6334q);
    }
}
