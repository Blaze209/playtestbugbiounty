package p362x7;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import p287s7.e;
import p302t7.b;
import p377y7.x;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f49551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<e> f49552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<x> f49553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<InterfaceC3351d> f49554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<A7.b> f49555e;

    public d(Provider<Executor> provider, Provider<e> provider2, Provider<x> provider3, Provider<InterfaceC3351d> provider4, Provider<A7.b> provider5) {
        this.f49551a = provider;
        this.f49552b = provider2;
        this.f49553c = provider3;
        this.f49554d = provider4;
        this.f49555e = provider5;
    }

    public static d a(Provider<Executor> provider, Provider<e> provider2, Provider<x> provider3, Provider<InterfaceC3351d> provider4, Provider<A7.b> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC3351d interfaceC3351d, A7.b bVar) {
        return new c(executor, eVar, xVar, interfaceC3351d, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f49551a.get(), this.f49552b.get(), this.f49553c.get(), this.f49554d.get(), this.f49555e.get());
    }
}
