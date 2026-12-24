package p287s7;

import B7.a;
import android.content.Context;
import javax.inject.Provider;
import p302t7.b;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f46192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<a> f46193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<a> f46194c;

    public j(Provider<Context> provider, Provider<a> provider2, Provider<a> provider3) {
        this.f46192a = provider;
        this.f46193b = provider2;
        this.f46194c = provider3;
    }

    public static j a(Provider<Context> provider, Provider<a> provider2, Provider<a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, a aVar, a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f46192a.get(), this.f46193b.get(), this.f46194c.get());
    }
}
