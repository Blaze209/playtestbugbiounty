package p362x7;

import B7.a;
import javax.inject.Provider;
import p302t7.b;
import p302t7.d;
import p377y7.f;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements b<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<a> f49556a;

    public g(Provider<a> provider) {
        this.f49556a = provider;
    }

    public static f a(a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider<a> provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a(this.f49556a.get());
    }
}
