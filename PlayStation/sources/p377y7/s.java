package p377y7;

import B7.a;
import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p287s7.e;
import p302t7.b;
import p392z7.InterfaceC3350c;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f49953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<e> f49954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<InterfaceC3351d> f49955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<x> f49956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<Executor> f49957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider<A7.b> f49958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider<a> f49959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Provider<a> f49960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Provider<InterfaceC3350c> f49961i;

    public s(Provider<Context> provider, Provider<e> provider2, Provider<InterfaceC3351d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<A7.b> provider6, Provider<a> provider7, Provider<a> provider8, Provider<InterfaceC3350c> provider9) {
        this.f49953a = provider;
        this.f49954b = provider2;
        this.f49955c = provider3;
        this.f49956d = provider4;
        this.f49957e = provider5;
        this.f49958f = provider6;
        this.f49959g = provider7;
        this.f49960h = provider8;
        this.f49961i = provider9;
    }

    public static s a(Provider<Context> provider, Provider<e> provider2, Provider<InterfaceC3351d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<A7.b> provider6, Provider<a> provider7, Provider<a> provider8, Provider<InterfaceC3350c> provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, e eVar, InterfaceC3351d interfaceC3351d, x xVar, Executor executor, A7.b bVar, a aVar, a aVar2, InterfaceC3350c interfaceC3350c) {
        return new r(context, eVar, interfaceC3351d, xVar, executor, bVar, aVar, aVar2, interfaceC3350c);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.f49953a.get(), this.f49954b.get(), this.f49955c.get(), this.f49956d.get(), this.f49957e.get(), this.f49958f.get(), this.f49959g.get(), this.f49960h.get(), this.f49961i.get());
    }
}
