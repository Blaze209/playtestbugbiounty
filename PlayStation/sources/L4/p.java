package L4;

/* JADX INFO: compiled from: Throwables.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    public static RuntimeException a(Throwable th) throws X {
        c((Throwable) k.g(th));
        throw new RuntimeException(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public static <X extends Throwable> void b(Throwable th, Class<X> cls) throws X {
        if (th != null && cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    public static void c(Throwable th) throws X {
        b(th, Error.class);
        b(th, RuntimeException.class);
    }
}
