package p392z7;

import android.content.Context;
import javax.inject.Provider;
import p302t7.b;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements b<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f50718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<String> f50719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<Integer> f50720c;

    public V(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.f50718a = provider;
        this.f50719b = provider2;
        this.f50720c = provider3;
    }

    public static V a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new V(provider, provider2, provider3);
    }

    public static U c(Context context, String str, int i10) {
        return new U(context, str, i10);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c(this.f50718a.get(), this.f50719b.get(), this.f50720c.get().intValue());
    }
}
