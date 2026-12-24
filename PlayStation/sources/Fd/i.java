package Fd;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ld.i<k> f2595b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(Fc.a<? extends k> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.l.g(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k k(Fc.a aVar) {
        k kVar = (k) aVar.invoke();
        return kVar instanceof a ? ((a) kVar).h() : kVar;
    }

    @Override // Fd.a
    protected k i() {
        return this.f2595b.invoke();
    }

    public /* synthetic */ i(Ld.n nVar, Fc.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Ld.f.f5673e : nVar, aVar);
    }

    public i(Ld.n storageManager, Fc.a<? extends k> getScope) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(getScope, "getScope");
        this.f2595b = storageManager.f(new h(getScope));
    }
}
