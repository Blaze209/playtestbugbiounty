package p392z7;

import android.content.Context;
import javax.inject.Provider;
import p302t7.b;
import p302t7.d;

/* JADX INFO: renamed from: z7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3355h implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f50736a;

    public C3355h(Provider<Context> provider) {
        this.f50736a = provider;
    }

    public static C3355h a(Provider<Context> provider) {
        return new C3355h(provider);
    }

    public static String c(Context context) {
        return (String) d.c(AbstractC3353f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f50736a.get());
    }
}
