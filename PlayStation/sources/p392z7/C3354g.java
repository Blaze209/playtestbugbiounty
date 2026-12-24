package p392z7;

import p302t7.b;
import p302t7.d;

/* JADX INFO: renamed from: z7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3354g implements b<String> {

    /* JADX INFO: renamed from: z7.g$a */
    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C3354g f50735a = new C3354g();
    }

    public static C3354g a() {
        return a.f50735a;
    }

    public static String b() {
        return (String) d.c(AbstractC3353f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
