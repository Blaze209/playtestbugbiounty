package p362x7;

import B7.a;
import android.content.Context;
import javax.inject.Provider;
import p302t7.b;
import p302t7.d;
import p377y7.f;
import p377y7.x;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements b<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f49557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<InterfaceC3351d> f49558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<f> f49559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<a> f49560d;

    public i(Provider<Context> provider, Provider<InterfaceC3351d> provider2, Provider<f> provider3, Provider<a> provider4) {
        this.f49557a = provider;
        this.f49558b = provider2;
        this.f49559c = provider3;
        this.f49560d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<InterfaceC3351d> provider2, Provider<f> provider3, Provider<a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, InterfaceC3351d interfaceC3351d, f fVar, a aVar) {
        return (x) d.c(h.a(context, interfaceC3351d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c(this.f49557a.get(), this.f49558b.get(), this.f49559c.get(), this.f49560d.get());
    }
}
