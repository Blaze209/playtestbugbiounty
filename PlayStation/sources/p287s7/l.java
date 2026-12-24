package p287s7;

import android.content.Context;
import javax.inject.Provider;
import p302t7.b;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements b<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f46200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<i> f46201b;

    public l(Provider<Context> provider, Provider<i> provider2) {
        this.f46200a = provider;
        this.f46201b = provider2;
    }

    public static l a(Provider<Context> provider, Provider<i> provider2) {
        return new l(provider, provider2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.f46200a.get(), this.f46201b.get());
    }
}
