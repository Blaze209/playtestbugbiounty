package X3;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f10684e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f10685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f10686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f10688d;

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(byte[] bArr, T t10, MessageDigest messageDigest);
    }

    private h(String str, T t10, b<T> bVar) {
        this.f10687c = p284s4.j.b(str);
        this.f10685a = t10;
        this.f10686b = (b) p284s4.j.d(bVar);
    }

    public static <T> h<T> a(String str, T t10, b<T> bVar) {
        return new h<>(str, t10, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f10684e;
    }

    private byte[] d() {
        if (this.f10688d == null) {
            this.f10688d = this.f10687c.getBytes(f.f10682a);
        }
        return this.f10688d;
    }

    public static <T> h<T> e(String str) {
        return new h<>(str, null, b());
    }

    public static <T> h<T> f(String str, T t10) {
        return new h<>(str, t10, b());
    }

    public T c() {
        return this.f10685a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f10687c.equals(((h) obj).f10687c);
        }
        return false;
    }

    public void g(T t10, MessageDigest messageDigest) {
        this.f10686b.a(d(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f10687c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f10687c + "'}";
    }

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // X3.h.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
