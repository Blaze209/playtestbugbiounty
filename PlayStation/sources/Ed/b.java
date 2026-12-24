package Ed;

import Ld.n;
import Md.AbstractC0880f0;
import Vc.InterfaceC1166e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SamConversionResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<Object> f2101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ld.b<InterfaceC1166e, AbstractC0880f0> f2102b;

    public b(n storageManager, Iterable<? extends Object> samWithReceiverResolvers) {
        l.g(storageManager, "storageManager");
        l.g(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f2101a = samWithReceiverResolvers;
        this.f2102b = storageManager.b();
    }
}
