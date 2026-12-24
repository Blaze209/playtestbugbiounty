package p272r7;

import B7.a;
import javax.inject.Provider;
import p302t7.b;
import p362x7.e;
import p377y7.r;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<a> f45698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<a> f45699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<e> f45700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<r> f45701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<p377y7.v> f45702e;

    public v(Provider<a> provider, Provider<a> provider2, Provider<e> provider3, Provider<r> provider4, Provider<p377y7.v> provider5) {
        this.f45698a = provider;
        this.f45699b = provider2;
        this.f45700c = provider3;
        this.f45701d = provider4;
        this.f45702e = provider5;
    }

    public static v a(Provider<a> provider, Provider<a> provider2, Provider<e> provider3, Provider<r> provider4, Provider<p377y7.v> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(a aVar, a aVar2, e eVar, r rVar, p377y7.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c(this.f45698a.get(), this.f45699b.get(), this.f45700c.get(), this.f45701d.get(), this.f45702e.get());
    }
}
