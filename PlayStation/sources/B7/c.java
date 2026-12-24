package B7;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p302t7.b<B7.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f1011a = new c();
    }

    public static c a() {
        return a.f1011a;
    }

    public static B7.a b() {
        return (B7.a) p302t7.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public B7.a get() {
        return b();
    }
}
