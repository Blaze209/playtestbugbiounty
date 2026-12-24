package p392z7;

import B7.a;
import javax.inject.Provider;
import p302t7.b;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements b<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<a> f50703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<a> f50704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<AbstractC3352e> f50705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<U> f50706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<String> f50707e;

    public N(Provider<a> provider, Provider<a> provider2, Provider<AbstractC3352e> provider3, Provider<U> provider4, Provider<String> provider5) {
        this.f50703a = provider;
        this.f50704b = provider2;
        this.f50705c = provider3;
        this.f50706d = provider4;
        this.f50707e = provider5;
    }

    public static N a(Provider<a> provider, Provider<a> provider2, Provider<AbstractC3352e> provider3, Provider<U> provider4, Provider<String> provider5) {
        return new N(provider, provider2, provider3, provider4, provider5);
    }

    public static M c(a aVar, a aVar2, Object obj, Object obj2, Provider<String> provider) {
        return new M(aVar, aVar2, (AbstractC3352e) obj, (U) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c(this.f50703a.get(), this.f50704b.get(), this.f50705c.get(), this.f50706d.get(), this.f50707e);
    }
}
