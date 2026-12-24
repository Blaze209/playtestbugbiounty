package B7;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p302t7.b<B7.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f1012a = new d();
    }

    public static d a() {
        return a.f1012a;
    }

    public static B7.a c() {
        return (B7.a) p302t7.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public B7.a get() {
        return c();
    }
}
