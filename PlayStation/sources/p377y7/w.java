package p377y7;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import p302t7.b;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements b<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f49968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<InterfaceC3351d> f49969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<x> f49970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<A7.b> f49971d;

    public w(Provider<Executor> provider, Provider<InterfaceC3351d> provider2, Provider<x> provider3, Provider<A7.b> provider4) {
        this.f49968a = provider;
        this.f49969b = provider2;
        this.f49970c = provider3;
        this.f49971d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<InterfaceC3351d> provider2, Provider<x> provider3, Provider<A7.b> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, InterfaceC3351d interfaceC3351d, x xVar, A7.b bVar) {
        return new v(executor, interfaceC3351d, xVar, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c(this.f49968a.get(), this.f49969b.get(), this.f49970c.get(), this.f49971d.get());
    }
}
