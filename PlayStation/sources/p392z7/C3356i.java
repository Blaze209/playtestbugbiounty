package p392z7;

import p302t7.b;

/* JADX INFO: renamed from: z7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3356i implements b<Integer> {

    /* JADX INFO: renamed from: z7.i$a */
    /* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C3356i f50737a = new C3356i();
    }

    public static C3356i a() {
        return a.f50737a;
    }

    public static int c() {
        return AbstractC3353f.c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
