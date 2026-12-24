package androidx.p018lifecycle;

/* JADX INFO: compiled from: ReflectiveGenericLifecycleObserver.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
class B implements InterfaceC1442l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f17132q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C1432b.a f17133u;

    B(Object obj) {
        this.f17132q = obj;
        this.f17133u = C1432b.f17185c.c(obj.getClass());
    }

    @Override // androidx.p018lifecycle.InterfaceC1442l
    public void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
        this.f17133u.a(interfaceC1444n, aVar, this.f17132q);
    }
}
