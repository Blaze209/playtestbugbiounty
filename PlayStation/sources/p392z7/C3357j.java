package p392z7;

import p302t7.b;
import p302t7.d;

/* JADX INFO: renamed from: z7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3357j implements b<AbstractC3352e> {

    /* JADX INFO: renamed from: z7.j$a */
    /* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C3357j f50738a = new C3357j();
    }

    public static C3357j a() {
        return a.f50738a;
    }

    public static AbstractC3352e c() {
        return (AbstractC3352e) d.c(AbstractC3353f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC3352e get() {
        return c();
    }
}
